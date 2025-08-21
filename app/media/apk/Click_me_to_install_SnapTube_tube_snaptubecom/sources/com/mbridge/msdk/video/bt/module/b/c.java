package com.mbridge.msdk.video.bt.module.b;

import com.mbridge.msdk.foundation.tools.ad;
/* loaded from: classes3.dex */
public final class c extends b {
    private com.mbridge.msdk.video.bt.module.a.b a;
    private String d;

    public c(com.mbridge.msdk.video.bt.module.a.b bVar, String str) {
        this.a = bVar;
        this.d = str;
    }

    @Override // com.mbridge.msdk.video.bt.module.b.b, com.mbridge.msdk.video.bt.module.b.h
    public final void a(com.mbridge.msdk.foundation.same.report.d.b bVar) {
        if (this.a != null) {
            ad.a("H5ShowRewardListener", "onAdShow");
            this.a.a(this.d);
        }
    }

    @Override // com.mbridge.msdk.video.bt.module.b.b, com.mbridge.msdk.video.bt.module.b.h
    public final void b(String str, String str2) {
        if (this.a != null) {
            ad.a("H5ShowRewardListener", "onEndcardShow");
            this.a.c(this.d, str, str2);
        }
    }

    @Override // com.mbridge.msdk.video.bt.module.b.b, com.mbridge.msdk.video.bt.module.b.h
    public final void a(com.mbridge.msdk.foundation.same.report.d.b bVar, boolean z, com.mbridge.msdk.videocommon.b.c cVar) {
        if (this.a != null) {
            ad.a("H5ShowRewardListener", "onAdClose");
            this.a.a(this.d, z, cVar);
        }
    }

    @Override // com.mbridge.msdk.video.bt.module.b.b, com.mbridge.msdk.video.bt.module.b.h
    public final void a(com.mbridge.msdk.foundation.same.report.d.b bVar, String str) {
        if (this.a != null) {
            ad.a("H5ShowRewardListener", "onShowFail");
            this.a.a(this.d, str);
        }
    }

    @Override // com.mbridge.msdk.video.bt.module.b.b, com.mbridge.msdk.video.bt.module.b.h
    public final void a(boolean z, String str, String str2) {
        if (this.a != null) {
            ad.a("H5ShowRewardListener", "onVideoAdClicked");
            this.a.a(this.d, str, str2);
        }
    }

    @Override // com.mbridge.msdk.video.bt.module.b.b, com.mbridge.msdk.video.bt.module.b.h
    public final void a(String str, String str2) {
        if (this.a != null) {
            ad.a("H5ShowRewardListener", "onVideoComplete");
            this.a.b(this.d, str, str2);
        }
    }

    @Override // com.mbridge.msdk.video.bt.module.b.b, com.mbridge.msdk.video.bt.module.b.h
    public final void a(int i, String str, String str2) {
        if (this.a != null) {
            ad.a("H5ShowRewardListener", "onAutoLoad");
            this.a.a(this.d, i, str, str2);
        }
    }
}
