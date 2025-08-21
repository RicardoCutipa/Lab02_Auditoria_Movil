package z;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import g0.o;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import x.h;
import x.m;
import y.d;
import y.j;
/* compiled from: GreedyScheduler.java */
/* loaded from: classes.dex */
public final class c implements d, c0.c, y.a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4811a;

    /* renamed from: b  reason: collision with root package name */
    public final j f4812b;

    /* renamed from: c  reason: collision with root package name */
    public final c0.d f4813c;
    public b e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f4815f;

    /* renamed from: h  reason: collision with root package name */
    public Boolean f4817h;

    /* renamed from: d  reason: collision with root package name */
    public final HashSet f4814d = new HashSet();

    /* renamed from: g  reason: collision with root package name */
    public final Object f4816g = new Object();

    static {
        h.b("GreedyScheduler");
    }

    public c(Context context, androidx.work.a aVar, j0.b bVar, j jVar) {
        this.f4811a = context;
        this.f4812b = jVar;
        this.f4813c = new c0.d(context, bVar, this);
        this.e = new b(this, aVar.e);
    }

    @Override // y.a
    public final void a(String str, boolean z5) {
        synchronized (this.f4816g) {
            Iterator it = this.f4814d.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                o oVar = (o) it.next();
                if (oVar.f1451a.equals(str)) {
                    h a6 = h.a();
                    String.format("Stopping tracking for %s", str);
                    a6.getClass();
                    this.f4814d.remove(oVar);
                    this.f4813c.b(this.f4814d);
                    break;
                }
            }
        }
    }

    @Override // y.d
    public final void b(String str) {
        Runnable runnable;
        if (this.f4817h == null) {
            this.f4817h = Boolean.valueOf(h0.h.a(this.f4811a, this.f4812b.f4715b));
        }
        if (!this.f4817h.booleanValue()) {
            h.a().getClass();
            return;
        }
        if (!this.f4815f) {
            this.f4812b.f4718f.b(this);
            this.f4815f = true;
        }
        h a6 = h.a();
        String.format("Cancelling work ID %s", str);
        a6.getClass();
        b bVar = this.e;
        if (bVar != null && (runnable = (Runnable) bVar.f4810c.remove(str)) != null) {
            ((Handler) bVar.f4809b.f96b).removeCallbacks(runnable);
        }
        this.f4812b.g(str);
    }

    @Override // c0.c
    public final void c(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            h a6 = h.a();
            String.format("Constraints not met: Cancelling work ID %s", str);
            a6.getClass();
            this.f4812b.g(str);
        }
    }

    @Override // y.d
    public final void d(o... oVarArr) {
        boolean z5;
        if (this.f4817h == null) {
            this.f4817h = Boolean.valueOf(h0.h.a(this.f4811a, this.f4812b.f4715b));
        }
        if (!this.f4817h.booleanValue()) {
            h.a().getClass();
            return;
        }
        if (!this.f4815f) {
            this.f4812b.f4718f.b(this);
            this.f4815f = true;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (o oVar : oVarArr) {
            long a6 = oVar.a();
            long currentTimeMillis = System.currentTimeMillis();
            if (oVar.f1452b == m.ENQUEUED) {
                if (currentTimeMillis < a6) {
                    b bVar = this.e;
                    if (bVar != null) {
                        Runnable runnable = (Runnable) bVar.f4810c.remove(oVar.f1451a);
                        if (runnable != null) {
                            ((Handler) bVar.f4809b.f96b).removeCallbacks(runnable);
                        }
                        a aVar = new a(bVar, oVar);
                        bVar.f4810c.put(oVar.f1451a, aVar);
                        ((Handler) bVar.f4809b.f96b).postDelayed(aVar, oVar.a() - System.currentTimeMillis());
                    }
                } else if (oVar.b()) {
                    int i6 = Build.VERSION.SDK_INT;
                    if (i6 >= 23 && oVar.f1459j.f4596c) {
                        h a7 = h.a();
                        String.format("Ignoring WorkSpec %s, Requires device idle.", oVar);
                        a7.getClass();
                    } else {
                        if (i6 >= 24) {
                            if (oVar.f1459j.f4600h.f4602a.size() > 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (z5) {
                                h a8 = h.a();
                                String.format("Ignoring WorkSpec %s, Requires ContentUri triggers.", oVar);
                                a8.getClass();
                            }
                        }
                        hashSet.add(oVar);
                        hashSet2.add(oVar.f1451a);
                    }
                } else {
                    h a9 = h.a();
                    String.format("Starting work for %s", oVar.f1451a);
                    a9.getClass();
                    this.f4812b.f(oVar.f1451a, null);
                }
            }
        }
        synchronized (this.f4816g) {
            if (!hashSet.isEmpty()) {
                h a10 = h.a();
                String.format("Starting tracking for [%s]", TextUtils.join(",", hashSet2));
                a10.getClass();
                this.f4814d.addAll(hashSet);
                this.f4813c.b(this.f4814d);
            }
        }
    }

    @Override // c0.c
    public final void e(List<String> list) {
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            h a6 = h.a();
            String.format("Constraints met: Scheduling work ID %s", str);
            a6.getClass();
            this.f4812b.f(str, null);
        }
    }

    @Override // y.d
    public final boolean f() {
        return false;
    }
}
