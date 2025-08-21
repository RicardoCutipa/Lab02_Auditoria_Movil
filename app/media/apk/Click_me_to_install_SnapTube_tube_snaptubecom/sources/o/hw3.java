package o;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.extractor.pluginlib.models.Format;
/* loaded from: classes5.dex */
public final class hw3 extends o0 {
    public final kotlinx.serialization.json.a f;
    public final int g;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw3(nu3 nu3Var, kotlinx.serialization.json.a aVar) {
        super(nu3Var, aVar, null);
        cr3.f(nu3Var, "json");
        cr3.f(aVar, "value");
        this.f = aVar;
        this.g = v0().size();
        this.h = -1;
    }

    @Override // o.m05
    public String c0(j37 j37Var, int i) {
        cr3.f(j37Var, CampaignEx.JSON_KEY_DESC);
        return String.valueOf(i);
    }

    @Override // o.o0
    public kotlinx.serialization.json.b g0(String str) {
        cr3.f(str, Format.Fields.TAG);
        return v0().get(Integer.parseInt(str));
    }

    @Override // o.qz0
    public int k(j37 j37Var) {
        cr3.f(j37Var, "descriptor");
        int i = this.h;
        if (i < this.g - 1) {
            int i2 = i + 1;
            this.h = i2;
            return i2;
        }
        return -1;
    }

    @Override // o.o0
    /* renamed from: x0 */
    public kotlinx.serialization.json.a v0() {
        return this.f;
    }
}
