package o;

import com.airbnb.lottie.parser.moshi.JsonReader;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ads.mraid.SnapAdConstants;
import java.util.ArrayList;
/* loaded from: classes.dex */
public abstract class ki {
    public static final JsonReader.a a = JsonReader.a.a(CampaignEx.JSON_KEY_AD_K, SnapAdConstants.KEY_X, SnapAdConstants.KEY_Y);

    public static ji a(JsonReader jsonReader, pc4 pc4Var) {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.u() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.b();
            while (jsonReader.g()) {
                arrayList.add(in5.a(jsonReader, pc4Var));
            }
            jsonReader.d();
            ry3.b(arrayList);
        } else {
            arrayList.add(new oy3(ow3.e(jsonReader, zi8.e())));
        }
        return new ji(arrayList);
    }

    public static ui b(JsonReader jsonReader, pc4 pc4Var) {
        jsonReader.c();
        ji jiVar = null;
        gi giVar = null;
        gi giVar2 = null;
        boolean z = false;
        while (jsonReader.u() != JsonReader.Token.END_OBJECT) {
            int w = jsonReader.w(a);
            if (w != 0) {
                if (w != 1) {
                    if (w != 2) {
                        jsonReader.x();
                        jsonReader.y();
                    } else if (jsonReader.u() == JsonReader.Token.STRING) {
                        jsonReader.y();
                        z = true;
                    } else {
                        giVar2 = vi.e(jsonReader, pc4Var);
                    }
                } else if (jsonReader.u() == JsonReader.Token.STRING) {
                    jsonReader.y();
                    z = true;
                } else {
                    giVar = vi.e(jsonReader, pc4Var);
                }
            } else {
                jiVar = a(jsonReader, pc4Var);
            }
        }
        jsonReader.f();
        if (z) {
            pc4Var.a("Lottie doesn't support expressions.");
        }
        if (jiVar != null) {
            return jiVar;
        }
        return new oi(giVar, giVar2);
    }
}
