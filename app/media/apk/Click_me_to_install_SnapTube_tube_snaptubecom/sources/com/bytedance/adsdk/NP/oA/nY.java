package com.bytedance.adsdk.NP.oA;

import android.graphics.PointF;
import android.util.JsonReader;
import com.bytedance.adsdk.NP.lc.NP.AJB;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import o.nm;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class nY {
    public static com.bytedance.adsdk.NP.lc.NP.AJB EW(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif, int i) throws IOException {
        boolean z;
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        String str = null;
        AJB.EW ew = null;
        com.bytedance.adsdk.NP.lc.EW.NP np = null;
        com.bytedance.adsdk.NP.lc.EW.dms<PointF, PointF> dmsVar = null;
        com.bytedance.adsdk.NP.lc.EW.NP np2 = null;
        com.bytedance.adsdk.NP.lc.EW.NP np3 = null;
        com.bytedance.adsdk.NP.lc.EW.NP np4 = null;
        com.bytedance.adsdk.NP.lc.EW.NP np5 = null;
        com.bytedance.adsdk.NP.lc.EW.NP np6 = null;
        boolean z3 = false;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            char c = 65535;
            switch (nextName.hashCode()) {
                case 100:
                    if (nextName.equals("d")) {
                        c = 0;
                        break;
                    }
                    break;
                case 112:
                    if (nextName.equals(TtmlNode.TAG_P)) {
                        c = 1;
                        break;
                    }
                    break;
                case 114:
                    if (nextName.equals(CampaignEx.JSON_KEY_AD_R)) {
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
                case 3369:
                    if (nextName.equals("ir")) {
                        c = 4;
                        break;
                    }
                    break;
                case 3370:
                    if (nextName.equals("is")) {
                        c = 5;
                        break;
                    }
                    break;
                case 3519:
                    if (nextName.equals(nm.a)) {
                        c = 6;
                        break;
                    }
                    break;
                case 3555:
                    if (nextName.equals("or")) {
                        c = 7;
                        break;
                    }
                    break;
                case 3556:
                    if (nextName.equals("os")) {
                        c = '\b';
                        break;
                    }
                    break;
                case 3588:
                    if (nextName.equals("pt")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 3686:
                    if (nextName.equals("sy")) {
                        c = '\n';
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    if (jsonReader.nextInt() == 3) {
                        z2 = true;
                        break;
                    } else {
                        z2 = false;
                        break;
                    }
                case 1:
                    dmsVar = EW.NP(jsonReader, oif);
                    break;
                case 2:
                    np2 = Zd.EW(jsonReader, oif, false);
                    break;
                case 3:
                    z3 = jsonReader.nextBoolean();
                    break;
                case 4:
                    np3 = Zd.EW(jsonReader, oif);
                    break;
                case 5:
                    np5 = Zd.EW(jsonReader, oif, false);
                    break;
                case 6:
                    str = jsonReader.nextString();
                    break;
                case 7:
                    np4 = Zd.EW(jsonReader, oif);
                    break;
                case '\b':
                    np6 = Zd.EW(jsonReader, oif, false);
                    break;
                case '\t':
                    np = Zd.EW(jsonReader, oif, false);
                    break;
                case '\n':
                    ew = AJB.EW.EW(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.NP.lc.NP.AJB(str, ew, np, dmsVar, np2, np3, np4, np5, np6, z3, z2);
    }
}
