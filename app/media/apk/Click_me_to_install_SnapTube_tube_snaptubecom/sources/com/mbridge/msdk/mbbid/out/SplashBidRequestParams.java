package com.mbridge.msdk.mbbid.out;

import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.z;
/* loaded from: classes3.dex */
public class SplashBidRequestParams extends BannerBidRequestParams {
    private static int b = 1;
    private static int c;
    private static int d;
    private boolean a;

    public SplashBidRequestParams(String str, String str2) {
        this(str, str2, "");
    }

    public final boolean a() {
        return this.a;
    }

    public int getOrientation() {
        return b;
    }

    public SplashBidRequestParams(String str, String str2, String str3) {
        this(str, str2, str3, false, b, d, c);
    }

    public SplashBidRequestParams(String str, String str2, boolean z, int i, int i2, int i3) {
        this(str, str2, "", z, i, i3, i2);
    }

    public SplashBidRequestParams(String str, String str2, String str3, boolean z, int i, int i2, int i3) {
        super(str, str2, str3, 0, 0);
        this.a = false;
        b = i;
        int i4 = z.i(c.m().c());
        int g = z.g(c.m().c());
        int i5 = b;
        if (i5 == 1) {
            if (g > i3 * 4) {
                setHeight(g - i3);
                setWidth(i4);
            } else {
                setHeight(0);
                setWidth(0);
            }
        } else if (i5 == 2) {
            if (i4 > i2 * 4) {
                setWidth(i4 - i2);
                setHeight(g);
            } else {
                setHeight(0);
                setWidth(0);
            }
        }
        this.a = z;
    }
}
