package com.mbridge.msdk.shake;

import android.content.Context;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.report.j;
import com.mbridge.msdk.foundation.same.report.q;
/* loaded from: classes3.dex */
public final class a {
    private SensorManager a;

    /* renamed from: com.mbridge.msdk.shake.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0326a {
        static a a = new a();
    }

    public static a a() {
        return C0326a.a;
    }

    public final void b(SensorEventListener sensorEventListener) {
        SensorManager sensorManager = this.a;
        if (sensorManager != null) {
            try {
                sensorManager.unregisterListener(sensorEventListener);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private a() {
    }

    public final void a(SensorEventListener sensorEventListener) {
        Context c = c.m().c();
        if (c != null) {
            try {
                if (this.a == null) {
                    this.a = (SensorManager) c.getSystemService("sensor");
                }
                this.a.registerListener(sensorEventListener, this.a.getDefaultSensor(1), 2);
            } catch (Exception e) {
                e.printStackTrace();
                String message = e.getMessage();
                try {
                    if (TextUtils.isEmpty(message)) {
                        return;
                    }
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("key=2000106&");
                    if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.U)) {
                        stringBuffer.append("b=" + com.mbridge.msdk.foundation.same.a.U + "&");
                    }
                    if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.g)) {
                        stringBuffer.append("c=" + com.mbridge.msdk.foundation.same.a.g + "&");
                    }
                    stringBuffer.append("reason=" + message);
                    if (j.a().b()) {
                        j.a().a(stringBuffer.toString());
                    } else {
                        q.b(c, stringBuffer.toString());
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }
}
