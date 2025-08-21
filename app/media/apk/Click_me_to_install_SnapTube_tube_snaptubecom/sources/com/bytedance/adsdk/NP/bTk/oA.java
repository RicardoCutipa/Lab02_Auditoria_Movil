package com.bytedance.adsdk.NP.bTk;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.adsdk.NP.lc.NP.Wd;
import com.bytedance.component.sdk.annotation.FloatRange;
/* loaded from: classes.dex */
public class oA {
    private static final PointF EW = new PointF();

    public static float EW(float f, float f2, @FloatRange(from = 0.0d, to = 1.0d) float f3) {
        return f + (f3 * (f2 - f));
    }

    private static int NP(int i, int i2) {
        int i3 = i / i2;
        return (((i ^ i2) >= 0) || i % i2 == 0) ? i3 : i3 - 1;
    }

    public static boolean lc(float f, float f2, float f3) {
        return f >= f2 && f <= f3;
    }

    public static int EW(int i, int i2, @FloatRange(from = 0.0d, to = 1.0d) float f) {
        return (int) (i + (f * (i2 - i)));
    }

    public static PointF EW(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float NP(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    public static void EW(Wd wd, Path path) {
        path.reset();
        PointF EW2 = wd.EW();
        path.moveTo(EW2.x, EW2.y);
        EW.set(EW2.x, EW2.y);
        for (int i = 0; i < wd.lc().size(); i++) {
            com.bytedance.adsdk.NP.lc.EW ew = wd.lc().get(i);
            PointF EW3 = ew.EW();
            PointF NP = ew.NP();
            PointF lc = ew.lc();
            PointF pointF = EW;
            if (EW3.equals(pointF) && NP.equals(lc)) {
                path.lineTo(lc.x, lc.y);
            } else {
                path.cubicTo(EW3.x, EW3.y, NP.x, NP.y, lc.x, lc.y);
            }
            pointF.set(lc.x, lc.y);
        }
        if (wd.NP()) {
            path.close();
        }
    }

    public static int EW(float f, float f2) {
        return EW((int) f, (int) f2);
    }

    private static int EW(int i, int i2) {
        return i - (i2 * NP(i, i2));
    }

    public static int EW(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i3, i));
    }
}
