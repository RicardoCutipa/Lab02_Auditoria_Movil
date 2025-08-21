package o;

import android.graphics.Color;
import com.airbnb.lottie.parser.moshi.JsonReader;
/* loaded from: classes.dex */
public class gv0 implements ak8 {
    public static final gv0 a = new gv0();

    @Override // o.ak8
    /* renamed from: b */
    public Integer a(JsonReader jsonReader, float f) {
        boolean z;
        double d;
        if (jsonReader.u() == JsonReader.Token.BEGIN_ARRAY) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            jsonReader.b();
        }
        double l = jsonReader.l();
        double l2 = jsonReader.l();
        double l3 = jsonReader.l();
        if (jsonReader.u() == JsonReader.Token.NUMBER) {
            d = jsonReader.l();
        } else {
            d = 1.0d;
        }
        if (z) {
            jsonReader.d();
        }
        if (l <= 1.0d && l2 <= 1.0d && l3 <= 1.0d) {
            l *= 255.0d;
            l2 *= 255.0d;
            l3 *= 255.0d;
            if (d <= 1.0d) {
                d *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) d, (int) l, (int) l2, (int) l3));
    }
}
