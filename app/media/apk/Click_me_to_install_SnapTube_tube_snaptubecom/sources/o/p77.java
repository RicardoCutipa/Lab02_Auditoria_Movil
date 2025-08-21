package o;

import com.mbridge.msdk.mbbid.out.BidResponsed;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class p77 {
    public final String a;
    public final String b;
    public final boolean c;

    public p77(String str, String str2) {
        this(str, str2, false);
    }

    public String a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("platform", this.a);
            jSONObject.put(BidResponsed.KEY_TOKEN, this.b);
            jSONObject.put("cancel", this.c);
            return jSONObject.toString();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public p77(boolean z) {
        this(null, null, z);
    }

    public p77(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
    }
}
