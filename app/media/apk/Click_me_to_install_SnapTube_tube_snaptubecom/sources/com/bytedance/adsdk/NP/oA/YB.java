package com.bytedance.adsdk.NP.oA;

import android.util.JsonReader;
import java.io.IOException;
import o.nm;
/* loaded from: classes.dex */
public class YB {
    private com.bytedance.adsdk.NP.lc.EW.EW EW;
    private com.bytedance.adsdk.NP.lc.EW.NP NP;
    private com.bytedance.adsdk.NP.lc.EW.NP Zd;
    private com.bytedance.adsdk.NP.lc.EW.NP lc;
    private com.bytedance.adsdk.NP.lc.EW.NP oA;

    private void NP(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif) throws IOException {
        jsonReader.beginObject();
        String str = "";
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (!nextName.equals("v")) {
                if (!nextName.equals(nm.a)) {
                    jsonReader.skipValue();
                } else {
                    str = jsonReader.nextString();
                }
            } else {
                str.hashCode();
                char c = 65535;
                switch (str.hashCode()) {
                    case 353103893:
                        if (str.equals("Distance")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 397447147:
                        if (str.equals("Opacity")) {
                            c = 1;
                            break;
                        }
                        break;
                    case 1041377119:
                        if (str.equals("Direction")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 1379387491:
                        if (str.equals("Shadow Color")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 1383710113:
                        if (str.equals("Softness")) {
                            c = 4;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        this.Zd = Zd.EW(jsonReader, oif);
                        continue;
                    case 1:
                        this.NP = Zd.EW(jsonReader, oif, false);
                        continue;
                    case 2:
                        this.lc = Zd.EW(jsonReader, oif, false);
                        continue;
                    case 3:
                        this.EW = Zd.oIF(jsonReader, oif);
                        continue;
                    case 4:
                        this.oA = Zd.EW(jsonReader, oif);
                        continue;
                    default:
                        jsonReader.skipValue();
                        continue;
                }
            }
        }
        jsonReader.endObject();
    }

    public AJB EW(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif) throws IOException {
        com.bytedance.adsdk.NP.lc.EW.NP np;
        com.bytedance.adsdk.NP.lc.EW.NP np2;
        com.bytedance.adsdk.NP.lc.EW.NP np3;
        com.bytedance.adsdk.NP.lc.EW.NP np4;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (!nextName.equals("ef")) {
                jsonReader.skipValue();
            } else {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    NP(jsonReader, oif);
                }
                jsonReader.endArray();
            }
        }
        com.bytedance.adsdk.NP.lc.EW.EW ew = this.EW;
        if (ew != null && (np = this.NP) != null && (np2 = this.lc) != null && (np3 = this.Zd) != null && (np4 = this.oA) != null) {
            return new AJB(ew, np, np2, np3, np4);
        }
        return null;
    }
}
