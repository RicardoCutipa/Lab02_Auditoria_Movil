package o;

import com.airbnb.lottie.parser.moshi.JsonReader;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
/* loaded from: classes.dex */
public abstract class vd6 {
    public static final JsonReader.a a = JsonReader.a.a(nm.a, TtmlNode.TAG_P, "s", CampaignEx.JSON_KEY_AD_R, "hd");

    public static ud6 a(JsonReader jsonReader, pc4 pc4Var) {
        String str = null;
        ui uiVar = null;
        li liVar = null;
        gi giVar = null;
        boolean z = false;
        while (jsonReader.g()) {
            int w = jsonReader.w(a);
            if (w != 0) {
                if (w != 1) {
                    if (w != 2) {
                        if (w != 3) {
                            if (w != 4) {
                                jsonReader.y();
                            } else {
                                z = jsonReader.k();
                            }
                        } else {
                            giVar = vi.e(jsonReader, pc4Var);
                        }
                    } else {
                        liVar = vi.i(jsonReader, pc4Var);
                    }
                } else {
                    uiVar = ki.b(jsonReader, pc4Var);
                }
            } else {
                str = jsonReader.r();
            }
        }
        return new ud6(str, uiVar, liVar, giVar, z);
    }
}
