package com.bytedance.adsdk.NP.oA;

import android.graphics.Rect;
import android.util.JsonReader;
import android.util.LongSparseArray;
import android.util.SparseArray;
import com.bytedance.adsdk.NP.AJB;
import com.bytedance.adsdk.NP.lc.lc.oA;
import com.bytedance.adsdk.NP.oIF;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class fH {
    public static com.bytedance.adsdk.NP.oIF EW(JsonReader jsonReader) throws IOException {
        float EW = com.bytedance.adsdk.NP.bTk.bTk.EW();
        LongSparseArray<com.bytedance.adsdk.NP.lc.lc.oA> longSparseArray = new LongSparseArray<>();
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        SparseArray<com.bytedance.adsdk.NP.lc.Zd> sparseArray = new SparseArray<>();
        oIF.lc lcVar = new oIF.lc();
        oIF.EW ew = new oIF.EW();
        oIF.NP np = new oIF.NP();
        com.bytedance.adsdk.NP.oIF oif = new com.bytedance.adsdk.NP.oIF();
        jsonReader.beginObject();
        String str = null;
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        int i = 0;
        int i2 = 0;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            char c = 65535;
            switch (nextName.hashCode()) {
                case -1408207997:
                    if (nextName.equals("assets")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1109732030:
                    if (nextName.equals("layers")) {
                        c = 1;
                        break;
                    }
                    break;
                case -865448777:
                    if (nextName.equals("globalEvent")) {
                        c = 2;
                        break;
                    }
                    break;
                case 104:
                    if (nextName.equals(h.a)) {
                        c = 3;
                        break;
                    }
                    break;
                case 118:
                    if (nextName.equals("v")) {
                        c = 4;
                        break;
                    }
                    break;
                case 119:
                    if (nextName.equals("w")) {
                        c = 5;
                        break;
                    }
                    break;
                case 3208:
                    if (nextName.equals("dl")) {
                        c = 6;
                        break;
                    }
                    break;
                case 3276:
                    if (nextName.equals("fr")) {
                        c = 7;
                        break;
                    }
                    break;
                case 3292:
                    if (nextName.equals("gc")) {
                        c = '\b';
                        break;
                    }
                    break;
                case 3367:
                    if (nextName.equals("ip")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 3553:
                    if (nextName.equals("op")) {
                        c = '\n';
                        break;
                    }
                    break;
                case 94623709:
                    if (nextName.equals("chars")) {
                        c = 11;
                        break;
                    }
                    break;
                case 97615364:
                    if (nextName.equals("fonts")) {
                        c = '\f';
                        break;
                    }
                    break;
                case 110364485:
                    if (nextName.equals("timer")) {
                        c = '\r';
                        break;
                    }
                    break;
                case 839250809:
                    if (nextName.equals("markers")) {
                        c = 14;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    EW(jsonReader, oif, hashMap, hashMap2);
                    continue;
                case 1:
                    EW(jsonReader, oif, arrayList, longSparseArray);
                    continue;
                case 2:
                    EW(jsonReader, np);
                    continue;
                case 3:
                    i2 = jsonReader.nextInt();
                    continue;
                case 4:
                    String[] split = jsonReader.nextString().split("\\.");
                    if (com.bytedance.adsdk.NP.bTk.bTk.EW(Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2]), 4, 4, 0)) {
                        continue;
                    } else {
                        oif.EW("Lottie only supports bodymovin >= 4.4.0");
                    }
                case 5:
                    i = jsonReader.nextInt();
                    continue;
                case 6:
                    str = jsonReader.nextString();
                    continue;
                case 7:
                    f3 = (float) jsonReader.nextDouble();
                    continue;
                case '\b':
                    EW(jsonReader, ew);
                    break;
                case '\t':
                    f2 = (float) jsonReader.nextDouble();
                    continue;
                case '\n':
                    f = ((float) jsonReader.nextDouble()) - 0.01f;
                    continue;
                case 11:
                    EW(jsonReader, oif, sparseArray);
                    break;
                case '\f':
                    EW(jsonReader, hashMap3);
                    break;
                case '\r':
                    EW(jsonReader, lcVar);
                    break;
                case 14:
                    EW(jsonReader, arrayList2);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        oif.EW(new Rect(0, 0, (int) (i * EW), (int) (i2 * EW)), f2, f, f3, arrayList, longSparseArray, hashMap, hashMap2, sparseArray, hashMap3, arrayList2, lcVar, str, ew, np);
        return oif;
    }

    private static Map<String, Object> NP(JsonReader jsonReader) throws IOException {
        HashMap hashMap = new HashMap();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (!nextName.equals("lottie_back")) {
                jsonReader.skipValue();
            } else {
                HashMap hashMap2 = new HashMap();
                hashMap.put("lottie_back", hashMap2);
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String nextName2 = jsonReader.nextName();
                    nextName2.hashCode();
                    if (!nextName2.equals("hd")) {
                        jsonReader.skipValue();
                    } else {
                        hashMap2.put("hd", Integer.valueOf(jsonReader.nextInt()));
                    }
                }
                jsonReader.endObject();
            }
        }
        jsonReader.endObject();
        return hashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x007e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.util.List<com.bytedance.adsdk.NP.AJB.EW> lc(android.util.JsonReader r10) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Exception -> Lc4
            r0.<init>()     // Catch: java.lang.Exception -> Lc4
        L5:
            boolean r1 = r10.hasNext()     // Catch: java.lang.Exception -> Lc4
            if (r1 == 0) goto Lc3
            com.bytedance.adsdk.NP.AJB$EW r1 = new com.bytedance.adsdk.NP.AJB$EW     // Catch: java.lang.Exception -> Lc4
            r1.<init>()     // Catch: java.lang.Exception -> Lc4
            r10.beginObject()     // Catch: java.lang.Exception -> Lc4
        L13:
            boolean r2 = r10.hasNext()     // Catch: java.lang.Exception -> Lc4
            if (r2 == 0) goto Lbb
            java.lang.String r2 = r10.nextName()     // Catch: java.lang.Exception -> Lc4
            int r3 = r2.hashCode()     // Catch: java.lang.Exception -> Lc4
            r4 = 99
            r5 = 3
            r6 = 4
            r7 = 2
            r8 = 5
            r9 = 1
            if (r3 == r4) goto L71
            r4 = 102(0x66, float:1.43E-43)
            if (r3 == r4) goto L67
            r4 = 108(0x6c, float:1.51E-43)
            if (r3 == r4) goto L5d
            r4 = 115(0x73, float:1.61E-43)
            if (r3 == r4) goto L53
            r4 = 3153(0xc51, float:4.418E-42)
            if (r3 == r4) goto L49
            r4 = 3449(0xd79, float:4.833E-42)
            if (r3 == r4) goto L3f
            goto L7b
        L3f:
            java.lang.String r3 = "le"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Exception -> Lc4
            if (r2 == 0) goto L7b
            r2 = 1
            goto L7c
        L49:
            java.lang.String r3 = "bs"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Exception -> Lc4
            if (r2 == 0) goto L7b
            r2 = 5
            goto L7c
        L53:
            java.lang.String r3 = "s"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Exception -> Lc4
            if (r2 == 0) goto L7b
            r2 = 2
            goto L7c
        L5d:
            java.lang.String r3 = "l"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Exception -> Lc4
            if (r2 == 0) goto L7b
            r2 = 0
            goto L7c
        L67:
            java.lang.String r3 = "f"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Exception -> Lc4
            if (r2 == 0) goto L7b
            r2 = 4
            goto L7c
        L71:
            java.lang.String r3 = "c"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Exception -> Lc4
            if (r2 == 0) goto L7b
            r2 = 3
            goto L7c
        L7b:
            r2 = -1
        L7c:
            if (r2 == 0) goto Lb3
            if (r2 == r9) goto Lab
            if (r2 == r7) goto La3
            if (r2 == r5) goto L9b
            if (r2 == r6) goto L93
            if (r2 == r8) goto L8c
            r10.skipValue()     // Catch: java.lang.Exception -> Lc4
            goto L13
        L8c:
            int r2 = r10.nextInt()     // Catch: java.lang.Exception -> Lc4
            r1.bTk = r2     // Catch: java.lang.Exception -> Lc4
            goto L13
        L93:
            java.lang.String r2 = r10.nextString()     // Catch: java.lang.Exception -> Lc4
            r1.Zd = r2     // Catch: java.lang.Exception -> Lc4
            goto L13
        L9b:
            java.lang.String r2 = r10.nextString()     // Catch: java.lang.Exception -> Lc4
            r1.lc = r2     // Catch: java.lang.Exception -> Lc4
            goto L13
        La3:
            int r2 = r10.nextInt()     // Catch: java.lang.Exception -> Lc4
            r1.oA = r2     // Catch: java.lang.Exception -> Lc4
            goto L13
        Lab:
            int r2 = r10.nextInt()     // Catch: java.lang.Exception -> Lc4
            r1.NP = r2     // Catch: java.lang.Exception -> Lc4
            goto L13
        Lb3:
            int r2 = r10.nextInt()     // Catch: java.lang.Exception -> Lc4
            r1.EW = r2     // Catch: java.lang.Exception -> Lc4
            goto L13
        Lbb:
            r10.endObject()     // Catch: java.lang.Exception -> Lc4
            r0.add(r1)     // Catch: java.lang.Exception -> Lc4
            goto L5
        Lc3:
            return r0
        Lc4:
            r10 = 0
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.NP.oA.fH.lc(android.util.JsonReader):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0035 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void EW(android.util.JsonReader r6, com.bytedance.adsdk.NP.oIF.NP r7) {
        /*
            r0 = 0
            r1 = 1
            r6.beginObject()     // Catch: java.lang.Exception -> L78
        L5:
            boolean r2 = r6.hasNext()     // Catch: java.lang.Exception -> L78
            if (r2 == 0) goto L75
            java.lang.String r2 = r6.nextName()     // Catch: java.lang.Exception -> L78
            int r3 = r2.hashCode()     // Catch: java.lang.Exception -> L78
            r4 = 3239(0xca7, float:4.539E-42)
            r5 = -1
            if (r3 == r4) goto L28
            r4 = 3237004(0x31648c, float:4.536009E-39)
            if (r3 == r4) goto L1e
            goto L32
        L1e:
            java.lang.String r3 = "inel"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Exception -> L78
            if (r2 == 0) goto L32
            r2 = 0
            goto L33
        L28:
            java.lang.String r3 = "el"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Exception -> L78
            if (r2 == 0) goto L32
            r2 = 1
            goto L33
        L32:
            r2 = -1
        L33:
            if (r2 == 0) goto L42
            if (r2 == r1) goto L3b
            r6.skipValue()     // Catch: java.lang.Exception -> L78
            goto L5
        L3b:
            java.lang.String r2 = r6.nextString()     // Catch: java.lang.Exception -> L78
            r7.EW = r2     // Catch: java.lang.Exception -> L78
            goto L5
        L42:
            int[] r2 = new int[]{r5, r5}     // Catch: java.lang.Exception -> L78
            int[][] r3 = new int[r1]     // Catch: java.lang.Exception -> L78
            r3[r0] = r2     // Catch: java.lang.Exception -> L78
            r7.NP = r3     // Catch: java.lang.Exception -> L78
            r6.beginArray()     // Catch: java.lang.Exception -> L78
            boolean r2 = r6.hasNext()     // Catch: java.lang.Exception -> L78
            if (r2 == 0) goto L71
            r6.beginArray()     // Catch: java.lang.Exception -> L78
            r2 = 0
        L59:
            r3 = 2
            if (r2 >= r3) goto L6e
            boolean r3 = r6.hasNext()     // Catch: java.lang.Exception -> L78
            if (r3 == 0) goto L6c
            int[][] r3 = r7.NP     // Catch: java.lang.Exception -> L78
            r3 = r3[r0]     // Catch: java.lang.Exception -> L78
            int r4 = r6.nextInt()     // Catch: java.lang.Exception -> L78
            r3[r2] = r4     // Catch: java.lang.Exception -> L78
        L6c:
            int r2 = r2 + r1
            goto L59
        L6e:
            r6.endArray()     // Catch: java.lang.Exception -> L78
        L71:
            r6.endArray()     // Catch: java.lang.Exception -> L78
            goto L5
        L75:
            r6.endObject()     // Catch: java.lang.Exception -> L78
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.NP.oA.fH.EW(android.util.JsonReader, com.bytedance.adsdk.NP.oIF$NP):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0057 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0041 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void EW(android.util.JsonReader r5, com.bytedance.adsdk.NP.oIF.EW r6) {
        /*
            r5.beginObject()     // Catch: java.lang.Exception -> L61
        L3:
            boolean r0 = r5.hasNext()     // Catch: java.lang.Exception -> L61
            if (r0 == 0) goto L5e
            java.lang.String r0 = r5.nextName()     // Catch: java.lang.Exception -> L61
            int r1 = r0.hashCode()     // Catch: java.lang.Exception -> L61
            r2 = 3139(0xc43, float:4.399E-42)
            r3 = 1
            r4 = 2
            if (r1 == r2) goto L34
            r2 = 3232(0xca0, float:4.529E-42)
            if (r1 == r2) goto L2a
            r2 = 3666(0xe52, float:5.137E-42)
            if (r1 == r2) goto L20
            goto L3e
        L20:
            java.lang.String r1 = "se"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L61
            if (r0 == 0) goto L3e
            r0 = 0
            goto L3f
        L2a:
            java.lang.String r1 = "ee"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L61
            if (r0 == 0) goto L3e
            r0 = 2
            goto L3f
        L34:
            java.lang.String r1 = "be"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L61
            if (r0 == 0) goto L3e
            r0 = 1
            goto L3f
        L3e:
            r0 = -1
        L3f:
            if (r0 == 0) goto L57
            if (r0 == r3) goto L50
            if (r0 == r4) goto L49
            r5.skipValue()     // Catch: java.lang.Exception -> L61
            goto L3
        L49:
            java.util.Map r0 = NP(r5)     // Catch: java.lang.Exception -> L61
            r6.lc = r0     // Catch: java.lang.Exception -> L61
            goto L3
        L50:
            java.util.Map r0 = NP(r5)     // Catch: java.lang.Exception -> L61
            r6.NP = r0     // Catch: java.lang.Exception -> L61
            goto L3
        L57:
            int r0 = r5.nextInt()     // Catch: java.lang.Exception -> L61
            r6.EW = r0     // Catch: java.lang.Exception -> L61
            goto L3
        L5e:
            r5.endObject()     // Catch: java.lang.Exception -> L61
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.NP.oA.fH.EW(android.util.JsonReader, com.bytedance.adsdk.NP.oIF$EW):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0071 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void EW(android.util.JsonReader r10, com.bytedance.adsdk.NP.oIF.lc r11) {
        /*
            r10.beginObject()     // Catch: java.lang.Exception -> Lcb
        L3:
            boolean r0 = r10.hasNext()     // Catch: java.lang.Exception -> Lcb
            if (r0 == 0) goto Lc8
            java.lang.String r0 = r10.nextName()     // Catch: java.lang.Exception -> Lcb
            int r1 = r0.hashCode()     // Catch: java.lang.Exception -> Lcb
            r2 = 3123(0xc33, float:4.376E-42)
            r3 = 3
            r4 = 5
            r5 = 0
            r6 = 4
            r7 = 1
            r8 = 2
            r9 = -1
            if (r1 == r2) goto L64
            r2 = 3239(0xca7, float:4.539E-42)
            if (r1 == r2) goto L5a
            r2 = 3355(0xd1b, float:4.701E-42)
            if (r1 == r2) goto L50
            r2 = 3418(0xd5a, float:4.79E-42)
            if (r1 == r2) goto L46
            r2 = 3704(0xe78, float:5.19E-42)
            if (r1 == r2) goto L3c
            r2 = 3237004(0x31648c, float:4.536009E-39)
            if (r1 == r2) goto L32
            goto L6e
        L32:
            java.lang.String r1 = "inel"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> Lcb
            if (r0 == 0) goto L6e
            r0 = 4
            goto L6f
        L3c:
            java.lang.String r1 = "tl"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> Lcb
            if (r0 == 0) goto L6e
            r0 = 2
            goto L6f
        L46:
            java.lang.String r1 = "ke"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> Lcb
            if (r0 == 0) goto L6e
            r0 = 0
            goto L6f
        L50:
            java.lang.String r1 = "id"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> Lcb
            if (r0 == 0) goto L6e
            r0 = 1
            goto L6f
        L5a:
            java.lang.String r1 = "el"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> Lcb
            if (r0 == 0) goto L6e
            r0 = 5
            goto L6f
        L64:
            java.lang.String r1 = "at"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> Lcb
            if (r0 == 0) goto L6e
            r0 = 3
            goto L6f
        L6e:
            r0 = -1
        L6f:
            if (r0 == 0) goto Lc0
            if (r0 == r7) goto Lb8
            if (r0 == r8) goto Lb0
            if (r0 == r3) goto La8
            if (r0 == r6) goto L87
            if (r0 == r4) goto L7f
            r10.skipValue()     // Catch: java.lang.Exception -> Lcb
            goto L3
        L7f:
            java.lang.String r0 = r10.nextString()     // Catch: java.lang.Exception -> Lcb
            r11.bTk = r0     // Catch: java.lang.Exception -> Lcb
            goto L3
        L87:
            int[] r0 = new int[]{r9, r9}     // Catch: java.lang.Exception -> Lcb
            r11.oA = r0     // Catch: java.lang.Exception -> Lcb
            r10.beginArray()     // Catch: java.lang.Exception -> Lcb
        L90:
            if (r5 >= r8) goto La3
            boolean r0 = r10.hasNext()     // Catch: java.lang.Exception -> Lcb
            if (r0 == 0) goto La0
            int[] r0 = r11.oA     // Catch: java.lang.Exception -> Lcb
            int r1 = r10.nextInt()     // Catch: java.lang.Exception -> Lcb
            r0[r5] = r1     // Catch: java.lang.Exception -> Lcb
        La0:
            int r5 = r5 + 1
            goto L90
        La3:
            r10.endArray()     // Catch: java.lang.Exception -> Lcb
            goto L3
        La8:
            java.lang.String r0 = r10.nextString()     // Catch: java.lang.Exception -> Lcb
            r11.Zd = r0     // Catch: java.lang.Exception -> Lcb
            goto L3
        Lb0:
            java.lang.String r0 = r10.nextString()     // Catch: java.lang.Exception -> Lcb
            r11.lc = r0     // Catch: java.lang.Exception -> Lcb
            goto L3
        Lb8:
            java.lang.String r0 = r10.nextString()     // Catch: java.lang.Exception -> Lcb
            r11.NP = r0     // Catch: java.lang.Exception -> Lcb
            goto L3
        Lc0:
            int r0 = r10.nextInt()     // Catch: java.lang.Exception -> Lcb
            r11.EW = r0     // Catch: java.lang.Exception -> Lcb
            goto L3
        Lc8:
            r10.endObject()     // Catch: java.lang.Exception -> Lcb
        Lcb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.NP.oA.fH.EW(android.util.JsonReader, com.bytedance.adsdk.NP.oIF$lc):void");
    }

    private static void EW(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif, List<com.bytedance.adsdk.NP.lc.lc.oA> list, LongSparseArray<com.bytedance.adsdk.NP.lc.lc.oA> longSparseArray) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            com.bytedance.adsdk.NP.lc.lc.oA EW = rHn.EW(jsonReader, oif);
            EW.YB();
            oA.EW ew = oA.EW.PRE_COMP;
            list.add(EW);
            longSparseArray.put(EW.oA(), EW);
        }
        jsonReader.endArray();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static void EW(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif, Map<String, List<com.bytedance.adsdk.NP.lc.lc.oA>> map, Map<String, com.bytedance.adsdk.NP.AJB> map2) throws IOException {
        char c;
        int i = 2;
        int i2 = -1;
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            ArrayList arrayList = new ArrayList();
            LongSparseArray longSparseArray = new LongSparseArray();
            jsonReader.beginObject();
            String str = null;
            String str2 = null;
            String str3 = null;
            String str4 = null;
            List<AJB.EW> list = null;
            String str5 = null;
            int[][] iArr = null;
            int i3 = 0;
            int i4 = 0;
            while (jsonReader.hasNext()) {
                String nextName = jsonReader.nextName();
                nextName.hashCode();
                switch (nextName.hashCode()) {
                    case -1109732030:
                        if (nextName.equals("layers")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case 104:
                        if (nextName.equals(h.a)) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case 112:
                        if (nextName.equals(TtmlNode.TAG_P)) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case 117:
                        if (nextName.equals("u")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case 119:
                        if (nextName.equals("w")) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3239:
                        if (nextName.equals("el")) {
                            c = 5;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3355:
                        if (nextName.equals("id")) {
                            c = 6;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3695:
                        if (nextName.equals("tc")) {
                            c = 7;
                            break;
                        }
                        c = 65535;
                        break;
                    case 112793:
                        if (nextName.equals("rel")) {
                            c = '\b';
                            break;
                        }
                        c = 65535;
                        break;
                    case 3237004:
                        if (nextName.equals("inel")) {
                            c = '\t';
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
                        jsonReader.beginArray();
                        while (jsonReader.hasNext()) {
                            com.bytedance.adsdk.NP.lc.lc.oA EW = rHn.EW(jsonReader, oif);
                            longSparseArray.put(EW.oA(), EW);
                            arrayList.add(EW);
                        }
                        jsonReader.endArray();
                        i = 2;
                        i2 = -1;
                        break;
                    case 1:
                        i4 = jsonReader.nextInt();
                        break;
                    case 2:
                        str2 = jsonReader.nextString();
                        break;
                    case 3:
                        str3 = jsonReader.nextString();
                        break;
                    case 4:
                        i3 = jsonReader.nextInt();
                        break;
                    case 5:
                        str5 = jsonReader.nextString();
                        break;
                    case 6:
                        str = jsonReader.nextString();
                        break;
                    case 7:
                        jsonReader.beginArray();
                        list = lc(jsonReader);
                        jsonReader.endArray();
                        break;
                    case '\b':
                        str4 = jsonReader.nextString();
                        break;
                    case '\t':
                        int[][] iArr2 = {new int[]{i2, i2}};
                        jsonReader.beginArray();
                        if (jsonReader.hasNext()) {
                            jsonReader.beginArray();
                            for (int i5 = 0; i5 < i; i5++) {
                                if (jsonReader.hasNext()) {
                                    iArr2[0][i5] = jsonReader.nextInt();
                                }
                            }
                            jsonReader.endArray();
                        }
                        jsonReader.endArray();
                        iArr = iArr2;
                        break;
                    default:
                        jsonReader.skipValue();
                        i = 2;
                        i2 = -1;
                        break;
                }
            }
            jsonReader.endObject();
            if (str2 != null) {
                com.bytedance.adsdk.NP.AJB ajb = new com.bytedance.adsdk.NP.AJB(i3, i4, str, str2, str3, str4, list, str5, iArr);
                map2.put(ajb.oIF(), ajb);
            } else {
                map.put(str, arrayList);
            }
            i = 2;
            i2 = -1;
        }
        jsonReader.endArray();
    }

    private static void EW(JsonReader jsonReader, Map<String, com.bytedance.adsdk.NP.lc.lc> map) throws IOException {
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (!nextName.equals("list")) {
                jsonReader.skipValue();
            } else {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    com.bytedance.adsdk.NP.lc.lc EW = Wd.EW(jsonReader);
                    map.put(EW.NP(), EW);
                }
                jsonReader.endArray();
            }
        }
        jsonReader.endObject();
    }

    private static void EW(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif, SparseArray<com.bytedance.adsdk.NP.lc.Zd> sparseArray) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            com.bytedance.adsdk.NP.lc.Zd EW = dms.EW(jsonReader, oif);
            sparseArray.put(EW.hashCode(), EW);
        }
        jsonReader.endArray();
    }

    private static void EW(JsonReader jsonReader, List<com.bytedance.adsdk.NP.lc.bTk> list) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            jsonReader.beginObject();
            float f = 0.0f;
            String str = null;
            float f2 = 0.0f;
            while (jsonReader.hasNext()) {
                String nextName = jsonReader.nextName();
                nextName.hashCode();
                char c = 65535;
                switch (nextName.hashCode()) {
                    case 3178:
                        if (nextName.equals("cm")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 3214:
                        if (nextName.equals(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_RATE)) {
                            c = 1;
                            break;
                        }
                        break;
                    case 3705:
                        if (nextName.equals("tm")) {
                            c = 2;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        str = jsonReader.nextString();
                        break;
                    case 1:
                        f2 = (float) jsonReader.nextDouble();
                        break;
                    case 2:
                        f = (float) jsonReader.nextDouble();
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            jsonReader.endObject();
            list.add(new com.bytedance.adsdk.NP.lc.bTk(str, f, f2));
        }
        jsonReader.endArray();
    }
}
