package com.bytedance.adsdk.NP.oA;

import android.graphics.Path;
import android.util.JsonReader;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.snaptube.player_guide.c;
import java.io.IOException;
import java.util.Collections;
import o.nm;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class Uo {
    public static com.bytedance.adsdk.NP.lc.NP.Jjt EW(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif) throws IOException {
        Path.FillType fillType;
        com.bytedance.adsdk.NP.lc.EW.Zd zd = null;
        String str = null;
        com.bytedance.adsdk.NP.lc.EW.EW ew = null;
        int i = 1;
        boolean z = false;
        boolean z2 = false;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            char c = 65535;
            switch (nextName.hashCode()) {
                case -396065730:
                    if (nextName.equals("fillEnabled")) {
                        c = 0;
                        break;
                    }
                    break;
                case 99:
                    if (nextName.equals(c.a)) {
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
                case 114:
                    if (nextName.equals(CampaignEx.JSON_KEY_AD_R)) {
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
                    z = jsonReader.nextBoolean();
                    break;
                case 1:
                    ew = Zd.oIF(jsonReader, oif);
                    break;
                case 2:
                    zd = Zd.NP(jsonReader, oif);
                    break;
                case 3:
                    i = jsonReader.nextInt();
                    break;
                case 4:
                    z2 = jsonReader.nextBoolean();
                    break;
                case 5:
                    str = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        if (zd == null) {
            zd = new com.bytedance.adsdk.NP.lc.EW.Zd(Collections.singletonList(new com.bytedance.adsdk.NP.oIF.EW(100)));
        }
        com.bytedance.adsdk.NP.lc.EW.Zd zd2 = zd;
        if (i == 1) {
            fillType = Path.FillType.WINDING;
        } else {
            fillType = Path.FillType.EVEN_ODD;
        }
        return new com.bytedance.adsdk.NP.lc.NP.Jjt(str, z, fillType, ew, zd2, z2);
    }
}
