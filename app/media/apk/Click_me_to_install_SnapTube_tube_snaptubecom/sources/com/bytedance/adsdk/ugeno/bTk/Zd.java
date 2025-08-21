package com.bytedance.adsdk.ugeno.bTk;

import java.util.Collection;
/* loaded from: classes.dex */
public class Zd {
    public static int EW(boolean z, int i, int i2) {
        if (i2 != 0 && z) {
            int i3 = i - 1073741823;
            int abs = Math.abs(i3) % i2;
            return (i3 >= 0 || abs == 0) ? abs : i2 - abs;
        }
        return i;
    }

    public static boolean EW(int i, Collection<?> collection) {
        return i >= 0 && i < collection.size();
    }
}
