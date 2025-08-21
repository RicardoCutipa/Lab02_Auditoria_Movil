package com.bytedance.adsdk.ugeno.yoga;
/* loaded from: classes.dex */
public class YB {
    public static long EW(float f, float f2) {
        int floatToRawIntBits = Float.floatToRawIntBits(f);
        return Float.floatToRawIntBits(f2) | (floatToRawIntBits << 32);
    }

    public static long EW(int i, int i2) {
        return EW(i, i2);
    }
}
