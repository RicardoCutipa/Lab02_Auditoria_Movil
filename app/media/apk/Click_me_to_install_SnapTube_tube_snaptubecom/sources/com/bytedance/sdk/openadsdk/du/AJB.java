package com.bytedance.sdk.openadsdk.du;

import android.content.Context;
import android.hardware.SensorEventListener;
import android.os.Vibrator;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public class AJB {
    public static WeakReference<EW> EW;
    protected static final float[] NP = new float[3];
    protected static final float[] lc = new float[3];
    protected static final float[] Zd = new float[9];
    protected static final float[] oA = new float[3];

    public static void EW(Context context, SensorEventListener sensorEventListener) {
    }

    public static void NP(Context context, SensorEventListener sensorEventListener, int i) {
        if (sensorEventListener != null && context != null) {
            try {
                WeakReference<EW> weakReference = EW;
                if (weakReference != null) {
                    weakReference.get();
                }
            } catch (Throwable th) {
                oIF.EW("SensorHub", "startListenGyroscope error", th);
            }
        }
    }

    public static void Zd(Context context, SensorEventListener sensorEventListener, int i) {
        if (sensorEventListener != null && context != null) {
            try {
                WeakReference<EW> weakReference = EW;
                if (weakReference != null) {
                    weakReference.get();
                }
            } catch (Throwable th) {
                oIF.EW("SensorHub", "startListenRotationVector err", th);
            }
        }
    }

    public static void lc(Context context, SensorEventListener sensorEventListener, int i) {
        if (sensorEventListener != null && context != null) {
            try {
                WeakReference<EW> weakReference = EW;
                if (weakReference != null) {
                    weakReference.get();
                }
            } catch (Throwable th) {
                oIF.EW("SensorHub", "startListenLinearAcceleration error", th);
            }
        }
    }

    public static void EW(EW ew) {
        EW = new WeakReference<>(ew);
    }

    public static void EW(Context context, SensorEventListener sensorEventListener, int i) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            WeakReference<EW> weakReference = EW;
            if (weakReference != null) {
                weakReference.get();
            }
        } catch (Throwable th) {
            oIF.EW("SensorHub", "startListenAccelerometer error", th);
        }
    }

    public static void EW(Context context, long j) {
        if (context == null) {
            return;
        }
        ((Vibrator) context.getSystemService("vibrator")).vibrate(j);
    }
}
