package com.pgl.ssdk;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes3.dex */
public final class j0 implements SensorEventListener {
    private static j0 a;
    private SensorManager b;
    private int c;
    private int d = 0;
    private float[] e = new float[3];
    private List<String> f = new ArrayList();

    private j0(Context context) {
        this.b = null;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            try {
                this.b = (SensorManager) applicationContext.getSystemService("sensor");
            } catch (Throwable unused) {
            }
        }
    }

    public static j0 a(Context context) {
        if (a == null) {
            synchronized (j0.class) {
                try {
                    if (a == null) {
                        a = new j0(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    private synchronized void d() {
        try {
            SensorManager sensorManager = this.b;
            if (sensorManager != null) {
                if (this.c == 0) {
                    if (!this.b.registerListener(this, sensorManager.getDefaultSensor(1), 3)) {
                        return;
                    }
                }
                this.c++;
            }
        } catch (Exception unused) {
        }
    }

    private synchronized void e() {
        try {
            SensorManager sensorManager = this.b;
            if (sensorManager != null) {
                int i = this.c - 1;
                this.c = i;
                if (i == 0) {
                    sensorManager.unregisterListener(this);
                }
            }
        } catch (Exception unused) {
        }
    }

    public synchronized String b() {
        String str = "";
        int size = this.f.size();
        if (size <= 0) {
            return "";
        }
        if (size == 1) {
            return this.f.get(0);
        }
        try {
            List<String> list = this.f;
            int i = size - 10;
            if (i <= 0) {
                i = 0;
            }
            List<String> subList = list.subList(i, size);
            for (int i2 = 0; i2 < subList.size(); i2++) {
                str = str + subList.get(i2) + "|";
            }
            str = str.substring(0, str.length() - 1);
        } catch (Throwable unused) {
        }
        return str;
    }

    public String c() {
        String str;
        try {
            d();
            synchronized (this) {
                int i = 0;
                while (this.d == 0 && i < 10) {
                    try {
                        i++;
                        wait(100L);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            DecimalFormat decimalFormat = new DecimalFormat("0.0");
            str = decimalFormat.format(this.e[0]) + RequestTimeModel.DELIMITER + decimalFormat.format(this.e[1]) + RequestTimeModel.DELIMITER + decimalFormat.format(this.e[2]);
        } catch (Throwable unused) {
            str = null;
        }
        e();
        this.d = 0;
        return str;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        this.e = sensorEvent.values;
        this.d = 1;
    }

    public void a() {
        String c = c();
        if (c == null) {
            return;
        }
        this.f.add(c);
        try {
            int size = this.f.size();
            if (size > 20) {
                ArrayList arrayList = new ArrayList(this.f.subList(size - 10, size));
                this.f.clear();
                this.f = arrayList;
            }
        } catch (Throwable unused) {
        }
    }
}
