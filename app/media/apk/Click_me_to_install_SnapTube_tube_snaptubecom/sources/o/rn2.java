package o;

import com.airbnb.lottie.parser.moshi.JsonReader;
/* loaded from: classes.dex */
public class rn2 implements ak8 {
    public static final rn2 a = new rn2();

    @Override // o.ak8
    /* renamed from: b */
    public Float a(JsonReader jsonReader, float f) {
        return Float.valueOf(ow3.g(jsonReader) * f);
    }
}
