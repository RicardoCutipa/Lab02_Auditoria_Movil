package o;

import com.mbridge.msdk.mbbid.out.BidResponsed;
import o.ih3;
/* loaded from: classes3.dex */
public final class gx0 implements ih3.a {
    public final y1 a;

    public gx0(y1 y1Var) {
        cr3.f(y1Var, BidResponsed.KEY_TOKEN);
        this.a = y1Var;
    }

    @Override // o.ih3.a
    public String a() {
        return this.a.c();
    }

    public String toString() {
        return this.a.toString();
    }
}
