package androidx.activity;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.OnBackPressedDispatcher;
import androidx.annotation.DoNotInline;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.g;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import o.af5;
import o.cr3;
import o.dd8;
import o.ih0;
import o.j24;
import o.m31;
import o.nf1;
import o.tu2;
import o.vu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes.dex */
public final class OnBackPressedDispatcher {
    public final Runnable a;
    public final m31 b;
    public final kotlin.collections.c c;
    public af5 d;
    public OnBackInvokedCallback e;
    public OnBackInvokedDispatcher f;
    public boolean g;
    public boolean h;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/activity/OnBackPressedDispatcher$LifecycleOnBackPressedCancellable;", "Landroidx/lifecycle/g;", "Lo/ih0;", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "Lo/af5;", "onBackPressedCallback", "<init>", "(Landroidx/activity/OnBackPressedDispatcher;Landroidx/lifecycle/Lifecycle;Lo/af5;)V", "Lo/j24;", "source", "Landroidx/lifecycle/Lifecycle$Event;", NotificationCompat.CATEGORY_EVENT, "Lo/dd8;", "onStateChanged", "(Lo/j24;Landroidx/lifecycle/Lifecycle$Event;)V", "cancel", "()V", "a", "Landroidx/lifecycle/Lifecycle;", "b", "Lo/af5;", com.snaptube.player_guide.c.a, "Lo/ih0;", "currentCancellable", "activity_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes.dex */
    public final class LifecycleOnBackPressedCancellable implements g, ih0 {
        public final Lifecycle a;
        public final af5 b;
        public ih0 c;
        public final /* synthetic */ OnBackPressedDispatcher d;

        public LifecycleOnBackPressedCancellable(OnBackPressedDispatcher onBackPressedDispatcher, Lifecycle lifecycle, af5 af5Var) {
            cr3.f(lifecycle, "lifecycle");
            cr3.f(af5Var, "onBackPressedCallback");
            this.d = onBackPressedDispatcher;
            this.a = lifecycle;
            this.b = af5Var;
            lifecycle.a(this);
        }

        @Override // o.ih0
        public void cancel() {
            this.a.d(this);
            this.b.removeCancellable(this);
            ih0 ih0Var = this.c;
            if (ih0Var != null) {
                ih0Var.cancel();
            }
            this.c = null;
        }

