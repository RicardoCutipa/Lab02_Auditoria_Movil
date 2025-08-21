package o;

import android.text.TextUtils;
import com.chad.library.adapter.base.entity.node.BaseNode;
import com.mbridge.msdk.MBridgeConstans;
import java.math.BigDecimal;
import java.util.List;
import snap.clean.boost.fast.security.master.data.GarbageType;
/* loaded from: classes2.dex */
public class v08 extends BaseNode implements uf3 {
    public String a;
    public String b;
    public GarbageType c;
    public BigDecimal d = new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL);
    public BigDecimal e = new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL);
    public boolean f = true;

    public v08(String str) {
        this.a = str;
    }

    @Override // o.uf3
    public BigDecimal a() {
        return this.e;
    }

    public void b(BigDecimal bigDecimal) {
        if (isCheck()) {
            this.d = bigDecimal;
        }
    }

    public void c(String str) {
        this.b = str;
    }

    public void d(BigDecimal bigDecimal) {
        this.e = bigDecimal;
        b(bigDecimal);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        v08 v08Var = (v08) obj;
        if (TextUtils.equals(this.b, v08Var.b) && this.c == v08Var.c) {
            return true;
        }
        return false;
    }

    @Override // com.chad.library.adapter.base.entity.node.BaseNode
    public List getChildNode() {
        return null;
    }

    @Override // o.uf3
    public GarbageType getType() {
        return this.c;
    }

    public int hashCode() {
        int i;
        String str = this.b;
        int i2 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i3 = i * 31;
        GarbageType garbageType = this.c;
        if (garbageType != null) {
            i2 = garbageType.hashCode();
        }
        return i3 + i2;
    }

    public boolean isCheck() {
        return this.f;
    }

    @Override // o.uf3
    public String z() {
        return this.b;
    }
}
