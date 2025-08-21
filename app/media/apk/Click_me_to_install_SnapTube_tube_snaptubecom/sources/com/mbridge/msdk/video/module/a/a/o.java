package com.mbridge.msdk.video.module.a.a;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.db.p;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import java.io.File;
import java.util.Map;
/* loaded from: classes3.dex */
public class o extends k {
    protected int k;
    private boolean l;
    private boolean m;
    private boolean n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f339o;
    private boolean p;
    private boolean q;
    private Map<Integer, String> r;
    private MBridgeVideoView.a s;
    private int t;

    public o(CampaignEx campaignEx, com.mbridge.msdk.videocommon.b.c cVar, com.mbridge.msdk.videocommon.download.a aVar, String str, String str2, com.mbridge.msdk.video.module.a.a aVar2, int i, boolean z) {
        super(campaignEx, aVar, cVar, str, str2, aVar2, i, z);
        this.q = false;
        this.k = 0;
        this.t = -1;
        if (this.a) {
            this.r = campaignEx.getAdvImpList();
        }
        this.k = campaignEx.getVideoCompleteTime();
    }

    @Override // com.mbridge.msdk.video.module.a.a.k, com.mbridge.msdk.video.module.a.a.f, com.mbridge.msdk.video.module.a.a
    public void a(int i, final Object obj) {
        int i2;
        CampaignEx campaignEx;
        try {
            if (i != 2) {
                int i3 = 0;
                if (i != 20) {
                    if (i != 130) {
                        if (i != 6) {
                            if (i != 7) {
                                if (i != 15) {
                                    if (i != 16) {
                                        switch (i) {
                                            case 11:
                                                com.mbridge.msdk.videocommon.download.b.getInstance().b(false);
                                                d();
                                                break;
                                            case 12:
                                                Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.video.module.a.a.o.1
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        Object obj2 = obj;
                                                        if (obj2 != null && (obj2 instanceof String)) {
                                                            o.this.a((String) obj2);
                                                        }
                                                    }
                                                };
                                                com.mbridge.msdk.foundation.controller.d.a();
                                                com.mbridge.msdk.foundation.same.f.b.b().execute(runnable);
                                                d();
                                                b();
                                                c();
                                                Runnable runnable2 = new Runnable() { // from class: com.mbridge.msdk.video.module.a.a.k.4
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        com.mbridge.msdk.videocommon.download.a aVar;
                                                        try {
                                                            if (af.a().a("c_r_v_f_w_s_e", false)) {
                                                                return;
                                                            }
                                                            k kVar = this;
                                                            if (kVar.a && (aVar = kVar.e) != null) {
                                                                if (aVar.l() != null && !TextUtils.isEmpty(this.e.l().getVideoUrlEncode())) {
                                                                    p.a(com.mbridge.msdk.foundation.db.h.a(com.mbridge.msdk.foundation.controller.c.m().c())).b(this.e.l().getVideoUrlEncode());
                                                                }
                                                                if (!TextUtils.isEmpty(this.e.h())) {
                                                                    File file = new File(this.e.h());
                                                                    if (file.exists() && file.isFile() && file.delete()) {
                                                                        ad.a("NotifyListener", "DEL File :" + file.getAbsolutePath());
                                                                    }
                                                                }
                                                            }
                                                        } catch (Exception e) {
                                                            e.printStackTrace();
                                                        }
                                                    }
                                                };
                                                com.mbridge.msdk.foundation.controller.d.a();
                                                com.mbridge.msdk.foundation.same.f.b.b().execute(runnable2);
                                                com.mbridge.msdk.videocommon.download.b.getInstance().b(false);
                                                break;
                                            case 13:
                                                b();
                                                c();
                                                break;
                                        }
                                    }
                                } else {
                                    g();
                                    f();
                                    e();
                                    if (af.a().a("i_l_s_t_r_i", false) && !this.f339o) {
                                        this.f339o = true;
                                        MBridgeVideoView.a aVar = this.s;
                                        if (aVar != null) {
                                            aVar.a();
                                        }
                                    }
                                    if (obj != null && (obj instanceof MBridgeVideoView.b)) {
                                        int i4 = ((MBridgeVideoView.b) obj).a;
                                        i3 = ((MBridgeVideoView.b) obj).b;
                                        i2 = i4;
                                    } else {
                                        i2 = 0;
                                    }
                                    if (i3 == 0 && (campaignEx = this.b) != null) {
                                        i3 = campaignEx.getVideoLength();
                                    }
                                    com.mbridge.msdk.video.module.b.b.a(com.mbridge.msdk.foundation.controller.c.m().c(), this.b, i2, i3, this.j);
                                    com.mbridge.msdk.video.module.b.b.a(this.b, this.r, this.g, i2);
                                    if (!this.p) {
                                        this.p = true;
                                        com.mbridge.msdk.video.module.b.b.a(this.b, this.g);
                                    }
                                    if (!this.q) {
                                        int i5 = this.k;
                                        if (i5 != 0) {
                                            i3 = i5;
                                        }
                                        if (i2 >= i3) {
                                            this.q = true;
                                            i = 17;
                                        }
                                    }
                                    ad.b("NotifyListener", "onPlayProgress:" + i2);
                                    this.t = i2;
                                }
                            } else if (this.a && obj != null && (obj instanceof Integer)) {
                                int intValue = ((Integer) obj).intValue();
                                if (intValue == 2) {
                                    if (!this.m) {
                                        this.m = true;
                                        com.mbridge.msdk.video.module.b.b.b(com.mbridge.msdk.foundation.controller.c.m().c(), this.b);
                                    }
                                } else if (intValue == 1 && !this.l) {
                                    this.l = true;
                                    com.mbridge.msdk.video.module.b.b.c(com.mbridge.msdk.foundation.controller.c.m().c(), this.b);
                                }
                            }
                        }
                    } else if (obj instanceof Integer) {
                        this.k = ((Integer) obj).intValue();
                    }
                } else if (af.a().a("i_l_s_t_r_i", false) && (obj instanceof MBridgeVideoView.a)) {
                    this.s = (MBridgeVideoView.a) obj;
                }
                this.i.a(i, obj);
            }
            if (this.a && !this.n) {
                this.n = true;
                d();
                com.mbridge.msdk.video.module.b.b.e(com.mbridge.msdk.foundation.controller.c.m().c(), this.b);
            }
            this.i.a(i, obj);
        } catch (Throwable th) {
            ad.a("NotifyListener", th.getMessage(), th);
        }
    }
}
