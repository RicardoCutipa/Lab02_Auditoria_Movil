package com.mbridge.msdk.video.module.a.a;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.signal.factory.IJSFactory;
/* loaded from: classes3.dex */
public final class n extends o {
    private IJSFactory l;
    private int m;
    private boolean n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f338o;
    private int p;
    private boolean q;
    private MBridgeVideoView.a r;

    public n(IJSFactory iJSFactory, CampaignEx campaignEx, com.mbridge.msdk.videocommon.b.c cVar, com.mbridge.msdk.videocommon.download.a aVar, String str, String str2, int i, int i2, com.mbridge.msdk.video.module.a.a aVar2, int i3, boolean z, int i4) {
        super(campaignEx, cVar, aVar, str, str2, aVar2, i3, z);
        boolean z2;
        this.n = false;
        this.f338o = false;
        this.q = false;
        this.l = iJSFactory;
        this.m = i;
        if (i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.n = z2;
        this.p = i4;
        if (iJSFactory == null) {
            this.a = false;
        }
    }

    @Override // com.mbridge.msdk.video.module.a.a.o, com.mbridge.msdk.video.module.a.a.k, com.mbridge.msdk.video.module.a.a.f, com.mbridge.msdk.video.module.a.a
    public final void a(int i, Object obj) {
        Integer num;
        int i2;
        int i3 = i;
        if (this.a) {
            String str = "";
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 5) {
                        int i4 = 6;
                        if (i3 != 6) {
                            if (i3 != 8) {
                                if (i3 != 20) {
                                    if (i3 != 114) {
                                        if (i3 != 116) {
                                            switch (i3) {
                                                case 10:
                                                    this.q = true;
                                                    this.l.getJSNotifyProxy().a(0);
                                                    break;
                                                case 11:
                                                case 12:
                                                    this.l.getJSVideoModule().videoOperate(3);
                                                    if (this.b.getVideo_end_type() != 3) {
                                                        if (this.b.getAdSpaceT() != 2) {
                                                            this.l.getJSVideoModule().setVisible(8);
                                                        }
                                                    } else {
                                                        this.l.getJSVideoModule().setVisible(0);
                                                    }
                                                    if (i3 == 12) {
                                                        h();
                                                        i2 = 2;
                                                    } else {
                                                        i2 = 1;
                                                    }
                                                    this.l.getJSNotifyProxy().a(i2);
                                                    if (this.l.getJSCommon().g() == 2) {
                                                        this.l.getJSVideoModule().setVisible(0);
                                                        com.mbridge.msdk.video.signal.j jSVideoModule = this.l.getJSVideoModule();
                                                        this.l.getJSContainerModule().showMiniCard(jSVideoModule.getBorderViewTop(), jSVideoModule.getBorderViewLeft(), jSVideoModule.getBorderViewWidth(), jSVideoModule.getBorderViewHeight(), jSVideoModule.getBorderViewRadius());
                                                    } else if (i3 == 12) {
                                                        if (this.p == 1) {
                                                            if (this.b.getAdSpaceT() != 2) {
                                                                this.l.getJSContainerModule().showEndcard(this.b.getVideo_end_type());
                                                            } else {
                                                                this.l.getJSContainerModule().showVideoEndCover();
                                                            }
                                                        }
                                                    } else if (this.b.getAdSpaceT() != 2) {
                                                        this.l.getJSContainerModule().showEndcard(this.b.getVideo_end_type());
                                                    } else {
                                                        this.l.getJSContainerModule().showVideoEndCover();
                                                    }
                                                    this.l.getJSVideoModule().dismissAllAlert();
                                                    if (i3 == 12 && !this.q && this.p == 1) {
                                                        h();
                                                        g();
                                                        f();
                                                        e();
                                                        if (af.a().a("i_l_s_t_r_i", false) && !this.f338o) {
                                                            this.f338o = true;
                                                            MBridgeVideoView.a aVar = this.r;
                                                            if (aVar != null) {
                                                                aVar.a();
                                                                break;
                                                            }
                                                        }
                                                    }
                                                    break;
                                                case 13:
                                                    if (!this.l.getJSVideoModule().isH5Canvas()) {
                                                        this.l.getJSVideoModule().closeVideoOperate(0, 2);
                                                    }
                                                    this.l.getJSNotifyProxy().a(-1);
                                                    break;
                                                case 14:
                                                    if (!this.n) {
                                                        this.l.getJSVideoModule().closeVideoOperate(0, 1);
                                                        break;
                                                    }
                                                    break;
                                                case 15:
                                                    if (obj != null && (obj instanceof MBridgeVideoView.b)) {
                                                        this.n = true;
                                                        this.l.getJSNotifyProxy().a((MBridgeVideoView.b) obj);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    switch (i3) {
                                                        case 123:
                                                        case 124:
                                                            com.mbridge.msdk.video.signal.g jSNotifyProxy = this.l.getJSNotifyProxy();
                                                            if (i3 == 123) {
                                                                i4 = 7;
                                                            }
                                                            jSNotifyProxy.a(i4, "");
                                                            break;
                                                        case 125:
                                                            this.l.getJSContainerModule().hideAlertWebview();
                                                            break;
                                                    }
                                            }
                                        } else {
                                            com.mbridge.msdk.video.signal.j jSVideoModule2 = this.l.getJSVideoModule();
                                            this.l.getJSContainerModule().configurationChanged(jSVideoModule2.getBorderViewWidth(), jSVideoModule2.getBorderViewHeight(), jSVideoModule2.getBorderViewRadius());
                                        }
                                    } else if (this.l.getJSCommon().g() == 2) {
                                        com.mbridge.msdk.video.signal.j jSVideoModule3 = this.l.getJSVideoModule();
                                        this.l.getJSContainerModule().showMiniCard(jSVideoModule3.getBorderViewTop(), jSVideoModule3.getBorderViewLeft(), jSVideoModule3.getBorderViewWidth(), jSVideoModule3.getBorderViewHeight(), jSVideoModule3.getBorderViewRadius());
                                    }
                                } else if (af.a().a("i_l_s_t_r_i", false) && (obj instanceof MBridgeVideoView.a)) {
                                    this.r = (MBridgeVideoView.a) obj;
                                }
                            } else if (!this.l.getJSContainerModule().showAlertWebView()) {
                                this.l.getJSVideoModule().showAlertView();
                            } else {
                                this.l.getJSVideoModule().alertWebViewShowed();
                            }
                        }
                    } else if (obj != null && (obj instanceof Integer)) {
                        if (((Integer) obj).intValue() == 1) {
                            num = 2;
                        } else {
                            num = 1;
                        }
                        this.l.getJSVideoModule().soundOperate(num.intValue(), -1);
                        com.mbridge.msdk.video.signal.g jSNotifyProxy2 = this.l.getJSNotifyProxy();
                        jSNotifyProxy2.a(5, num + "");
                    }
                }
                this.l.getJSVideoModule().dismissAllAlert();
                if (i3 == 2) {
                    this.l.getJSNotifyProxy().a(2, "");
                }
                this.l.getJSVideoModule().videoOperate(3);
                int i5 = 16;
                if (this.l.getJSCommon().g() != 2) {
                    if (this.b.getVideo_end_type() != 3) {
                        this.l.getJSVideoModule().setVisible(8);
                    } else {
                        this.l.getJSVideoModule().setVisible(0);
                    }
                    if (this.m == 2 && !this.l.getJSContainerModule().endCardShowing() && this.b.getAdSpaceT() != 2) {
                        this.l.getJSContainerModule().showEndcard(this.b.getVideo_end_type());
                        i5 = i3;
                    }
                }
                this.l.getJSNotifyProxy().a(1);
                i3 = i5;
            } else if (!this.l.getJSContainerModule().endCardShowing()) {
                com.mbridge.msdk.video.signal.g jSNotifyProxy3 = this.l.getJSNotifyProxy();
                if (obj != null) {
                    str = obj.toString();
                }
                jSNotifyProxy3.a(1, str);
            }
        }
        super.a(i3, obj);
    }
}
