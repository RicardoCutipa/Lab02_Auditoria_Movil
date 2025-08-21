package androidx.databinding;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.c;
import androidx.databinding.library.R$id;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import o.by8;
import o.dc1;
import o.ec1;
import o.es8;
import o.i24;
import o.j24;
import o.rf5;
import o.t71;
/* loaded from: classes.dex */
public abstract class ViewDataBinding extends androidx.databinding.a implements es8 {
    public static final int p = 8;
    public final Runnable b;
    public boolean c;
    public boolean d;
    public by8[] e;
    public final View f;
    public androidx.databinding.c g;
    public boolean h;
    public Choreographer i;
    public final Choreographer.FrameCallback j;
    public Handler k;
    public ViewDataBinding l;
    public j24 m;
    public OnStartListener n;

    /* renamed from: o  reason: collision with root package name */
    public static int f46o = Build.VERSION.SDK_INT;
    public static final boolean q = true;
    public static final t71 r = new a();
    public static final t71 s = new b();
    public static final t71 t = new c();
    public static final t71 u = new d();
    public static final c.a v = new e();
    public static final ReferenceQueue w = new ReferenceQueue();
    public static final View.OnAttachStateChangeListener x = new f();

    /* loaded from: classes.dex */
    public static class OnStartListener implements i24 {
        public final WeakReference a;

        public /* synthetic */ OnStartListener(ViewDataBinding viewDataBinding, a aVar) {
            this(viewDataBinding);
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_START)
        public void onStart() {
            ViewDataBinding viewDataBinding = (ViewDataBinding) this.a.get();
            if (viewDataBinding != null) {
                viewDataBinding.n();
            }
        }

        public OnStartListener(ViewDataBinding viewDataBinding) {
            this.a = new WeakReference(viewDataBinding);
        }
    }

    /* loaded from: classes.dex */
    public class a implements t71 {
    }

    /* loaded from: classes.dex */
    public class b implements t71 {
    }

    /* loaded from: classes.dex */
    public class c implements t71 {
    }

    /* loaded from: classes.dex */
    public class d implements t71 {
    }

