package m;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
/* compiled from: OneShotPreDrawListener.java */
/* loaded from: classes.dex */
public final class u implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final View f2451a;

    /* renamed from: b  reason: collision with root package name */
    public ViewTreeObserver f2452b;

    /* renamed from: c  reason: collision with root package name */
    public final Runnable f2453c;

    public u(ViewGroup viewGroup, Runnable runnable) {
        this.f2451a = viewGroup;
        this.f2452b = viewGroup.getViewTreeObserver();
        this.f2453c = runnable;
    }

    public static void a(ViewGroup viewGroup, Runnable runnable) {
        u uVar = new u(viewGroup, runnable);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(uVar);
        viewGroup.addOnAttachStateChangeListener(uVar);
    }

    public final void b() {
        if (this.f2452b.isAlive()) {
            this.f2452b.removeOnPreDrawListener(this);
        } else {
            this.f2451a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f2451a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        b();
        this.f2453c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f2452b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        b();
    }
}
