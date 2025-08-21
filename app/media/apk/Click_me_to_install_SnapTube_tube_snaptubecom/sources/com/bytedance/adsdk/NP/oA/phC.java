package com.bytedance.adsdk.NP.oA;

import android.util.JsonReader;
import android.util.JsonToken;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
class phC {
    public static <T> List<com.bytedance.adsdk.NP.oIF.EW<T>> EW(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif, float f, pi<T> piVar, boolean z) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.STRING) {
            oif.EW("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (!nextName.equals(CampaignEx.JSON_KEY_AD_K)) {
                jsonReader.skipValue();
            } else if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
                jsonReader.beginArray();
                if (jsonReader.peek() == JsonToken.NUMBER) {
                    arrayList.add(fg.EW(jsonReader, oif, f, piVar, false, z));
                } else {
                    while (jsonReader.hasNext()) {
                        arrayList.add(fg.EW(jsonReader, oif, f, piVar, true, z));
                    }
                }
                jsonReader.endArray();
            } else {
                arrayList.add(fg.EW(jsonReader, oif, f, piVar, false, z));
            }
        }
        jsonReader.endObject();
        EW(arrayList);
        return arrayList;
    }

    public static <T> void EW(List<? extends com.bytedance.adsdk.NP.oIF.EW<T>> list) {
        int i;
        T t;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            com.bytedance.adsdk.NP.oIF.EW<T> ew = list.get(i2);
            i2++;
            com.bytedance.adsdk.NP.oIF.EW<T> ew2 = list.get(i2);
            ew.oIF = Float.valueOf(ew2.bTk);
            if (ew.NP == null && (t = ew2.EW) != null) {
                ew.NP = t;
                if (ew instanceof com.bytedance.adsdk.NP.EW.NP.seu) {
                    ((com.bytedance.adsdk.NP.EW.NP.seu) ew).EW();
                }
            }
        }
        com.bytedance.adsdk.NP.oIF.EW<T> ew3 = list.get(i);
        if ((ew3.EW == null || ew3.NP == null) && list.size() > 1) {
            list.remove(ew3);
        }
    }
}
