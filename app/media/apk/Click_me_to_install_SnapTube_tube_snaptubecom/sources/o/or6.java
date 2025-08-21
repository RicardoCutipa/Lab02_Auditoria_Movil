package o;

import com.airbnb.lottie.parser.moshi.JsonReader;
/* loaded from: classes.dex */
public class or6 implements ak8 {
    public static final or6 a = new or6();

    @Override // o.ak8
    /* renamed from: b */
    public nr6 a(JsonReader jsonReader, float f) {
        boolean z;
        if (jsonReader.u() == JsonReader.Token.BEGIN_ARRAY) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            jsonReader.b();
        }
        float l = (float) jsonReader.l();
        float l2 = (float) jsonReader.l();
        while (jsonReader.g()) {
            jsonReader.y();
        }
        if (z) {
            jsonReader.d();
        }
        return new nr6((l / 100.0f) * f, (l2 / 100.0f) * f);
    }
}
