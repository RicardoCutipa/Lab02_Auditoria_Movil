package o;

import android.app.Activity;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;
/* loaded from: classes.dex */
public final class t92 implements j29 {
    public final WindowLayoutComponent a;
    public final ReentrantLock b;
    public final Map c;
    public final Map d;

    /* loaded from: classes.dex */
    public static final class a implements Consumer {
        public final Activity a;
        public final ReentrantLock b;
        public v39 c;
        public final Set d;

        public a(Activity activity) {
            cr3.f(activity, "activity");
            this.a = activity;
            this.b = new ReentrantLock();
            this.d = new LinkedHashSet();
        }

        @Override // java.util.function.Consumer
        /* renamed from: a */
        public void accept(WindowLayoutInfo windowLayoutInfo) {
            cr3.f(windowLayoutInfo, "value");
            ReentrantLock reentrantLock = this.b;
            reentrantLock.lock();
            try {
                this.c = u92.a.b(this.a, windowLayoutInfo);
                for (m31 m31Var : this.d) {
                    m31Var.accept(this.c);
                }
                dd8 dd8Var = dd8.a;
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }

        public final void b(m31 m31Var) {
            cr3.f(m31Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            ReentrantLock reentrantLock = this.b;
            reentrantLock.lock();
            try {
                v39 v39Var = this.c;
                if (v39Var != null) {
                    m31Var.accept(v39Var);
                }
                this.d.add(m31Var);
            } finally {
                reentrantLock.unlock();
            }
        }

        public final boolean c() {
            return this.d.isEmpty();
        }

        public final void d(m31 m31Var) {
            cr3.f(m31Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            ReentrantLock reentrantLock = this.b;
            reentrantLock.lock();
            try {
                this.d.remove(m31Var);
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public t92(WindowLayoutComponent windowLayoutComponent) {
        cr3.f(windowLayoutComponent, "component");
        this.a = windowLayoutComponent;
        this.b = new ReentrantLock();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
    }

    @Override // o.j29
    public void a(Activity activity, Executor executor, m31 m31Var) {
        dd8 dd8Var;
        cr3.f(activity, "activity");
        cr3.f(executor, "executor");
        cr3.f(m31Var, "callback");
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            a aVar = (a) this.c.get(activity);
            if (aVar == null) {
                dd8Var = null;
            } else {
                aVar.b(m31Var);
                this.d.put(m31Var, activity);
                dd8Var = dd8.a;
            }
            if (dd8Var == null) {
                a aVar2 = new a(activity);
                this.c.put(activity, aVar2);
                this.d.put(m31Var, activity);
                aVar2.b(m31Var);
                this.a.addWindowLayoutInfoListener(activity, s92.a(aVar2));
            }
            dd8 dd8Var2 = dd8.a;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // o.j29
    public void b(m31 m31Var) {
        cr3.f(m31Var, "callback");
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            Activity activity = (Activity) this.d.get(m31Var);
            if (activity == null) {
                reentrantLock.unlock();
                return;
            }
            a aVar = (a) this.c.get(activity);
            if (aVar == null) {
                reentrantLock.unlock();
                return;
            }
            aVar.d(m31Var);
            if (aVar.c()) {
                this.a.removeWindowLayoutInfoListener(s92.a(aVar));
            }
            dd8 dd8Var = dd8.a;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
