package com.bytedance.adsdk.NP.oA;

import android.graphics.Color;
import android.graphics.Rect;
import android.util.JsonReader;
import com.bytedance.adsdk.NP.lc.lc.oA;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.b;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import o.nm;
/* loaded from: classes.dex */
public class rHn {

    /* renamed from: com.bytedance.adsdk.NP.oA.rHn$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] EW;

        static {
            int[] iArr = new int[oA.NP.values().length];
            EW = iArr;
            try {
                iArr[oA.NP.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                EW[oA.NP.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static com.bytedance.adsdk.NP.lc.lc.oA EW(com.bytedance.adsdk.NP.oIF oif) {
        Rect Zd = oif.Zd();
        return new com.bytedance.adsdk.NP.lc.lc.oA(Collections.emptyList(), oif, "__container", -1L, oA.EW.PRE_COMP, -1L, null, Collections.emptyList(), new com.bytedance.adsdk.NP.lc.EW.ypP(), 0, 0, 0, 0.0f, 0.0f, Zd.width(), Zd.height(), null, null, Collections.emptyList(), oA.NP.NONE, null, false, null, null);
    }

    public static com.bytedance.adsdk.NP.lc.lc.oA EW(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif) throws IOException {
        ArrayList arrayList;
        String str;
        int i = 2;
        int i2 = 1;
        oA.NP np = oA.NP.NONE;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        jsonReader.beginObject();
        long j = 0;
        boolean z = false;
        Float valueOf = Float.valueOf(0.0f);
        Float valueOf2 = Float.valueOf(1.0f);
        oA.NP np2 = np;
        String str2 = null;
        com.bytedance.adsdk.NP.lc.EW.ypP ypp = null;
        com.bytedance.adsdk.NP.lc.EW.AJB ajb = null;
        com.bytedance.adsdk.NP.lc.EW.YB yb = null;
        com.bytedance.adsdk.NP.lc.EW.NP np3 = null;
        com.bytedance.adsdk.NP.lc.NP.EW ew = null;
        AJB ajb2 = null;
        long j2 = -1;
        float f = 0.0f;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        float f2 = 1.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        boolean z2 = false;
        float f6 = 0.0f;
        oA.EW ew2 = null;
        String str3 = "UNSET";
        String str4 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            char c = 65535;
            switch (nextName.hashCode()) {
                case -995424086:
                    if (nextName.equals("parent")) {
                        c = 0;
                        break;
                    }
                    break;
                case -903568142:
                    if (nextName.equals("shapes")) {
                        c = 1;
                        break;
                    }
                    break;
                case 104:
                    if (nextName.equals(h.a)) {
                        c = 2;
                        break;
                    }
                    break;
                case 116:
                    if (nextName.equals("t")) {
                        c = 3;
                        break;
                    }
                    break;
                case 119:
                    if (nextName.equals("w")) {
                        c = 4;
                        break;
                    }
                    break;
                case 3177:
                    if (nextName.equals("cl")) {
                        c = 5;
                        break;
                    }
                    break;
                case 3233:
                    if (nextName.equals("ef")) {
                        c = 6;
                        break;
                    }
                    break;
                case 3324:
                    if (nextName.equals("hd")) {
                        c = 7;
                        break;
                    }
                    break;
                case 3367:
                    if (nextName.equals("ip")) {
                        c = '\b';
                        break;
                    }
                    break;
                case 3432:
                    if (nextName.equals("ks")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 3519:
                    if (nextName.equals(nm.a)) {
                        c = '\n';
                        break;
                    }
                    break;
                case 3553:
                    if (nextName.equals("op")) {
                        c = 11;
                        break;
                    }
                    break;
                case 3664:
                    if (nextName.equals("sc")) {
                        c = '\f';
                        break;
                    }
                    break;
                case 3669:
                    if (nextName.equals(b.JSON_KEY_SH)) {
                        c = '\r';
                        break;
                    }
                    break;
                case 3679:
                    if (nextName.equals("sr")) {
                        c = 14;
                        break;
                    }
                    break;
                case 3681:
                    if (nextName.equals("st")) {
                        c = 15;
                        break;
                    }
                    break;
                case 3684:
                    if (nextName.equals("sw")) {
                        c = 16;
                        break;
                    }
                    break;
                case 3705:
                    if (nextName.equals("tm")) {
                        c = 17;
                        break;
                    }
                    break;
                case 3712:
                    if (nextName.equals(TtmlNode.TAG_TT)) {
                        c = 18;
                        break;
                    }
                    break;
                case 3717:
                    if (nextName.equals("ty")) {
                        c = 19;
                        break;
                    }
                    break;
                case 104415:
                    if (nextName.equals("ind")) {
                        c = 20;
                        break;
                    }
                    break;
                case 108390670:
                    if (nextName.equals("refId")) {
                        c = 21;
                        break;
                    }
                    break;
                case 1441620890:
                    if (nextName.equals("masksProperties")) {
                        c = 22;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    j2 = jsonReader.nextInt();
                    i = 2;
                    i2 = 1;
                    z = false;
                    break;
                case 1:
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        com.bytedance.adsdk.NP.lc.NP.lc EW = dZO.EW(jsonReader, oif);
                        if (EW != null) {
                            arrayList3.add(EW);
                        }
                    }
                    jsonReader.endArray();
                    i = 2;
                    i2 = 1;
                    z = false;
                    break;
                case 2:
                    f5 = (float) (jsonReader.nextDouble() * com.bytedance.adsdk.NP.bTk.bTk.EW());
                    i = 2;
                    i2 = 1;
                    z = false;
                    break;
                case 3:
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String nextName2 = jsonReader.nextName();
                        nextName2.hashCode();
                        if (nextName2.equals("a")) {
                            jsonReader.beginArray();
                            if (jsonReader.hasNext()) {
                                yb = NP.EW(jsonReader, oif);
                            }
                            while (jsonReader.hasNext()) {
                                jsonReader.skipValue();
                            }
                            jsonReader.endArray();
                        } else if (!nextName2.equals("d")) {
                            jsonReader.skipValue();
                        } else {
                            ajb = Zd.bTk(jsonReader, oif);
                        }
                    }
                    jsonReader.endObject();
                    i = 2;
                    i2 = 1;
                    z = false;
                    break;
                case 4:
                    f4 = (float) (jsonReader.nextDouble() * com.bytedance.adsdk.NP.bTk.bTk.EW());
                    i = 2;
                    i2 = 1;
                    z = false;
                    break;
                case 5:
                    str4 = jsonReader.nextString();
                    i = 2;
                    i2 = 1;
                    break;
                case 6:
                    jsonReader.beginArray();
                    ArrayList arrayList4 = new ArrayList();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        while (jsonReader.hasNext()) {
                            String nextName3 = jsonReader.nextName();
                            nextName3.hashCode();
                            if (!nextName3.equals(nm.a)) {
                                if (!nextName3.equals("ty")) {
                                    jsonReader.skipValue();
                                } else {
                                    int nextInt = jsonReader.nextInt();
                                    if (nextInt == 29) {
                                        ew = oA.EW(jsonReader, oif);
                                    } else if (nextInt == 25) {
                                        ajb2 = new YB().EW(jsonReader, oif);
                                    }
                                }
                            } else {
                                arrayList4.add(jsonReader.nextString());
                            }
                        }
                        jsonReader.endObject();
                    }
                    jsonReader.endArray();
                    oif.EW("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: ".concat(String.valueOf(arrayList4)));
                    i = 2;
                    i2 = 1;
                    break;
                case 7:
                    z2 = jsonReader.nextBoolean();
                    i = 2;
                    i2 = 1;
                    break;
                case '\b':
                    f = (float) jsonReader.nextDouble();
                    i = 2;
                    i2 = 1;
                    break;
                case '\t':
                    ypp = lc.EW(jsonReader, oif);
                    i = 2;
                    i2 = 1;
                    break;
                case '\n':
                    str3 = jsonReader.nextString();
                    i = 2;
                    i2 = 1;
                    break;
                case 11:
                    f6 = (float) jsonReader.nextDouble();
                    i = 2;
                    i2 = 1;
                    break;
                case '\f':
                    i5 = Color.parseColor(jsonReader.nextString());
                    i = 2;
                    i2 = 1;
                    break;
                case '\r':
                    i4 = (int) (jsonReader.nextInt() * com.bytedance.adsdk.NP.bTk.bTk.EW());
                    i = 2;
                    i2 = 1;
                    break;
                case 14:
                    f2 = (float) jsonReader.nextDouble();
                    i = 2;
                    i2 = 1;
                    break;
                case 15:
                    f3 = (float) jsonReader.nextDouble();
                    i = 2;
                    i2 = 1;
                    break;
                case 16:
                    i3 = (int) (jsonReader.nextInt() * com.bytedance.adsdk.NP.bTk.bTk.EW());
                    break;
                case 17:
                    np3 = Zd.EW(jsonReader, oif, z);
                    break;
                case 18:
                    int nextInt2 = jsonReader.nextInt();
                    if (nextInt2 >= oA.NP.values().length) {
                        oif.EW("Unsupported matte type: ".concat(String.valueOf(nextInt2)));
                        i = 2;
                        i2 = 1;
                        z = false;
                        break;
                    } else {
                        np2 = oA.NP.values()[nextInt2];
                        int i6 = AnonymousClass1.EW[np2.ordinal()];
                        if (i6 == i2) {
                            oif.EW("Unsupported matte type: Luma");
                        } else if (i6 == i) {
                            oif.EW("Unsupported matte type: Luma Inverted");
                        }
                        oif.EW(i2);
                        break;
                    }
                case 19:
                    int nextInt3 = jsonReader.nextInt();
                    ew2 = oA.EW.UNKNOWN;
                    if (nextInt3 >= ew2.ordinal()) {
                        break;
                    } else {
                        ew2 = oA.EW.values()[nextInt3];
                        break;
                    }
                case 20:
                    j = jsonReader.nextInt();
                    break;
                case 21:
                    str2 = jsonReader.nextString();
                    break;
                case 22:
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        arrayList2.add(rkJ.EW(jsonReader, oif));
                    }
                    oif.EW(arrayList2.size());
                    jsonReader.endArray();
                    i = 2;
                    i2 = 1;
                    z = false;
                    break;
                default:
                    jsonReader.skipValue();
                    i = 2;
                    i2 = 1;
                    z = false;
                    break;
            }
        }
        jsonReader.endObject();
        ArrayList arrayList5 = new ArrayList();
        if (f > 0.0f) {
            arrayList = arrayList2;
            str = str4;
            arrayList5.add(new com.bytedance.adsdk.NP.oIF.EW(oif, valueOf, valueOf, null, 0.0f, Float.valueOf(f)));
        } else {
            arrayList = arrayList2;
            str = str4;
        }
        if (f6 <= 0.0f) {
            f6 = oif.oIF();
        }
        arrayList5.add(new com.bytedance.adsdk.NP.oIF.EW(oif, valueOf2, valueOf2, null, f, Float.valueOf(f6)));
        arrayList5.add(new com.bytedance.adsdk.NP.oIF.EW(oif, valueOf, valueOf, null, f6, Float.valueOf(Float.MAX_VALUE)));
        if (str3.endsWith(".ai") || "ai".equals(str)) {
            oif.EW("Convert your Illustrator layers to shape layers.");
        }
        return new com.bytedance.adsdk.NP.lc.lc.oA(arrayList3, oif, str3, j, ew2, j2, str2, arrayList, ypp, i3, i4, i5, f2, f3, f4, f5, ajb, yb, arrayList5, np2, np3, z2, ew, ajb2);
    }
}
