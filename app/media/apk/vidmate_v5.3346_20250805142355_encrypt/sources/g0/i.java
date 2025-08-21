package g0;

import android.database.Cursor;
/* compiled from: SystemIdInfoDao_Impl.java */
/* loaded from: classes.dex */
public final class i implements h {

    /* renamed from: a  reason: collision with root package name */
    public final p.h f1440a;

    /* renamed from: b  reason: collision with root package name */
    public final a f1441b;

    /* renamed from: c  reason: collision with root package name */
    public final b f1442c;

    /* compiled from: SystemIdInfoDao_Impl.java */
    /* loaded from: classes.dex */
    public class a extends p.b<g> {
        public a(p.h hVar) {
            super(hVar);
        }

        @Override // p.m
        public final String b() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`system_id`) VALUES (?,?)";
        }

        @Override // p.b
        public final void d(t.e eVar, g gVar) {
            g gVar2 = gVar;
            String str = gVar2.f1438a;
            if (str == null) {
                eVar.F(1);
            } else {
                eVar.G(1, str);
            }
            eVar.u(2, gVar2.f1439b);
        }
    }

    /* compiled from: SystemIdInfoDao_Impl.java */
    /* loaded from: classes.dex */
    public class b extends p.m {
        public b(p.h hVar) {
            super(hVar);
        }

        @Override // p.m
        public final String b() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public i(p.h hVar) {
        this.f1440a = hVar;
        this.f1441b = new a(hVar);
        this.f1442c = new b(hVar);
    }

    public final g a(String str) {
        p.k a6 = p.k.a(1, "SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?");
        if (str == null) {
            a6.G(1);
        } else {
            a6.H(1, str);
        }
        this.f1440a.b();
        g gVar = null;
        Cursor g6 = this.f1440a.g(a6);
        try {
            int q6 = u1.a.q(g6, "work_spec_id");
            int q7 = u1.a.q(g6, "system_id");
            if (g6.moveToFirst()) {
                gVar = new g(g6.getString(q6), g6.getInt(q7));
            }
            return gVar;
        } finally {
            g6.close();
            a6.I();
        }
    }

    public final void b(g gVar) {
        this.f1440a.b();
        this.f1440a.c();
        try {
            this.f1441b.e(gVar);
            this.f1440a.h();
        } finally {
            this.f1440a.f();
        }
    }

    public final void c(String str) {
        this.f1440a.b();
        t.e a6 = this.f1442c.a();
        if (str == null) {
            a6.F(1);
        } else {
            a6.G(1, str);
        }
        this.f1440a.c();
        try {
            a6.H();
            this.f1440a.h();
        } finally {
            this.f1440a.f();
            this.f1442c.c(a6);
        }
    }
}
