package com.bytedance.adsdk.NP.oA;

import android.util.JsonReader;
import java.io.IOException;
import o.nm;
/* loaded from: classes.dex */
class uZU {
    public static com.bytedance.adsdk.NP.lc.NP.PS EW(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif) throws IOException {
        String str = null;
        com.bytedance.adsdk.NP.lc.EW.dZO dzo = null;
        int i = 0;
        boolean z = false;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            char c = 65535;
            switch (nextName.hashCode()) {
                case 3324:
                    if (nextName.equals("hd")) {
                        c = 0;
                        break;
                    }
                    break;
                case 3432:
                    if (nextName.equals("ks")) {
                        c = 1;
                        break;
                    }
                    break;
                case 3519:
                    if (nextName.equals(nm.a)) {
                        c = 2;
                        break;
                    }
                    break;
                case 104415:
                    if (nextName.equals("ind")) {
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
                    dzo = Zd.oA(jsonReader, oif);
                    break;
                case 2:
                    str = jsonReader.nextString();
                    break;
                case 3:
                    i = jsonReader.nextInt();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.NP.lc.NP.PS(str, i, dzo, z);
    }
}
