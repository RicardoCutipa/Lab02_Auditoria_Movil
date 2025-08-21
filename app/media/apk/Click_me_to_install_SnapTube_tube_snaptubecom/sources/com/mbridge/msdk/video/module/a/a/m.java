package com.mbridge.msdk.video.module.a.a;

import android.os.Handler;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.video.module.MBridgeContainerView;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import java.util.Timer;
import java.util.TimerTask;
/* loaded from: classes3.dex */
public final class m extends o {
    private MBridgeVideoView l;
    private MBridgeContainerView m;
    private int n;

    /* renamed from: o  reason: collision with root package name */
    private Timer f337o;
    private Handler p;
    private boolean q;
    private boolean r;
    private boolean s;
    private int t;
    private int u;
    private MBridgeVideoView.a v;

    public m(MBridgeVideoView mBridgeVideoView, MBridgeContainerView mBridgeContainerView, CampaignEx campaignEx, com.mbridge.msdk.videocommon.b.c cVar, com.mbridge.msdk.videocommon.download.a aVar, String str, String str2, int i, int i2, com.mbridge.msdk.video.module.a.a aVar2, int i3, boolean z, int i4) {
        super(campaignEx, cVar, aVar, str, str2, aVar2, i3, z);
        this.p = new Handler();
        this.q = false;
        this.r = false;
        this.s = false;
        this.l = mBridgeVideoView;
        this.m = mBridgeContainerView;
        this.u = i;
        this.n = i2;
        this.t = i4;
        if (mBridgeVideoView != null) {
            this.q = mBridgeVideoView.getVideoSkipTime() == 0;
        }
        if (mBridgeVideoView == null || mBridgeContainerView == null) {
            this.a = false;
        }
    }

