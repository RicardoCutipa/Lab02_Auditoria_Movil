package com.bytedance.adsdk.NP.oA;

import android.util.JsonReader;
import com.bytedance.adsdk.NP.lc.NP.UtC;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import o.nm;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class PS {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static com.bytedance.adsdk.NP.lc.NP.bTk EW(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif) throws IOException {
        com.bytedance.adsdk.NP.lc.EW.Zd zd;
        char c;
        com.bytedance.adsdk.NP.lc.NP.oIF oif2;
        com.bytedance.adsdk.NP.lc.NP.oIF oif3;
        com.bytedance.adsdk.NP.lc.NP.oIF oif4;
        int i = 1;
        ArrayList arrayList = new ArrayList();
        String str = null;
        com.bytedance.adsdk.NP.lc.NP.oIF oif5 = null;
        com.bytedance.adsdk.NP.lc.EW.lc lcVar = null;
        com.bytedance.adsdk.NP.lc.EW.bTk btk = null;
        com.bytedance.adsdk.NP.lc.EW.bTk btk2 = null;
        com.bytedance.adsdk.NP.lc.EW.NP np = null;
        UtC.EW ew = null;
        UtC.NP np2 = null;
        float f = 0.0f;
        com.bytedance.adsdk.NP.lc.EW.NP np3 = null;
        boolean z = false;
        com.bytedance.adsdk.NP.lc.EW.Zd zd2 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName.hashCode()) {
                case 100:
                    if (nextName.equals("d")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 101:
                    if (nextName.equals("e")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 103:
                    if (nextName.equals("g")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 111:
                    if (nextName.equals(o.a)) {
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
                case 119:
                    if (nextName.equals("w")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 3324:
                    if (nextName.equals("hd")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 3447:
                    if (nextName.equals("lc")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case 3454:
                    if (nextName.equals("lj")) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case 3487:
                    if (nextName.equals("ml")) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case 3519:
                    if (nextName.equals(nm.a)) {
                        c = 11;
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
                    oif2 = oif5;
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        com.bytedance.adsdk.NP.lc.EW.NP np4 = null;
                        String str2 = null;
                        while (jsonReader.hasNext()) {
                            String nextName2 = jsonReader.nextName();
                            nextName2.hashCode();
                            if (!nextName2.equals("n")) {
                                if (!nextName2.equals("v")) {
                                    jsonReader.skipValue();
                                } else {
                                    np4 = Zd.EW(jsonReader, oif);
                                }
                            } else {
                                str2 = jsonReader.nextString();
                            }
                        }
                        jsonReader.endObject();
                        if (str2.equals(o.a)) {
                            np3 = np4;
                        } else if (str2.equals("d") || str2.equals("g")) {
                            oif.EW(true);
                            arrayList.add(np4);
                        }
                    }
                    jsonReader.endArray();
                    if (arrayList.size() == 1) {
                        arrayList.add(arrayList.get(0));
                        oif5 = oif2;
                        i = 1;
                        break;
                    }
                    oif5 = oif2;
                    i = 1;
                    break;
                case 1:
                    btk2 = Zd.lc(jsonReader, oif);
                    break;
                case 2:
                    oif3 = oif5;
                    jsonReader.beginObject();
                    int i2 = -1;
                    while (jsonReader.hasNext()) {
                        String nextName3 = jsonReader.nextName();
                        nextName3.hashCode();
                        if (!nextName3.equals(CampaignEx.JSON_KEY_AD_K)) {
                            if (!nextName3.equals(TtmlNode.TAG_P)) {
                                jsonReader.skipValue();
                            } else {
                                i2 = jsonReader.nextInt();
                            }
                        } else {
                            lcVar = Zd.EW(jsonReader, oif, i2);
                        }
                    }
                    jsonReader.endObject();
                    oif5 = oif3;
                    break;
                case 3:
                    zd2 = Zd.NP(jsonReader, oif);
                    break;
                case 4:
                    btk = Zd.lc(jsonReader, oif);
                    break;
                case 5:
                    if (jsonReader.nextInt() == i) {
                        oif4 = com.bytedance.adsdk.NP.lc.NP.oIF.LINEAR;
                    } else {
                        oif4 = com.bytedance.adsdk.NP.lc.NP.oIF.RADIAL;
                    }
                    oif5 = oif4;
                    break;
                case 6:
                    np = Zd.EW(jsonReader, oif);
                    break;
                case 7:
                    z = jsonReader.nextBoolean();
                    break;
                case '\b':
                    ew = UtC.EW.values()[jsonReader.nextInt() - i];
                    break;
                case '\t':
                    np2 = UtC.NP.values()[jsonReader.nextInt() - i];
                    break;
                case '\n':
                    oif3 = oif5;
                    f = (float) jsonReader.nextDouble();
                    oif5 = oif3;
                    break;
                case 11:
                    str = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    oif2 = oif5;
                    oif5 = oif2;
                    i = 1;
                    break;
            }
        }
        com.bytedance.adsdk.NP.lc.NP.oIF oif6 = oif5;
        if (zd2 == null) {
            zd = new com.bytedance.adsdk.NP.lc.EW.Zd(Collections.singletonList(new com.bytedance.adsdk.NP.oIF.EW(100)));
        } else {
            zd = zd2;
        }
        return new com.bytedance.adsdk.NP.lc.NP.bTk(str, oif6, lcVar, zd, btk, btk2, np, ew, np2, f, arrayList, np3, z);
    }
}
