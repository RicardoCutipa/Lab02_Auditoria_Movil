package com.bytedance.adsdk.NP.oA;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
/* loaded from: classes.dex */
public class lc {
    public static com.bytedance.adsdk.NP.lc.EW.ypP EW(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif) throws IOException {
        boolean z = jsonReader.peek() == JsonToken.BEGIN_OBJECT;
        if (z) {
            jsonReader.beginObject();
        }
        com.bytedance.adsdk.NP.lc.EW.NP np = null;
        com.bytedance.adsdk.NP.lc.EW.oA oAVar = null;
        com.bytedance.adsdk.NP.lc.EW.dms<PointF, PointF> dmsVar = null;
        com.bytedance.adsdk.NP.lc.EW.oIF oif2 = null;
        com.bytedance.adsdk.NP.lc.EW.NP np2 = null;
        com.bytedance.adsdk.NP.lc.EW.NP np3 = null;
        com.bytedance.adsdk.NP.lc.EW.Zd zd = null;
        com.bytedance.adsdk.NP.lc.EW.NP np4 = null;
        com.bytedance.adsdk.NP.lc.EW.NP np5 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            char c = 65535;
            switch (nextName.hashCode()) {
                case 97:
                    if (nextName.equals("a")) {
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
                case 112:
                    if (nextName.equals(TtmlNode.TAG_P)) {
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
                case 115:
                    if (nextName.equals("s")) {
                        c = 4;
                        break;
                    }
                    break;
                case 3242:
                    if (nextName.equals("eo")) {
                        c = 5;
                        break;
                    }
                    break;
                case 3656:
                    if (nextName.equals("rz")) {
                        c = 6;
                        break;
                    }
                    break;
                case 3662:
                    if (nextName.equals("sa")) {
                        c = 7;
                        break;
                    }
                    break;
                case 3672:
                    if (nextName.equals("sk")) {
                        c = '\b';
                        break;
                    }
                    break;
                case 3676:
                    if (nextName.equals("so")) {
                        c = '\t';
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String nextName2 = jsonReader.nextName();
                        nextName2.hashCode();
                        if (!nextName2.equals(CampaignEx.JSON_KEY_AD_K)) {
                            jsonReader.skipValue();
                        } else {
                            oAVar = EW.EW(jsonReader, oif);
                        }
                    }
                    jsonReader.endObject();
                    continue;
                case 1:
                    zd = Zd.NP(jsonReader, oif);
                    continue;
                case 2:
                    dmsVar = EW.NP(jsonReader, oif);
                    continue;
                case 3:
                    break;
                case 4:
                    oif2 = Zd.Zd(jsonReader, oif);
                    continue;
                case 5:
                    np5 = Zd.EW(jsonReader, oif, false);
                    continue;
                case 6:
                    oif.EW("Lottie doesn't support 3D layers.");
                    break;
                case 7:
                    np3 = Zd.EW(jsonReader, oif, false);
                    continue;
                case '\b':
                    np2 = Zd.EW(jsonReader, oif, false);
                    continue;
                case '\t':
                    np4 = Zd.EW(jsonReader, oif, false);
                    continue;
                default:
                    jsonReader.skipValue();
                    continue;
            }
            com.bytedance.adsdk.NP.lc.EW.NP EW = Zd.EW(jsonReader, oif, false);
            if (EW.lc().isEmpty()) {
                EW.lc().add(new com.bytedance.adsdk.NP.oIF.EW(oif, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(oif.oIF())));
            } else if (((com.bytedance.adsdk.NP.oIF.EW) EW.lc().get(0)).EW == 0) {
                EW.lc().set(0, new com.bytedance.adsdk.NP.oIF.EW(oif, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(oif.oIF())));
            }
            np = EW;
        }
        if (z) {
            jsonReader.endObject();
        }
        com.bytedance.adsdk.NP.lc.EW.oA oAVar2 = EW(oAVar) ? null : oAVar;
        if (EW(dmsVar)) {
            dmsVar = null;
        }
        return new com.bytedance.adsdk.NP.lc.EW.ypP(oAVar2, dmsVar, EW(oif2) ? null : oif2, EW(np) ? null : np, zd, np4, np5, NP(np2) ? null : np2, lc(np3) ? null : np3);
    }

    private static boolean NP(com.bytedance.adsdk.NP.lc.EW.NP np) {
        if (np != null) {
            if (!np.NP() || ((Float) ((com.bytedance.adsdk.NP.oIF.EW) np.lc().get(0)).EW).floatValue() != 0.0f) {
                return false;
            }
            return true;
        }
        return true;
    }

    private static boolean lc(com.bytedance.adsdk.NP.lc.EW.NP np) {
        if (np != null) {
            if (!np.NP() || ((Float) ((com.bytedance.adsdk.NP.oIF.EW) np.lc().get(0)).EW).floatValue() != 0.0f) {
                return false;
            }
            return true;
        }
        return true;
    }

    private static boolean EW(com.bytedance.adsdk.NP.lc.EW.oA oAVar) {
        if (oAVar != null) {
            return oAVar.NP() && oAVar.lc().get(0).EW.equals(0.0f, 0.0f);
        }
        return true;
    }

    private static boolean EW(com.bytedance.adsdk.NP.lc.EW.dms<PointF, PointF> dmsVar) {
        if (dmsVar != null) {
            return !(dmsVar instanceof com.bytedance.adsdk.NP.lc.EW.seu) && dmsVar.NP() && dmsVar.lc().get(0).EW.equals(0.0f, 0.0f);
        }
        return true;
    }

    private static boolean EW(com.bytedance.adsdk.NP.lc.EW.NP np) {
        if (np != null) {
            return np.NP() && ((Float) ((com.bytedance.adsdk.NP.oIF.EW) np.lc().get(0)).EW).floatValue() == 0.0f;
        }
        return true;
    }

    private static boolean EW(com.bytedance.adsdk.NP.lc.EW.oIF oif) {
        if (oif != null) {
            return oif.NP() && ((com.bytedance.adsdk.NP.oIF.lc) ((com.bytedance.adsdk.NP.oIF.EW) oif.lc().get(0)).EW).NP(1.0f, 1.0f);
        }
        return true;
    }
}
