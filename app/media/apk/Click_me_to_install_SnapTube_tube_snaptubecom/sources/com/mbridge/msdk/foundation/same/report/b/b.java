package com.mbridge.msdk.foundation.same.report.b;

import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
/* loaded from: classes3.dex */
public class b extends Thread {
    private static volatile b a;
    private final Handler b;
    private volatile a c;
    private com.mbridge.msdk.foundation.same.report.b.a d;
    private int e;

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        private long b;
        private boolean c;
        private long d;

        private a() {
            this.b = SystemClock.uptimeMillis();
        }

        public final void b() {
            this.c = false;
            this.d = SystemClock.uptimeMillis();
            b.this.b.postAtFrontOfQueue(this);
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (b.this) {
                this.c = true;
                this.b = SystemClock.uptimeMillis();
            }
        }

        public final boolean a() {
            return !this.c || this.b - this.d >= ((long) b.this.e);
        }
    }

    private b() {
        super("AnrMonitor-Thread");
        this.b = new Handler(Looper.getMainLooper());
        this.e = 5000;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Process.setThreadPriority(10);
        while (true) {
            if (!isInterrupted() && (this.c == null || this.c.c)) {
                synchronized (this) {
                    try {
                        if (this.c == null) {
                            this.c = new a();
                        }
                        this.c.b();
                        long j = this.e;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        while (j > 0) {
                            try {
                                wait(j);
                            } catch (InterruptedException e) {
                                Log.w("AnrMonitor", e.toString());
                            }
                            j = this.e - (SystemClock.uptimeMillis() - uptimeMillis);
                        }
                        if (!this.c.a()) {
                            com.mbridge.msdk.foundation.same.report.b.a aVar = this.d;
                            if (aVar != null) {
                                aVar.a();
                            }
                        } else if (!Debug.isDebuggerConnected() && !Debug.waitingForDebugger() && this.d != null) {
                            StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
                            this.d.a(c.a(stackTrace), stackTrace);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else {
                try {
                    Thread.sleep(this.e);
                } catch (Exception unused) {
                }
            }
        }
    }

    public static b a() {
        if (a == null) {
            synchronized (b.class) {
                try {
                    if (a == null) {
                        a = new b();
                    }
                } finally {
                }
            }
        }
        return a;
    }

    public final b a(int i, com.mbridge.msdk.foundation.same.report.b.a aVar) {
        this.e = i;
        this.d = aVar;
        return this;
    }
}
