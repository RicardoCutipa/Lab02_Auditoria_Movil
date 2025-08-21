package h0;

import androidx.work.impl.WorkDatabase;
import java.util.UUID;
/* compiled from: CancelWorkRunnable.java */
/* loaded from: classes.dex */
public final class a extends c {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ y.j f1777b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ UUID f1778c;

    public a(y.j jVar, UUID uuid) {
        this.f1777b = jVar;
        this.f1778c = uuid;
    }

    @Override // h0.c
    public final void b() {
        WorkDatabase workDatabase = this.f1777b.f4716c;
        workDatabase.c();
        try {
            c.a(this.f1777b, this.f1778c.toString());
            workDatabase.h();
            workDatabase.f();
            y.j jVar = this.f1777b;
            y.e.a(jVar.f4715b, jVar.f4716c, jVar.e);
        } catch (Throwable th) {
            workDatabase.f();
            throw th;
        }
    }
}
