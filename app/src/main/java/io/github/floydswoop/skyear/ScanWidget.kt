package io.github.floydswoop.skyear

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews

// Home-screen widget: Scan, Record and Both open SkyEar and start that action; the name opens the app as usual.
class ScanWidget : AppWidgetProvider() {

    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        val flags = PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        val base = Intent(context, MainActivity::class.java)
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP)
        // Each PendingIntent needs its own request code, or they would share one set of extras.
        fun action(code: Int, what: String) = PendingIntent.getActivity(
            context, code, Intent(base).putExtra(MainActivity.EXTRA_WIDGET_ACTION, what), flags
        )
        val open = PendingIntent.getActivity(context, 10, Intent(base), flags)
        val scan = action(11, "scan")
        val record = action(12, "record")
        val both = action(13, "both")
        for (id in ids) {
            val views = RemoteViews(context.packageName, R.layout.widget_scan)
            views.setOnClickPendingIntent(R.id.widget_open, open)
            views.setOnClickPendingIntent(R.id.widget_scan, scan)
            views.setOnClickPendingIntent(R.id.widget_record, record)
            views.setOnClickPendingIntent(R.id.widget_both, both)
            manager.updateAppWidget(id, views)
        }
    }
}
