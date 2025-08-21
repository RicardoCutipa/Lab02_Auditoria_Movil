package o;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public class h67 implements ak8 {
    public static final h67 a = new h67();
    public static final JsonReader.a b = JsonReader.a.a(com.snaptube.player_guide.c.a, "v", "i", com.mbridge.msdk.foundation.same.report.o.a);

    @Override // o.ak8
    /* renamed from: b */
    public g67 a(JsonReader jsonReader, float f) {
        if (jsonReader.u() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.b();
        }
        jsonReader.c();
        List list = null;
        List list2 = null;
        List list3 = null;
        boolean z = false;
        while (jsonReader.g()) {
            int w = jsonReader.w(b);
            if (w != 0) {
                if (w != 1) {
                    if (w != 2) {
                        if (w != 3) {
                            jsonReader.x();
                            jsonReader.y();
                        } else {
                            list3 = ow3.f(jsonReader, f);
                        }
                    } else {
                        list2 = ow3.f(jsonReader, f);
                    }
                } else {
                    list = ow3.f(jsonReader, f);
                }
            } else {
                z = jsonReader.k();
            }
        }
        jsonReader.f();
        if (jsonReader.u() == JsonReader.Token.END_ARRAY) {
            jsonReader.d();
        }
        if (list != null && list2 != null && list3 != null) {
            if (list.isEmpty()) {
                return new g67(new PointF(), false, Collections.emptyList());
            }
            int size = list.size();
            PointF pointF = (PointF) list.get(0);
            ArrayList arrayList = new ArrayList(size);
            for (int i = 1; i < size; i++) {
                PointF pointF2 = (PointF) list.get(i);
                int i2 = i - 1;
                arrayList.add(new t81(bu4.a((PointF) list.get(i2), (PointF) list3.get(i2)), bu4.a(pointF2, (PointF) list2.get(i)), pointF2));
            }
            if (z) {
                PointF pointF3 = (PointF) list.get(0);
                int i3 = size - 1;
                arrayList.add(new t81(bu4.a((PointF) list.get(i3), (PointF) list3.get(i3)), bu4.a(pointF3, (PointF) list2.get(0)), pointF3));
            }
            return new g67(pointF, z, arrayList);
        }
        throw new IllegalArgumentException("Shape data was missing information.");
    }
}
