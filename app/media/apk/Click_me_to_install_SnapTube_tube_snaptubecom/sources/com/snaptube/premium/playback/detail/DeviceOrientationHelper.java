package com.snaptube.premium.playback.detail;

import android.content.Context;
import android.provider.Settings;
import android.view.OrientationEventListener;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public class DeviceOrientationHelper extends OrientationEventListener {
    public a a;
    public DeviceOrientation b;

    /* loaded from: classes4.dex */
    public enum DeviceOrientation {
        UNKNOWN,
        PORTRAIT,
        LANDSCAPE,
        REVERSE_PORTRAIT,
        REVERSE_LANDSCAPE
    }

    /* loaded from: classes4.dex */
    public interface a {
        void s(DeviceOrientation deviceOrientation);
    }

    public DeviceOrientationHelper(Context context, a aVar) {
        super(context, 3);
        this.b = DeviceOrientation.UNKNOWN;
        this.a = aVar;
    }

    public static boolean i(Context context) {
        if (context == null) {
            return false;
        }
        try {
            if (Settings.System.getInt(context.getContentResolver(), "accelerometer_rotation") != 1) {
                return false;
            }
            return true;
        } catch (Settings.SettingNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void e() {
        disable();
        this.b = DeviceOrientation.UNKNOWN;
        ProductionEnv.debugLog("orientation", "disable listener");
    }

    public void g() {
        if (canDetectOrientation()) {
            enable();
            this.b = DeviceOrientation.UNKNOWN;
        }
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i) {
        DeviceOrientation deviceOrientation;
        DeviceOrientation deviceOrientation2;
        ProductionEnv.debugLog("orientation", "onOrientationChanged: " + i);
        if ((i >= 0 && i <= 30) || (i >= 330 && i <= 360)) {
            deviceOrientation = DeviceOrientation.PORTRAIT;
        } else if (i >= 60 && i <= 120) {
            deviceOrientation = DeviceOrientation.REVERSE_LANDSCAPE;
        } else if (i >= 150 && i <= 210) {
            deviceOrientation = DeviceOrientation.REVERSE_PORTRAIT;
        } else if (i >= 240 && i <= 300) {
            deviceOrientation = DeviceOrientation.LANDSCAPE;
        } else {
            deviceOrientation = null;
        }
        if (deviceOrientation != null && deviceOrientation != (deviceOrientation2 = this.b)) {
            if (deviceOrientation2 != DeviceOrientation.UNKNOWN) {
                this.a.s(deviceOrientation);
            }
            this.b = deviceOrientation;
        }
    }
}
