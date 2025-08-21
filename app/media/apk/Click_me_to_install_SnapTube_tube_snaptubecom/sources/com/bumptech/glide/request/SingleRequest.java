package com.bumptech.glide.request;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.b;
import com.bumptech.glide.c;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.f;
import com.snaptube.ads.mraid.SnapAdConstants;
import java.util.List;
import java.util.concurrent.Executor;
import o.ax7;
import o.dy2;
import o.ei6;
import o.f88;
import o.jj6;
import o.ln7;
import o.mj6;
import o.nw1;
import o.oi8;
import o.q60;
import o.sd7;
import o.si6;
import o.x82;
import o.xa4;
/* loaded from: classes.dex */
public final class SingleRequest implements ei6, sd7, mj6 {
    public static final boolean E = Log.isLoggable("GlideRequest", 2);
    public int A;
    public int B;
    public boolean C;
    public RuntimeException D;
    public int a;
    public final String b;
    public final ln7 c;
    public final Object d;
    public final si6 e;
    public final RequestCoordinator f;
    public final Context g;
    public final c h;
    public final Object i;
    public final Class j;
    public final q60 k;
    public final int l;
    public final int m;
    public final Priority n;

    /* renamed from: o  reason: collision with root package name */
    public final ax7 f80o;
    public final List p;
    public final f88 q;
    public final Executor r;
    public jj6 s;
    public f.d t;
    public long u;
    public volatile f v;
    public Status w;
    public Drawable x;
    public Drawable y;
    public Drawable z;

    /* loaded from: classes.dex */
    public enum Status {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    public SingleRequest(Context context, c cVar, Object obj, Object obj2, Class cls, q60 q60Var, int i, int i2, Priority priority, ax7 ax7Var, si6 si6Var, List list, RequestCoordinator requestCoordinator, f fVar, f88 f88Var, Executor executor) {
        this.b = E ? String.valueOf(super.hashCode()) : null;
        this.c = ln7.a();
        this.d = obj;
        this.g = context;
        this.h = cVar;
        this.i = obj2;
        this.j = cls;
        this.k = q60Var;
        this.l = i;
        this.m = i2;
        this.n = priority;
        this.f80o = ax7Var;
        this.e = si6Var;
        this.p = list;
        this.f = requestCoordinator;
        this.v = fVar;
        this.q = f88Var;
        this.r = executor;
        this.w = Status.PENDING;
        if (this.D == null && cVar.g().a(b.d.class)) {
            this.D = new RuntimeException("Glide request origin trace");
        }
    }

    public static int v(int i, float f) {
        if (i != Integer.MIN_VALUE) {
            return Math.round(f * i);
        }
        return i;
    }

    public static SingleRequest y(Context context, c cVar, Object obj, Object obj2, Class cls, q60 q60Var, int i, int i2, Priority priority, ax7 ax7Var, si6 si6Var, List list, RequestCoordinator requestCoordinator, f fVar, f88 f88Var, Executor executor) {
        return new SingleRequest(context, cVar, obj, obj2, cls, q60Var, i, i2, priority, ax7Var, si6Var, list, requestCoordinator, fVar, f88Var, executor);
    }

    public final void A(jj6 jj6Var, Object obj, DataSource dataSource, boolean z) {
        boolean z2;
        boolean s = s();
        this.w = Status.COMPLETE;
        this.s = jj6Var;
        if (this.h.h() <= 3) {
            Log.d("Glide", "Finished loading " + obj.getClass().getSimpleName() + " from " + dataSource + " for " + this.i + " with size [" + this.A + SnapAdConstants.KEY_X + this.B + "] in " + xa4.a(this.u) + " ms");
        }
        x();
        boolean z3 = true;
        this.C = true;
        try {
            List<si6> list = this.p;
            if (list != null) {
                z2 = false;
                for (si6 si6Var : list) {
                    z2 |= si6Var.d(obj, this.i, this.f80o, dataSource, s);
                }
            } else {
                z2 = false;
            }
            si6 si6Var2 = this.e;
            if (si6Var2 == null || !si6Var2.d(obj, this.i, this.f80o, dataSource, s)) {
                z3 = false;
            }
            if (!(z3 | z2)) {
                this.f80o.i(obj, this.q.a(dataSource, s));
            }
            this.C = false;
            dy2.f("GlideRequest", this.a);
        } catch (Throwable th) {
            this.C = false;
            throw th;
        }
    }

