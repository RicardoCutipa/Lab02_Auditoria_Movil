package com.google.android.exoplayer2.ui.spherical;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import o.ot2;
/* loaded from: classes2.dex */
public final class a implements SensorEventListener {
    public final float[] a = new float[16];
    public final float[] b = new float[16];
    public final float[] c = new float[16];
    public final float[] d = new float[3];
    public final Display e;
    public final InterfaceC0226a[] f;
    public boolean g;

    /* renamed from: com.google.android.exoplayer2.ui.spherical.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0226a {
        void a(float[] fArr, float f);
    }

    public a(Display display, InterfaceC0226a... interfaceC0226aArr) {
        this.e = display;
        this.f = interfaceC0226aArr;
    }

    public static void e(float[] fArr) {
        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, 0.0f, 0.0f);
    }

    public final float a(float[] fArr) {
        SensorManager.remapCoordinateSystem(fArr, 1, 131, this.b);
        SensorManager.getOrientation(this.b, this.d);
        return this.d[2];
    }

    public final void b(float[] fArr, float f) {
        for (InterfaceC0226a interfaceC0226a : this.f) {
            interfaceC0226a.a(fArr, f);
        }
    }

    public final void c(float[] fArr) {
        if (!this.g) {
            ot2.a(this.c, fArr);
            this.g = true;
        }
        float[] fArr2 = this.b;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        Matrix.multiplyMM(fArr, 0, this.b, 0, this.c, 0);
    }

    public final void d(float[] fArr, int i) {
        if (i != 0) {
            int i2 = 129;
            int i3 = 1;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        i2 = 130;
                    } else {
                        throw new IllegalStateException();
                    }
                } else {
                    i3 = 130;
                }
            } else {
                i2 = 2;
                i3 = 129;
            }
            float[] fArr2 = this.b;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.b, i2, i3, fArr);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorManager.getRotationMatrixFromVector(this.a, sensorEvent.values);
        d(this.a, this.e.getRotation());
        float a = a(this.a);
        e(this.a);
        c(this.a);
        b(this.a, a);
    }
}
