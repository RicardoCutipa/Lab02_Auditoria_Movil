package o;

import com.airbnb.lottie.parser.moshi.JsonReader;
import com.mbridge.msdk.foundation.entity.CampaignEx;
/* loaded from: classes.dex */
public abstract class am6 {
    public static final JsonReader.a a = JsonReader.a.a(nm.a, CampaignEx.JSON_KEY_AD_R, "hd");

    public static yl6 a(JsonReader jsonReader, pc4 pc4Var) {
        boolean z = false;
        String str = null;
        gi giVar = null;
        while (jsonReader.g()) {
            int w = jsonReader.w(a);
            if (w != 0) {
                if (w != 1) {
                    if (w != 2) {
                        jsonReader.y();
                    } else {
                        z = jsonReader.k();
                    }
                } else {
                    giVar = vi.f(jsonReader, pc4Var, true);
                }
            } else {
                str = jsonReader.r();
            }
        }
        if (z) {
            return null;
        }
        return new yl6(str, giVar);
    }
}
