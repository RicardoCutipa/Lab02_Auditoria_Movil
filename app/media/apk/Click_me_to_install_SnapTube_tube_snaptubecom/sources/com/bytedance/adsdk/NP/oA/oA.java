package com.bytedance.adsdk.NP.oA;

import android.util.JsonReader;
import java.io.IOException;
/* loaded from: classes.dex */
class oA {
    public static com.bytedance.adsdk.NP.lc.NP.EW EW(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif) throws IOException {
        com.bytedance.adsdk.NP.lc.NP.EW ew = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (!nextName.equals("ef")) {
                jsonReader.skipValue();
            } else {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    com.bytedance.adsdk.NP.lc.NP.EW NP = NP(jsonReader, oif);
                    if (NP != null) {
                        ew = NP;
                    }
                }
                jsonReader.endArray();
            }
        }
        return ew;
    }

    private static com.bytedance.adsdk.NP.lc.NP.EW NP(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif) throws IOException {
        jsonReader.beginObject();
        com.bytedance.adsdk.NP.lc.NP.EW ew = null;
        while (true) {
            boolean z = false;
            while (jsonReader.hasNext()) {
                String nextName = jsonReader.nextName();
                nextName.hashCode();
                if (!nextName.equals("v")) {
                    if (!nextName.equals("ty")) {
                        jsonReader.skipValue();
                    } else if (jsonReader.nextInt() == 0) {
                        z = true;
                    }
                } else if (z) {
                    ew = new com.bytedance.adsdk.NP.lc.NP.EW(Zd.EW(jsonReader, oif));
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            return ew;
        }
    }
}
