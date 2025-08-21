package com.mbridge.msdk.newreward.b;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.newout.RewardVideoListener;
import com.mbridge.msdk.newreward.a.e;
import com.mbridge.msdk.newreward.a.f;
import com.mbridge.msdk.newreward.function.common.MBridgeDailyPlayModel;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
/* loaded from: classes3.dex */
public final class d extends a implements RewardVideoListener, c {
    RewardVideoListener d;
    private int e;
    private boolean f;
    private int g;
    private int h;
    private int i;

    public d(int i, String str, String str2, boolean z) {
        super(i, str, str2, z);
        this.e = 2;
        this.f = false;
    }

    @Override // com.mbridge.msdk.newreward.b.a
    public final void a() {
        this.b.a(this.a, this.c);
    }

    @Override // com.mbridge.msdk.newreward.b.c
    public final boolean b() {
        return this.b.d();
    }

    public final String c() {
        e b;
        com.mbridge.msdk.newreward.function.f.a v;
        com.mbridge.msdk.newreward.function.d.a.b b2;
        com.mbridge.msdk.newreward.a.c cVar = this.b;
        if (cVar == null || (b = cVar.b()) == null || (v = b.v()) == null || (b2 = v.b()) == null) {
            return "";
        }
        String d = b2.d();
        if (TextUtils.isEmpty(d)) {
            return "";
        }
        return d;
    }

    public final String d() {
        e b;
        com.mbridge.msdk.newreward.function.f.a v;
        com.mbridge.msdk.newreward.function.d.a.b b2;
        com.mbridge.msdk.newreward.a.c cVar = this.b;
        if (cVar == null || (b = cVar.b()) == null || (v = b.v()) == null || (b2 = v.b()) == null) {
            return "";
        }
        return com.mbridge.msdk.foundation.same.b.a(b2.C());
    }

    @Override // com.mbridge.msdk.newout.RewardVideoListener
    public final void onAdClose(MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
        RewardVideoListener rewardVideoListener = this.d;
        if (rewardVideoListener != null) {
            rewardVideoListener.onAdClose(mBridgeIds, rewardInfo);
        }
    }

    @Override // com.mbridge.msdk.newout.RewardVideoListener
    public final void onAdCloseWithIVReward(MBridgeIds mBridgeIds, boolean z, int i) {
        RewardVideoListener rewardVideoListener = this.d;
        if (rewardVideoListener != null) {
            rewardVideoListener.onAdCloseWithIVReward(mBridgeIds, z, i);
        }
    }

    @Override // com.mbridge.msdk.newout.RewardVideoListener
    public final void onAdShow(MBridgeIds mBridgeIds) {
        try {
            ((MBridgeDailyPlayModel) this.a.a((Object) null, com.mbridge.msdk.newreward.function.c.e.CREATE_DAILY)).insertDailyCap();
        } catch (Exception e) {
            ad.b("RewardVideoController", "updateDailyShowCap error:" + e.getMessage());
        }
        RewardVideoListener rewardVideoListener = this.d;
        if (rewardVideoListener != null) {
            rewardVideoListener.onAdShow(mBridgeIds);
        }
    }

    @Override // com.mbridge.msdk.newout.RewardVideoListener
    public final void onEndcardShow(MBridgeIds mBridgeIds) {
        RewardVideoListener rewardVideoListener = this.d;
        if (rewardVideoListener != null) {
            rewardVideoListener.onEndcardShow(mBridgeIds);
        }
    }

    @Override // com.mbridge.msdk.newout.RewardVideoListener
    public final void onLoadSuccess(MBridgeIds mBridgeIds) {
        RewardVideoListener rewardVideoListener = this.d;
        if (rewardVideoListener != null) {
            rewardVideoListener.onLoadSuccess(mBridgeIds);
        }
    }

    @Override // com.mbridge.msdk.newout.RewardVideoListener
    public final void onShowFail(MBridgeIds mBridgeIds, String str) {
        RewardVideoListener rewardVideoListener = this.d;
        if (rewardVideoListener != null) {
            rewardVideoListener.onShowFail(mBridgeIds, str);
        }
    }

    @Override // com.mbridge.msdk.newout.RewardVideoListener
    public final void onVideoAdClicked(MBridgeIds mBridgeIds) {
        RewardVideoListener rewardVideoListener = this.d;
        if (rewardVideoListener != null) {
            rewardVideoListener.onVideoAdClicked(mBridgeIds);
        }
    }

    @Override // com.mbridge.msdk.newout.RewardVideoListener
    public final void onVideoComplete(MBridgeIds mBridgeIds) {
        RewardVideoListener rewardVideoListener = this.d;
        if (rewardVideoListener != null) {
            rewardVideoListener.onVideoComplete(mBridgeIds);
        }
    }

    @Override // com.mbridge.msdk.newout.RewardVideoListener
    public final void onVideoLoadFail(MBridgeIds mBridgeIds, String str) {
        RewardVideoListener rewardVideoListener = this.d;
        if (rewardVideoListener != null) {
            rewardVideoListener.onVideoLoadFail(mBridgeIds, str);
        }
    }

    @Override // com.mbridge.msdk.newout.RewardVideoListener
    public final void onVideoLoadSuccess(MBridgeIds mBridgeIds) {
        RewardVideoListener rewardVideoListener = this.d;
        if (rewardVideoListener != null) {
            rewardVideoListener.onVideoLoadSuccess(mBridgeIds);
        }
    }

    @Override // com.mbridge.msdk.newreward.b.c
    public final void a(boolean z, String str) {
        f fVar = new f(this.a);
        e eVar = new e(z, this.c.e(), str, this.c.c(), this.c.f());
        eVar.c(this.c.d());
        eVar.d(this.e);
        eVar.b(com.mbridge.msdk.foundation.controller.c.m().k());
        eVar.c(this.c.f() ? 2 : 1);
        eVar.d(com.mbridge.msdk.newreward.function.h.b.a(str));
        eVar.a(this.f);
        eVar.a(this.g, this.h, this.i);
        this.b.a(eVar, fVar);
    }

    @Override // com.mbridge.msdk.newreward.b.c
    public final void a(String str) {
        this.b.c();
    }

    public final void a(int i) {
        this.e = i;
        com.mbridge.msdk.newreward.a.c cVar = this.b;
        if (cVar != null) {
            for (e eVar : cVar.a()) {
                eVar.d(i);
            }
        }
    }

    public final void a(int i, int i2, int i3) {
        this.g = i;
        this.h = i2;
        if (i2 == com.mbridge.msdk.foundation.same.a.J) {
            this.i = i3 < 0 ? 5 : i3;
        }
        if (i2 == com.mbridge.msdk.foundation.same.a.I) {
            this.i = i3 < 0 ? 80 : i3;
        }
        com.mbridge.msdk.newreward.function.h.a.a(this.c.c(), i, i2, i3);
    }

    public final void a(boolean z) {
        this.f = z;
    }

    @Override // com.mbridge.msdk.newreward.b.c
    public final void a(RewardVideoListener rewardVideoListener) {
        this.d = rewardVideoListener;
        this.b.a(this);
    }
}
