package o;

import com.airbnb.lottie.parser.moshi.JsonReader;
/* loaded from: classes.dex */
public class jb0 {
    public static final JsonReader.a a = JsonReader.a.a("ef");
    public static final JsonReader.a b = JsonReader.a.a("ty", "v");

    public static ib0 a(JsonReader jsonReader, pc4 pc4Var) {
        jsonReader.c();
        ib0 ib0Var = null;
        while (true) {
            boolean z = false;
            while (jsonReader.g()) {
                int w = jsonReader.w(b);
                if (w != 0) {
                    if (w != 1) {
                        jsonReader.x();
                        jsonReader.y();
                    } else if (z) {
                        ib0Var = new ib0(vi.e(jsonReader, pc4Var));
                    } else {
                        jsonReader.y();
                    }
                } else if (jsonReader.m() == 0) {
                    z = true;
                }
            }
            jsonReader.f();
            return ib0Var;
        }
    }

    public static ib0 b(JsonReader jsonReader, pc4 pc4Var) {
        ib0 ib0Var = null;
        while (jsonReader.g()) {
            if (jsonReader.w(a) != 0) {
                jsonReader.x();
                jsonReader.y();
            } else {
                jsonReader.b();
                while (jsonReader.g()) {
                    ib0 a2 = a(jsonReader, pc4Var);
                    if (a2 != null) {
                        ib0Var = a2;
                    }
                }
                jsonReader.d();
            }
        }
        return ib0Var;
    }
}
