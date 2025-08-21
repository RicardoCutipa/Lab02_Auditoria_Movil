package com.bytedance.adsdk.NP.oA;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import com.mbridge.msdk.foundation.same.report.o;
import com.snaptube.player_guide.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public class jio implements pi<com.bytedance.adsdk.NP.lc.NP.Wd> {
    public static final jio EW = new jio();

    private jio() {
    }

    @Override // com.bytedance.adsdk.NP.oA.pi
    /* renamed from: EW */
    public com.bytedance.adsdk.NP.lc.NP.Wd NP(JsonReader jsonReader, float f) throws IOException {
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
        }
        jsonReader.beginObject();
        List<PointF> list = null;
        List<PointF> list2 = null;
        List<PointF> list3 = null;
        boolean z = false;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            char c = 65535;
            switch (nextName.hashCode()) {
                case 99:
                    if (nextName.equals(c.a)) {
                        c = 0;
                        break;
                    }
                    break;
                case 105:
                    if (nextName.equals("i")) {
                        c = 1;
                        break;
                    }
                    break;
                case 111:
                    if (nextName.equals(o.a)) {
                        c = 2;
                        break;
                    }
                    break;
                case 118:
                    if (nextName.equals("v")) {
                        c = 3;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    z = jsonReader.nextBoolean();
                    break;
                case 1:
                    list2 = du.EW(jsonReader, f);
                    break;
                case 2:
                    list3 = du.EW(jsonReader, f);
                    break;
                case 3:
                    list = du.EW(jsonReader, f);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (jsonReader.peek() == JsonToken.END_ARRAY) {
            jsonReader.endArray();
        }
        if (list != null && list2 != null && list3 != null) {
            if (list.isEmpty()) {
                return new com.bytedance.adsdk.NP.lc.NP.Wd(new PointF(), false, Collections.emptyList());
            }
            int size = list.size();
            PointF pointF = list.get(0);
            ArrayList arrayList = new ArrayList(size);
            for (int i = 1; i < size; i++) {
                PointF pointF2 = list.get(i);
                int i2 = i - 1;
                arrayList.add(new com.bytedance.adsdk.NP.lc.EW(com.bytedance.adsdk.NP.bTk.oA.EW(list.get(i2), list3.get(i2)), com.bytedance.adsdk.NP.bTk.oA.EW(pointF2, list2.get(i)), pointF2));
            }
            if (z) {
                PointF pointF3 = list.get(0);
                int i3 = size - 1;
                arrayList.add(new com.bytedance.adsdk.NP.lc.EW(com.bytedance.adsdk.NP.bTk.oA.EW(list.get(i3), list3.get(i3)), com.bytedance.adsdk.NP.bTk.oA.EW(pointF3, list2.get(0)), pointF3));
            }
            return new com.bytedance.adsdk.NP.lc.NP.Wd(pointF, z, arrayList);
        }
        throw new IllegalArgumentException("Shape data was missing information.");
    }
}
