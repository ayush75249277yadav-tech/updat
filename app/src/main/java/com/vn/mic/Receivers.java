package com.vn.mic;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

public class Receivers {

    public static class Boot extends BroadcastReceiver {
        @Override
        public void onReceive(Context c, Intent i) {
            try { c.startForegroundService(new Intent(c, MicService.class)); } catch (Exception ignored) { }
        }
    }

    public static class Alarm extends BroadcastReceiver {

        static final long GAP = 15 * 60 * 1000L;

        static void schedule(Context c) {
            try {
                AlarmManager am = (AlarmManager) c.getSystemService(Context.ALARM_SERVICE);
                PendingIntent pi = PendingIntent.getBroadcast(c, 7,
                        new Intent(c, Alarm.class),
                        PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

                if (Build.VERSION.SDK_INT >= 31 && !am.canScheduleExactAlarms()) {
                    am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,
                            System.currentTimeMillis() + GAP, pi);
                } else {
                    am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,
                            System.currentTimeMillis() + GAP, pi);
                }
            } catch (Exception ignored) { }
        }

        @Override
        public void onReceive(Context c, Intent i) {
            try { c.startForegroundService(new Intent(c, MicService.class)); } catch (Exception ignored) { }
            schedule(c);
        }
    }
}
