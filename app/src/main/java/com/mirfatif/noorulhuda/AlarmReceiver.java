package com.mirfatif.noorulhuda;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import com.mirfatif.noorulhuda.svc.PrayerNotifySvc;

/**
 * Target of the prayer alarm. A manifest-registered receiver is delivered more reliably than a
 * Service PendingIntent on aggressive OEM ROMs, and it lets us start the foreground service
 * immediately while the alarm's temporary allow-list is still active.
 */
public class AlarmReceiver extends BroadcastReceiver {

  public static final String ACTION_ALARM = BuildConfig.APPLICATION_ID + ".action.PRAYER_ALARM";

  @Override
  public void onReceive(Context context, Intent intent) {
    if (!ACTION_ALARM.equals(intent.getAction())) {
      return;
    }
    PendingResult result = goAsync();
    PowerManager pm = (PowerManager) context.getSystemService(Context.POWER_SERVICE);
    PowerManager.WakeLock wl =
        pm.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "noorulhuda:AlarmReceiver");
    wl.acquire(10000);
    try {
      PrayerNotifySvc.startFromAlarm(intent);
    } finally {
      if (wl.isHeld()) {
        wl.release();
      }
      result.finish();
    }
  }
}
