package com.pgl.ssdk;

import android.os.HandlerThread;
import com.pgl.ssdk.a1;
/* loaded from: classes3.dex */
public class w0 {
    private final z0<x0> a;
    private a1 b;

    /* loaded from: classes3.dex */
    public static class b {
        private static final w0 a = new w0();
    }

    public static w0 a() {
        return b.a;
    }

    public a1 b() {
        if (this.b == null) {
            synchronized (w0.class) {
                try {
                    if (this.b == null) {
                        this.b = a("ssdk_net_handler");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.b;
    }

    public a1 c() {
        if (this.b == null) {
            synchronized (w0.class) {
                try {
                    if (this.b == null) {
                        this.b = a("ssdk_handler");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.b;
    }

    private w0() {
        this.a = z0.a(2);
    }

    public a1 a(String str) {
        return b(null, str);
    }

    private x0 a(a1.a aVar, String str) {
        if (n0.b().a()) {
            return null;
        }
        try {
            HandlerThread handlerThread = new HandlerThread(str);
            handlerThread.start();
            return new x0(handlerThread, aVar);
        } catch (Throwable unused) {
            return null;
        }
    }

    public a1 b(a1.a aVar, String str) {
        x0 a2 = this.a.a();
        if (a2 != null) {
            a2.a(aVar);
            a2.a(str);
            return a2;
        }
        return a(aVar, str);
    }
}
