package o;

import android.os.Handler;
import android.os.Looper;
/* loaded from: classes4.dex */
public abstract class wu {
    public Handler a;
    public c b;
    public boolean c;

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public final /* synthetic */ Object a;

        public a(Object obj) {
            this.a = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (wu.this) {
                try {
                    if (!wu.this.c && wu.this.b != null) {
                        wu.this.b.b(this.a);
                    }
                } finally {
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (wu.this) {
                try {
                    if (!wu.this.c && wu.this.b != null) {
                        wu.this.b.a();
                    }
                } finally {
                }
            }
        }
    }

    public wu(c cVar) {
        this.b = cVar;
    }

    public synchronized void c() {
        this.c = true;
        Handler handler = this.a;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public final synchronized Handler d() {
        try {
            if (this.a == null) {
                this.a = new Handler(Looper.getMainLooper());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.a;
    }

    public synchronized boolean e() {
        return this.c;
    }

    public synchronized void f() {
        if (!this.c && this.b != null) {
            d().post(new b());
        }
    }

    public synchronized void g(Object obj) {
        if (!this.c && this.b != null) {
            d().post(new a(obj));
        }
    }

    /* loaded from: classes4.dex */
    public static class c {
        public void a() {
        }

        public void b(Object obj) {
        }
    }
}