        @Override // androidx.lifecycle.g
        public void onStateChanged(j24 j24Var, Lifecycle.Event event) {
            cr3.f(j24Var, "source");
            cr3.f(event, NotificationCompat.CATEGORY_EVENT);
            if (event == Lifecycle.Event.ON_START) {
                this.c = this.d.j(this.b);
            } else if (event == Lifecycle.Event.ON_STOP) {
                ih0 ih0Var = this.c;
                if (ih0Var != null) {
                    ih0Var.cancel();
                }
            } else if (event == Lifecycle.Event.ON_DESTROY) {
                cancel();
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class a {
        public static final a a = new a();

        public static final void c(tu2 tu2Var) {
            cr3.f(tu2Var, "$onBackInvoked");
            tu2Var.invoke();
        }

        @DoNotInline
        @NotNull
        public final OnBackInvokedCallback b(@NotNull final tu2 tu2Var) {
            cr3.f(tu2Var, "onBackInvoked");
            return new OnBackInvokedCallback() { // from class: o.bf5
                public final void onBackInvoked() {
                    OnBackPressedDispatcher.a.c(tu2.this);
                }
            };
        }

        @DoNotInline
        public final void d(@NotNull Object obj, int i, @NotNull Object obj2) {
            cr3.f(obj, "dispatcher");
            cr3.f(obj2, "callback");
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i, (OnBackInvokedCallback) obj2);
        }

        @DoNotInline
        public final void e(@NotNull Object obj, @NotNull Object obj2) {
            cr3.f(obj, "dispatcher");
            cr3.f(obj2, "callback");
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        public static final b a = new b();

        /* loaded from: classes.dex */
        public static final class a implements OnBackAnimationCallback {
            public final /* synthetic */ vu2 a;
            public final /* synthetic */ vu2 b;
            public final /* synthetic */ tu2 c;
            public final /* synthetic */ tu2 d;

            public a(vu2 vu2Var, vu2 vu2Var2, tu2 tu2Var, tu2 tu2Var2) {
                this.a = vu2Var;
                this.b = vu2Var2;
                this.c = tu2Var;
                this.d = tu2Var2;
            }

            public void onBackCancelled() {
                this.d.invoke();
            }

            public void onBackInvoked() {
                this.c.invoke();
            }

            public void onBackProgressed(BackEvent backEvent) {
                cr3.f(backEvent, "backEvent");
                this.b.invoke(new BackEventCompat(backEvent));
            }

            public void onBackStarted(BackEvent backEvent) {
                cr3.f(backEvent, "backEvent");
                this.a.invoke(new BackEventCompat(backEvent));
            }
        }

        @DoNotInline
        @NotNull
        public final OnBackInvokedCallback a(@NotNull vu2 vu2Var, @NotNull vu2 vu2Var2, @NotNull tu2 tu2Var, @NotNull tu2 tu2Var2) {
            cr3.f(vu2Var, "onBackStarted");
            cr3.f(vu2Var2, "onBackProgressed");
            cr3.f(tu2Var, "onBackInvoked");
            cr3.f(tu2Var2, "onBackCancelled");
            return new a(vu2Var, vu2Var2, tu2Var, tu2Var2);
        }
    }

    /* loaded from: classes.dex */
    public final class c implements ih0 {
        public final af5 a;
        public final /* synthetic */ OnBackPressedDispatcher b;

        public c(OnBackPressedDispatcher onBackPressedDispatcher, af5 af5Var) {
            cr3.f(af5Var, "onBackPressedCallback");
            this.b = onBackPressedDispatcher;
            this.a = af5Var;
        }

        @Override // o.ih0
        public void cancel() {
            this.b.c.remove(this.a);
            if (cr3.a(this.b.d, this.a)) {
                this.a.handleOnBackCancelled();
                this.b.d = null;
            }
            this.a.removeCancellable(this);
            tu2 enabledChangedCallback$activity_release = this.a.getEnabledChangedCallback$activity_release();
            if (enabledChangedCallback$activity_release != null) {
                enabledChangedCallback$activity_release.invoke();
            }
            this.a.setEnabledChangedCallback$activity_release(null);
        }
    }

    @JvmOverloads
    public OnBackPressedDispatcher() {
        this(null, 1, null);
    }

    public final void h(j24 j24Var, af5 af5Var) {
        cr3.f(j24Var, "owner");
        cr3.f(af5Var, "onBackPressedCallback");
        Lifecycle lifecycle = j24Var.getLifecycle();
        if (lifecycle.b() == Lifecycle.State.DESTROYED) {
            return;
        }
        af5Var.addCancellable(new LifecycleOnBackPressedCancellable(this, lifecycle, af5Var));
        q();
        af5Var.setEnabledChangedCallback$activity_release(new OnBackPressedDispatcher$addCallback$1(this));
    }

    public final void i(af5 af5Var) {
        cr3.f(af5Var, "onBackPressedCallback");
        j(af5Var);
    }

    public final ih0 j(af5 af5Var) {
        cr3.f(af5Var, "onBackPressedCallback");
        this.c.add(af5Var);
        c cVar = new c(this, af5Var);
        af5Var.addCancellable(cVar);
        q();
        af5Var.setEnabledChangedCallback$activity_release(new OnBackPressedDispatcher$addCancellableCallback$1(this));
        return cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    public final void k() {
        ?? r2;
        af5 af5Var = this.d;
        if (af5Var == null) {
            kotlin.collections.c cVar = this.c;
            ListIterator listIterator = cVar.listIterator(cVar.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    r2 = listIterator.previous();
                    if (((af5) r2).isEnabled()) {
                        break;
                    }
                } else {
                    r2 = 0;
                    break;
                }
            }
            af5Var = r2;
        }
        this.d = null;
        if (af5Var != null) {
            af5Var.handleOnBackCancelled();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    public final void l() {
        ?? r2;
        af5 af5Var = this.d;
        if (af5Var == null) {
            kotlin.collections.c cVar = this.c;
            ListIterator listIterator = cVar.listIterator(cVar.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    r2 = listIterator.previous();
                    if (((af5) r2).isEnabled()) {
                        break;
                    }
                } else {
                    r2 = 0;
                    break;
                }
            }
            af5Var = r2;
        }
        this.d = null;
        if (af5Var != null) {
            af5Var.handleOnBackPressed();
            return;
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object] */
    public final void m(BackEventCompat backEventCompat) {
        ?? r1;
        af5 af5Var = this.d;
        if (af5Var == null) {
            kotlin.collections.c cVar = this.c;
            ListIterator listIterator = cVar.listIterator(cVar.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    r1 = listIterator.previous();
                    if (((af5) r1).isEnabled()) {
                        break;
                    }
                } else {
                    r1 = 0;
                    break;
                }
            }
            af5Var = r1;
        }
        if (af5Var != null) {
            af5Var.handleOnBackProgressed(backEventCompat);
        }
    }

    public final void n(BackEventCompat backEventCompat) {
        Object obj;
        kotlin.collections.c cVar = this.c;
        ListIterator<E> listIterator = cVar.listIterator(cVar.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                obj = listIterator.previous();
                if (((af5) obj).isEnabled()) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        af5 af5Var = (af5) obj;
        this.d = af5Var;
        if (af5Var != null) {
            af5Var.handleOnBackStarted(backEventCompat);
        }
    }

    public final void o(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        cr3.f(onBackInvokedDispatcher, "invoker");
        this.f = onBackInvokedDispatcher;
        p(this.h);
    }

    public final void p(boolean z) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f;
        OnBackInvokedCallback onBackInvokedCallback = this.e;
        if (onBackInvokedDispatcher != null && onBackInvokedCallback != null) {
            if (z && !this.g) {
                a.a.d(onBackInvokedDispatcher, 0, onBackInvokedCallback);
                this.g = true;
            } else if (!z && this.g) {
                a.a.e(onBackInvokedDispatcher, onBackInvokedCallback);
                this.g = false;
            }
        }
    }

    public final void q() {
        boolean z = this.h;
        kotlin.collections.c cVar = this.c;
        boolean z2 = false;
        if (!(cVar instanceof Collection) || !cVar.isEmpty()) {
            Iterator<E> it2 = cVar.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (((af5) it2.next()).isEnabled()) {
                    z2 = true;
                    break;
                }
            }
        }
        this.h = z2;
        if (z2 != z) {
            m31 m31Var = this.b;
            if (m31Var != null) {
                m31Var.accept(Boolean.valueOf(z2));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                p(z2);
            }
        }
    }

    public OnBackPressedDispatcher(Runnable runnable, m31 m31Var) {
        OnBackInvokedCallback b2;
        this.a = runnable;
        this.b = m31Var;
        this.c = new kotlin.collections.c();
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                b2 = b.a.a(new vu2() { // from class: androidx.activity.OnBackPressedDispatcher.1
                    {
                        super(1);
                    }

                    @Override // o.vu2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((BackEventCompat) obj);
                        return dd8.a;
                    }

                    public final void invoke(@NotNull BackEventCompat backEventCompat) {
                        cr3.f(backEventCompat, "backEvent");
                        OnBackPressedDispatcher.this.n(backEventCompat);
                    }
                }, new vu2() { // from class: androidx.activity.OnBackPressedDispatcher.2
                    {
                        super(1);
                    }

                    @Override // o.vu2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((BackEventCompat) obj);
                        return dd8.a;
                    }

                    public final void invoke(@NotNull BackEventCompat backEventCompat) {
                        cr3.f(backEventCompat, "backEvent");
                        OnBackPressedDispatcher.this.m(backEventCompat);
                    }
                }, new tu2() { // from class: androidx.activity.OnBackPressedDispatcher.3
                    {
                        super(0);
                    }

                    @Override // o.tu2
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m0invoke();
                        return dd8.a;
                    }

                    /* renamed from: invoke  reason: collision with other method in class */
                    public final void m0invoke() {
                        OnBackPressedDispatcher.this.l();
                    }
                }, new tu2() { // from class: androidx.activity.OnBackPressedDispatcher.4
                    {
                        super(0);
                    }

                    @Override // o.tu2
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m1invoke();
                        return dd8.a;
                    }

                    /* renamed from: invoke  reason: collision with other method in class */
                    public final void m1invoke() {
                        OnBackPressedDispatcher.this.k();
                    }
                });
            } else {
                b2 = a.a.b(new tu2() { // from class: androidx.activity.OnBackPressedDispatcher.5
                    {
                        super(0);
                    }

                    @Override // o.tu2
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m2invoke();
                        return dd8.a;
                    }

                    /* renamed from: invoke  reason: collision with other method in class */
                    public final void m2invoke() {
                        OnBackPressedDispatcher.this.l();
                    }
                });
            }
            this.e = b2;
        }
    }

    public /* synthetic */ OnBackPressedDispatcher(Runnable runnable, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : runnable);
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this(runnable, null);
    }
}
