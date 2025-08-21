package com.bytedance.adsdk.NP.oA;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ads.mraid.SnapAdConstants;
import java.io.IOException;
import java.util.ArrayList;
/* loaded from: classes.dex */
public class EW {
    public static com.bytedance.adsdk.NP.lc.EW.oA EW(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                arrayList.add(PVN.EW(jsonReader, oif));
            }
            jsonReader.endArray();
            phC.EW(arrayList);
        } else {
            arrayList.add(new com.bytedance.adsdk.NP.oIF.EW(du.NP(jsonReader, com.bytedance.adsdk.NP.bTk.bTk.EW())));
        }
        return new com.bytedance.adsdk.NP.lc.EW.oA(arrayList);
    }

    public static com.bytedance.adsdk.NP.lc.EW.dms<PointF, PointF> NP(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif) throws IOException {
        jsonReader.beginObject();
        com.bytedance.adsdk.NP.lc.EW.oA oAVar = null;
        com.bytedance.adsdk.NP.lc.EW.NP np = null;
        com.bytedance.adsdk.NP.lc.EW.NP np2 = null;
        boolean z = false;
        while (jsonReader.peek() != JsonToken.END_OBJECT) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            char c = 65535;
            switch (nextName.hashCode()) {
                case 107:
                    if (nextName.equals(CampaignEx.JSON_KEY_AD_K)) {
                        c = 0;
                        break;
                    }
                    break;
                case 120:
                    if (nextName.equals(SnapAdConstants.KEY_X)) {
                        c = 1;
                        break;
                    }
                    break;
                case 121:
                    if (nextName.equals(SnapAdConstants.KEY_Y)) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    oAVar = EW(jsonReader, oif);
                    continue;
                case 1:
                    if (jsonReader.peek() == JsonToken.STRING) {
                        z = true;
                        break;
                    } else {
                        np = Zd.EW(jsonReader, oif);
                        continue;
                    }
                case 2:
                    if (jsonReader.peek() == JsonToken.STRING) {
                        z = true;
                        break;
                    } else {
                        np2 = Zd.EW(jsonReader, oif);
                        continue;
                    }
            }
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        if (z) {
            oif.EW("Lottie doesn't support expressions.");
        }
        if (oAVar != null) {
            return oAVar;
        }
        return new com.bytedance.adsdk.NP.lc.EW.seu(np, np2);
    }
}
