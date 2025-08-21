package o;

import com.bykv.vk.openvk.EW.EW.NP.NP.seu;
import com.bytedance.sdk.component.NP.EW.Jjt;
import com.bytedance.sdk.component.NP.EW.bTk;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class hg9 extends a02 {
    public Jjt c;

    public hg9(Jjt jjt, uj9 uj9Var) {
        bTk oIF;
        this.c = jjt;
        this.a = new ArrayList();
        if (jjt != null && (oIF = jjt.oIF()) != null) {
            for (int i = 0; i < oIF.EW(); i++) {
                this.a.add(new seu.b(oIF.EW(i), oIF.NP(i)));
            }
        }
        this.b = uj9Var;
    }

    @Override // o.a02
    public int a() {
        return this.c.lc();
    }

    @Override // o.a02
    public String d(String str, String str2) {
        if (b(str) != null) {
            return b(str).b;
        }
        return str2;
    }

    @Override // o.a02
    public boolean e() {
        if (this.c.lc() >= 200 && this.c.lc() < 300) {
            return true;
        }
        return false;
    }

    @Override // o.a02
    public InputStream f() {
        return this.c.bTk().lc();
    }

    @Override // o.a02
    public String g() {
        return c(this.c.lc());
    }

    @Override // o.a02
    public List h() {
        return this.a;
    }

    @Override // o.a02
    public String i() {
        Jjt jjt = this.c;
        if (jjt != null && jjt.dZO() != null) {
            return this.c.dZO().toString();
        }
        return "http/1.1";
    }
}
