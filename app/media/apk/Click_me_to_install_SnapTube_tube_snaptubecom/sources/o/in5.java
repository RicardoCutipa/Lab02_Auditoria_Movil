package o;

import com.airbnb.lottie.parser.moshi.JsonReader;
/* loaded from: classes.dex */
public abstract class in5 {
    public static gn5 a(JsonReader jsonReader, pc4 pc4Var) {
        boolean z;
        if (jsonReader.u() == JsonReader.Token.BEGIN_OBJECT) {
            z = true;
        } else {
            z = false;
        }
        return new gn5(pc4Var, qy3.c(jsonReader, pc4Var, zi8.e(), ln5.a, z, false));
    }
}
