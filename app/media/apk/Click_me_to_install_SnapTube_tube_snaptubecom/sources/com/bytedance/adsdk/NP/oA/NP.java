package com.bytedance.adsdk.NP.oA;

import android.util.JsonReader;
import java.io.IOException;
/* loaded from: classes.dex */
public class NP {
    public static com.bytedance.adsdk.NP.lc.EW.YB EW(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif) throws IOException {
        jsonReader.beginObject();
        com.bytedance.adsdk.NP.lc.EW.YB yb = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (!nextName.equals("a")) {
                jsonReader.skipValue();
            } else {
                yb = NP(jsonReader, oif);
            }
        }
        jsonReader.endObject();
        if (yb == null) {
            return new com.bytedance.adsdk.NP.lc.EW.YB(null, null, null, null);
        }
        return yb;
    }

    private static com.bytedance.adsdk.NP.lc.EW.YB NP(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif) throws IOException {
        jsonReader.beginObject();
        com.bytedance.adsdk.NP.lc.EW.EW ew = null;
        com.bytedance.adsdk.NP.lc.EW.EW ew2 = null;
        com.bytedance.adsdk.NP.lc.EW.NP np = null;
        com.bytedance.adsdk.NP.lc.EW.NP np2 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            char c = 65535;
            switch (nextName.hashCode()) {
                case 116:
                    if (nextName.equals("t")) {
                        c = 0;
                        break;
                    }
                    break;
                case 3261:
                    if (nextName.equals("fc")) {
                        c = 1;
                        break;
                    }
                    break;
                case 3664:
                    if (nextName.equals("sc")) {
                        c = 2;
                        break;
                    }
                    break;
                case 3684:
                    if (nextName.equals("sw")) {
                        c = 3;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    np2 = Zd.EW(jsonReader, oif);
                    break;
                case 1:
                    ew = Zd.oIF(jsonReader, oif);
                    break;
                case 2:
                    ew2 = Zd.oIF(jsonReader, oif);
                    break;
                case 3:
                    np = Zd.EW(jsonReader, oif);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new com.bytedance.adsdk.NP.lc.EW.YB(ew, ew2, np, np2);
    }
}
