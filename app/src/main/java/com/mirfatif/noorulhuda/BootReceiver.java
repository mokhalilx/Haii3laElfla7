package com.mirfatif.noorulhuda;

import static android.content.pm.PackageManager.COMPONENT_ENABLED_STATE_DISABLED;
import static android.content.pm.PackageManager.COMPONENT_ENABLED_STATE_ENABLED;
import static android.content.pm.PackageManager.DONT_KILL_APP;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.util.Log;
import com.mirfatif.noorulhuda.svc.PrayerNotifySvc;
import com.mirfatif.noorulhuda.util.NotifUtils;

public class BootReceiver extends BroadcastReceiver {

  private static final String TAG = "BootReceiver";

  @Override
  public void onReceive(Context context, Intent intent) {
    String action = intent.getAction();
    // Boot, clock / time zone change, app update and exact-alarm permission change all
    // invalidate or drop the alarm chain, so re-arm it.
    if (Intent.ACTION_BOOT_COMPLETED.equals(action)
        || Intent.ACTION_TIME_CHANGED.equals(action)
        || Intent.ACTION_TIMEZONE_CHANGED.equals(action)
        || Intent.ACTION_MY_PACKAGE_REPLACED.equals(action)
        || "android.app.action.SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED".equals(action)) {
      if (NotifUtils.hasNotifPerm()) {
        Log.i(TAG, "Starting " + PrayerNotifySvc.TAG);
        PrayerNotifySvc.reset(true);
      } else {
        Log.i(
            TAG,
            "Not starting " + PrayerNotifySvc.TAG + " due to notification permission not granted");
      }
    }
  }

  public static void setState(boolean enable) {
    ComponentName receiver = new ComponentName(App.getCxt(), BootReceiver.class);
    PackageManager pm = App.getCxt().getPackageManager();
    int state = enable ? COMPONENT_ENABLED_STATE_ENABLED : COMPONENT_ENABLED_STATE_DISABLED;
    pm.setComponentEnabledSetting(receiver, state, DONT_KILL_APP);
  }
}
