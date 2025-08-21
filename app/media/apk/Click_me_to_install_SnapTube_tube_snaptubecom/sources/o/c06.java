package o;

import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
/* loaded from: classes.dex */
public abstract class c06 {
    public static final JsonReader.a a = JsonReader.a.a(nm.a, "sy", "pt", TtmlNode.TAG_P, CampaignEx.JSON_KEY_AD_R, "or", "os", "ir", "is", "hd", "d");

    public static PolystarShape a(JsonReader jsonReader, pc4 pc4Var, int i) {
        boolean z;
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        String str = null;
        PolystarShape.Type type = null;
        gi giVar = null;
        ui uiVar = null;
        gi giVar2 = null;
        gi giVar3 = null;
        gi giVar4 = null;
        gi giVar5 = null;
        gi giVar6 = null;
        boolean z3 = false;
        while (jsonReader.g()) {
            switch (jsonReader.w(a)) {
                case 0:
                    str = jsonReader.r();
                    break;
                case 1:
                    type = PolystarShape.Type.forValue(jsonReader.m());
                    break;
                case 2:
                    giVar = vi.f(jsonReader, pc4Var, false);
                    break;
                case 3:
                    uiVar = ki.b(jsonReader, pc4Var);
                    break;
                case 4:
                    giVar2 = vi.f(jsonReader, pc4Var, false);
                    break;
                case 5:
                    giVar4 = vi.e(jsonReader, pc4Var);
                    break;
                case 6:
                    giVar6 = vi.f(jsonReader, pc4Var, false);
                    break;
                case 7:
                    giVar3 = vi.e(jsonReader, pc4Var);
                    break;
                case 8:
                    giVar5 = vi.f(jsonReader, pc4Var, false);
                    break;
                case 9:
                    z3 = jsonReader.k();
                    break;
                case 10:
                    if (jsonReader.m() == 3) {
                        z2 = true;
                        break;
                    } else {
                        z2 = false;
                        break;
                    }
                default:
                    jsonReader.x();
                    jsonReader.y();
                    break;
            }
        }
        return new PolystarShape(str, type, giVar, uiVar, giVar2, giVar3, giVar4, giVar5, giVar6, z3, z2);
    }
}
