package o;

import com.airbnb.lottie.parser.moshi.JsonReader;
/* loaded from: classes.dex */
public class up3 implements ak8 {
    public static final up3 a = new up3();

    @Override // o.ak8
    /* renamed from: b */
    public Integer a(JsonReader jsonReader, float f) {
        return Integer.valueOf(Math.round(ow3.g(jsonReader) * f));
    }
}