    public final void B() {
        Drawable drawable;
        if (!l()) {
            return;
        }
        if (this.i == null) {
            drawable = q();
        } else {
            drawable = null;
        }
        if (drawable == null) {
            drawable = p();
        }
        if (drawable == null) {
            drawable = r();
        }
        this.f80o.s(drawable);
    }

    @Override // o.ei6
    public boolean a() {
        boolean z;
        synchronized (this.d) {
            if (this.w == Status.COMPLETE) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    @Override // o.mj6
    public void b(jj6 jj6Var, DataSource dataSource, boolean z) {
        Object obj;
        String str;
        this.c.c();
        jj6 jj6Var2 = null;
        try {
            synchronized (this.d) {
                try {
                    this.t = null;
                    if (jj6Var == null) {
                        c(new GlideException("Expected to receive a Resource<R> with an object of " + this.j + " inside, but instead got null."));
                        return;
                    }
                    Object obj2 = jj6Var.get();
                    try {
                        if (obj2 != null && this.j.isAssignableFrom(obj2.getClass())) {
                            if (!m()) {
                                this.s = null;
                                this.w = Status.COMPLETE;
                                dy2.f("GlideRequest", this.a);
                                this.v.k(jj6Var);
                                return;
                            }
                            A(jj6Var, obj2, dataSource, z);
                            return;
                        }
                        this.s = null;
                        StringBuilder sb = new StringBuilder();
                        sb.append("Expected to receive an object of ");
                        sb.append(this.j);
                        sb.append(" but instead got ");
                        if (obj2 != null) {
                            obj = obj2.getClass();
                        } else {
                            obj = "";
                        }
                        sb.append(obj);
                        sb.append("{");
                        sb.append(obj2);
                        sb.append("} inside Resource{");
                        sb.append(jj6Var);
                        sb.append("}.");
                        if (obj2 != null) {
                            str = "";
                        } else {
                            str = " To indicate failure return a null Resource object, rather than a Resource object containing null data.";
                        }
                        sb.append(str);
                        c(new GlideException(sb.toString()));
                        this.v.k(jj6Var);
                    } catch (Throwable th) {
                        jj6Var2 = jj6Var;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (jj6Var2 != null) {
                this.v.k(jj6Var2);
            }
            throw th3;
        }
    }

    @Override // o.mj6
    public void c(GlideException glideException) {
        z(glideException, 5);
    }

    @Override // o.ei6
    public void clear() {
        synchronized (this.d) {
            try {
                i();
                this.c.c();
                Status status = this.w;
                Status status2 = Status.CLEARED;
                if (status == status2) {
                    return;
                }
                n();
                jj6 jj6Var = this.s;
                if (jj6Var != null) {
                    this.s = null;
                } else {
                    jj6Var = null;
                }
                if (k()) {
                    this.f80o.p(r());
                }
                dy2.f("GlideRequest", this.a);
                this.w = status2;
                if (jj6Var != null) {
                    this.v.k(jj6Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o.ei6
    public boolean d(ei6 ei6Var) {
        int i;
        int i2;
        Object obj;
        Class cls;
        q60 q60Var;
        Priority priority;
        int i3;
        int i4;
        int i5;
        Object obj2;
        Class cls2;
        q60 q60Var2;
        Priority priority2;
        int i6;
        if (!(ei6Var instanceof SingleRequest)) {
            return false;
        }
        synchronized (this.d) {
            try {
                i = this.l;
                i2 = this.m;
                obj = this.i;
                cls = this.j;
                q60Var = this.k;
                priority = this.n;
                List list = this.p;
                if (list != null) {
                    i3 = list.size();
                } else {
                    i3 = 0;
                }
            } finally {
            }
        }
        SingleRequest singleRequest = (SingleRequest) ei6Var;
        synchronized (singleRequest.d) {
            try {
                i4 = singleRequest.l;
                i5 = singleRequest.m;
                obj2 = singleRequest.i;
                cls2 = singleRequest.j;
                q60Var2 = singleRequest.k;
                priority2 = singleRequest.n;
                List list2 = singleRequest.p;
                if (list2 != null) {
                    i6 = list2.size();
                } else {
                    i6 = 0;
                }
            } finally {
            }
        }
        if (i == i4 && i2 == i5 && oi8.c(obj, obj2) && cls.equals(cls2) && q60Var.equals(q60Var2) && priority == priority2 && i3 == i6) {
            return true;
        }
        return false;
    }

    @Override // o.sd7
    public void e(int i, int i2) {
        Object obj;
        this.c.c();
        Object obj2 = this.d;
        synchronized (obj2) {
            try {
                try {
                    boolean z = E;
                    if (z) {
                        u("Got onSizeReady in " + xa4.a(this.u));
                    }
                    if (this.w == Status.WAITING_FOR_SIZE) {
                        Status status = Status.RUNNING;
                        this.w = status;
                        float G = this.k.G();
                        this.A = v(i, G);
                        this.B = v(i2, G);
                        if (z) {
                            u("finished setup for calling load in " + xa4.a(this.u));
                        }
                        obj = obj2;
                        try {
                            this.t = this.v.f(this.h, this.i, this.k.F(), this.A, this.B, this.k.E(), this.j, this.n, this.k.s(), this.k.I(), this.k.S(), this.k.O(), this.k.y(), this.k.M(), this.k.K(), this.k.J(), this.k.x(), this, this.r);
                            if (this.w != status) {
                                this.t = null;
                            }
                            if (z) {
                                u("finished onSizeReady in " + xa4.a(this.u));
                            }
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                obj = obj2;
            }
        }
    }

    @Override // o.ei6
    public boolean f() {
        boolean z;
        synchronized (this.d) {
            if (this.w == Status.CLEARED) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    @Override // o.mj6
    public Object g() {
        this.c.c();
        return this.d;
    }

    @Override // o.ei6
    public boolean h() {
        boolean z;
        synchronized (this.d) {
            if (this.w == Status.COMPLETE) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final void i() {
        if (!this.C) {
            return;
        }
        throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
    }

    @Override // o.ei6
    public boolean isRunning() {
        boolean z;
        synchronized (this.d) {
            try {
                Status status = this.w;
                if (status != Status.RUNNING && status != Status.WAITING_FOR_SIZE) {
                    z = false;
                }
                z = true;
            } finally {
            }
        }
        return z;
    }

    @Override // o.ei6
    public void j() {
        int i;
        synchronized (this.d) {
            try {
                i();
                this.c.c();
                this.u = xa4.b();
                Object obj = this.i;
                if (obj == null) {
                    if (oi8.u(this.l, this.m)) {
                        this.A = this.l;
                        this.B = this.m;
                    }
                    if (q() == null) {
                        i = 5;
                    } else {
                        i = 3;
                    }
                    z(new GlideException("Received null model"), i);
                    return;
                }
                Status status = this.w;
                Status status2 = Status.RUNNING;
                if (status != status2) {
                    if (status == Status.COMPLETE) {
                        b(this.s, DataSource.MEMORY_CACHE, false);
                        return;
                    }
                    o(obj);
                    this.a = dy2.b("GlideRequest");
                    Status status3 = Status.WAITING_FOR_SIZE;
                    this.w = status3;
                    if (oi8.u(this.l, this.m)) {
                        e(this.l, this.m);
                    } else {
                        this.f80o.l(this);
                    }
                    Status status4 = this.w;
                    if ((status4 == status2 || status4 == status3) && l()) {
                        this.f80o.n(r());
                    }
                    if (E) {
                        u("finished run method in " + xa4.a(this.u));
                    }
                    return;
                }
                throw new IllegalArgumentException("Cannot restart a running request");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean k() {
        RequestCoordinator requestCoordinator = this.f;
        if (requestCoordinator != null && !requestCoordinator.i(this)) {
            return false;
        }
        return true;
    }

    public final boolean l() {
        RequestCoordinator requestCoordinator = this.f;
        if (requestCoordinator != null && !requestCoordinator.g(this)) {
            return false;
        }
        return true;
    }

    public final boolean m() {
        RequestCoordinator requestCoordinator = this.f;
        if (requestCoordinator != null && !requestCoordinator.e(this)) {
            return false;
        }
        return true;
    }

    public final void n() {
        i();
        this.c.c();
        this.f80o.e(this);
        f.d dVar = this.t;
        if (dVar != null) {
            dVar.a();
            this.t = null;
        }
    }

    public final void o(Object obj) {
        List<si6> list = this.p;
        if (list == null) {
            return;
        }
        for (si6 si6Var : list) {
            if (si6Var instanceof x82) {
                ((x82) si6Var).a(obj);
            }
        }
    }

    public final Drawable p() {
        if (this.x == null) {
            Drawable u = this.k.u();
            this.x = u;
            if (u == null && this.k.t() > 0) {
                this.x = t(this.k.t());
            }
        }
        return this.x;
    }

    @Override // o.ei6
    public void pause() {
        synchronized (this.d) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Drawable q() {
        if (this.z == null) {
            Drawable v = this.k.v();
            this.z = v;
            if (v == null && this.k.w() > 0) {
                this.z = t(this.k.w());
            }
        }
        return this.z;
    }

    public final Drawable r() {
        if (this.y == null) {
            Drawable B = this.k.B();
            this.y = B;
            if (B == null && this.k.C() > 0) {
                this.y = t(this.k.C());
            }
        }
        return this.y;
    }

    public final boolean s() {
        RequestCoordinator requestCoordinator = this.f;
        if (requestCoordinator != null && requestCoordinator.getRoot().a()) {
            return false;
        }
        return true;
    }

    public final Drawable t(int i) {
        Resources.Theme theme;
        if (this.k.H() != null) {
            theme = this.k.H();
        } else {
            theme = this.g.getTheme();
        }
        return nw1.a(this.h, i, theme);
    }

    public String toString() {
        Object obj;
        Class cls;
        synchronized (this.d) {
            obj = this.i;
            cls = this.j;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }

    public final void u(String str) {
        Log.v("GlideRequest", str + " this: " + this.b);
    }

    public final void w() {
        RequestCoordinator requestCoordinator = this.f;
        if (requestCoordinator != null) {
            requestCoordinator.c(this);
        }
    }

    public final void x() {
        RequestCoordinator requestCoordinator = this.f;
        if (requestCoordinator != null) {
            requestCoordinator.b(this);
        }
    }

    public final void z(GlideException glideException, int i) {
        boolean z;
        this.c.c();
        synchronized (this.d) {
            try {
                glideException.setOrigin(this.D);
                int h = this.h.h();
                if (h <= i) {
                    Log.w("Glide", "Load failed for [" + this.i + "] with dimensions [" + this.A + SnapAdConstants.KEY_X + this.B + "]", glideException);
                    if (h <= 4) {
                        glideException.logRootCauses("Glide");
                    }
                }
                this.t = null;
                this.w = Status.FAILED;
                w();
                boolean z2 = true;
                this.C = true;
                List<si6> list = this.p;
                if (list != null) {
                    z = false;
                    for (si6 si6Var : list) {
                        z |= si6Var.c(glideException, this.i, this.f80o, s());
                    }
                } else {
                    z = false;
                }
                si6 si6Var2 = this.e;
                if (si6Var2 == null || !si6Var2.c(glideException, this.i, this.f80o, s())) {
                    z2 = false;
                }
                if (!(z | z2)) {
                    B();
                }
                this.C = false;
                dy2.f("GlideRequest", this.a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
