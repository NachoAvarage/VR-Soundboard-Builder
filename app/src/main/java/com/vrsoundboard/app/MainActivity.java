package com.vrsoundboard.app;

import android.app.*;
import android.os.*;
import android.content.*;
import android.media.*;
import android.net.Uri;
import android.view.*;
import android.widget.*;
import java.util.*;

public class MainActivity extends Activity {
  LinearLayout list; TextView status; SeekBar volume; float level=0.8f;
  SharedPreferences prefs; ArrayList<MediaPlayer> players=new ArrayList<>();
  String category="All";
  String[] names={"Airhorn","Boing","Laser Zap","Record Scratch","Cartoon Pop","Rimshot","Applause"};
  String[] groups={"Airhorns","Cartoon","Effects","Effects","Cartoon","Memes","Reactions"};
  int[] sounds={R.raw.airhorn,R.raw.boing,R.raw.laser,R.raw.scratch,R.raw.pop,R.raw.rimshot,R.raw.applause};
  @Override public void onCreate(Bundle b){super.onCreate(b); prefs=getSharedPreferences("sounds",0); build();}
  int dp(int n){return (int)(n*getResources().getDisplayMetrics().density);}
  TextView text(String s,int size){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(0xfff4f6ff);t.setPadding(dp(12),dp(10),dp(12),dp(10));return t;}
  void build(){
    LinearLayout page=new LinearLayout(this);page.setOrientation(1);page.setPadding(dp(16),dp(22),dp(16),dp(12));page.setBackgroundColor(0xff10182b);
    setContentView(page); page.addView(text("VR Soundboard",28)); page.addView(text("Tap a sound to play it through your Quest audio output.",14));
    status=text("Ready");page.addView(status);
    volume=new SeekBar(this);volume.setMax(100);volume.setProgress(80);page.addView(text("Volume",15));page.addView(volume);
    volume.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(){public void onProgressChanged(SeekBar s,int p,boolean u){level=p/100f;}public void onStartTrackingTouch(SeekBar s){}public void onStopTrackingTouch(SeekBar s){}});
    LinearLayout controls=new LinearLayout(this); Button stop=new Button(this);stop.setText("STOP ALL");stop.setOnClickListener(v->stopAll());controls.addView(stop);
    Button imp=new Button(this);imp.setText("IMPORT SOUND");imp.setOnClickListener(v->{Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT);i.setType("audio/*");i.addCategory(Intent.CATEGORY_OPENABLE);startActivityForResult(i,42);});controls.addView(imp);page.addView(controls);
    HorizontalScrollView hsv=new HorizontalScrollView(this);LinearLayout cats=new LinearLayout(this);
    for(String c:new String[]{"All","Favorites","Memes","Airhorns","Cartoon","Reactions","Effects","Imported"}){Button x=new Button(this);x.setText(c);x.setOnClickListener(v->{category=c;refresh();});cats.addView(x);}hsv.addView(cats);page.addView(hsv);
    ScrollView scroll=new ScrollView(this);list=new LinearLayout(this);list.setOrientation(1);scroll.addView(list);page.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));refresh();
  }
  void refresh(){if(list==null)return;list.removeAllViews();
    for(int i=0;i<names.length;i++){final int n=i;boolean fav=prefs.getBoolean("f"+i,false);
      if(!category.equals("All") && !(category.equals("Favorites")&&fav) && !(category.equals(groups[i])) && !(category.equals("Memes")&&groups[i].equals("Memes")))continue;
      LinearLayout row=new LinearLayout(this);row.setGravity(Gravity.CENTER_VERTICAL);
      Button play=new Button(this);play.setText("▶  "+names[i]);play.setOnClickListener(v->play(sounds[n],names[n]));row.addView(play,new LinearLayout.LayoutParams(0,dp(58),1));
      Button star=new Button(this);star.setText(fav?"★":"☆");star.setOnClickListener(v->{prefs.edit().putBoolean("f"+n,!prefs.getBoolean("f"+n,false)).apply();refresh();});row.addView(star);list.addView(row);
    }
  }
  void play(int res,String name){try{MediaPlayer p=MediaPlayer.create(this,res);if(p==null)return;p.setVolume(level,level);players.add(p);p.setOnCompletionListener(mp->{mp.release();players.remove(mp);});p.start();status.setText("Playing: "+name);}catch(Exception e){status.setText("Could not play sound");}}
  void stopAll(){for(MediaPlayer p:new ArrayList<>(players)){try{p.stop();p.release();}catch(Exception ignored){}}players.clear();status.setText("Stopped");}
  @Override protected void onActivityResult(int req,int result,Intent data){super.onActivityResult(req,result,data);if(req==42&&result==RESULT_OK&&data!=null){Uri u=data.getData();status.setText("Imported file selected: "+u.getLastPathSegment()+" (custom-file playback is not yet enabled)");}}
  @Override protected void onDestroy(){stopAll();super.onDestroy();}
}
