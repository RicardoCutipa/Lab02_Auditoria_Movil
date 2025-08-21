package o;

import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.parser.moshi.JsonReader;
/* loaded from: classes.dex */
public abstract class s67 {
    public static final JsonReader.a a = JsonReader.a.a("s", "e", com.mbridge.msdk.foundation.same.report.o.a, nm.a, "m", "hd");

    public static ShapeTrimPath a(JsonReader jsonReader, pc4 pc4Var) {
        String str = null;
        ShapeTrimPath.Type type = null;
        gi giVar = null;
        gi giVar2 = null;
        gi giVar3 = null;
        boolean z = false;
        while (jsonReader.g()) {
            int w = jsonReader.w(a);
            if (w != 0) {
                if (w != 1) {
                    if (w != 2) {
                        if (w != 3) {
                            if (w != 4) {
                                if (w != 5) {
                                    jsonReader.y();
                                } else {
                                    z = jsonReader.k();
                                }
                            } else {
                                type = ShapeTrimPath.Type.forId(jsonReader.m());
                            }
                        } else {
                            str = jsonReader.r();
                        }
                    } else {
                        giVar3 = vi.f(jsonReader, pc4Var, false);
                    }
                } else {
                    giVar2 = vi.f(jsonReader, pc4Var, false);
                }
            } else {
                giVar = vi.f(jsonReader, pc4Var, false);
            }
        }
        return new ShapeTrimPath(str, type, giVar, giVar2, giVar3, z);
    }
}
