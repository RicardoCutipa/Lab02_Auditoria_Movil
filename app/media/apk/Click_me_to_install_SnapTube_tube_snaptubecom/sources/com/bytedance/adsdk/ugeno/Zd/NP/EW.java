package com.bytedance.adsdk.ugeno.Zd.NP;

import com.bytedance.adsdk.ugeno.Zd.NP;
import io.intercom.android.sdk.models.carousel.ActionType;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
/* loaded from: classes.dex */
public abstract class EW {
    public static final HashSet<String> EW = new HashSet<>(Arrays.asList("convert", "dislike", "openAppPermission", "openAppPolicy", "openPrivacy", "openAppFunction", "close", ActionType.SKIP, "videoControl", "pauseVideo", "resumeVideo", "muteVideo"));
    protected NP.EW NP;
    protected String Zd;
    protected Map<String, String> bTk;
    protected com.bytedance.adsdk.ugeno.NP.lc lc;
    protected String oA;
    protected String oIF;

    /* renamed from: com.bytedance.adsdk.ugeno.Zd.NP.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0089EW {
        public static EW EW(com.bytedance.adsdk.ugeno.NP.lc lcVar, String str, NP.EW ew) {
            if (ew == null) {
                return null;
            }
            String NP = ew.NP();
            if (EW.EW.contains(NP)) {
                return new lc(lcVar, str, ew);
            }
            NP.hashCode();
            if (!NP.equals("update")) {
                if (!NP.equals("emit")) {
                    return null;
                }
                return new NP(lcVar, str, ew);
            }
            return new Zd(lcVar, str, ew);
        }
    }

    public EW(com.bytedance.adsdk.ugeno.NP.lc lcVar, String str, NP.EW ew) {
        this.lc = lcVar;
        this.NP = ew;
        this.oIF = str;
        NP();
    }

    private void NP() {
        NP.EW ew = this.NP;
        if (ew == null) {
            return;
        }
        this.Zd = ew.EW();
        this.oA = this.NP.NP();
        this.bTk = this.NP.lc();
    }

    public abstract void EW();
}
