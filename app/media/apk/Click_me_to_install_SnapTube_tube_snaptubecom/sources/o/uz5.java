package o;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
/* loaded from: classes.dex */
public class uz5 implements ak8 {
    public static final uz5 a = new uz5();

    @Override // o.ak8
    /* renamed from: b */
    public PointF a(JsonReader jsonReader, float f) {
        JsonReader.Token u = jsonReader.u();
        if (u == JsonReader.Token.BEGIN_ARRAY) {
            return ow3.e(jsonReader, f);
        }
        if (u == JsonReader.Token.BEGIN_OBJECT) {
            return ow3.e(jsonReader, f);
        }
        if (u == JsonReader.Token.NUMBER) {
            PointF pointF = new PointF(((float) jsonReader.l()) * f, ((float) jsonReader.l()) * f);
            while (jsonReader.g()) {
                jsonReader.y();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + u);
    }
}
