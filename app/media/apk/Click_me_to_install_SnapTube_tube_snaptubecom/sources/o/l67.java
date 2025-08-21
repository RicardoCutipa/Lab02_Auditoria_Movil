package o;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;
/* loaded from: classes.dex */
public abstract class l67 {
    public static final JsonReader.a a = JsonReader.a.a(nm.a, "hd", "it");

    public static k67 a(JsonReader jsonReader, pc4 pc4Var) {
        ArrayList arrayList = new ArrayList();
        String str = null;
        boolean z = false;
        while (jsonReader.g()) {
            int w = jsonReader.w(a);
            if (w != 0) {
                if (w != 1) {
                    if (w != 2) {
                        jsonReader.y();
                    } else {
                        jsonReader.b();
                        while (jsonReader.g()) {
                            i41 a2 = j41.a(jsonReader, pc4Var);
                            if (a2 != null) {
                                arrayList.add(a2);
                            }
                        }
                        jsonReader.d();
                    }
                } else {
                    z = jsonReader.k();
                }
            } else {
                str = jsonReader.r();
            }
        }
        return new k67(str, arrayList, z);
    }
}
