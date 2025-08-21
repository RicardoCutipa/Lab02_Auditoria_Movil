package com.google.android.exoplayer2.video;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import com.google.android.exoplayer2.util.EGLSurfaceTexture;
import o.ga4;
import o.ju;
import o.ni8;
import o.ux2;
@TargetApi(17)
/* loaded from: classes2.dex */
public final class DummySurface extends Surface {
    public static int d;
    public static boolean e;
    public final boolean a;
    public final b b;
    public boolean c;

    /* loaded from: classes2.dex */
    public static class b extends HandlerThread implements Handler.Callback {
        public EGLSurfaceTexture a;
        public Handler b;
        public Error c;
        public RuntimeException d;
        public DummySurface e;

        public b() {
            super("dummySurface");
        }

        public DummySurface a(int i) {
            boolean z;
            start();
            this.b = new Handler(getLooper(), this);
            this.a = new EGLSurfaceTexture(this.b);
            synchronized (this) {
                z = false;
                this.b.obtainMessage(1, i, 0).sendToTarget();
                while (this.e == null && this.d == null && this.c == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = this.d;
            if (runtimeException == null) {
                Error error = this.c;
                if (error == null) {
                    return (DummySurface) ju.e(this.e);
                }
                throw error;
            }
            throw runtimeException;
        }

        public final void b(int i) {
            boolean z;
            ju.e(this.a);
            this.a.h(i);
            SurfaceTexture g = this.a.g();
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            this.e = new DummySurface(this, g, z);
        }

        public void c() {
            ju.e(this.b);
            this.b.sendEmptyMessage(2);
        }

        public final void d() {
            ju.e(this.a);
            this.a.i();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            try {
                if (i != 1) {
                    if (i != 2) {
                        return true;
                    }
                    try {
                        d();
                    } finally {
                        try {
                            return true;
                        } finally {
                        }
                    }
                    return true;
                }
                try {
                    b(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e) {
                    ga4.d("DummySurface", "Failed to initialize dummy surface", e);
                    this.c = e;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e2) {
                    ga4.d("DummySurface", "Failed to initialize dummy surface", e2);
                    this.d = e2;
                    synchronized (this) {
                        notify();
                    }
                }
                return true;
            } catch (Throwable th) {
                synchronized (this) {
                    notify();
                    throw th;
                }
            }
        }
    }

    public static void a() {
        if (ni8.a >= 17) {
            return;
        }
        throw new UnsupportedOperationException("Unsupported prior to API level 17");
    }

    public static int b(Context context) {
        if (ux2.h(context)) {
            if (ux2.i()) {
                return 1;
            }
            return 2;
        }
        return 0;
    }

    public static synchronized boolean c(Context context) {
        boolean z;
        synchronized (DummySurface.class) {
            try {
                z = true;
                if (!e) {
                    d = b(context);
                    e = true;
                }
                if (d == 0) {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public static DummySurface d(Context context, boolean z) {
        boolean z2;
        a();
        int i = 0;
        if (z && !c(context)) {
            z2 = false;
        } else {
            z2 = true;
        }
        ju.g(z2);
        b bVar = new b();
        if (z) {
            i = d;
        }
        return bVar.a(i);
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.b) {
            try {
                if (!this.c) {
                    this.b.c();
                    this.c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public DummySurface(b bVar, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = bVar;
        this.a = z;
    }
}
