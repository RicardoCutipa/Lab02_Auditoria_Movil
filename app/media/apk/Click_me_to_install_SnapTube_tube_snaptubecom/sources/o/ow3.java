package o;

import android.graphics.Color;
import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.snaptube.ads.mraid.SnapAdConstants;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public abstract class ow3 {
    public static final JsonReader.a a = JsonReader.a.a(SnapAdConstants.KEY_X, SnapAdConstants.KEY_Y);

    /* loaded from: classes.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[JsonReader.Token.values().length];
            a = iArr;
            try {
                iArr[JsonReader.Token.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[JsonReader.Token.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[JsonReader.Token.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static PointF a(JsonReader jsonReader, float f) {
        jsonReader.b();
        float l = (float) jsonReader.l();
        float l2 = (float) jsonReader.l();
        while (jsonReader.u() != JsonReader.Token.END_ARRAY) {
            jsonReader.y();
        }
        jsonReader.d();
        return new PointF(l * f, l2 * f);
    }

    public static PointF b(JsonReader jsonReader, float f) {
        float l = (float) jsonReader.l();
        float l2 = (float) jsonReader.l();
        while (jsonReader.g()) {
            jsonReader.y();
        }
        return new PointF(l * f, l2 * f);
    }

    public static PointF c(JsonReader jsonReader, float f) {
        jsonReader.c();
        float f2 = 0.0f;
        float f3 = 0.0f;
        while (jsonReader.g()) {
            int w = jsonReader.w(a);
            if (w != 0) {
                if (w != 1) {
                    jsonReader.x();
                    jsonReader.y();
                } else {
                    f3 = g(jsonReader);
                }
            } else {
                f2 = g(jsonReader);
            }
        }
        jsonReader.f();
        return new PointF(f2 * f, f3 * f);
    }

    public static int d(JsonReader jsonReader) {
        jsonReader.b();
        int l = (int) (jsonReader.l() * 255.0d);
        int l2 = (int) (jsonReader.l() * 255.0d);
        int l3 = (int) (jsonReader.l() * 255.0d);
        while (jsonReader.g()) {
            jsonReader.y();
        }
        jsonReader.d();
        return Color.argb(255, l, l2, l3);
    }

    public static PointF e(JsonReader jsonReader, float f) {
        int i = a.a[jsonReader.u().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return c(jsonReader, f);
                }
                throw new IllegalArgumentException("Unknown point starts with " + jsonReader.u());
            }
            return a(jsonReader, f);
        }
        return b(jsonReader, f);
    }

    public static List f(JsonReader jsonReader, float f) {
        ArrayList arrayList = new ArrayList();
        jsonReader.b();
        while (jsonReader.u() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.b();
            arrayList.add(e(jsonReader, f));
            jsonReader.d();
        }
        jsonReader.d();
        return arrayList;
    }

    public static float g(JsonReader jsonReader) {
        JsonReader.Token u = jsonReader.u();
        int i = a.a[u.ordinal()];
        if (i != 1) {
            if (i == 2) {
                jsonReader.b();
                float l = (float) jsonReader.l();
                while (jsonReader.g()) {
                    jsonReader.y();
                }
                jsonReader.d();
                return l;
            }
            throw new IllegalArgumentException("Unknown value for token of type " + u);
        }
        return (float) jsonReader.l();
    }
}
