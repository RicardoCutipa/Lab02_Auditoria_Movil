package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.os.Looper;
import androidx.lifecycle.e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
/* compiled from: LifecycleRegistry.java */
/* loaded from: classes.dex */
public final class h extends e {

    /* renamed from: c  reason: collision with root package name */
    public final WeakReference<g> f180c;

    /* renamed from: a  reason: collision with root package name */
    public c.a<Object, a> f178a = new c.a<>();

    /* renamed from: d  reason: collision with root package name */
    public int f181d = 0;
    public boolean e = false;

    /* renamed from: f  reason: collision with root package name */
    public boolean f182f = false;

    /* renamed from: g  reason: collision with root package name */
    public ArrayList<e.c> f183g = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    public e.c f179b = e.c.INITIALIZED;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f184h = true;

    /* compiled from: LifecycleRegistry.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public e.c f185a;

        public final void a(g gVar, e.b bVar) {
            e.c f6 = bVar.f();
            e.c cVar = this.f185a;
            if (f6.compareTo(cVar) >= 0) {
                f6 = cVar;
            }
            this.f185a = f6;
            throw null;
        }
    }

    public h(g gVar) {
        this.f180c = new WeakReference<>(gVar);
    }

    @SuppressLint({"RestrictedApi"})
    public final void a(String str) {
        boolean z5;
        if (this.f184h) {
            b.a.w().f310a.getClass();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (!z5) {
                throw new IllegalStateException(c.b.b("Method ", str, " must be called on the main thread"));
            }
        }
    }

    public final void b(e.b bVar) {
        a("handleLifecycleEvent");
        c(bVar.f());
    }

    public final void c(e.c cVar) {
        if (this.f179b == cVar) {
            return;
        }
        this.f179b = cVar;
        if (!this.e && this.f181d == 0) {
            this.e = true;
            d();
            this.e = false;
            return;
        }
        this.f182f = true;
    }

    public final void d() {
        if (this.f180c.get() != null) {
            c.a<Object, a> aVar = this.f178a;
            if (aVar.f343b == 0) {
                this.f182f = false;
                return;
            } else {
                aVar.getClass();
                throw null;
            }
        }
        throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
    }
}
