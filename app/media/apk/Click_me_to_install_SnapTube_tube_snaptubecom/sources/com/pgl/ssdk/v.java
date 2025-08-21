package com.pgl.ssdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.camera2.CameraManager;
import android.telephony.TelephonyManager;
import io.intercom.android.sdk.views.holder.AttributeType;
/* loaded from: classes3.dex */
public class v {
    public static int a = -1;
    public static int b = -1;

    /* loaded from: classes3.dex */
    public static class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            v.b = v.b(x.b());
            SharedPreferences a = u0.a(x.b());
            if (a != null) {
                a.edit().putInt("camera_count", v.b).apply();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int b(Context context) {
        int i = b;
        if (i != -1) {
            return i;
        }
        CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
        if (cameraManager != null) {
            try {
                b = cameraManager.getCameraIdList().length;
            } catch (Throwable unused) {
                b = -1;
            }
        } else {
            b = -2;
        }
        return b;
    }

    public static int c(Context context) {
        TelephonyManager telephonyManager;
        if (a == -1 && (telephonyManager = (TelephonyManager) context.getSystemService(AttributeType.PHONE)) != null) {
            a = telephonyManager.getSimState();
        }
        return a;
    }

    public static int a() {
        int i;
        int i2 = b;
        if (i2 != -1) {
            return i2;
        }
        SharedPreferences a2 = u0.a(x.b());
        if (a2 != null && (i = a2.getInt("camera_count", -1)) != -1) {
            b = i;
            return i;
        }
        o0.b(new a());
        return -1;
    }
}
