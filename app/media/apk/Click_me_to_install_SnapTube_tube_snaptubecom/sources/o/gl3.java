package o;

import android.graphics.Rect;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.View;
import com.snaptube.util.ProductionEnv;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.List;
/* loaded from: classes3.dex */
public class gl3 implements n01, m01 {
    public static Handler l;
    public long c;
    public long d;
    public WeakReference e;
    public WeakReference f;
    public boolean i;
    public long a = 1000;
    public float b = 0.5f;
    public boolean g = false;
    public List h = new LinkedList();
    public Runnable k = new e();
    public final Rect j = new Rect();

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public final /* synthetic */ boolean a;

        public a(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            gl3.x("onConditionChanged, %s, condition = %s, waitForCondition = %s", gl3.this, Boolean.valueOf(this.a), Boolean.valueOf(gl3.this.i));
            if (this.a && gl3.this.i) {
                gl3.this.E();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            gl3 gl3Var = gl3.this;
            gl3.x("onConditionTimeout, %s, waitForCondition = %s", gl3Var, Boolean.valueOf(gl3Var.i));
            gl3.this.z();
        }
    }

    /* loaded from: classes3.dex */
    public class c implements Runnable {
        public final /* synthetic */ zk3 a;

        public c(zk3 zk3Var) {
            this.a = zk3Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            gl3.x("addImpressionCondition, %s", gl3.this);
            gl3.this.i = false;
            this.a.setConditionListener(gl3.this);
            if (!gl3.this.h.contains(this.a)) {
                gl3.this.h.add(this.a);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class d implements Runnable {
        public final /* synthetic */ zk3 a;

        public d(zk3 zk3Var) {
            this.a = zk3Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            gl3.x("removeImpressionCondition, %s", gl3.this);
            this.a.setConditionListener(null);
            gl3.this.h.remove(this.a);
        }
    }

    /* loaded from: classes3.dex */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View view = (View) gl3.this.e.get();
            if (view == null) {
                gl3.this.D();
                return;
            }
            if (gl3.this.c == 0) {
                gl3.this.c = System.currentTimeMillis();
            }
            if (gl3.this.w(view)) {
                gl3.q(gl3.this, System.currentTimeMillis() - gl3.this.c);
                if (gl3.this.d > gl3.this.u()) {
                    gl3.this.D();
                    gl3.this.c = 0L;
                    gl3.this.E();
                    return;
                }
            }
            gl3.this.c = System.currentTimeMillis();
            gl3.this.s();
        }
    }

    /* loaded from: classes3.dex */
    public interface f {
        void onImpressionTimeout();

        void onValidImpression();
    }

    static {
        HandlerThread handlerThread = new HandlerThread("ad_impression_tracker");
        handlerThread.start();
        l = new Handler(handlerThread.getLooper());
    }

    public gl3(View view, f fVar) {
        this.e = new WeakReference(view);
        this.f = new WeakReference(fVar);
    }

    public static /* synthetic */ long q(gl3 gl3Var, long j) {
        long j2 = gl3Var.d + j;
        gl3Var.d = j2;
        return j2;
    }

    public void A(int i) {
        long j;
        if (i > 0) {
            j = i;
        } else {
            j = 1000;
        }
        this.a = j;
    }

    public void B(float f2) {
        if (f2 <= 0.0f) {
            f2 = 0.5f;
        }
        this.b = f2;
    }

    public void C() {
        x("start: %s, waitForCondition = %s ", this, Boolean.valueOf(this.i));
        if (this.g) {
            return;
        }
        this.g = true;
        l.postDelayed(this.k, 50L);
    }

    public void D() {
        x("stop: %s, waitForCondition = %s ", this, Boolean.valueOf(this.i));
        this.g = false;
        this.d = 0L;
        this.c = 0L;
        l.removeCallbacks(this.k);
    }

    public final void E() {
        x("updateImpression: %s, waitForCondition = %s ", this, Boolean.valueOf(this.i));
        if (v()) {
            this.i = false;
            y();
            return;
        }
        this.i = true;
    }

    public final boolean F(View view, Rect rect) {
        if ((rect.right - rect.left) * (rect.bottom - rect.top) > this.b * view.getWidth() * view.getHeight()) {
            return true;
        }
        return false;
    }

    @Override // o.m01
    public void a(zk3 zk3Var) {
        l.post(new c(zk3Var));
    }

    @Override // o.n01
    public void b() {
        l.post(new b());
    }

    @Override // o.n01
    public void c(boolean z) {
        l.post(new a(z));
    }

    @Override // o.m01
    public void d(zk3 zk3Var) {
        l.post(new d(zk3Var));
    }

    public final void s() {
        l.removeCallbacks(this.k);
        l.postDelayed(this.k, 100L);
    }

    public final boolean t(View view, Rect rect) {
        try {
            if (view.getParent() == null) {
                return false;
            }
            if (!view.getGlobalVisibleRect(rect)) {
                return false;
            }
            return true;
        } catch (Exception e2) {
            ProductionEnv.logException("GetGlobalVisibilityException", e2);
            return false;
        }
    }

    public final long u() {
        long j = this.a;
        for (zk3 zk3Var : this.h) {
            if (j < zk3Var.getMinImpressionTime()) {
                j = zk3Var.getMinImpressionTime();
            }
        }
        return j;
    }

    public final boolean v() {
        for (zk3 zk3Var : this.h) {
            if (!zk3Var.a()) {
                return false;
            }
        }
        return true;
    }

    public final boolean w(View view) {
        if (view.getVisibility() == 0 && t(view, this.j)) {
            return F(view, this.j);
        }
        return false;
    }

    public final void y() {
        x("notifyImpression: %s, waitForCondition = %s ", this, Boolean.valueOf(this.i));
        f fVar = (f) this.f.get();
        if (fVar != null) {
            fVar.onValidImpression();
        }
    }

    public final void z() {
        x("notifyTimeout: %s, waitForCondition = %s ", this, Boolean.valueOf(this.i));
        f fVar = (f) this.f.get();
        if (fVar != null) {
            fVar.onImpressionTimeout();
        }
    }

    public static void x(String str, Object... objArr) {
    }
}
