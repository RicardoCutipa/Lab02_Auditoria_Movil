package com.bytedance.adsdk.NP.oA;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.SparseArray;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.same.report.o;
import java.io.IOException;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
class fg {
    private static final Interpolator EW = new LinearInterpolator();
    private static SparseArray<WeakReference<Interpolator>> NP;

    private static SparseArray<WeakReference<Interpolator>> EW() {
        if (NP == null) {
            NP = new SparseArray<>();
        }
        return NP;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x02b2 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static <T> com.bytedance.adsdk.NP.oIF.EW<T> NP(com.bytedance.adsdk.NP.oIF r26, android.util.JsonReader r27, float r28, com.bytedance.adsdk.NP.oA.pi<T> r29) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 786
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.NP.oA.fg.NP(com.bytedance.adsdk.NP.oIF, android.util.JsonReader, float, com.bytedance.adsdk.NP.oA.pi):com.bytedance.adsdk.NP.oIF.EW");
    }

    private static WeakReference<Interpolator> EW(int i) {
        WeakReference<Interpolator> weakReference;
        synchronized (fg.class) {
            weakReference = EW().get(i);
        }
        return weakReference;
    }

    private static void EW(int i, WeakReference<Interpolator> weakReference) {
        synchronized (fg.class) {
            NP.put(i, weakReference);
        }
    }

    public static <T> com.bytedance.adsdk.NP.oIF.EW<T> EW(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif, float f, pi<T> piVar, boolean z, boolean z2) throws IOException {
        if (z && z2) {
            return NP(oif, jsonReader, f, piVar);
        }
        if (z) {
            return EW(oif, jsonReader, f, piVar);
        }
        return EW(jsonReader, f, piVar);
    }

    private static <T> com.bytedance.adsdk.NP.oIF.EW<T> EW(com.bytedance.adsdk.NP.oIF oif, JsonReader jsonReader, float f, pi<T> piVar) throws IOException {
        Interpolator EW2;
        jsonReader.beginObject();
        PointF pointF = null;
        PointF pointF2 = null;
        T t = null;
        T t2 = null;
        PointF pointF3 = null;
        PointF pointF4 = null;
        boolean z = false;
        float f2 = 0.0f;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            char c = 65535;
            switch (nextName.hashCode()) {
                case 101:
                    if (nextName.equals("e")) {
                        c = 0;
                        break;
                    }
                    break;
                case 104:
                    if (nextName.equals(h.a)) {
                        c = 1;
                        break;
                    }
                    break;
                case 105:
                    if (nextName.equals("i")) {
                        c = 2;
                        break;
                    }
                    break;
                case 111:
                    if (nextName.equals(o.a)) {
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
                case 116:
                    if (nextName.equals("t")) {
                        c = 5;
                        break;
                    }
                    break;
                case 3701:
                    if (nextName.equals("ti")) {
                        c = 6;
                        break;
                    }
                    break;
                case 3707:
                    if (nextName.equals("to")) {
                        c = 7;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    t = piVar.NP(jsonReader, f);
                    break;
                case 1:
                    if (jsonReader.nextInt() != 1) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                case 2:
                    pointF2 = du.NP(jsonReader, 1.0f);
                    break;
                case 3:
                    pointF = du.NP(jsonReader, 1.0f);
                    break;
                case 4:
                    t2 = piVar.NP(jsonReader, f);
                    break;
                case 5:
                    f2 = (float) jsonReader.nextDouble();
                    break;
                case 6:
                    pointF4 = du.NP(jsonReader, f);
                    break;
                case 7:
                    pointF3 = du.NP(jsonReader, f);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (z) {
            t = t2;
        } else if (pointF != null && pointF2 != null) {
            EW2 = EW(pointF, pointF2);
            com.bytedance.adsdk.NP.oIF.EW<T> ew = new com.bytedance.adsdk.NP.oIF.EW<>(oif, t2, t, EW2, f2, null);
            ew.dZO = pointF3;
            ew.seu = pointF4;
            return ew;
        }
        EW2 = EW;
        com.bytedance.adsdk.NP.oIF.EW<T> ew2 = new com.bytedance.adsdk.NP.oIF.EW<>(oif, t2, t, EW2, f2, null);
        ew2.dZO = pointF3;
        ew2.seu = pointF4;
        return ew2;
    }

    private static Interpolator EW(PointF pointF, PointF pointF2) {
        Interpolator linearInterpolator;
        pointF.x = com.bytedance.adsdk.NP.bTk.oA.NP(pointF.x, -1.0f, 1.0f);
        pointF.y = com.bytedance.adsdk.NP.bTk.oA.NP(pointF.y, -100.0f, 100.0f);
        pointF2.x = com.bytedance.adsdk.NP.bTk.oA.NP(pointF2.x, -1.0f, 1.0f);
        float NP2 = com.bytedance.adsdk.NP.bTk.oA.NP(pointF2.y, -100.0f, 100.0f);
        pointF2.y = NP2;
        int EW2 = com.bytedance.adsdk.NP.bTk.bTk.EW(pointF.x, pointF.y, pointF2.x, NP2);
        WeakReference<Interpolator> EW3 = com.bytedance.adsdk.NP.oA.EW() ? null : EW(EW2);
        Interpolator interpolator = EW3 != null ? EW3.get() : null;
        if (EW3 == null || interpolator == null) {
            try {
                linearInterpolator = com.bytedance.adsdk.NP.PS.EW(pointF.x, pointF.y, pointF2.x, pointF2.y);
            } catch (IllegalArgumentException e) {
                if ("The Path cannot loop back on itself.".equals(e.getMessage())) {
                    linearInterpolator = com.bytedance.adsdk.NP.PS.EW(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y);
                } else {
                    linearInterpolator = new LinearInterpolator();
                }
            }
            interpolator = linearInterpolator;
            if (!com.bytedance.adsdk.NP.oA.EW()) {
                try {
                    EW(EW2, new WeakReference(interpolator));
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
            }
        }
        return interpolator;
    }

    private static <T> com.bytedance.adsdk.NP.oIF.EW<T> EW(JsonReader jsonReader, float f, pi<T> piVar) throws IOException {
        return new com.bytedance.adsdk.NP.oIF.EW<>(piVar.NP(jsonReader, f));
    }
}
