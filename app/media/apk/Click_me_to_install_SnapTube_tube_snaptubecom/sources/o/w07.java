package o;

import com.chad.library.adapter.base.entity.node.BaseExpandNode;
import com.mbridge.msdk.MBridgeConstans;
import java.math.BigDecimal;
import java.util.List;
import snap.clean.boost.fast.security.master.data.GarbageType;
/* loaded from: classes2.dex */
public class w07 extends BaseExpandNode implements uf3 {
    public List a;
    public String b;
    public BigDecimal c;
    public BigDecimal d;
    public boolean e;
    public ko f;
    public String g;
    public GarbageType h;
    public String i;
    public boolean j;
    public int k;
    public boolean l;

    public w07(List list, String str) {
        this.c = new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        this.d = new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        this.e = true;
        this.k = 1;
        this.l = false;
        this.a = list;
        this.b = str;
        setExpanded(false);
    }

    @Override // o.uf3
    public BigDecimal a() {
        return this.c;
    }

    public int b() {
        return this.k;
    }

    public String c() {
        return this.b;
    }

    public boolean d() {
        return this.j;
    }

    public boolean e() {
        return this.l;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        w07 w07Var = (w07) obj;
        String str = this.g;
        if (str == null ? w07Var.g != null : !str.equals(w07Var.g)) {
            return false;
        }
        if (this.h == w07Var.h) {
            return true;
        }
        return false;
    }

    public void f(ko koVar) {
        this.f = koVar;
    }

    public void g(boolean z) {
        this.j = z;
    }

    public ko getAppIconBean() {
        return this.f;
    }

    @Override // com.chad.library.adapter.base.entity.node.BaseNode
    public List getChildNode() {
        return this.a;
    }

    public String getPackageName() {
        return this.i;
    }

    @Override // o.uf3
    public GarbageType getType() {
        return this.h;
    }

    public void h(String str) {
        this.i = str;
    }

    public int hashCode() {
        int i;
        String str = this.g;
        int i2 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i3 = i * 31;
        GarbageType garbageType = this.h;
        if (garbageType != null) {
            i2 = garbageType.hashCode();
        }
        return i3 + i2;
    }

    public void i(String str) {
        this.g = str;
    }

    public boolean isCheck() {
        return this.e;
    }

    public void j(BigDecimal bigDecimal) {
        this.c = bigDecimal;
    }

    public void k(int i) {
        this.k = i;
    }

    public void l(GarbageType garbageType) {
        this.h = garbageType;
    }

    public void setCheck(boolean z) {
        this.e = z;
    }

    @Override // o.uf3
    public String z() {
        return this.g;
    }

    public w07(List list, boolean z) {
        this.c = new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        this.d = new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        this.k = 1;
        this.a = list;
        this.l = z;
        this.e = false;
        setExpanded(false);
    }
}
