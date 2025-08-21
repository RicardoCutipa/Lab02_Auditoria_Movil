package g0;

import android.database.Cursor;
import java.util.ArrayList;
/* compiled from: WorkTagDao_Impl.java */
/* loaded from: classes.dex */
public final class t implements s {

    /* renamed from: a  reason: collision with root package name */
    public final p.h f1480a;

    /* renamed from: b  reason: collision with root package name */
    public final a f1481b;

    /* compiled from: WorkTagDao_Impl.java */
    /* loaded from: classes.dex */
    public class a extends p.b<r> {
        public a(p.h hVar) {
            super(hVar);
        }

        @Override // p.m
        public final String b() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // p.b
        public final void d(t.e eVar, r rVar) {
            r rVar2 = rVar;
            String str = rVar2.f1478a;
            if (str == null) {
                eVar.F(1);
            } else {
                eVar.G(1, str);
            }
            String str2 = rVar2.f1479b;
            if (str2 == null) {
                eVar.F(2);
            } else {
                eVar.G(2, str2);
            }
        }
    }

    public t(p.h hVar) {
        this.f1480a = hVar;
        this.f1481b = new a(hVar);
    }

    public final ArrayList a(String str) {
        p.k a6 = p.k.a(1, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
        if (str == null) {
            a6.G(1);
        } else {
            a6.H(1, str);
        }
        this.f1480a.b();
        Cursor g6 = this.f1480a.g(a6);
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
}
