package o;

import com.airbnb.lottie.parser.moshi.JsonReader;
/* loaded from: classes.dex */
public abstract class ri {
    public static final JsonReader.a a = JsonReader.a.a("a");
    public static final JsonReader.a b = JsonReader.a.a("fc", "sc", "sw", "t");

    public static qi a(JsonReader jsonReader, pc4 pc4Var) {
        jsonReader.c();
        qi qiVar = null;
        while (jsonReader.g()) {
            if (jsonReader.w(a) != 0) {
                jsonReader.x();
                jsonReader.y();
            } else {
                qiVar = b(jsonReader, pc4Var);
            }
        }
        jsonReader.f();
        if (qiVar == null) {
            return new qi(null, null, null, null);
        }
        return qiVar;
    }

    public static qi b(JsonReader jsonReader, pc4 pc4Var) {
        jsonReader.c();
        fi fiVar = null;
        fi fiVar2 = null;
        gi giVar = null;
        gi giVar2 = null;
        while (jsonReader.g()) {
            int w = jsonReader.w(b);
            if (w != 0) {
                if (w != 1) {
                    if (w != 2) {
                        if (w != 3) {
                            jsonReader.x();
                            jsonReader.y();
                        } else {
                            giVar2 = vi.e(jsonReader, pc4Var);
                        }
                    } else {
                        giVar = vi.e(jsonReader, pc4Var);
                    }
                } else {
                    fiVar2 = vi.c(jsonReader, pc4Var);
                }
            } else {
                fiVar = vi.c(jsonReader, pc4Var);
            }
        }
        jsonReader.f();
        return new qi(fiVar, fiVar2, giVar, giVar2);
    }
}
