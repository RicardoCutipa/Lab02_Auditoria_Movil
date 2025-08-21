package com.mbridge.msdk.mbbanner.a;

import android.text.TextUtils;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.c.j;
import com.mbridge.msdk.c.k;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.aq;
import com.mbridge.msdk.mbbanner.common.a.b;
import com.mbridge.msdk.mbbanner.common.c.c;
import com.mbridge.msdk.out.BannerAdListener;
import com.mbridge.msdk.out.BannerSize;
import com.mbridge.msdk.out.MBBannerView;
import com.mbridge.msdk.out.MBridgeIds;
import com.snaptube.ads.mraid.SnapAdConstants;
import java.util.List;
import org.mozilla.javascript.Context;
/* loaded from: classes3.dex */
public final class a {
    private static String a = "BannerController";
    private String b;
    private String c;
    private MBridgeIds d;
    private boolean e;
    private int f;
    private MBBannerView g;
    private int h;
    private int i;
    private int j;
    private BannerAdListener l;
    private CampaignUnit m;
    private c n;

    /* renamed from: o  reason: collision with root package name */
    private k f304o;
    private j p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private boolean u;
    private int k = -1;
    private com.mbridge.msdk.mbbanner.common.b.c v = new com.mbridge.msdk.mbbanner.common.b.c() { // from class: com.mbridge.msdk.mbbanner.a.a.1
        @Override // com.mbridge.msdk.mbbanner.common.b.c
        public final void a(List<CampaignEx> list) {
            if (a.this.l != null) {
                a.this.l.onLoadSuccessed(a.this.d);
            }
            ad.b(a.a, "onShowSuccessed:");
        }

        @Override // com.mbridge.msdk.mbbanner.common.b.c
        public final void b() {
            if (a.this.l != null) {
                a.this.l.onLeaveApp(a.this.d);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.b.c
        public final void c() {
            if (a.this.l != null) {
                a.this.l.showFullScreen(a.this.d);
                a.this.u = true;
                com.mbridge.msdk.mbbanner.common.c.a.a().a(2, a.this.c, a.this.b, null, null);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.b.c
        public final void d() {
            if (a.this.l != null) {
                a.this.l.closeFullScreen(a.this.d);
                a.this.u = false;
                com.mbridge.msdk.mbbanner.common.c.a a2 = com.mbridge.msdk.mbbanner.common.c.a.a();
                String str = a.this.c;
                String str2 = a.this.b;
                a2.a(3, str, str2, new b(a.this.i + SnapAdConstants.KEY_X + a.this.h, a.this.j * 1000), a.this.w);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.b.c
        public final void e() {
            if (a.this.l != null) {
                a.this.l.onCloseBanner(a.this.d);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.b.c
        public final void a(CampaignEx campaignEx) {
            a.this.d();
            if (a.this.l != null) {
                a.this.l.onLogImpression(a.this.d);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.b.c
        public final void a(String str) {
            a.this.b(str);
        }

        @Override // com.mbridge.msdk.mbbanner.common.b.c
        public final void a() {
            if (a.this.l != null) {
                a.this.l.onClick(a.this.d);
            }
        }
    };
    private com.mbridge.msdk.mbbanner.common.b.b w = new com.mbridge.msdk.mbbanner.common.b.b() { // from class: com.mbridge.msdk.mbbanner.a.a.2
        @Override // com.mbridge.msdk.mbbanner.common.b.b
        public final void a(String str, CampaignUnit campaignUnit, boolean z) {
            a.this.m = campaignUnit;
        }

        @Override // com.mbridge.msdk.mbbanner.common.b.b
        public final void b(com.mbridge.msdk.foundation.c.b bVar) {
            boolean z;
            CampaignEx campaignEx;
            if (a.this.l != null) {
                a.this.l.onLoadFailed(a.this.d, "banner res load failed");
            }
            a.this.d();
            String str = "";
            if (bVar != null) {
                String b = bVar.b();
                if (!TextUtils.isEmpty(b)) {
                    str = b;
                }
                z = bVar.e();
                campaignEx = bVar.c();
            } else {
                z = false;
                campaignEx = null;
            }
            q.a(com.mbridge.msdk.foundation.controller.c.m().c(), str, a.this.b, z, campaignEx);
        }

        @Override // com.mbridge.msdk.mbbanner.common.b.b
        public final void a(com.mbridge.msdk.foundation.c.b bVar) {
            String str;
            CampaignEx campaignEx;
            boolean z;
            str = "";
            if (bVar != null) {
                String b = bVar.b();
                str = TextUtils.isEmpty(b) ? "" : b;
                campaignEx = bVar.c();
                z = bVar.e();
            } else {
                campaignEx = null;
                z = false;
            }
            if (a.this.l != null) {
                a.this.l.onLoadFailed(a.this.d, str);
            }
            a.this.d();
            try {
                q.a(com.mbridge.msdk.foundation.controller.c.m().c(), str, a.this.b, z, campaignEx);
            } catch (Exception unused) {
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.b.b
        public final void a(String str, boolean z) {
            if (a.this.m != null) {
                try {
                    q.a(com.mbridge.msdk.foundation.controller.c.m().c(), a.this.m.getAds(), a.this.b, z);
                } catch (Exception unused) {
                }
            }
            if (a.this.g != null) {
                a.this.t = true;
                a.this.i();
            }
        }
    };

    public a(MBBannerView mBBannerView, BannerSize bannerSize, String str, String str2) {
        this.g = mBBannerView;
        if (bannerSize != null) {
            this.h = bannerSize.getHeight();
            this.i = bannerSize.getWidth();
        }
        this.b = str2;
        str = TextUtils.isEmpty(str) ? "" : str;
        this.c = str;
        this.d = new MBridgeIds(str, this.b);
        String k = com.mbridge.msdk.foundation.controller.c.m().k();
        String b = com.mbridge.msdk.foundation.controller.c.m().b();
        if (this.p == null) {
            this.p = new j();
        }
        this.p.a(com.mbridge.msdk.foundation.controller.c.m().c(), k, b, this.b);
        h();
    }

    private int b(int i) {
        if (i > 0) {
            if (i < 10) {
                return 10;
            }
            return i > 180 ? Context.VERSION_1_8 : i;
        }
        return i;
    }

    private void h() {
        k d = h.a().d(com.mbridge.msdk.foundation.controller.c.m().k(), this.b);
        this.f304o = d;
        if (d == null) {
            this.f304o = k.d(this.b);
        }
        if (this.k == -1) {
            this.j = b(this.f304o.q());
        }
        if (this.f == 0) {
            boolean z = this.f304o.f() == 1;
            this.e = z;
            c cVar = this.n;
            if (cVar != null) {
                cVar.a(z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        if (this.s || !this.t) {
            return;
        }
        MBBannerView mBBannerView = this.g;
        if (this.m != null) {
            if (this.n == null) {
                this.n = new c(mBBannerView, this.v, this.c, this.b, this.e, this.f304o);
            }
            this.n.b(this.q);
            this.n.c(this.r);
            this.n.a(this.e, this.f);
            this.n.a(this.m);
        } else {
            b("banner show failed because campain is exception");
        }
        this.t = false;
    }

    private void j() {
        MBBannerView mBBannerView = this.g;
        if (mBBannerView != null) {
            if (this.q && this.r && !this.u && !aq.a(mBBannerView, 1)) {
                com.mbridge.msdk.mbbanner.common.c.a a2 = com.mbridge.msdk.mbbanner.common.c.a.a();
                String str = this.c;
                String str2 = this.b;
                a2.a(3, str, str2, new b(this.i + SnapAdConstants.KEY_X + this.h, this.j * 1000), this.w);
            } else {
                com.mbridge.msdk.mbbanner.common.c.a.a().a(2, this.c, this.b, null, null);
            }
            if (this.q) {
                return;
            }
            com.mbridge.msdk.mbbanner.common.c.a.a().a(4, this.c, this.b, null, null);
            com.mbridge.msdk.mbbanner.common.c.a.a().a(this.b);
        }
    }

    private void k() {
        j();
        c cVar = this.n;
        if (cVar != null) {
            cVar.b(this.q);
            this.n.c(this.r);
        }
    }

    public final void c() {
        this.s = true;
        if (this.l != null) {
            this.l = null;
        }
        if (this.w != null) {
            this.w = null;
        }
        if (this.v != null) {
            this.v = null;
        }
        if (this.g != null) {
            this.g = null;
        }
        com.mbridge.msdk.mbbanner.common.c.a.a().a(4, this.c, this.b, null, null);
        com.mbridge.msdk.mbbanner.common.c.a.a().a(this.b);
        com.mbridge.msdk.mbbanner.common.c.a.a().b();
        c cVar = this.n;
        if (cVar != null) {
            cVar.a();
        }
    }

    public final void d() {
        if (this.s) {
            return;
        }
        j();
        h();
        b bVar = new b(this.i + SnapAdConstants.KEY_X + this.h, this.j * 1000);
        bVar.b(this.c);
        bVar.a(true);
        com.mbridge.msdk.mbbanner.common.c.a.a().b(this.c, this.b, bVar, this.w);
    }

    public final void e() {
        com.mbridge.msdk.mbbanner.common.c.a a2 = com.mbridge.msdk.mbbanner.common.c.a.a();
        String str = this.c;
        String str2 = this.b;
        a2.a(4, str, str2, new b(this.i + SnapAdConstants.KEY_X + this.h, this.j * 1000), this.w);
    }

    public final void f() {
        com.mbridge.msdk.mbbanner.common.c.a a2 = com.mbridge.msdk.mbbanner.common.c.a.a();
        String str = this.c;
        String str2 = this.b;
        a2.a(3, str, str2, new b(this.i + SnapAdConstants.KEY_X + this.h, this.j * 1000), this.w);
    }

    public final String b() {
        CampaignUnit campaignUnit = this.m;
        if (campaignUnit != null) {
            return com.mbridge.msdk.foundation.same.b.a(campaignUnit.getAds());
        }
        return "";
    }

    public final String a() {
        CampaignUnit campaignUnit = this.m;
        if (campaignUnit != null && campaignUnit.getRequestId() != null) {
            return this.m.getRequestId();
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        BannerAdListener bannerAdListener = this.l;
        if (bannerAdListener != null) {
            bannerAdListener.onLoadFailed(this.d, str);
        }
        String str2 = a;
        ad.b(str2, "showFailed:" + str);
        d();
    }

    public final void a(BannerSize bannerSize) {
        if (bannerSize != null) {
            this.h = bannerSize.getHeight();
            this.i = bannerSize.getWidth();
        }
    }

    public final void a(int i) {
        int b = b(i);
        this.k = b;
        this.j = b;
    }

    public final void b(boolean z) {
        this.q = z;
        k();
        i();
    }

    public final void a(boolean z) {
        this.e = z;
        this.f = z ? 1 : 2;
    }

    public final void a(String str) {
        boolean z;
        if (this.h >= 1 && this.i >= 1) {
            try {
                z = com.mbridge.msdk.mbsignalcommon.webEnvCheck.a.a(com.mbridge.msdk.foundation.controller.c.m().c());
            } catch (Exception unused) {
                z = false;
            }
            if (!z) {
                BannerAdListener bannerAdListener = this.l;
                if (bannerAdListener != null) {
                    bannerAdListener.onLoadFailed(this.d, "banner load failed because WebView is not available");
                    return;
                }
                return;
            }
            b bVar = new b(this.i + SnapAdConstants.KEY_X + this.h, this.j * 1000);
            bVar.a(str);
            bVar.b(this.c);
            com.mbridge.msdk.mbbanner.common.c.a.a().a(this.c, this.b, bVar, this.w);
            com.mbridge.msdk.mbbanner.common.c.a.a().a(1, this.c, this.b, bVar, this.w);
            return;
        }
        BannerAdListener bannerAdListener2 = this.l;
        if (bannerAdListener2 != null) {
            bannerAdListener2.onLoadFailed(this.d, "banner load failed because params are exception");
        }
    }

    public final void c(boolean z) {
        this.r = z;
        k();
    }

    public final void a(BannerAdListener bannerAdListener) {
        this.l = bannerAdListener;
    }

    public final void a(int i, int i2, int i3, int i4) {
        c cVar = this.n;
        if (cVar != null) {
            cVar.a(i, i2, i3, i4);
        }
    }
}
