package o;

import com.airbnb.lottie.parser.moshi.JsonReader;
/* loaded from: classes.dex */
public abstract class q67 {
    public static JsonReader.a a = JsonReader.a.a(nm.a, "ind", "ks", "hd");

    public static p67 a(JsonReader jsonReader, pc4 pc4Var) {
        String str = null;
        ni niVar = null;
        int i = 0;
        boolean z = false;
        while (jsonReader.g()) {
            int w = jsonReader.w(a);
            if (w != 0) {
                if (w != 1) {
                    if (w != 2) {
                        if (w != 3) {
                            jsonReader.y();
                        } else {
                            z = jsonReader.k();
                        }
                    } else {
                        niVar = vi.k(jsonReader, pc4Var);
                    }
                } else {
                    i = jsonReader.m();
                }
            } else {
                str = jsonReader.r();
            }
        }
        return new p67(str, i, niVar, z);
    }
}
