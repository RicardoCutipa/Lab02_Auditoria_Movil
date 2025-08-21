package com.bytedance.adsdk.NP.oA;

import android.util.JsonReader;
import com.mbridge.msdk.foundation.same.report.o;
import com.snaptube.player_guide.c;
import java.io.IOException;
import o.nm;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class MP {
    public static com.bytedance.adsdk.NP.lc.NP.ypP EW(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif) throws IOException {
        String str = null;
        com.bytedance.adsdk.NP.lc.EW.NP np = null;
        com.bytedance.adsdk.NP.lc.EW.NP np2 = null;
        com.bytedance.adsdk.NP.lc.EW.ypP ypp = null;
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
                case 111:
                    if (nextName.equals(o.a)) {
                        c = 1;
                        break;
                    }
                    break;
                case 3324:
                    if (nextName.equals("hd")) {
                        c = 2;
                        break;
                    }
                    break;
                case 3519:
                    if (nextName.equals(nm.a)) {
                        c = 3;
                        break;
                    }
                    break;
                case 3710:
                    if (nextName.equals("tr")) {
                        c = 4;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    np = Zd.EW(jsonReader, oif, false);
                    break;
                case 1:
                    np2 = Zd.EW(jsonReader, oif, false);
                    break;
                case 2:
                    z = jsonReader.nextBoolean();
                    break;
                case 3:
                    str = jsonReader.nextString();
                    break;
                case 4:
                    ypp = lc.EW(jsonReader, oif);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.NP.lc.NP.ypP(str, np, np2, ypp, z);
    }
}
