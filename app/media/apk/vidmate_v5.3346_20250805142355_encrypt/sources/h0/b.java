package h0;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
/* compiled from: CancelWorkRunnable.java */
/* loaded from: classes.dex */
public final class b extends c {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ y.j f1779b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f1780c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f1781d = false;

    public b(y.j jVar, String str) {
        this.f1779b = jVar;
        this.f1780c = str;
    }

    @Override // h0.c
    public final void b() {
        WorkDatabase workDatabase = this.f1779b.f4716c;
        workDatabase.c();
        try {
            Iterator it = ((g0.q) workDatabase.n()).g(this.f1780c).iterator();
            while (it.hasNext()) {
                c.a(this.f1779b, (String) it.next());
            }
            workDatabase.h();
            workDatabase.f();
            if (this.f1781d) {
                y.j jVar = this.f1779b;
                y.e.a(jVar.f4715b, jVar.f4716c, jVar.e);
            }
        } catch (Throwable th) {
            workDatabase.f();
            throw th;
        }
    }
}
