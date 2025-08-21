package com.bytedance.adsdk.NP.oA;

import android.util.JsonReader;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import o.nm;
/* loaded from: classes.dex */
public class xW {
    public static com.bytedance.adsdk.NP.lc.NP.dms EW(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif) throws IOException {
        String str = null;
        com.bytedance.adsdk.NP.lc.EW.NP np = null;
        boolean z = false;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            char c = 65535;
            switch (nextName.hashCode()) {
                case 114:
                    if (nextName.equals(CampaignEx.JSON_KEY_AD_R)) {
                        c = 0;
                        break;
                    }
                    break;
                case 3324:
                    if (nextName.equals("hd")) {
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
            }
            switch (c) {
                case 0:
                    np = Zd.EW(jsonReader, oif, true);
                    break;
                case 1:
                    z = jsonReader.nextBoolean();
                    break;
                case 2:
                    str = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        if (z) {
            return null;
        }
        return new com.bytedance.adsdk.NP.lc.NP.dms(str, np);
    }
}
