package o;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlinx.serialization.internal.TaggedDecoder;
/* loaded from: classes5.dex */
public abstract class m05 extends TaggedDecoder {
    public String b0(String str, String str2) {
        cr3.f(str, "parentName");
        cr3.f(str2, "childName");
        if (str.length() != 0) {
            return str + '.' + str2;
        }
        return str2;
    }

    public String c0(j37 j37Var, int i) {
        cr3.f(j37Var, CampaignEx.JSON_KEY_DESC);
        return j37Var.f(i);
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* renamed from: d0 */
    public final String X(j37 j37Var, int i) {
        cr3.f(j37Var, "<this>");
        return e0(c0(j37Var, i));
    }

    public final String e0(String str) {
        cr3.f(str, "nestedName");
        String str2 = (String) W();
        if (str2 == null) {
            str2 = "";
        }
        return b0(str2, str);
    }
}
