package o;

import com.airbnb.lottie.parser.moshi.JsonReader;
/* loaded from: classes.dex */
public abstract class nh6 {
    public static final JsonReader.a a = JsonReader.a.a(nm.a, com.snaptube.player_guide.c.a, com.mbridge.msdk.foundation.same.report.o.a, "tr", "hd");

    public static lh6 a(JsonReader jsonReader, pc4 pc4Var) {
        String str = null;
        gi giVar = null;
        gi giVar2 = null;
        si siVar = null;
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
                            siVar = ti.g(jsonReader, pc4Var);
                        }
                    } else {
                        giVar2 = vi.f(jsonReader, pc4Var, false);
                    }
                } else {
                    giVar = vi.f(jsonReader, pc4Var, false);
                }
            } else {
                str = jsonReader.r();
            }
        }
        return new lh6(str, giVar, giVar2, siVar, z);
    }
}
