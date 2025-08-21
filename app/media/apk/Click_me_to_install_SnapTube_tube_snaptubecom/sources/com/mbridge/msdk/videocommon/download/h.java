package com.mbridge.msdk.videocommon.download;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.af;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes3.dex */
public final class h {
    private AtomicBoolean a;
    private AtomicBoolean b;

    /* loaded from: classes3.dex */
    public static final class a {
        private static final h a = new h();
    }

    public static h a() {
        return a.a;
    }

    public final boolean b(int i) {
        if (MBridgeConstans.DEBUG) {
            ad.c("RewardVideoRefactorManager", "isRewardVideoRefactor adType: " + i + ", key: REWARD_VIDEO_REFACTOR_FOR_CAMPAIGN_REQUEST");
        }
        if (i != 94 && i != 287) {
            return false;
        }
        AtomicBoolean atomicBoolean = this.b;
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        try {
            this.b = new AtomicBoolean(af.a().a("r_v_r_f_c_r", false));
        } catch (Exception e) {
            this.b = new AtomicBoolean(false);
            if (MBridgeConstans.DEBUG) {
                ad.b("RewardVideoRefactorManager", "isRewardVideoRefactor error: " + e.getMessage());
            }
        }
        return this.b.get();
    }

    private h() {
    }

    public final boolean a(int i) {
        if (MBridgeConstans.DEBUG) {
            ad.c("RewardVideoRefactorManager", "isRewardVideoRefactor adType: " + i + ", key: REWARD_VIDEO_REFACTOR_FOR_LOAD");
        }
        if (i == 94 || i == 287) {
            AtomicBoolean atomicBoolean = this.a;
            if (atomicBoolean != null) {
                return atomicBoolean.get();
            }
            try {
                this.a = new AtomicBoolean(af.a().a("r_v_r_f_l", false));
            } catch (Exception e) {
                this.a = new AtomicBoolean(false);
                if (MBridgeConstans.DEBUG) {
                    ad.b("RewardVideoRefactorManager", "isRewardVideoRefactor error: " + e.getMessage());
                }
            }
            return this.a.get();
        }
        return false;
    }

    public final int a(String str, int i) {
        try {
            return af.a().a(str, i);
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                ad.b("RewardVideoRefactorManager", "getRewardVideoCampaignRequestTimeout error: " + e.getMessage());
            }
            return i;
        }
    }
}
