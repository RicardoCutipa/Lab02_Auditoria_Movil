package o;

import com.airbnb.lottie.parser.moshi.JsonReader;
/* loaded from: classes.dex */
public abstract class dp2 {
    public static final JsonReader.a a = JsonReader.a.a("fFamily", "fName", "fStyle", "ascent");

    public static yo2 a(JsonReader jsonReader) {
        jsonReader.c();
        String str = null;
        String str2 = null;
        String str3 = null;
        float f = 0.0f;
        while (jsonReader.g()) {
            int w = jsonReader.w(a);
            if (w != 0) {
                if (w != 1) {
                    if (w != 2) {
                        if (w != 3) {
                            jsonReader.x();
                            jsonReader.y();
                        } else {
                            f = (float) jsonReader.l();
                        }
                    } else {
                        str3 = jsonReader.r();
                    }
                } else {
                    str2 = jsonReader.r();
                }
            } else {
                str = jsonReader.r();
            }
        }
        jsonReader.f();
        return new yo2(str, str2, str3, f);
    }
}
