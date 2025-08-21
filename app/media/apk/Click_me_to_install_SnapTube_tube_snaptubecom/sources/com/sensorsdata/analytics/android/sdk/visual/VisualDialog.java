package com.sensorsdata.analytics.android.sdk.visual;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import androidx.core.view.ViewCompat;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.dialog.SensorsDataDialogUtils;
import com.sensorsdata.analytics.android.sdk.util.NetworkUtils;
/* loaded from: classes3.dex */
public class VisualDialog {
    public static void showOpenHeatMapDialog(final Activity activity, final String str, final String str2) {
        boolean z;
        try {
            z = "WIFI".equals(NetworkUtils.networkType(activity));
        } catch (Exception e) {
            SALog.printStackTrace(e);
            z = false;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setTitle("提示");
        if (z) {
            builder.setMessage("正在连接 App 点击分析...");
        } else {
            builder.setMessage("正在连接 App 点击分析，建议在 WiFi 环境下使用。");
        }
        builder.setCancelable(false);
        builder.setNegativeButton("取消", new DialogInterface.OnClickListener() { // from class: com.sensorsdata.analytics.android.sdk.visual.VisualDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                SensorsDataDialogUtils.startLaunchActivity(activity);
            }
        });
        builder.setPositiveButton("继续", new DialogInterface.OnClickListener() { // from class: com.sensorsdata.analytics.android.sdk.visual.VisualDialog.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                HeatMapService.getInstance().start(activity, str, str2);
                SensorsDataDialogUtils.startLaunchActivity(activity);
            }
        });
        AlertDialog create = builder.create();
        SensorsDataDialogUtils.dialogShowDismissOld(create);
        try {
            create.getButton(-2).setTextColor(ViewCompat.MEASURED_STATE_MASK);
            create.getButton(-2).setBackgroundColor(-1);
            create.getButton(-1).setTextColor(-65536);
            create.getButton(-1).setBackgroundColor(-1);
            create.getButton(-2).setBackground(SensorsDataDialogUtils.getDrawable());
            create.getButton(-1).setBackground(SensorsDataDialogUtils.getDrawable());
        } catch (Exception e2) {
            SALog.printStackTrace(e2);
        }
    }

    public static void showOpenVisualizedAutoTrackDialog(final Activity activity, final String str, final String str2) {
        boolean z;
        try {
            z = "WIFI".equals(NetworkUtils.networkType(activity));
        } catch (Exception unused) {
            z = false;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setTitle("提示");
        if (z) {
            builder.setMessage("正在连接 App 可视化全埋点...");
        } else {
            builder.setMessage("正在连接 App 可视化全埋点，建议在 WiFi 环境下使用。");
        }
        builder.setCancelable(false);
        builder.setNegativeButton("取消", new DialogInterface.OnClickListener() { // from class: com.sensorsdata.analytics.android.sdk.visual.VisualDialog.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                SensorsDataDialogUtils.startLaunchActivity(activity);
            }
        });
        builder.setPositiveButton("继续", new DialogInterface.OnClickListener() { // from class: com.sensorsdata.analytics.android.sdk.visual.VisualDialog.4
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                VisualizedAutoTrackService.getInstance().start(activity, str, str2);
                SensorsDataDialogUtils.startLaunchActivity(activity);
            }
        });
        AlertDialog create = builder.create();
        SensorsDataDialogUtils.dialogShowDismissOld(create);
        try {
            create.getButton(-2).setTextColor(ViewCompat.MEASURED_STATE_MASK);
            create.getButton(-2).setBackgroundColor(-1);
            create.getButton(-1).setTextColor(-65536);
            create.getButton(-1).setBackgroundColor(-1);
            create.getButton(-2).setBackground(SensorsDataDialogUtils.getDrawable());
            create.getButton(-1).setBackground(SensorsDataDialogUtils.getDrawable());
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
    }
}
