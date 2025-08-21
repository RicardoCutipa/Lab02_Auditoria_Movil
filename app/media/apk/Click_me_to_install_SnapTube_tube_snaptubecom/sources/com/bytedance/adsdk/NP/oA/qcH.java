package com.bytedance.adsdk.NP.oA;

import android.util.JsonReader;
import com.bytedance.adsdk.NP.lc.NP.UtC;
import com.mbridge.msdk.foundation.same.report.o;
import com.snaptube.player_guide.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import o.nm;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class qcH {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static com.bytedance.adsdk.NP.lc.NP.UtC EW(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif) throws IOException {
        com.bytedance.adsdk.NP.lc.EW.Zd zd;
        char c;
        String str;
        char c2;
        ArrayList arrayList = new ArrayList();
        String str2 = null;
        com.bytedance.adsdk.NP.lc.EW.NP np = null;
        com.bytedance.adsdk.NP.lc.EW.EW ew = null;
        com.bytedance.adsdk.NP.lc.EW.NP np2 = null;
        UtC.EW ew2 = null;
        UtC.NP np3 = null;
        float f = 0.0f;
        boolean z = false;
        com.bytedance.adsdk.NP.lc.EW.Zd zd2 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName.hashCode()) {
                case 99:
                    if (nextName.equals(c.a)) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 100:
                    if (nextName.equals("d")) {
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
                case 119:
                    if (nextName.equals("w")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 3324:
                    if (nextName.equals("hd")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 3447:
                    if (nextName.equals("lc")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 3454:
                    if (nextName.equals("lj")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 3487:
                    if (nextName.equals("ml")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 3519:
                    if (nextName.equals(nm.a)) {
                        c = '\b';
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
                    ew = Zd.oIF(jsonReader, oif);
                    continue;
                case 1:
                    str = str2;
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        com.bytedance.adsdk.NP.lc.EW.NP np4 = null;
                        String str3 = null;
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
                                str3 = jsonReader.nextString();
                            }
                        }
                        jsonReader.endObject();
                        str3.hashCode();
                        switch (str3.hashCode()) {
                            case 100:
                                if (str3.equals("d")) {
                                    c2 = 0;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 103:
                                if (str3.equals("g")) {
                                    c2 = 1;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 111:
                                if (str3.equals(o.a)) {
                                    c2 = 2;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            default:
                                c2 = 65535;
                                break;
                        }
                        switch (c2) {
                            case 0:
                            case 1:
                                oif.EW(true);
                                arrayList.add(np4);
                                break;
                            case 2:
                                np = np4;
                                break;
                        }
                    }
                    jsonReader.endArray();
                    if (arrayList.size() == 1) {
                        arrayList.add(arrayList.get(0));
                        break;
                    }
                    break;
                case 2:
                    zd2 = Zd.NP(jsonReader, oif);
                    continue;
                case 3:
                    np2 = Zd.EW(jsonReader, oif);
                    continue;
                case 4:
                    z = jsonReader.nextBoolean();
                    continue;
                case 5:
                    str = str2;
                    ew2 = UtC.EW.values()[jsonReader.nextInt() - 1];
                    break;
                case 6:
                    str = str2;
                    np3 = UtC.NP.values()[jsonReader.nextInt() - 1];
                    break;
                case 7:
                    str = str2;
                    f = (float) jsonReader.nextDouble();
                    break;
                case '\b':
                    str2 = jsonReader.nextString();
                    continue;
                default:
                    jsonReader.skipValue();
                    str = str2;
                    break;
            }
            str2 = str;
        }
        String str4 = str2;
        if (zd2 == null) {
            zd = new com.bytedance.adsdk.NP.lc.EW.Zd(Collections.singletonList(new com.bytedance.adsdk.NP.oIF.EW(100)));
        } else {
            zd = zd2;
        }
        return new com.bytedance.adsdk.NP.lc.NP.UtC(str4, np, arrayList, ew, zd, np2, ew2, np3, f, z);
    }
}
