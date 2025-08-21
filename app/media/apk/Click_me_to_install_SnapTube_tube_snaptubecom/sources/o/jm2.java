package o;

import com.chad.library.adapter.base.entity.node.BaseExpandNode;
import com.chad.library.adapter.base.entity.node.BaseNode;
import com.mbridge.msdk.MBridgeConstans;
import java.math.BigDecimal;
import java.util.List;
import snap.clean.boost.fast.security.master.data.GarbageType;
/* loaded from: classes2.dex */
public class jm2 extends BaseExpandNode implements uf3 {
    public List a;
    public List b;
    public String c;
    public GarbageType d;
    public BigDecimal e;
    public BigDecimal f;
    public boolean g;
    public int h;
    public boolean i;

    public jm2(GarbageType garbageType, List list, String str, boolean z, boolean z2) {
        this.e = new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        this.f = new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        this.g = true;
        this.h = 0;
        this.a = list;
        this.c = str;
        this.d = garbageType;
        this.i = z2;
        if (z2 && list != null && list.size() > 4) {
            List subList = list.subList(0, 4);
            this.b = subList;
            subList.add(new w07((List) null, true));
        } else {
            this.i = false;
            this.b = list;
        }
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                w07 w07Var = (w07) list.get(i);
                w07Var.l(garbageType);
                this.e = this.e.add(w07Var.a());
            }
        }
        setExpanded(z);
    }

    @Override // o.uf3
    public BigDecimal a() {
        return this.e;
    }

    public List b() {
        return this.a;
    }

    public BigDecimal c() {
        BigDecimal bigDecimal = new BigDecimal(0);
        if (b() != null) {
            for (BaseNode baseNode : b()) {
                w07 w07Var = (w07) baseNode;
                if (w07Var.isCheck()) {
                    bigDecimal = bigDecimal.add(w07Var.a());
                }
            }
        }
        return bigDecimal;
    }

    public int d() {
        return this.h;
    }

    public String e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if ((obj instanceof jm2) && ((jm2) obj).getType().equals(getType())) {
            return true;
        }
        return false;
    }

    public boolean f() {
        return this.i;
    }

    public void g() {
        this.e = BigDecimal.ZERO;
        if (this.a != null) {
            for (int i = 0; i < this.a.size(); i++) {
                w07 w07Var = (w07) this.a.get(i);
                w07Var.l(this.d);
                this.e = this.e.add(w07Var.a());
            }
        }
    }

    @Override // com.chad.library.adapter.base.entity.node.BaseNode
    public List getChildNode() {
        if (this.i) {
            return this.b;
        }
        return this.a;
    }

    @Override // o.uf3
    public GarbageType getType() {
        return this.d;
    }

    public void h(boolean z) {
        this.i = z;
    }

    public int hashCode() {
        GarbageType garbageType = this.d;
        if (garbageType != null) {
            return garbageType.hashCode();
        }
        return 0;
    }

    public void i(int i) {
        this.h = i;
    }

    public boolean isCheck() {
        return this.g;
    }

    public void setCheck(boolean z) {
        this.g = z;
        this.f = new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        if (this.a != null) {
            for (int i = 0; i < this.a.size(); i++) {
                w07 w07Var = (w07) this.a.get(i);
                w07Var.setCheck(z);
                if (w07Var.isCheck()) {
                    this.f = this.f.add(w07Var.a());
                }
            }
        }
    }

    @Override // o.uf3
    public String z() {
        return null;
    }

    public jm2(GarbageType garbageType, List list, String str) {
        this(garbageType, list, str, false, false);
    }
}
