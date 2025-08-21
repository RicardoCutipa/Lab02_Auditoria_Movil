package o;

import com.chad.library.adapter.base.entity.JSectionEntity;
import com.dayuwuxian.clean.bean.SpecialItem;
/* loaded from: classes2.dex */
public class x09 extends JSectionEntity {
    public final boolean a;
    public final hl0 b;
    public final x09 c;
    public boolean d;
    public long e;
    public long f;
    public String g;

    public x09(boolean z, x09 x09Var, hl0 hl0Var) {
        this.a = z;
        this.b = hl0Var;
        this.c = x09Var;
    }

    public long a() {
        return this.f;
    }

    public String b() {
        return this.g;
    }

    public x09 c() {
        return this.c;
    }

    public long d() {
        return this.e;
    }

    public hl0 e() {
        return this.b;
    }

    public boolean f() {
        return this.d;
    }

    public boolean g() {
        return this.b.b();
    }

    public void h(boolean z) {
        this.d = z;
        if (z) {
            this.f = this.e;
        }
    }

    public void i(boolean z) {
        long a;
        this.b.c(z);
        x09 x09Var = this.c;
        if (x09Var != null) {
            if (z) {
                a = x09Var.a() + ((SpecialItem) this.b.a()).getSize();
            } else {
                a = x09Var.a() - ((SpecialItem) this.b.a()).getSize();
            }
            x09Var.j(a);
        }
    }

    @Override // com.chad.library.adapter.base.entity.SectionEntity
    public boolean isHeader() {
        return this.a;
    }

    public void j(long j) {
        long j2 = 0;
        if (j > 0) {
            j2 = Math.min(this.e, j);
        }
        this.f = j2;
    }

    public void k(String str) {
        this.g = str;
    }

    public void l(long j) {
        this.e = j;
    }
}
