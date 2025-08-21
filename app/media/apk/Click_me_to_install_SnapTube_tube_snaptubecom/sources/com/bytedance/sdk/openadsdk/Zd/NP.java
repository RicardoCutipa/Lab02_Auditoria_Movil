package com.bytedance.sdk.openadsdk.Zd;

import com.bytedance.sdk.openadsdk.Zd.lc.EW;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes.dex */
public class NP {
    public static final String EW = EW.InterfaceC0139EW.EW;
    public static final String NP = EW.InterfaceC0139EW.NP;
    public static final String lc = EW.InterfaceC0139EW.lc;
    public static final String Zd = EW.InterfaceC0139EW.Zd;
    public static final String oA = EW.InterfaceC0139EW.oA;
    public static final String bTk = EW.InterfaceC0139EW.bTk;
    public static final Set<String> oIF = new HashSet(Arrays.asList("click", "show", "insight_log"));

    /* loaded from: classes.dex */
    public static class EW {
        public static String EW = "openDetailPage";
        public static String NP = "openAdLandPageLinks";
        public static String Zd = "saLandingPageLinks";
        public static String lc = "direct";
    }

    /* renamed from: com.bytedance.sdk.openadsdk.Zd.NP$NP  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0138NP {
        public static int EW = 1;
        public static int NP = 2;
        public static int lc = 100;
    }

    public static boolean EW(String str) {
        if (!"embeded_ad".equals(str) && !"banner_ad".equals(str) && !"interaction".equals(str) && !"slide_banner_ad".equals(str)) {
            return false;
        }
        return true;
    }
}
