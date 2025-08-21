package androidx.work;

import android.os.Build;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import o.a69;
import o.bm3;
import o.lm6;
import o.wh1;
import o.wm3;
/* loaded from: classes.dex */
public final class a {
    public final Executor a;
    public final Executor b;
    public final a69 c;
    public final wm3 d;
    public final lm6 e;
    public final String f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final boolean k;

    /* renamed from: androidx.work.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class ThreadFactoryC0055a implements ThreadFactory {
        public final AtomicInteger a = new AtomicInteger(0);
        public final /* synthetic */ boolean b;

        public ThreadFactoryC0055a(boolean z) {
            this.b = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            String str;
            if (this.b) {
                str = "WM.task-";
            } else {
                str = "androidx.work-";
            }
            return new Thread(runnable, str + this.a.incrementAndGet());
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        public Executor a;
        public a69 b;
        public wm3 c;
        public Executor d;
        public lm6 e;
        public String f;
        public int g = 4;
        public int h = 0;
        public int i = Integer.MAX_VALUE;
        public int j = 20;

        public a a() {
            return new a(this);
        }

        public b b(int i) {
            this.g = i;
            return this;
        }

        public b c(Executor executor) {
            this.d = executor;
            return this;
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        a a();
    }

    public a(b bVar) {
        Executor executor = bVar.a;
        if (executor == null) {
            this.a = a(false);
        } else {
            this.a = executor;
        }
        Executor executor2 = bVar.d;
        if (executor2 == null) {
            this.k = true;
            this.b = a(true);
        } else {
            this.k = false;
            this.b = executor2;
        }
        a69 a69Var = bVar.b;
        if (a69Var == null) {
            this.c = a69.c();
        } else {
            this.c = a69Var;
        }
        wm3 wm3Var = bVar.c;
        if (wm3Var == null) {
            this.d = wm3.c();
        } else {
            this.d = wm3Var;
        }
        lm6 lm6Var = bVar.e;
        if (lm6Var == null) {
            this.e = new wh1();
        } else {
            this.e = lm6Var;
        }
        this.g = bVar.g;
        this.h = bVar.h;
        this.i = bVar.i;
        this.j = bVar.j;
        this.f = bVar.f;
    }

    public final Executor a(boolean z) {
        return Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), b(z));
    }

    public final ThreadFactory b(boolean z) {
        return new ThreadFactoryC0055a(z);
    }

    public String c() {
        return this.f;
    }

    public bm3 d() {
        return null;
    }

    public Executor e() {
        return this.a;
    }

    public wm3 f() {
        return this.d;
    }

    public int g() {
        return this.i;
    }

    public int h() {
        if (Build.VERSION.SDK_INT == 23) {
            return this.j / 2;
        }
        return this.j;
    }

    public int i() {
        return this.h;
    }

    public int j() {
        return this.g;
    }

    public lm6 k() {
        return this.e;
    }

    public Executor l() {
        return this.b;
    }

    public a69 m() {
        return this.c;
    }
}
