package com.bytedance.adsdk.NP.oA;

import android.util.JsonReader;
import com.bytedance.adsdk.NP.lc.NP.du;
import com.mbridge.msdk.foundation.same.report.o;
import java.io.IOException;
import o.nm;
/* loaded from: classes.dex */
class kso {
    public static com.bytedance.adsdk.NP.lc.NP.du EW(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif) throws IOException {
        String str = null;
        du.EW ew = null;
        com.bytedance.adsdk.NP.lc.EW.NP np = null;
        com.bytedance.adsdk.NP.lc.EW.NP np2 = null;
        com.bytedance.adsdk.NP.lc.EW.NP np3 = null;
        boolean z = false;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            char c = 65535;
            switch (nextName.hashCode()) {
                case 101:
                    if (nextName.equals("e")) {
                        c = 0;
                        break;
                    }
                    break;
                case 109:
                    if (nextName.equals("m")) {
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
                case 115:
                    if (nextName.equals("s")) {
                        c = 3;
                        break;
                    }
                    break;
                case 3324:
                    if (nextName.equals("hd")) {
                        c = 4;
                        break;
                    }
                    break;
                case 3519:
                    if (nextName.equals(nm.a)) {
                        c = 5;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    np2 = Zd.EW(jsonReader, oif, false);
                    break;
                case 1:
                    ew = du.EW.EW(jsonReader.nextInt());
                    break;
                case 2:
                    np3 = Zd.EW(jsonReader, oif, false);
                    break;
                case 3:
                    np = Zd.EW(jsonReader, oif, false);
                    break;
                case 4:
                    z = jsonReader.nextBoolean();
                    break;
                case 5:
                    str = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.NP.lc.NP.du(str, ew, np, np2, np3, z);
    }
}