    /* loaded from: classes.dex */
    public class e extends c.a {
        @Override // androidx.databinding.c.a
        /* renamed from: b */
        public void a(rf5 rf5Var, ViewDataBinding viewDataBinding, int i, Void r4) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        rf5Var.a(viewDataBinding);
                        return;
                    }
                    return;
                }
                rf5Var.b(viewDataBinding);
            } else if (!rf5Var.c(viewDataBinding)) {
                viewDataBinding.d = true;
            }
        }
    }

    /* loaded from: classes.dex */
    public class f implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            ViewDataBinding.p(view).b.run();
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* loaded from: classes.dex */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                ViewDataBinding.this.c = false;
            }
            ViewDataBinding.E();
            if (!ViewDataBinding.this.f.isAttachedToWindow()) {
                ViewDataBinding.this.f.removeOnAttachStateChangeListener(ViewDataBinding.x);
                ViewDataBinding.this.f.addOnAttachStateChangeListener(ViewDataBinding.x);
                return;
            }
            ViewDataBinding.this.n();
        }
    }

    /* loaded from: classes.dex */
    public class h implements Choreographer.FrameCallback {
        public h() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            ViewDataBinding.this.b.run();
        }
    }

    /* loaded from: classes.dex */
    public static class i {
    }

    public ViewDataBinding(dc1 dc1Var, View view, int i2) {
        this.b = new g();
        this.c = false;
        this.d = false;
        this.e = new by8[i2];
        this.f = view;
        if (Looper.myLooper() != null) {
            if (q) {
                this.i = Choreographer.getInstance();
                this.j = new h();
                return;
            }
            this.j = null;
            this.k = new Handler(Looper.myLooper());
            return;
        }
        throw new IllegalStateException("DataBinding must be created in view's UI Thread");
    }

    public static boolean A(String str, int i2) {
        int length = str.length();
        if (length == i2) {
            return false;
        }
        while (i2 < length) {
            if (!Character.isDigit(str.charAt(i2))) {
                return false;
            }
            i2++;
        }
        return true;
    }

    public static void B(dc1 dc1Var, View view, Object[] objArr, i iVar, SparseIntArray sparseIntArray, boolean z) {
        String str;
        int id;
        int i2;
        if (p(view) != null) {
            return;
        }
        Object tag = view.getTag();
        if (tag instanceof String) {
            str = (String) tag;
        } else {
            str = null;
        }
        boolean z2 = true;
        if (z && str != null && str.startsWith(TtmlNode.TAG_LAYOUT)) {
            int lastIndexOf = str.lastIndexOf(95);
            if (lastIndexOf > 0) {
                int i3 = lastIndexOf + 1;
                if (A(str, i3)) {
                    int D = D(str, i3);
                    if (objArr[D] == null) {
                        objArr[D] = view;
                    }
                }
            }
            z2 = false;
        } else {
            if (str != null && str.startsWith("binding_")) {
                int D2 = D(str, p);
                if (objArr[D2] == null) {
                    objArr[D2] = view;
                }
            }
            z2 = false;
        }
        if (!z2 && (id = view.getId()) > 0 && sparseIntArray != null && (i2 = sparseIntArray.get(id, -1)) >= 0 && objArr[i2] == null) {
            objArr[i2] = view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                B(dc1Var, viewGroup.getChildAt(i4), objArr, iVar, sparseIntArray, false);
            }
        }
    }

    public static Object[] C(dc1 dc1Var, View view, int i2, i iVar, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i2];
        B(dc1Var, view, objArr, iVar, sparseIntArray, true);
        return objArr;
    }

    public static int D(String str, int i2) {
        int length = str.length();
        int i3 = 0;
        while (i2 < length) {
            i3 = (i3 * 10) + (str.charAt(i2) - '0');
            i2++;
        }
        return i3;
    }

    public static void E() {
        do {
        } while (w.poll() != null);
    }

    public static dc1 h(Object obj) {
        if (obj == null) {
            return null;
        }
        throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
    }

    public static ViewDataBinding p(View view) {
        if (view != null) {
            return (ViewDataBinding) view.getTag(R$id.dataBinding);
        }
        return null;
    }

    public static ViewDataBinding z(LayoutInflater layoutInflater, int i2, ViewGroup viewGroup, boolean z, Object obj) {
        h(obj);
        return ec1.f(layoutInflater, i2, viewGroup, z, null);
    }

    public void F() {
        ViewDataBinding viewDataBinding = this.l;
        if (viewDataBinding != null) {
            viewDataBinding.F();
            return;
        }
        j24 j24Var = this.m;
        if (j24Var != null && !j24Var.getLifecycle().b().isAtLeast(Lifecycle.State.STARTED)) {
            return;
        }
        synchronized (this) {
            try {
                if (this.c) {
                    return;
                }
                this.c = true;
                if (q) {
                    this.i.postFrameCallback(this.j);
                } else {
                    this.k.post(this.b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void G(j24 j24Var) {
        by8[] by8VarArr;
        if (j24Var instanceof Fragment) {
            Log.w("DataBinding", "Setting the fragment as the LifecycleOwner might cause memory leaks because views lives shorter than the Fragment. Consider using Fragment's view lifecycle");
        }
        j24 j24Var2 = this.m;
        if (j24Var2 == j24Var) {
            return;
        }
        if (j24Var2 != null) {
            j24Var2.getLifecycle().d(this.n);
        }
        this.m = j24Var;
        if (j24Var != null) {
            if (this.n == null) {
                this.n = new OnStartListener(this, null);
            }
            j24Var.getLifecycle().a(this.n);
        }
        for (by8 by8Var : this.e) {
        }
    }

    public void H(View view) {
        view.setTag(R$id.dataBinding, this);
    }

    public abstract void i();

    public final void j() {
        if (this.h) {
            F();
        } else if (!s()) {
        } else {
            this.h = true;
            this.d = false;
            androidx.databinding.c cVar = this.g;
            if (cVar != null) {
                cVar.e(this, 1, null);
                if (this.d) {
                    this.g.e(this, 2, null);
                }
            }
            if (!this.d) {
                i();
                androidx.databinding.c cVar2 = this.g;
                if (cVar2 != null) {
                    cVar2.e(this, 3, null);
                }
            }
            this.h = false;
        }
    }

    public void n() {
        ViewDataBinding viewDataBinding = this.l;
        if (viewDataBinding == null) {
            j();
        } else {
            viewDataBinding.n();
        }
    }

    public View q() {
        return this.f;
    }

    public abstract boolean s();

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewDataBinding(Object obj, View view, int i2) {
        this((dc1) null, view, i2);
        h(obj);
    }
}
