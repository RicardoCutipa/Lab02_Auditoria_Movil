package o;

import com.mbridge.msdk.mbbid.out.BidResponsed;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class uo1 {
    public final f77 a;
    public final String b;
    public final String c;

    public uo1(f77 f77Var, String str, String str2) {
        this.a = f77Var;
        this.b = str;
        this.c = str2;
    }

    public static uo1 a(JSONObject jSONObject) {
        return new uo1(f77.h(jSONObject), jSONObject.optString(BidResponsed.KEY_TOKEN, null), jSONObject.optString("platform", null));
    }
}
