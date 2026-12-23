package org.busya.flashlight;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.widget.RemoteViews;
import android.widget.Toast;

/**
 * Compact 1x1 home-screen widget that toggles the LED flashlight directly on tap.
 */
public class FlashlightWidgetProvider extends AppWidgetProvider {
    public static final String ACTION_TOGGLE_TORCH = "org.busya.flashlight.ACTION_TOGGLE_TORCH";
    public static final String ACTION_WIDGET_PINNED = "org.busya.flashlight.ACTION_WIDGET_PINNED";

    @Override
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        boolean on = TorchController.isOn(context);
        for (int id : appWidgetIds) {
            appWidgetManager.updateAppWidget(id, buildViews(context, on));
        }
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        if (intent == null) return;
        String action = intent.getAction();
        if (ACTION_TOGGLE_TORCH.equals(action)) {
            boolean ok = TorchController.toggle(context);
            if (!ok) {
                Toast.makeText(context, "No flashlight / camera unavailable", Toast.LENGTH_SHORT).show();
            }
            updateAll(context, TorchController.isOn(context));
        } else if (ACTION_WIDGET_PINNED.equals(action)) {
            Toast.makeText(context, "Виджет добавлен! / Widget added!", Toast.LENGTH_SHORT).show();
        }
    }

    public static void updateAll(Context context, boolean on) {
        AppWidgetManager mgr = AppWidgetManager.getInstance(context);
        if (mgr == null) return;
        int[] ids = mgr.getAppWidgetIds(new ComponentName(context, FlashlightWidgetProvider.class));
        if (ids == null || ids.length == 0) return;
        RemoteViews views = buildViews(context, on);
        for (int id : ids) {
            mgr.updateAppWidget(id, views);
        }
    }

    public static RemoteViews buildViews(Context context, boolean on) {
        RemoteViews rv = new RemoteViews(context.getPackageName(), R.layout.widget_flashlight);
        rv.setInt(R.id.widget_icon, "setBackgroundResource", on ? R.drawable.widget_bg_on : R.drawable.widget_bg_off);
        rv.setInt(R.id.widget_icon, "setColorFilter", on ? Color.parseColor("#1A1A1A") : Color.parseColor("#F2F2F7"));

        Intent toggleIntent = new Intent(context, FlashlightWidgetProvider.class);
        toggleIntent.setAction(ACTION_TOGGLE_TORCH);
        PendingIntent pi = PendingIntent.getBroadcast(
                context,
                100,
                toggleIntent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );
        rv.setOnClickPendingIntent(R.id.widget_root, pi);
        rv.setOnClickPendingIntent(R.id.widget_icon, pi);
        return rv;
    }
}