    private void i() {
        try {
            Timer timer = this.f337o;
            if (timer != null) {
                timer.cancel();
                this.f337o = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void j() {
        /*
            r4 = this;
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r4.b
            if (r0 == 0) goto L70
            int r0 = r0.getDynamicTempCode()
            r1 = 5
            if (r0 != r1) goto L70
            com.mbridge.msdk.video.module.MBridgeVideoView r0 = r4.l
            if (r0 == 0) goto L5c
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r0.mCampOrderViewData
            if (r0 == 0) goto L5c
            r0 = 0
            r1 = 0
        L15:
            com.mbridge.msdk.video.module.MBridgeVideoView r2 = r4.l
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r2 = r2.mCampOrderViewData
            int r2 = r2.size()
            if (r1 >= r2) goto L45
            com.mbridge.msdk.video.module.MBridgeVideoView r2 = r4.l
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r2 = r2.mCampOrderViewData
            java.lang.Object r2 = r2.get(r1)
            if (r2 == 0) goto L42
            com.mbridge.msdk.video.module.MBridgeVideoView r2 = r4.l
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r2 = r2.mCampOrderViewData
            java.lang.Object r2 = r2.get(r1)
            com.mbridge.msdk.foundation.entity.CampaignEx r2 = (com.mbridge.msdk.foundation.entity.CampaignEx) r2
            java.lang.String r2 = r2.getId()
            com.mbridge.msdk.foundation.entity.CampaignEx r3 = r4.b
            java.lang.String r3 = r3.getId()
            if (r2 != r3) goto L42
            int r0 = r1 + (-1)
            goto L45
        L42:
            int r1 = r1 + 1
            goto L15
        L45:
            if (r0 < 0) goto L5c
            com.mbridge.msdk.video.module.MBridgeVideoView r1 = r4.l
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r1 = r1.mCampOrderViewData
            java.lang.Object r1 = r1.get(r0)
            if (r1 == 0) goto L5c
            com.mbridge.msdk.video.module.MBridgeVideoView r1 = r4.l
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r1 = r1.mCampOrderViewData
            java.lang.Object r0 = r1.get(r0)
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = (com.mbridge.msdk.foundation.entity.CampaignEx) r0
            goto L5d
        L5c:
            r0 = 0
        L5d:
            if (r0 == 0) goto L70
            com.mbridge.msdk.video.module.MBridgeVideoView r1 = r4.l
            if (r1 == 0) goto L66
            r1.setCampaign(r0)
        L66:
            com.mbridge.msdk.video.module.MBridgeContainerView r1 = r4.m
            if (r1 == 0) goto L6d
            r1.setCampaign(r0)
        L6d:
            r4.a(r0)
        L70:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.module.a.a.m.j():void");
    }

    @Override // com.mbridge.msdk.video.module.a.a.o, com.mbridge.msdk.video.module.a.a.k, com.mbridge.msdk.video.module.a.a.f, com.mbridge.msdk.video.module.a.a
    public final void a(int i, Object obj) {
        Integer num;
        int i2;
        CampaignEx campaignEx;
        if (this.a) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 5) {
                        if (i != 6) {
                            if (i == 8) {
                                MBridgeContainerView mBridgeContainerView = this.m;
                                if (mBridgeContainerView != null) {
                                    if (!mBridgeContainerView.showAlertWebView()) {
                                        MBridgeVideoView mBridgeVideoView = this.l;
                                        if (mBridgeVideoView != null) {
                                            mBridgeVideoView.showAlertView();
                                        }
                                    } else {
                                        MBridgeVideoView mBridgeVideoView2 = this.l;
                                        if (mBridgeVideoView2 != null) {
                                            mBridgeVideoView2.alertWebViewShowed();
                                        }
                                    }
                                } else {
                                    MBridgeVideoView mBridgeVideoView3 = this.l;
                                    if (mBridgeVideoView3 != null) {
                                        mBridgeVideoView3.showAlertView();
                                    }
                                }
                            } else if (i == 20) {
                                if (af.a().a("i_l_s_t_r_i", false) && (obj instanceof MBridgeVideoView.a)) {
                                    this.v = (MBridgeVideoView.a) obj;
                                }
                            } else {
                                switch (i) {
                                    case 10:
                                        this.r = true;
                                        this.l.soundOperate(0, 2);
                                        this.l.progressOperate(0, 2);
                                        break;
                                    case 11:
                                        this.l.videoOperate(3);
                                        this.l.dismissAllAlert();
                                        CampaignEx campaignEx2 = this.b;
                                        if (campaignEx2 != null && campaignEx2.getVideo_end_type() != 3 && this.b.getRewardTemplateMode() != null && this.b.getRewardTemplateMode().f() != 5002010) {
                                            if (this.b.getAdSpaceT() != 2) {
                                                this.l.setVisibility(8);
                                            }
                                        } else {
                                            this.l.setVisibility(0);
                                        }
                                        CampaignEx campaignEx3 = this.b;
                                        if (campaignEx3 != null && campaignEx3.getDynamicTempCode() == 5) {
                                            MBridgeVideoView mBridgeVideoView4 = this.l;
                                            if (mBridgeVideoView4.mCurrPlayNum == mBridgeVideoView4.mCampaignSize) {
                                                MBridgeContainerView mBridgeContainerView2 = this.m;
                                                if (mBridgeContainerView2 != null) {
                                                    mBridgeContainerView2.setRewardStatus(true);
                                                    this.m.showOrderCampView();
                                                    break;
                                                }
                                            }
                                        }
                                        CampaignEx campaignEx4 = this.b;
                                        if (campaignEx4 == null || campaignEx4.getRewardTemplateMode() == null || this.b.getRewardTemplateMode().f() != 5002010) {
                                            if (this.b.getAdSpaceT() == 2) {
                                                this.m.showVideoEndCover();
                                                break;
                                            } else {
                                                this.m.showEndcard(this.b.getVideo_end_type());
                                                break;
                                            }
                                        }
                                        break;
                                    case 12:
                                        h();
                                        this.l.videoOperate(3);
                                        this.l.dismissAllAlert();
                                        if (this.b.getVideo_end_type() != 3) {
                                            this.l.setVisibility(8);
                                        } else {
                                            this.l.setVisibility(0);
                                        }
                                        if (this.r || this.t != 0) {
                                            if (this.b.isDynamicView() && this.b.getDynamicTempCode() == 5 && TextUtils.isEmpty(this.b.getendcard_url())) {
                                                j();
                                                this.t = 0;
                                            }
                                            if (!this.r && this.t == 1) {
                                                g();
                                                f();
                                                e();
                                                if (af.a().a("i_l_s_t_r_i", false) && !this.s) {
                                                    this.s = true;
                                                    MBridgeVideoView.a aVar = this.v;
                                                    if (aVar != null) {
                                                        aVar.a();
                                                    }
                                                }
                                            }
                                            if (this.b.getAdSpaceT() != 2) {
                                                this.m.showEndcard(this.b.getVideo_end_type());
                                                break;
                                            } else {
                                                this.m.showVideoEndCover();
                                                break;
                                            }
                                        }
                                        break;
                                    case 13:
                                        this.l.closeVideoOperate(0, 2);
                                        break;
                                    case 14:
                                        if (!this.q) {
                                            this.l.closeVideoOperate(0, 1);
                                            break;
                                        }
                                        break;
                                    case 15:
                                        if (obj != null && (obj instanceof MBridgeVideoView.b)) {
                                            MBridgeVideoView.b bVar = (MBridgeVideoView.b) obj;
                                            int videoInteractiveType = this.m.getVideoInteractiveType();
                                            if (this.b.getAdSpaceT() == 2) {
                                                this.m.showVideoClickView(1);
                                            } else if (videoInteractiveType >= 0 && bVar.a >= videoInteractiveType) {
                                                this.m.showVideoClickView(1);
                                                this.l.soundOperate(0, 1);
                                            }
                                            this.q = bVar.c;
                                            if (this.b.getDynamicTempCode() == 5) {
                                                int i3 = bVar.a;
                                                int i4 = bVar.b;
                                                if (!this.q && this.l != null && (campaignEx = this.b) != null) {
                                                    int i5 = this.n;
                                                    int i6 = (i5 < 0 || i3 < i5) ? 1 : 2;
                                                    if (i6 != 2 && (campaignEx.getVideoCompleteTime() != 0 ? i3 > this.b.getVideoCompleteTime() : this.l.mCurrPlayNum > 1)) {
                                                        i6 = 2;
                                                    }
                                                    if (i6 != 2 && this.l.mCurrPlayNum > 1 && i3 == i4) {
                                                        i6 = 2;
                                                    }
                                                    if (i6 == 2) {
                                                        this.l.closeVideoOperate(0, i6);
                                                        this.q = true;
                                                        break;
                                                    }
                                                }
                                            } else {
                                                int i7 = this.n;
                                                if (((i7 >= 0 && ((i2 = bVar.a) >= i7 || i2 == bVar.b)) || (this.b.getVideoCompleteTime() > 0 && (bVar.a > this.b.getVideoCompleteTime() || bVar.a == bVar.b))) && !this.q) {
                                                    this.l.closeVideoOperate(0, 2);
                                                    this.q = true;
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                }
                            }
                        }
                    } else if (obj != null && (obj instanceof Integer)) {
                        if (((Integer) obj).intValue() == 1) {
                            num = 2;
                        } else {
                            num = 1;
                        }
                        this.l.soundOperate(num.intValue(), -1);
                    }
                }
                this.l.dismissAllAlert();
                this.l.videoOperate(3);
                CampaignEx campaignEx5 = this.b;
                if (campaignEx5 != null && campaignEx5.isDynamicView() && this.b.getDynamicTempCode() == 5) {
                    if (this.m != null) {
                        MBridgeVideoView mBridgeVideoView5 = this.l;
                        if (mBridgeVideoView5.mCurrPlayNum == mBridgeVideoView5.mCampaignSize) {
                            if (this.b.getAdSpaceT() != 2) {
                                this.m.setRewardStatus(true);
                                this.m.showOrderCampView();
                            }
                            i = 16;
                        }
                    }
                    com.mbridge.msdk.video.bt.module.b.f.a(this.b, this.g, this.l.mCurrentPlayProgressTime);
                }
                if (this.u == 2 && !this.m.endCardShowing() && this.b.getAdSpaceT() != 2) {
                    this.m.showEndcard(this.b.getVideo_end_type());
                }
                i = 16;
            } else if (!this.m.endCardShowing()) {
                int videoInteractiveType2 = this.m.getVideoInteractiveType();
                if (videoInteractiveType2 != -2) {
                    if (videoInteractiveType2 == -1) {
                        if (this.m.isLast()) {
                            this.m.showVideoClickView(1);
                            this.l.soundOperate(0, 1);
                            try {
                                i();
                                this.f337o = new Timer();
                                this.f337o.schedule(new TimerTask() { // from class: com.mbridge.msdk.video.module.a.a.m.1
                                    @Override // java.util.TimerTask, java.lang.Runnable
                                    public final void run() {
                                        try {
                                            m.this.p.post(new Runnable() { // from class: com.mbridge.msdk.video.module.a.a.m.1.1
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    m.this.m.showVideoClickView(-1);
                                                    m.this.l.soundOperate(0, 2);
                                                }
                                            });
                                        } catch (Throwable th) {
                                            if (MBridgeConstans.DEBUG) {
                                                th.printStackTrace();
                                            }
                                        }
                                    }
                                }, 3000L);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        } else {
                            this.m.showVideoClickView(-1);
                            this.l.soundOperate(0, 2);
                            i();
                        }
                    }
                } else if (this.m.miniCardLoaded()) {
                    this.m.showVideoClickView(2);
                }
            }
        }
        super.a(i, obj);
    }
}
