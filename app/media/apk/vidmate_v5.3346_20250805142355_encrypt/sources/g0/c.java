package g0;

import android.database.Cursor;
import java.util.ArrayList;
/* compiled from: DependencyDao_Impl.java */
/* loaded from: classes.dex */
public final class c implements b {

    /* renamed from: a  reason: collision with root package name */
    public final p.h f1432a;

    /* renamed from: b  reason: collision with root package name */
    public final a f1433b;

    /* compiled from: DependencyDao_Impl.java */
    /* loaded from: classes.dex */
    public class a extends p.b<g0.a> {
        public a(p.h hVar) {
            super(hVar);
        }

        @Override // p.m
        public final String b() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }

        @Override // p.b
        public final void d(t.e eVar, g0.a aVar) {
            g0.a aVar2 = aVar;
            String str = aVar2.f1430a;
            if (str == null) {
                eVar.F(1);
            } else {
                eVar.G(1, str);
            }
            String str2 = aVar2.f1431b;
            if (str2 == null) {
                eVar.F(2);
            } else {
                eVar.G(2, str2);
            }
        }
    }

    public c(p.h hVar) {
        this.f1432a = hVar;
        this.f1433b = new a(hVar);
    }

    public final ArrayList a(String str) {
        p.k a6 = p.k.a(1, "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
        if (str == null) {
            a6.G(1);
        } else {
            a6.H(1, str);
        }
        this.f1432a.b();
        Cursor g6 = this.f1432a.g(a6);
        try {
            ArrayList arrayList = new ArrayList(g6.getCount());
            while (g6.moveToNext()) {
                arrayList.add(g6.getString(0));
            }
            return arrayList;
        } finally {
            g6.close();
            a6.I();
        }
    }

    public final boolean b(String str) {
        boolean z5 = true;
        p.k a6 = p.k.a(1, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
        if (str == null) {
            a6.G(1);
        } else {
            a6.H(1, str);
        }
        this.f1432a.b();
        Cursor g6 = this.f1432a.g(a6);
        try {
            boolean z6 = false;
            if (g6.moveToFirst()) {
                if (g6.getInt(0) == 0) {
                    z5 = false;
                }
                z6 = z5;
            }
            return z6;
        } finally {
            g6.close();
            a6.I();
        }
    }
}
