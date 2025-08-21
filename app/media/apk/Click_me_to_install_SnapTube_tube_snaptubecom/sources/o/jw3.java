package o;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.internal.JsonTreeDecoder;
/* loaded from: classes5.dex */
public final class jw3 extends JsonTreeDecoder {
    public final JsonObject k;
    public final List l;
    public final int m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jw3(nu3 nu3Var, JsonObject jsonObject) {
        super(nu3Var, jsonObject, null, null, 12, null);
        cr3.f(nu3Var, "json");
        cr3.f(jsonObject, "value");
        this.k = jsonObject;
        List J0 = CollectionsKt___CollectionsKt.J0(v0().keySet());
        this.l = J0;
        this.m = J0.size() * 2;
        this.n = -1;
    }

    @Override // kotlinx.serialization.json.internal.JsonTreeDecoder, o.o0, kotlinx.serialization.internal.TaggedDecoder, o.qz0
    public void c(j37 j37Var) {
        cr3.f(j37Var, "descriptor");
    }

    @Override // kotlinx.serialization.json.internal.JsonTreeDecoder, o.m05
    public String c0(j37 j37Var, int i) {
        cr3.f(j37Var, CampaignEx.JSON_KEY_DESC);
        return (String) this.l.get(i / 2);
    }

    @Override // kotlinx.serialization.json.internal.JsonTreeDecoder, o.o0
    public kotlinx.serialization.json.b g0(String str) {
        cr3.f(str, Format.Fields.TAG);
        if (this.n % 2 == 0) {
            return cv3.c(str);
        }
        return (kotlinx.serialization.json.b) kotlin.collections.d.h(v0(), str);
    }

    @Override // kotlinx.serialization.json.internal.JsonTreeDecoder, o.qz0
    public int k(j37 j37Var) {
        cr3.f(j37Var, "descriptor");
        int i = this.n;
        if (i < this.m - 1) {
            int i2 = i + 1;
            this.n = i2;
            return i2;
        }
        return -1;
    }

    @Override // kotlinx.serialization.json.internal.JsonTreeDecoder, o.o0
    /* renamed from: z0 */
    public JsonObject v0() {
        return this.k;
    }
}
