package com.local.portal;
import android.app.*; import android.content.*; import android.os.*;
public class SessionService extends Service {
 final Handler handler=new Handler(Looper.getMainLooper()); final Runnable expire=()->stopSelf();
 public IBinder onBind(Intent i){return null;}
 public int onStartCommand(Intent i,int flags,int id){ NotificationManager nm=getSystemService(NotificationManager.class); nm.createNotificationChannel(new NotificationChannel("portal","Portal session",NotificationManager.IMPORTANCE_LOW)); PendingIntent p=PendingIntent.getActivity(this,0,new Intent(this,PortalActivity.class),PendingIntent.FLAG_IMMUTABLE|PendingIntent.FLAG_UPDATE_CURRENT); startForeground(1,new Notification.Builder(this,"portal").setSmallIcon(android.R.drawable.ic_menu_agenda).setContentTitle("Consolidated Portal").setContentText("Retaining portal session").setContentIntent(p).setOngoing(true).build()); handler.removeCallbacks(expire); handler.postDelayed(expire,600000); return START_NOT_STICKY; }
 public void onDestroy(){handler.removeCallbacksAndMessages(null);super.onDestroy();}
}