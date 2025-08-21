package com.bytedance.adsdk.NP.oA;

import android.graphics.Path;
import android.util.JsonReader;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.util.Collections;
import o.nm;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class Mw {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static com.bytedance.adsdk.NP.lc.NP.oA EW(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif) throws IOException {
        com.bytedance.adsdk.NP.lc.EW.Zd zd;
        char c;
        Path.FillType fillType;
        com.bytedance.adsdk.NP.lc.NP.oIF oif2;
        com.bytedance.adsdk.NP.lc.EW.Zd zd2 = null;
        Path.FillType fillType2 = Path.FillType.WINDING;
        String str = null;
        com.bytedance.adsdk.NP.lc.NP.oIF oif3 = null;
        com.bytedance.adsdk.NP.lc.EW.lc lcVar = null;
        com.bytedance.adsdk.NP.lc.EW.bTk btk = null;
        com.bytedance.adsdk.NP.lc.EW.bTk btk2 = null;
        boolean z = false;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName.hashCode()) {
                case 101:
                    if (nextName.equals("e")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 103:
                    if (nextName.equals("g")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 111:
                    if (nextName.equals(o.a)) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 114:
                    if (nextName.equals(CampaignEx.JSON_KEY_AD_R)) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 115:
                    if (nextName.equals("s")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 116:
                    if (nextName.equals("t")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 3324:
                    if (nextName.equals("hd")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 3519:
                    if (nextName.equals(nm.a)) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    btk2 = Zd.lc(jsonReader, oif);
                    break;
                case 1:
                    jsonReader.beginObject();
                    int i = -1;
                    while (jsonReader.hasNext()) {
                        String nextName2 = jsonReader.nextName();
                        nextName2.hashCode();
                        if (!nextName2.equals(CampaignEx.JSON_KEY_AD_K)) {
                            if (!nextName2.equals(TtmlNode.TAG_P)) {
                                jsonReader.skipValue();
                            } else {
                                i = jsonReader.nextInt();
                            }
                        } else {
                            lcVar = Zd.EW(jsonReader, oif, i);
                        }
                    }
                    jsonReader.endObject();
                    break;
                case 2:
                    zd2 = Zd.NP(jsonReader, oif);
                    break;
                case 3:
                    if (jsonReader.nextInt() == 1) {
                        fillType = Path.FillType.WINDING;
                    } else {
                        fillType = Path.FillType.EVEN_ODD;
                    }
                    fillType2 = fillType;
                    break;
                case 4:
                    btk = Zd.lc(jsonReader, oif);
                    break;
                case 5:
                    if (jsonReader.nextInt() == 1) {
                        oif2 = com.bytedance.adsdk.NP.lc.NP.oIF.LINEAR;
                    } else {
                        oif2 = com.bytedance.adsdk.NP.lc.NP.oIF.RADIAL;
                    }
                    oif3 = oif2;
                    break;
                case 6:
                    z = jsonReader.nextBoolean();
                    break;
                case 7:
                    str = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        if (zd2 == null) {
            zd = new com.bytedance.adsdk.NP.lc.EW.Zd(Collections.singletonList(new com.bytedance.adsdk.NP.oIF.EW(100)));
        } else {
            zd = zd2;
        }
        return new com.bytedance.adsdk.NP.lc.NP.oA(str, oif3, fillType2, lcVar, zd, btk, btk2, null, null, z);
    }
}
