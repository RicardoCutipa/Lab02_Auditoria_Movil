package o;

import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.reyclerbin.db.AppDatabase;
import java.util.List;
/* loaded from: classes4.dex */
public final class pk4 implements ok4 {
    public final mk4 a;

    public pk4() {
        this(null, 1, null);
    }

    @Override // o.ok4
    public void a(List list) {
        cr3.f(list, "mediaBakList");
        if (!list.isEmpty()) {
            this.a.a(list);
        }
    }

    @Override // o.ok4
    public void b(List list) {
        cr3.f(list, "mediaBakList");
        if (!list.isEmpty()) {
            this.a.b(list);
        }
    }

    @Override // o.ok4
    public lk4 c(String str) {
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        return this.a.c(str);
    }

    @Override // o.ok4
    public void d(lk4 lk4Var) {
        cr3.f(lk4Var, "mediaBak");
        this.a.d(lk4Var);
    }

    @Override // o.ok4
    public void e(lk4 lk4Var) {
        cr3.f(lk4Var, "mediaBak");
        this.a.e(lk4Var);
    }

    @Override // o.ok4
    public List f() {
        if (no5.g()) {
            return this.a.f();
        }
        return null;
    }

    public pk4(mk4 mk4Var) {
        cr3.f(mk4Var, "dao");
        this.a = mk4Var;
    }

    public /* synthetic */ pk4(mk4 mk4Var, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? AppDatabase.a.d().r() : mk4Var);
    }
}
