package com.mbridge.msdk.d;

import com.mbridge.msdk.c.g;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.c.i;
import com.mbridge.msdk.d.a;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.ad;
/* loaded from: classes2.dex */
public class b {

    /* loaded from: classes2.dex */
    public static class a {
        static b a = new b();
    }

    public static b getInstance() {
        return a.a;
    }

    public void addInterstitialList(String str, String str2) {
        try {
            a.C0284a.a.b(str, str2);
        } catch (Exception e) {
            ad.b("TimerController", "addInterstitialList error:" + e.getMessage());
        }
    }

    public void addRewardList(String str, String str2) {
        try {
            a.C0284a.a.a(str, str2);
        } catch (Exception e) {
            ad.b("TimerController", "addRewardList error:" + e.getMessage());
        }
    }

    public void start() {
        g b = h.a().b(c.m().k());
        if (b == null) {
            h.a();
            b = i.a();
        }
        int l = b.l();
        if (l > 0) {
            a.C0284a.a.a(l * 1000);
        }
    }

    private b() {
    }
}
