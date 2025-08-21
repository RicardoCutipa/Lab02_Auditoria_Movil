package c0;

import android.content.Context;
import d0.c;
import d0.e;
import d0.f;
import d0.g;
import java.util.Collection;
import x.h;
/* compiled from: WorkConstraintsTracker.java */
/* loaded from: classes.dex */
public final class d implements c.a {

    /* renamed from: a  reason: collision with root package name */
    public final c f350a;

    /* renamed from: b  reason: collision with root package name */
    public final d0.c<?>[] f351b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f352c;

    static {
        h.b("WorkConstraintsTracker");
    }

    public d(Context context, j0.a aVar, c cVar) {
        Context applicationContext = context.getApplicationContext();
        this.f350a = cVar;
        this.f351b = new d0.c[]{new d0.a(applicationContext, aVar, 0), new d0.b(applicationContext, aVar), new d0.a(applicationContext, aVar, 1), new d0.d(applicationContext, aVar), new g(applicationContext, aVar), new f(applicationContext, aVar), new e(applicationContext, aVar)};
        this.f352c = new Object();
    }

    public final boolean a(String str) {
        d0.c<?>[] cVarArr;
        boolean z5;
        synchronized (this.f352c) {
            for (d0.c<?> cVar : this.f351b) {
                Object obj = cVar.f1118b;
                if (obj != null && cVar.c(obj) && cVar.f1117a.contains(str)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    h a6 = h.a();
                    String.format("Work %s constrained by %s", str, cVar.getClass().getSimpleName());
                    a6.getClass();
                    return false;
                }
            }
            return true;
        }
    }

    public final void b(Collection collection) {
        d0.c<?>[] cVarArr;
        d0.c<?>[] cVarArr2;
        synchronized (this.f352c) {
            for (d0.c<?> cVar : this.f351b) {
                if (cVar.f1120d != null) {
                    cVar.f1120d = null;
                    cVar.e(null, cVar.f1118b);
                }
            }
            for (d0.c<?> cVar2 : this.f351b) {
                cVar2.d(collection);
            }
            for (d0.c<?> cVar3 : this.f351b) {
                if (cVar3.f1120d != this) {
                    cVar3.f1120d = this;
                    cVar3.e(this, cVar3.f1118b);
                }
            }
        }
    }

    public final void c() {
        d0.c<?>[] cVarArr;
        synchronized (this.f352c) {
            for (d0.c<?> cVar : this.f351b) {
                if (!cVar.f1117a.isEmpty()) {
                    cVar.f1117a.clear();
                    e0.d<?> dVar = cVar.f1119c;
                    synchronized (dVar.f1167c) {
                        if (dVar.f1168d.remove(cVar) && dVar.f1168d.isEmpty()) {
                            dVar.d();
                        }
                    }
                }
            }
        }
    }
}
