package o;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.List;
/* loaded from: classes.dex */
public abstract class vi {
    public static List a(JsonReader jsonReader, float f, pc4 pc4Var, ak8 ak8Var) {
        return ry3.a(jsonReader, pc4Var, f, ak8Var, false);
    }

    public static List b(JsonReader jsonReader, pc4 pc4Var, ak8 ak8Var) {
        return ry3.a(jsonReader, pc4Var, 1.0f, ak8Var, false);
    }

    public static fi c(JsonReader jsonReader, pc4 pc4Var) {
        return new fi(b(jsonReader, pc4Var, gv0.a));
    }

    public static pi d(JsonReader jsonReader, pc4 pc4Var) {
        return new pi(b(jsonReader, pc4Var, vo1.a));
    }

    public static gi e(JsonReader jsonReader, pc4 pc4Var) {
        return f(jsonReader, pc4Var, true);
    }

    public static gi f(JsonReader jsonReader, pc4 pc4Var, boolean z) {
        float f;
        if (z) {
            f = zi8.e();
        } else {
            f = 1.0f;
        }
        return new gi(a(jsonReader, f, pc4Var, rn2.a));
    }

    public static hi g(JsonReader jsonReader, pc4 pc4Var, int i) {
        return new hi(b(jsonReader, pc4Var, new fz2(i)));
    }

    public static ii h(JsonReader jsonReader, pc4 pc4Var) {
        return new ii(b(jsonReader, pc4Var, up3.a));
    }

    public static li i(JsonReader jsonReader, pc4 pc4Var) {
        return new li(ry3.a(jsonReader, pc4Var, zi8.e(), uz5.a, true));
    }

    public static mi j(JsonReader jsonReader, pc4 pc4Var) {
        return new mi(b(jsonReader, pc4Var, or6.a));
    }

    public static ni k(JsonReader jsonReader, pc4 pc4Var) {
        return new ni(a(jsonReader, zi8.e(), pc4Var, h67.a));
    }
}
