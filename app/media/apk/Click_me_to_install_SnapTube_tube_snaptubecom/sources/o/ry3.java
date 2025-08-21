package o;

import com.airbnb.lottie.parser.moshi.JsonReader;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public abstract class ry3 {
    public static JsonReader.a a = JsonReader.a.a(CampaignEx.JSON_KEY_AD_K);

    public static List a(JsonReader jsonReader, pc4 pc4Var, float f, ak8 ak8Var, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.u() == JsonReader.Token.STRING) {
            pc4Var.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.c();
        while (jsonReader.g()) {
            if (jsonReader.w(a) != 0) {
                jsonReader.y();
            } else if (jsonReader.u() == JsonReader.Token.BEGIN_ARRAY) {
                jsonReader.b();
                if (jsonReader.u() == JsonReader.Token.NUMBER) {
                    arrayList.add(qy3.c(jsonReader, pc4Var, f, ak8Var, false, z));
                } else {
                    while (jsonReader.g()) {
                        arrayList.add(qy3.c(jsonReader, pc4Var, f, ak8Var, true, z));
                    }
                }
                jsonReader.d();
            } else {
                arrayList.add(qy3.c(jsonReader, pc4Var, f, ak8Var, false, z));
            }
        }
        jsonReader.f();
        b(arrayList);
        return arrayList;
    }

    public static void b(List list) {
        int i;
        Object obj;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            oy3 oy3Var = (oy3) list.get(i2);
            i2++;
            oy3 oy3Var2 = (oy3) list.get(i2);
            oy3Var.h = Float.valueOf(oy3Var2.g);
            if (oy3Var.c == null && (obj = oy3Var2.b) != null) {
                oy3Var.c = obj;
                if (oy3Var instanceof gn5) {
                    ((gn5) oy3Var).i();
                }
            }
        }
        oy3 oy3Var3 = (oy3) list.get(i);
        if ((oy3Var3.b == null || oy3Var3.c == null) && list.size() > 1) {
            list.remove(oy3Var3);
        }
    }
}
