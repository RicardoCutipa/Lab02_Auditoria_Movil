package com.bytedance.sdk.openadsdk.du;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Base64;
/* loaded from: classes.dex */
public class oA {
    public static int AJB = 8;
    protected static String EW = "images";
    protected static String NP = null;
    public static int YB = 16;
    protected static int Zd = 30;
    public static int bTk = 0;
    public static int dZO = 2;
    protected static int lc = 1;
    protected static long oA = 15360;
    public static int oIF = 1;
    public static int seu = 4;
    public static int ypP = 32;

    public static boolean EW(Context context, String str) {
        return false;
    }

    public static boolean NP(Context context, String str) {
        int checkSelfPermission;
        checkSelfPermission = context.checkSelfPermission(str);
        return checkSelfPermission == 0;
    }

    public static Bitmap EW(String str) {
        byte[] decode = Base64.decode(str, 2);
        return BitmapFactory.decodeByteArray(decode, 0, decode.length);
    }

    public static float NP(Context context) {
        if (context == null) {
            return 0.0f;
        }
        return context.getResources().getDisplayMetrics().density;
    }

    public static boolean EW(Context context, int i) {
        boolean EW2;
        boolean EW3;
        if (bTk == 0) {
            if (Build.VERSION.SDK_INT >= 33) {
                EW2 = EW(context, "android.permission.READ_MEDIA_IMAGES");
                EW3 = true;
            } else {
                EW2 = EW(context, "android.permission.READ_EXTERNAL_STORAGE");
                EW3 = EW(context, "android.permission.WRITE_EXTERNAL_STORAGE");
            }
            boolean EW4 = EW(context, "android.permission.CAMERA");
            boolean EW5 = EW(context, "android.permission.RECORD_AUDIO");
            PackageManager packageManager = context.getPackageManager();
            if (EW2 && EW3) {
                bTk |= oIF;
            }
            if (EW4 && packageManager.hasSystemFeature("android.hardware.camera")) {
                bTk |= dZO;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.gyroscope")) {
                bTk |= seu;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.accelerometer")) {
                bTk |= AJB;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.compass")) {
                bTk |= YB;
            }
            if (EW5 && packageManager.hasSystemFeature("android.hardware.microphone")) {
                bTk |= ypP;
            }
        }
        return (bTk & i) != 0;
    }

    public static boolean EW(Context context) {
        int checkSelfPermission;
        boolean z;
        int checkSelfPermission2;
        boolean z2;
        int checkSelfPermission3;
        if (Build.VERSION.SDK_INT >= 33) {
            checkSelfPermission3 = context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES");
            z = checkSelfPermission3 == 0;
        } else {
            checkSelfPermission = context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE");
            z = checkSelfPermission == 0;
            checkSelfPermission2 = context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE");
            if (checkSelfPermission2 != 0) {
                z2 = false;
                return !z2 && z;
            }
        }
        z2 = true;
        if (z2) {
        }
    }
}
