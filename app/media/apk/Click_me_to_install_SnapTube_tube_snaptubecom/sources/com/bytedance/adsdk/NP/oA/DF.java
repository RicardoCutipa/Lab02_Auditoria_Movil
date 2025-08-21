package com.bytedance.adsdk.NP.oA;

import android.graphics.PointF;
import android.util.JsonReader;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import o.nm;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class DF {
    public static com.bytedance.adsdk.NP.lc.NP.YB EW(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif) throws IOException {
        String str = null;
        com.bytedance.adsdk.NP.lc.EW.dms<PointF, PointF> dmsVar = null;
        com.bytedance.adsdk.NP.lc.EW.bTk btk = null;
        com.bytedance.adsdk.NP.lc.EW.NP np = null;
        boolean z = false;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            char c = 65535;
            switch (nextName.hashCode()) {
                case 112:
                    if (nextName.equals(TtmlNode.TAG_P)) {
                        c = 0;
                        break;
                    }
                    break;
                case 114:
                    if (nextName.equals(CampaignEx.JSON_KEY_AD_R)) {
                        c = 1;
                        break;
                    }
                    break;
                case 115:
                    if (nextName.equals("s")) {
                        c = 2;
                        break;
                    }
                    break;
                case 3324:
                    if (nextName.equals("hd")) {
                        c = 3;
                        break;
                    }
                    break;
                case 3519:
                    if (nextName.equals(nm.a)) {
                        c = 4;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    dmsVar = EW.NP(jsonReader, oif);
                    break;
                case 1:
                    np = Zd.EW(jsonReader, oif);
                    break;
                case 2:
                    btk = Zd.lc(jsonReader, oif);
                    break;
                case 3:
                    z = jsonReader.nextBoolean();
                    break;
                case 4:
                    str = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.NP.lc.NP.YB(str, dmsVar, btk, np, z);
    }
}
