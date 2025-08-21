package com.mbridge.msdk.video.module;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.mmadbridge.adsession.media.InteractionType;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.g;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.c.i;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeSegmentsProgressBar;
import com.mbridge.msdk.dycreator.baseview.cusview.SoundImageView;
import com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewBehaviourListener;
import com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewParameters;
import com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.d.d;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.ai;
import com.mbridge.msdk.foundation.tools.an;
import com.mbridge.msdk.foundation.tools.ao;
import com.mbridge.msdk.foundation.tools.o;
import com.mbridge.msdk.foundation.tools.v;
import com.mbridge.msdk.mbsignalcommon.commonwebview.CollapsibleWebView;
import com.mbridge.msdk.mbsignalcommon.commonwebview.CommonWebView;
import com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener;
import com.mbridge.msdk.playercommon.PlayerView;
import com.mbridge.msdk.video.signal.j;
import com.mbridge.msdk.widget.FeedBackButton;
import com.mbridge.msdk.widget.dialog.MBAlertDialog;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.pubnative.library.request.PubnativeAsset;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.hc;
import o.zl4;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class MBridgeVideoView extends MBridgeBaseView implements j {
    private static long aS = 0;
    private static int n = 0;

    /* renamed from: o  reason: collision with root package name */
    private static int f335o = 0;
    private static int p = 0;
    private static int q = 0;
    private static int r = 0;
    private static boolean s = false;
    private FeedBackButton A;
    private ImageView B;
    private MBridgeSegmentsProgressBar C;
    private com.mbridge.msdk.video.module.a.a D;
    private a E;
    private boolean F;
    private com.mbridge.msdk.video.dynview.e.a G;
    private int H;
    private boolean I;
    private FrameLayout J;
    private MBridgeClickCTAView K;
    private com.mbridge.msdk.video.signal.factory.b L;
    private int M;
    private int N;
    private RelativeLayout O;
    private boolean P;
    private boolean Q;
    private boolean R;
    private String S;
    private int T;
    private int U;
    private int V;
    private MBAlertDialog W;
    private boolean aA;
    private boolean aB;
    private boolean aC;
    private boolean aD;
    private boolean aE;
    private AlphaAnimation aF;
    private MBridgeBaitClickView aG;
    private int aH;
    private int aI;
    private int aJ;
    private int aK;
    private AcquireRewardPopViewParameters aL;
    private MBAcquireRewardPopView aM;
    private boolean aN;
    private RelativeLayout aO;
    private CollapsibleWebView aP;
    private RelativeLayout aQ;
    private boolean aR;
    private int aT;
    private boolean aU;
    private c aV;
    private boolean aW;
    private Runnable aX;
    private final Runnable aY;
    private com.mbridge.msdk.widget.dialog.a aa;
    private String ab;
    private double ac;
    private double ad;
    private boolean ae;
    private boolean af;
    private boolean ag;
    private boolean ah;
    private boolean ai;
    private boolean aj;
    private boolean ak;
    private boolean al;
    private boolean am;
    private int an;
    private boolean ao;
    private int ap;
    private hc aq;
    private zl4 ar;
    private String as;
    private int at;
    private int au;
    private int av;
    private boolean aw;
    private boolean ax;
    private boolean ay;
    private boolean az;
    public List<CampaignEx> mCampOrderViewData;
    public int mCampaignSize;
    public int mCurrPlayNum;
    public int mCurrentPlayProgressTime;
    public int mMuteSwitch;
    private PlayerView t;
    private SoundImageView u;
    private TextView v;
    private View w;
    private RelativeLayout x;
    private ImageView y;
    private ProgressBar z;

    /* renamed from: com.mbridge.msdk.video.module.MBridgeVideoView$4  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass4 implements com.mbridge.msdk.foundation.same.c.c {
        public AnonymousClass4() {
        }

        @Override // com.mbridge.msdk.foundation.same.c.c
        public final void onFailedLoad(String str, String str2) {
            ad.b(MBridgeBaseView.TAG, str);
        }

        @Override // com.mbridge.msdk.foundation.same.c.c
        public final void onSuccessLoad(final Bitmap bitmap, String str) {
            if (bitmap != null) {
                try {
                    if (!bitmap.isRecycled() && MBridgeVideoView.this.y != null) {
                        com.mbridge.msdk.foundation.same.f.b.a().execute(new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.4.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    final Bitmap a = o.a(bitmap, 10);
                                    MBridgeVideoView.this.y.post(new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.4.1.1
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            MBridgeVideoView.this.y.setVisibility(0);
                                            MBridgeVideoView.this.y.setImageBitmap(a);
                                        }
                                    });
                                } catch (Exception e) {
                                    ad.b(MBridgeBaseView.TAG, e.getMessage());
                                }
                            }
                        });
                    }
                } catch (Throwable th) {
                    ad.b(MBridgeBaseView.TAG, th.getMessage());
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface a {
        void a();
    }

    /* loaded from: classes3.dex */
    public static class b {
        public int a;
        public int b;
        public boolean c;

        public final String toString() {
            return "ProgressData{curPlayPosition=" + this.a + ", allDuration=" + this.b + '}';
        }
    }

    /* loaded from: classes3.dex */
    public static final class c extends DefaultVideoPlayerStatusListener {
        private MBridgeVideoView a;
        private int b;
        private int c;
        private int d;
        private boolean e;
        private zl4 f;
        private boolean k;
        private String l;
        private CampaignEx m;
        private int n;

        /* renamed from: o  reason: collision with root package name */
        private int f336o;
        private b g = new b();
        private boolean h = false;
        private boolean i = false;
        private boolean j = false;
        private boolean p = false;

        public c(MBridgeVideoView mBridgeVideoView) {
            this.a = mBridgeVideoView;
            if (mBridgeVideoView != null) {
                this.l = mBridgeVideoView.getUnitId();
                this.m = mBridgeVideoView.getCampaign();
            }
        }

        private void d() {
            MBridgeVideoView mBridgeVideoView = this.a;
            if (mBridgeVideoView == null) {
                return;
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) mBridgeVideoView.v.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -2;
                layoutParams.height = ai.a(com.mbridge.msdk.foundation.controller.c.m().c(), 25.0f);
                this.a.v.setLayoutParams(layoutParams);
            }
            int a = ai.a(com.mbridge.msdk.foundation.controller.c.m().c(), 5.0f);
            this.a.v.setPadding(a, 0, a, 0);
        }

        public final int b() {
            return this.d;
        }

        public final void c() {
            this.a = null;
            boolean unused = MBridgeVideoView.s = false;
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onBufferingEnd() {
            try {
                super.onBufferingEnd();
                zl4 zl4Var = this.f;
                if (zl4Var != null) {
                    zl4Var.b();
                    ad.a("omsdk", "play:  videoEvents.bufferFinish()");
                }
                this.a.e.a(14, "");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onBufferingStart(String str) {
            try {
                super.onBufferingStart(str);
                zl4 zl4Var = this.f;
                if (zl4Var != null) {
                    zl4Var.c();
                }
                this.a.e.a(13, "");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onPlayCompleted() {
            MBridgeVideoView mBridgeVideoView;
            super.onPlayCompleted();
            this.a.aA = true;
            CampaignEx campaignEx = this.m;
            if (campaignEx != null) {
                if (this.k && campaignEx.getRewardTemplateMode() != null && this.m.getRewardTemplateMode().f() == 5002010) {
                    this.a.v.setText(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                } else {
                    this.a.v.setText(v.a(com.mbridge.msdk.foundation.controller.c.m().c(), "mbridge_reward_video_view_reward_time_complete", "string"));
                }
                this.m.setVideoPlayProgress(100);
                if (this.m.getAdSpaceT() == 2) {
                    this.a.w.setVisibility(4);
                    if (this.a.A != null) {
                        this.a.A.setClickable(false);
                    }
                    if (this.a.u != null) {
                        this.a.u.setClickable(false);
                    }
                }
            } else {
                this.a.v.setText(MBridgeConstans.ENDCARD_URL_TYPE_PL);
            }
            zl4 zl4Var = this.f;
            if (zl4Var != null) {
                zl4Var.d();
                ad.a("omsdk", "play:  videoEvents.complete()");
            }
            this.a.t.setClickable(false);
            String b = this.a.b(true);
            CampaignEx campaignEx2 = this.m;
            if (campaignEx2 != null && campaignEx2.getRewardTemplateMode() != null && this.m.getRewardTemplateMode().f() == 5002010) {
                this.a.j();
            }
            CampaignEx campaignEx3 = this.m;
            if (campaignEx3 != null && campaignEx3.getDynamicTempCode() == 5 && (mBridgeVideoView = this.a) != null && mBridgeVideoView.G != null) {
                MBridgeVideoView mBridgeVideoView2 = this.a;
                if (mBridgeVideoView2.mCampaignSize > mBridgeVideoView2.mCurrPlayNum) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("position", Integer.valueOf(this.a.mCurrPlayNum));
                    int i = this.a.mMuteSwitch;
                    if (i != 0) {
                        hashMap.put(CampaignEx.JSON_NATIVE_VIDEO_MUTE, Integer.valueOf(i));
                    }
                    this.a.G.a(hashMap);
                    return;
                }
            }
            MBridgeVideoView mBridgeVideoView3 = this.a;
            if (mBridgeVideoView3 != null) {
                mBridgeVideoView3.e.a(121, "");
                this.a.e.a(11, b);
            }
            int i2 = this.c;
            this.b = i2;
            this.a.mCurrentPlayProgressTime = i2;
            boolean unused = MBridgeVideoView.s = true;
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onPlayError(String str) {
            ad.b("DefaultVideoPlayerStatusListener", "errorStr" + str);
            super.onPlayError(str);
            MBridgeVideoView mBridgeVideoView = this.a;
            if (mBridgeVideoView != null) {
                mBridgeVideoView.e.a(12, str);
            }
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onPlayProgress(int i, int i2) {
            int i3;
            String str;
            CampaignEx campaignEx;
            int i4;
            int i5;
            StringBuilder sb;
            String str2;
            int i6;
            StringBuilder sb2;
            int i7 = 0;
            super.onPlayProgress(i, i2);
            if (MBridgeVideoView.aS == 0) {
                long unused = MBridgeVideoView.aS = System.currentTimeMillis();
            }
            if (this.a.f) {
                CampaignEx campaignEx2 = this.m;
                if (campaignEx2 != null) {
                    i4 = campaignEx2.getVideoCompleteTime();
                    if (i4 <= 0) {
                        i4 = i2;
                    }
                    com.mbridge.msdk.foundation.d.b.a().b(this.m.getCampaignUnitId() + "_1", i);
                } else {
                    i4 = 0;
                }
                CampaignEx campaignEx3 = this.m;
                String str3 = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                if (campaignEx3 != null && campaignEx3.isDynamicView() && this.m.getDynamicTempCode() == 5) {
                    try {
                        int i8 = this.a.H;
                        MBridgeVideoView mBridgeVideoView = this.a;
                        if (mBridgeVideoView != null) {
                            String str4 = (String) mBridgeVideoView.getContext().getResources().getText(v.a(com.mbridge.msdk.foundation.controller.c.m().c(), "mbridge_reward_video_view_reward_time_complete", "string"));
                            String str5 = (String) this.a.getContext().getResources().getText(v.a(com.mbridge.msdk.foundation.controller.c.m().c(), "mbridge_reward_video_view_reward_time_left", "string"));
                            if (i4 >= 0) {
                                if (this.m.getUseSkipTime() == 1) {
                                    int min = Math.min(this.a.T, i4);
                                    if (min < i4 && min > 0) {
                                        i6 = min - i;
                                        if (i6 <= 0) {
                                            i6 = i4 - i;
                                            if (this.k) {
                                                this.a.v.setVisibility(4);
                                            }
                                        } else {
                                            str5 = (String) this.a.getContext().getResources().getText(v.a(com.mbridge.msdk.foundation.controller.c.m().c(), "mbridge_reward_video_view_reward_time_left_skip_time", "string"));
                                        }
                                    } else {
                                        i6 = i4 - i;
                                        if (this.k) {
                                            if (i6 <= 0) {
                                                this.a.v.setVisibility(4);
                                            } else {
                                                str5 = (String) this.a.getContext().getResources().getText(v.a(com.mbridge.msdk.foundation.controller.c.m().c(), "mbridge_reward_video_view_reward_time_left_skip_time", "string"));
                                            }
                                        }
                                    }
                                } else {
                                    i6 = i4 - i;
                                }
                                if (i6 > 0) {
                                    str4 = i6 + str5;
                                }
                            } else {
                                i6 = i8 - i;
                                if (i6 <= 0) {
                                    if (i4 <= 0) {
                                        this.g.a = i;
                                        this.a.v.setText(str3);
                                        if (this.a.z != null && this.a.z.getVisibility() == 0) {
                                            this.a.z.setProgress(i);
                                        }
                                        if (i6 < this.a.aK && this.a.aM != null && this.a.R) {
                                            this.a.aM.onTimeLessThanReduce(i6);
                                        }
                                    }
                                } else {
                                    if (i4 <= 0) {
                                        sb2 = new StringBuilder();
                                        sb2.append(i6);
                                        sb2.append("");
                                    } else {
                                        sb2 = new StringBuilder();
                                        sb2.append(i6);
                                        sb2.append(str5);
                                    }
                                    str4 = sb2.toString();
                                }
                            }
                            str3 = str4;
                            this.g.a = i;
                            this.a.v.setText(str3);
                            if (this.a.z != null) {
                                this.a.z.setProgress(i);
                            }
                            if (i6 < this.a.aK) {
                                this.a.aM.onTimeLessThanReduce(i6);
                            }
                        }
                    } catch (Exception e) {
                        ad.b("DefaultVideoPlayerStatusListener", e.getMessage());
                    }
                } else {
                    MBridgeVideoView mBridgeVideoView2 = this.a;
                    if (mBridgeVideoView2 != null) {
                        if (this.k) {
                            str2 = String.format("%s", Integer.valueOf(i2 - i));
                        } else {
                            if (i4 > i2) {
                                i4 = i2;
                            }
                            if (i4 <= 0) {
                                i5 = i2 - i;
                            } else {
                                i5 = i4 - i;
                            }
                            if (i5 <= 0) {
                                if (i4 > 0) {
                                    str3 = (String) mBridgeVideoView2.getContext().getResources().getText(v.a(com.mbridge.msdk.foundation.controller.c.m().c(), "mbridge_reward_video_view_reward_time_complete", "string"));
                                }
                            } else {
                                if (i4 <= 0) {
                                    sb = new StringBuilder();
                                    sb.append(i5);
                                    sb.append("");
                                } else {
                                    sb = new StringBuilder();
                                    sb.append(i5);
                                    sb.append((String) this.a.getContext().getResources().getText(v.a(com.mbridge.msdk.foundation.controller.c.m().c(), "mbridge_reward_video_view_reward_time_left", "string")));
                                }
                                str3 = sb.toString();
                                i7 = i5;
                            }
                            if (i7 < this.a.aK && this.a.aM != null && this.a.R) {
                                this.a.aM.onTimeLessThanReduce(i7);
                            }
                            str2 = str3;
                        }
                        CampaignEx campaignEx4 = this.m;
                        if (campaignEx4 != null && campaignEx4.getUseSkipTime() == 1) {
                            int min2 = Math.min(this.a.T, i2);
                            if (min2 < i4 && min2 >= 0) {
                                int i9 = min2 - i;
                                if (i9 > 0) {
                                    str2 = i9 + ((String) this.a.getContext().getResources().getText(v.a(com.mbridge.msdk.foundation.controller.c.m().c(), "mbridge_reward_video_view_reward_time_left_skip_time", "string")));
                                } else if (this.k && i9 == 0) {
                                    this.a.v.setVisibility(4);
                                }
                            } else {
                                int i10 = i4 - i;
                                if (this.k) {
                                    if (i10 > 0) {
                                        str2 = i10 + ((String) this.a.getContext().getResources().getText(v.a(com.mbridge.msdk.foundation.controller.c.m().c(), "mbridge_reward_video_view_reward_time_left_skip_time", "string")));
                                    } else if (i10 == 0) {
                                        this.a.v.setVisibility(4);
                                    }
                                }
                            }
                        }
                        this.a.v.setText(str2);
                        if (this.a.z != null && this.a.z.getVisibility() == 0) {
                            this.a.z.setProgress(i);
                        }
                    }
                    this.g.a = i;
                }
            }
            this.c = i2;
            b bVar = this.g;
            bVar.b = i2;
            bVar.c = this.a.aC;
            this.b = i;
            if (this.a.B != null) {
                this.a.B.setTag("" + this.b);
            }
            MBridgeVideoView mBridgeVideoView3 = this.a;
            mBridgeVideoView3.mCurrentPlayProgressTime = i;
            mBridgeVideoView3.e.a(15, this.g);
            zl4 zl4Var = this.f;
            if (zl4Var != null) {
                int i11 = (i * 100) / i2;
                int i12 = ((i + 1) * 100) / i2;
                if (i11 <= 25 && 25 < i12 && !this.h) {
                    this.h = true;
                    zl4Var.h();
                    ad.a("omsdk", "play:  videoEvents.firstQuartile()");
                } else if (i11 <= 50 && 50 < i12 && !this.i) {
                    this.i = true;
                    zl4Var.i();
                    ad.a("omsdk", "play:  videoEvents.midpoint()");
                } else if (i11 <= 75 && 75 < i12 && !this.j) {
                    this.j = true;
                    zl4Var.o();
                    ad.a("omsdk", "play:  videoEvents.thirdQuartile()");
                }
            }
            if (this.a.ao && !this.a.aw && this.a.at == com.mbridge.msdk.foundation.same.a.H) {
                this.a.e();
            }
            try {
                MBridgeVideoView mBridgeVideoView4 = this.a;
                if (mBridgeVideoView4 != null && mBridgeVideoView4.C != null) {
                    int i13 = (i * 100) / i2;
                    this.a.C.setProgress(i13, this.a.mCurrPlayNum - 1);
                    this.m.setVideoPlayProgress(i13);
                }
                MBridgeVideoView mBridgeVideoView5 = this.a;
                if (mBridgeVideoView5 != null) {
                    int i14 = mBridgeVideoView5.N != -5 ? this.a.N : this.a.M;
                    if (i14 != -1 && i == i14 && (campaignEx = this.a.b) != null && campaignEx.isDynamicView()) {
                        this.a.setCTALayoutVisibleOrGone();
                    }
                }
            } catch (Throwable th) {
                ad.b("DefaultVideoPlayerStatusListener", th.getMessage());
            }
            int i15 = this.n;
            if (i15 != 100 && !this.p && i15 != 0) {
                if (this.f336o > i15) {
                    this.f336o = i15 / 2;
                }
                int i16 = this.f336o;
                if (i16 >= 0 && i >= (i3 = (i16 * i2) / 100)) {
                    if (this.m.getAdType() != 94 && this.m.getAdType() != 287) {
                        str = this.m.getId() + this.m.getVideoUrlEncode() + this.m.getBidToken();
                    } else {
                        str = this.m.getRequestId() + this.m.getId() + this.m.getVideoUrlEncode();
                    }
                    com.mbridge.msdk.videocommon.download.a a = com.mbridge.msdk.videocommon.download.b.getInstance().a(this.l, str);
                    if (a != null) {
                        a.p();
                        this.p = true;
                        ad.b("DefaultVideoPlayerStatusListener", "CDRate is : " + i3 + " and start download !");
                    }
                }
            }
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onPlaySetDataSourceError(String str) {
            super.onPlaySetDataSourceError(str);
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onPlayStarted(int i) {
            CampaignEx campaignEx;
            super.onPlayStarted(i);
            MBridgeVideoView mBridgeVideoView = this.a;
            if (mBridgeVideoView != null) {
                MBridgeVideoView.C(mBridgeVideoView);
            }
            if (!this.e) {
                MBridgeVideoView mBridgeVideoView2 = this.a;
                if (mBridgeVideoView2 != null) {
                    mBridgeVideoView2.I = true;
                    this.a.e.a(10, this.g);
                }
                this.e = true;
            }
            this.d = i;
            CampaignEx campaignEx2 = this.m;
            if (campaignEx2 != null) {
                int videoCompleteTime = campaignEx2.getVideoCompleteTime();
                if (videoCompleteTime <= 0) {
                    videoCompleteTime = i;
                }
                String str = "mbridge_reward_shape_progress";
                if (this.m.isDynamicView()) {
                    MBridgeVideoView mBridgeVideoView3 = this.a;
                    if (mBridgeVideoView3 != null && mBridgeVideoView3.v != null) {
                        if (this.m.getDynamicTempCode() == 5) {
                            MBridgeVideoView mBridgeVideoView4 = this.a;
                            if (mBridgeVideoView4.mCurrPlayNum > 1 && videoCompleteTime <= 0) {
                                mBridgeVideoView4.v.setBackgroundResource(v.a(com.mbridge.msdk.foundation.controller.c.m().c(), "mbridge_reward_video_time_count_num_bg", "drawable"));
                                d();
                            }
                        }
                        if (videoCompleteTime > 0) {
                            if (!this.k || this.m.getDynamicTempCode() == 5) {
                                d();
                            }
                            str = "mbridge_reward_video_time_count_num_bg";
                        }
                        CampaignEx campaignEx3 = this.m;
                        if (campaignEx3 != null && campaignEx3.getUseSkipTime() == 1 && this.k) {
                            d();
                        }
                        this.a.v.setBackgroundResource(v.a(com.mbridge.msdk.foundation.controller.c.m().c(), str, "drawable"));
                    }
                } else if (videoCompleteTime > 0) {
                    this.a.v.setBackgroundResource(v.a(com.mbridge.msdk.foundation.controller.c.m().c(), "mbridge_reward_video_time_count_num_bg", "drawable"));
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, ai.a(com.mbridge.msdk.foundation.controller.c.m().c(), 30.0f));
                    int a = ai.a(com.mbridge.msdk.foundation.controller.c.m().c(), 5.0f);
                    layoutParams.addRule(1, v.a(com.mbridge.msdk.foundation.controller.c.m().c(), "mbridge_native_endcard_feed_btn", "id"));
                    layoutParams.setMargins(a, 0, 0, 0);
                    this.a.v.setPadding(a, 0, a, 0);
                    this.a.v.setLayoutParams(layoutParams);
                } else {
                    this.a.v.setBackgroundResource(v.a(com.mbridge.msdk.foundation.controller.c.m().c(), "mbridge_reward_shape_progress", "drawable"));
                }
            }
            MBridgeVideoView mBridgeVideoView5 = this.a;
            if (mBridgeVideoView5 != null && mBridgeVideoView5.z != null) {
                this.a.z.setMax(i);
            }
            MBridgeVideoView mBridgeVideoView6 = this.a;
            if (mBridgeVideoView6 != null && mBridgeVideoView6.x != null && (campaignEx = this.m) != null && campaignEx.getAdSpaceT() == 2) {
                this.a.x.setVisibility(0);
            }
            MBridgeVideoView mBridgeVideoView7 = this.a;
            if (mBridgeVideoView7 != null && mBridgeVideoView7.v != null && this.a.v.getVisibility() == 0) {
                this.a.m();
            }
            boolean unused = MBridgeVideoView.s = false;
            MBridgeVideoView mBridgeVideoView8 = this.a;
            if (mBridgeVideoView8 != null) {
                if (mBridgeVideoView8.N != -5) {
                    if (this.a.N == 0) {
                        this.a.setCTALayoutVisibleOrGone();
                    }
                } else if (this.a.M == 0) {
                    this.a.setCTALayoutVisibleOrGone();
                }
            }
            MBridgeVideoView mBridgeVideoView9 = this.a;
            if (mBridgeVideoView9 != null) {
                mBridgeVideoView9.showMoreOfferInPlayTemplate();
                this.a.showBaitClickView();
                MBridgeVideoView.I(this.a);
            }
        }

        public final void a(CampaignEx campaignEx) {
            this.m = campaignEx;
        }

        public final void a(boolean z) {
            this.k = z;
        }

        public final void a(String str) {
            this.l = str;
        }

        public final int a() {
            return this.b;
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x0095 A[Catch: Exception -> 0x0063, TryCatch #0 {Exception -> 0x0063, blocks: (B:15:0x002b, B:17:0x0033, B:20:0x003e, B:24:0x0089, B:26:0x0095, B:28:0x009f, B:23:0x0065), top: B:34:0x002b }] */
        /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void a(int r3, int r4) {
            /*
                r2 = this;
                java.lang.String r0 = "DefaultVideoPlayerStatusListener"
                r2.n = r3
                r2.f336o = r4
                com.mbridge.msdk.foundation.tools.af r3 = com.mbridge.msdk.foundation.tools.af.a()
                java.lang.String r4 = "h_c_r_w_p_c"
                r1 = 0
                boolean r3 = r3.a(r4, r1)
                if (r3 != 0) goto L15
                goto Lb0
            L15:
                int r3 = r2.n
                r4 = 100
                if (r3 == r4) goto Lb0
                int r4 = r2.f336o
                if (r4 != 0) goto Lb0
                boolean r4 = r2.p
                if (r4 != 0) goto Lb0
                if (r3 == 0) goto Lb0
                com.mbridge.msdk.foundation.entity.CampaignEx r3 = r2.m
                if (r3 != 0) goto L2b
                goto Lb0
            L2b:
                int r3 = r3.getAdType()     // Catch: java.lang.Exception -> L63
                r4 = 94
                if (r3 == r4) goto L65
                com.mbridge.msdk.foundation.entity.CampaignEx r3 = r2.m     // Catch: java.lang.Exception -> L63
                int r3 = r3.getAdType()     // Catch: java.lang.Exception -> L63
                r4 = 287(0x11f, float:4.02E-43)
                if (r3 != r4) goto L3e
                goto L65
            L3e:
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L63
                r3.<init>()     // Catch: java.lang.Exception -> L63
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r2.m     // Catch: java.lang.Exception -> L63
                java.lang.String r4 = r4.getId()     // Catch: java.lang.Exception -> L63
                r3.append(r4)     // Catch: java.lang.Exception -> L63
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r2.m     // Catch: java.lang.Exception -> L63
                java.lang.String r4 = r4.getVideoUrlEncode()     // Catch: java.lang.Exception -> L63
                r3.append(r4)     // Catch: java.lang.Exception -> L63
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r2.m     // Catch: java.lang.Exception -> L63
                java.lang.String r4 = r4.getBidToken()     // Catch: java.lang.Exception -> L63
                r3.append(r4)     // Catch: java.lang.Exception -> L63
                java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> L63
                goto L89
            L63:
                r3 = move-exception
                goto La5
            L65:
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L63
                r3.<init>()     // Catch: java.lang.Exception -> L63
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r2.m     // Catch: java.lang.Exception -> L63
                java.lang.String r4 = r4.getRequestId()     // Catch: java.lang.Exception -> L63
                r3.append(r4)     // Catch: java.lang.Exception -> L63
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r2.m     // Catch: java.lang.Exception -> L63
                java.lang.String r4 = r4.getId()     // Catch: java.lang.Exception -> L63
                r3.append(r4)     // Catch: java.lang.Exception -> L63
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r2.m     // Catch: java.lang.Exception -> L63
                java.lang.String r4 = r4.getVideoUrlEncode()     // Catch: java.lang.Exception -> L63
                r3.append(r4)     // Catch: java.lang.Exception -> L63
                java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> L63
            L89:
                com.mbridge.msdk.videocommon.download.b r4 = com.mbridge.msdk.videocommon.download.b.getInstance()     // Catch: java.lang.Exception -> L63
                java.lang.String r1 = r2.l     // Catch: java.lang.Exception -> L63
                com.mbridge.msdk.videocommon.download.a r3 = r4.a(r1, r3)     // Catch: java.lang.Exception -> L63
                if (r3 == 0) goto Lb0
                r3.p()     // Catch: java.lang.Exception -> L63
                r3 = 1
                r2.p = r3     // Catch: java.lang.Exception -> L63
                boolean r3 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch: java.lang.Exception -> L63
                if (r3 == 0) goto Lb0
                java.lang.String r3 = "CDRate is : 0  and start download when player create!"
                com.mbridge.msdk.foundation.tools.ad.b(r0, r3)     // Catch: java.lang.Exception -> L63
                goto Lb0
            La5:
                boolean r4 = com.mbridge.msdk.MBridgeConstans.DEBUG
                if (r4 == 0) goto Lb0
                java.lang.String r3 = r3.getMessage()
                com.mbridge.msdk.foundation.tools.ad.b(r0, r3)
            Lb0:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.module.MBridgeVideoView.c.a(int, int):void");
        }
    }

    public MBridgeVideoView(Context context) {
        super(context);
        this.mCampaignSize = 1;
        this.mCurrPlayNum = 1;
        this.mCurrentPlayProgressTime = 0;
        this.mMuteSwitch = 0;
        this.F = false;
        this.H = 0;
        this.P = false;
        this.Q = false;
        this.R = false;
        this.ab = "";
        this.ae = false;
        this.af = false;
        this.ag = false;
        this.ah = false;
        this.ai = false;
        this.aj = false;
        this.ak = false;
        this.al = false;
        this.am = false;
        this.ao = false;
        this.ap = 2;
        this.aw = false;
        this.ax = false;
        this.ay = false;
        this.az = true;
        this.aA = false;
        this.aB = false;
        this.aC = false;
        this.aD = false;
        this.aE = false;
        this.aH = 0;
        this.aI = 5;
        this.aJ = 5;
        this.aK = 5;
        this.aN = false;
        this.aR = false;
        this.aT = 0;
        this.aU = false;
        this.aV = new c(this);
        this.aW = false;
        this.aX = new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.1
            @Override // java.lang.Runnable
            public final void run() {
                if (MBridgeVideoView.this.J != null) {
                    MBridgeVideoView.this.J.setVisibility(8);
                }
            }
        };
        this.aY = new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.13
            @Override // java.lang.Runnable
            public final void run() {
                if (MBridgeVideoView.this.aI <= 0) {
                    MBridgeVideoView.this.showRewardPopView();
                    MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                    mBridgeVideoView.removeCallbacks(mBridgeVideoView.aY);
                    return;
                }
                MBridgeVideoView.Z(MBridgeVideoView.this);
                MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
                mBridgeVideoView2.postDelayed(mBridgeVideoView2.aY, 1000L);
            }
        };
    }

    public static /* synthetic */ void C(MBridgeVideoView mBridgeVideoView) {
        CollapsibleWebView collapsibleWebView = mBridgeVideoView.aP;
        if (collapsibleWebView != null && mBridgeVideoView.b != null && TextUtils.isEmpty(collapsibleWebView.getUrl())) {
            mBridgeVideoView.aP.loadUrl(mBridgeVideoView.b.getClickURL());
            mBridgeVideoView.aP.setToolBarTitle(mBridgeVideoView.b.getAppName());
            g b2 = h.a().b(com.mbridge.msdk.foundation.controller.c.m().k());
            if (b2 == null) {
                h.a();
                b2 = i.a();
            }
            mBridgeVideoView.aP.setPageLoadTimtout((int) b2.aq());
            mBridgeVideoView.aP.setPageLoadListener(new CollapsibleWebView.a() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.5
                @Override // com.mbridge.msdk.mbsignalcommon.commonwebview.CollapsibleWebView.a
                public final void a(View view, String str) {
                    JSONObject jSONObject;
                    if (MBridgeVideoView.this.aR) {
                        return;
                    }
                    MBridgeVideoView.this.aR = true;
                    if (MBridgeVideoView.this.aO != null && MBridgeVideoView.this.aO.getVisibility() != 0) {
                        MBridgeVideoView.this.aO.setVisibility(0);
                    }
                    Context context = MBridgeVideoView.this.getContext();
                    MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
                    com.mbridge.msdk.click.a.a(context, mBridgeVideoView2.b, mBridgeVideoView2.getUnitId(), MBridgeVideoView.this.b.getNoticeUrl(), true, false, com.mbridge.msdk.click.a.a.i);
                    com.mbridge.msdk.video.module.b.b.d(com.mbridge.msdk.foundation.controller.c.m().c().getApplicationContext(), MBridgeVideoView.this.b);
                    d dVar = new d();
                    dVar.a(DbParams.KEY_CHANNEL_RESULT, 1);
                    if (MBridgeVideoView.this.D != null) {
                        JSONObject jSONObject2 = null;
                        try {
                            jSONObject = new JSONObject();
                            try {
                                jSONObject.put(com.mbridge.msdk.foundation.same.a.j, MBridgeVideoView.this.a(0));
                            } catch (JSONException e) {
                                e = e;
                                jSONObject2 = jSONObject;
                                e.printStackTrace();
                                jSONObject = jSONObject2;
                                MBridgeVideoView.this.D.a(131, jSONObject);
                                MBridgeVideoView.this.b.setClickType(1);
                                MBridgeVideoView.this.b.setClickTempSource(1);
                                MBridgeVideoView.this.b.setTriggerClickSource(2);
                                com.mbridge.msdk.foundation.same.report.d.c.a().a("2000149", MBridgeVideoView.this.b);
                                dVar.a("type", 9);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add("web_view");
                                dVar.a("click_path", arrayList.toString());
                                com.mbridge.msdk.foundation.same.report.d.c.a().a("2000150", MBridgeVideoView.this.b, dVar);
                                dVar.a("url", str);
                                com.mbridge.msdk.foundation.same.report.d.c.a().a("m_webview_render", MBridgeVideoView.this.b, dVar);
                            }
                        } catch (JSONException e2) {
                            e = e2;
                        }
                        MBridgeVideoView.this.D.a(131, jSONObject);
                        MBridgeVideoView.this.b.setClickType(1);
                        MBridgeVideoView.this.b.setClickTempSource(1);
                        MBridgeVideoView.this.b.setTriggerClickSource(2);
                        com.mbridge.msdk.foundation.same.report.d.c.a().a("2000149", MBridgeVideoView.this.b);
                        dVar.a("type", 9);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add("web_view");
                        dVar.a("click_path", arrayList2.toString());
                        com.mbridge.msdk.foundation.same.report.d.c.a().a("2000150", MBridgeVideoView.this.b, dVar);
                    }
                    dVar.a("url", str);
                    com.mbridge.msdk.foundation.same.report.d.c.a().a("m_webview_render", MBridgeVideoView.this.b, dVar);
                }

                @Override // com.mbridge.msdk.mbsignalcommon.commonwebview.CollapsibleWebView.a
                public final void b(View view, Map<String, String> map) {
                }

                @Override // com.mbridge.msdk.mbsignalcommon.commonwebview.CollapsibleWebView.a
                public final void b(View view, String str) {
                    a(str, PubnativeInsightCrashModel.ERROR_TIMEOUT);
                }

                @Override // com.mbridge.msdk.mbsignalcommon.commonwebview.CollapsibleWebView.a
                public final void a(View view, Map<String, String> map) {
                    String str;
                    String str2;
                    str = "";
                    if (map == null) {
                        str2 = "";
                    } else {
                        String str3 = map.get("url");
                        str = str3 != null ? str3 : "";
                        str2 = map.get(PubnativeAsset.DESCRIPTION);
                    }
                    a(str, str2);
                }

                private void a(String str, String str2) {
                    if (MBridgeVideoView.this.aR) {
                        return;
                    }
                    MBridgeVideoView.this.aR = true;
                    if (str == null) {
                        str = "";
                    }
                    if (MBridgeVideoView.this.aO != null && MBridgeVideoView.this.aO.getVisibility() == 0) {
                        MBridgeVideoView.this.aO.setVisibility(8);
                    }
                    d dVar = new d();
                    dVar.a(DbParams.KEY_CHANNEL_RESULT, 2);
                    dVar.a("url", str);
                    if (Build.VERSION.SDK_INT >= 23) {
                        dVar.a("reason", str2);
                    }
                    com.mbridge.msdk.foundation.same.report.d.c.a().a("m_webview_render", MBridgeVideoView.this.b, dVar);
                }
            });
            mBridgeVideoView.aP.setWebViewClient(new WebViewClient() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.6
                @Override // android.webkit.WebViewClient
                public final void onPageFinished(WebView webView, String str) {
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                }
            });
            mBridgeVideoView.aP.setCollapseListener(new CommonWebView.a() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.7
                @Override // com.mbridge.msdk.mbsignalcommon.commonwebview.CommonWebView.a
                public final void a() {
                    if (MBridgeVideoView.this.aQ != null) {
                        MBridgeVideoView.this.aQ.setVisibility(0);
                        d dVar = new d();
                        dVar.a("status", 1);
                        com.mbridge.msdk.foundation.same.report.d.c.a().a("m_webview_zoom", MBridgeVideoView.this.b, dVar);
                    }
                    if (MBridgeVideoView.this.aP != null) {
                        MBridgeVideoView.this.aP.setCustomizedToolBarMarginWidthPixel(0, 0, 0, 0);
                    }
                    MBridgeVideoView.this.h();
                }
            });
            mBridgeVideoView.aP.setExpandListener(new CommonWebView.a() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.8
                @Override // com.mbridge.msdk.mbsignalcommon.commonwebview.CommonWebView.a
                public final void a() {
                    if (MBridgeVideoView.this.aQ != null) {
                        MBridgeVideoView.this.aQ.setVisibility(8);
                        d dVar = new d();
                        dVar.a("status", 2);
                        com.mbridge.msdk.foundation.same.report.d.c.a().a("m_webview_zoom", MBridgeVideoView.this.b, dVar);
                    }
                    if (MBridgeVideoView.this.aP != null) {
                        MBridgeVideoView.this.aP.setCustomizedToolBarMarginWidthPixel(0, MBridgeVideoView.this.aT, 0, 0);
                    }
                    MBridgeVideoView.this.g();
                }
            });
            mBridgeVideoView.aP.setExitsClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (MBridgeVideoView.this.aQ != null) {
                        MBridgeVideoView.this.aQ.setVisibility(0);
                    }
                    if (MBridgeVideoView.this.aO != null) {
                        MBridgeVideoView.this.aO.setVisibility(8);
                    }
                    if (!MBridgeVideoView.this.aA) {
                        MBridgeVideoView.this.h();
                    }
                }
            });
        }
    }

    public static /* synthetic */ void I(MBridgeVideoView mBridgeVideoView) {
        String e;
        CampaignEx campaignEx = mBridgeVideoView.b;
        if (campaignEx != null && campaignEx.isDynamicView() && !mBridgeVideoView.P) {
            if (!TextUtils.isEmpty(mBridgeVideoView.b.getMof_template_url())) {
                e = mBridgeVideoView.b.getMof_template_url();
            } else if (mBridgeVideoView.b.getRewardTemplateMode() != null) {
                e = mBridgeVideoView.b.getRewardTemplateMode().e();
            } else {
                return;
            }
            if (!TextUtils.isEmpty(e)) {
                try {
                    String a2 = ao.a(e, "guideShow");
                    String a3 = ao.a(e, "guideDelay");
                    String a4 = ao.a(e, "guideTime");
                    String a5 = ao.a(e, "guideRewardTime");
                    if (!TextUtils.isEmpty(a2)) {
                        mBridgeVideoView.aH = Integer.parseInt(a2);
                    }
                    if (!TextUtils.isEmpty(a3)) {
                        int parseInt = Integer.parseInt(a3);
                        mBridgeVideoView.aI = parseInt;
                        if (parseInt > 10 || parseInt < 3) {
                            mBridgeVideoView.aI = 5;
                        }
                    }
                    if (!TextUtils.isEmpty(a4)) {
                        int parseInt2 = Integer.parseInt(a4);
                        mBridgeVideoView.aJ = parseInt2;
                        if (parseInt2 > 10 || parseInt2 < 3) {
                            mBridgeVideoView.aJ = 5;
                        }
                    }
                    if (!TextUtils.isEmpty(a5)) {
                        int parseInt3 = Integer.parseInt(a5);
                        mBridgeVideoView.aK = parseInt3;
                        if (parseInt3 > 10 || parseInt3 < 5) {
                            mBridgeVideoView.aK = 5;
                        }
                    }
                    int i = mBridgeVideoView.aH;
                    if (i > 0 && i <= 2) {
                        int o2 = mBridgeVideoView.o();
                        if (o2 == 0 || o2 > mBridgeVideoView.aI) {
                            int i2 = o2 - mBridgeVideoView.aI;
                            if (i2 >= 0 && mBridgeVideoView.aK > i2) {
                                mBridgeVideoView.aK = i2;
                            }
                            int p2 = mBridgeVideoView.p();
                            if (mBridgeVideoView.aK >= p2) {
                                mBridgeVideoView.aK = p2 - mBridgeVideoView.aI;
                            }
                            if (mBridgeVideoView.aI < p2) {
                                ArrayList<String> arrayList = new ArrayList<>();
                                arrayList.add(mBridgeVideoView.b.getAppName());
                                String str = "US";
                                g a6 = h.a().a(com.mbridge.msdk.foundation.controller.c.m().k());
                                if (a6 != null) {
                                    str = a6.o();
                                }
                                mBridgeVideoView.aL = new AcquireRewardPopViewParameters.Builder("", mBridgeVideoView.ab, mBridgeVideoView.aH, str).setAutoDismissTime(mBridgeVideoView.aJ).setReduceTime(mBridgeVideoView.aK).setBehaviourListener(new AcquireRewardPopViewBehaviourListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.11
                                    @Override // com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewBehaviourListener
                                    public final void onOutOfContentClicked(float f, float f2) {
                                        if (MBridgeVideoView.this.D != null) {
                                            MBridgeVideoView.this.D.a(105, "");
                                        }
                                    }

                                    @Override // com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewBehaviourListener
                                    public final void onReceivedFail(String str2) {
                                        MBridgeVideoView.this.R = false;
                                        if (com.mbridge.msdk.f.b.b()) {
                                            MBridgeVideoView.this.setCover(false);
                                        }
                                        MBridgeVideoView.this.h();
                                        MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
                                        q.a(mBridgeVideoView2.b, mBridgeVideoView2.ab, MBridgeVideoView.this.aH, 2, str2);
                                    }

                                    @Override // com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewBehaviourListener
                                    public final void onReceivedSuccess(int i3) {
                                        MBridgeVideoView.this.R = false;
                                        if (com.mbridge.msdk.f.b.b()) {
                                            MBridgeVideoView.this.setCover(false);
                                        }
                                        int o3 = MBridgeVideoView.this.o() - i3;
                                        MBridgeVideoView.this.b.setVideoCompleteTime(o3);
                                        MBridgeVideoView.this.h();
                                        com.mbridge.msdk.video.module.a.a aVar = MBridgeVideoView.this.e;
                                        if (aVar != null) {
                                            aVar.a(130, Integer.valueOf(o3));
                                        }
                                        MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
                                        q.a(mBridgeVideoView2.b, mBridgeVideoView2.ab, MBridgeVideoView.this.aH, 1, "");
                                    }
                                }).setRightAnswerList(arrayList).build();
                                mBridgeVideoView.postDelayed(mBridgeVideoView.aY, 1000L);
                            }
                        }
                    }
                } catch (Throwable th) {
                    ad.b(MBridgeBaseView.TAG, th.getMessage());
                }
            }
        }
    }

    public static /* synthetic */ int Z(MBridgeVideoView mBridgeVideoView) {
        int i = mBridgeVideoView.aI;
        mBridgeVideoView.aI = i - 1;
        return i;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void alertWebViewShowed() {
        this.Q = true;
        setShowingAlertViewCover(true);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void closeVideoOperate(int i, int i2) {
        if (i == 1) {
            this.aD = true;
            if (getVisibility() == 0) {
                e();
            }
            try {
                d dVar = new d();
                dVar.a("type", 1);
                com.mbridge.msdk.foundation.same.report.d.c.a().a("2000152", dVar);
                com.mbridge.msdk.foundation.same.report.d.c.a().a("2000148", this.b, dVar);
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    th.printStackTrace();
                }
            }
        }
        if (i2 == 1) {
            gonePlayingCloseView();
        } else if (i2 == 2) {
            if (!this.aC || getVisibility() != 0) {
                j();
            }
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void defaultShow() {
        super.defaultShow();
        this.ae = true;
        showVideoLocation(0, 0, ai.f(this.a), ai.e(this.a), 0, 0, 0, 0, 0);
        videoOperate(1);
        if (this.T == 0) {
            closeVideoOperate(-1, 2);
        }
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void dismissAllAlert() {
        MBAlertDialog mBAlertDialog = this.W;
        if (mBAlertDialog != null) {
            mBAlertDialog.dismiss();
        }
        com.mbridge.msdk.video.module.a.a aVar = this.e;
        if (aVar != null) {
            aVar.a(125, "");
        }
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewHeight() {
        return r;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewLeft() {
        return p;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewRadius() {
        return n;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewTop() {
        return f335o;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewWidth() {
        return q;
    }

    public int getCloseAlert() {
        return this.V;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public String getCurrentProgress() {
        int i;
        try {
            int a2 = this.aV.a();
            CampaignEx campaignEx = this.b;
            if (campaignEx != null) {
                i = campaignEx.getVideoLength();
            } else {
                i = 0;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(NotificationCompat.CATEGORY_PROGRESS, a(a2, i));
            jSONObject.put(SiteExtractLog.INFO_TIME, a2);
            jSONObject.put(IntentUtil.DURATION, i + "");
            return jSONObject.toString();
        } catch (Throwable th) {
            ad.a(MBridgeBaseView.TAG, th.getMessage(), th);
            return "{}";
        }
    }

    public int getMute() {
        return this.ap;
    }

    public String getUnitId() {
        return this.ab;
    }

    public int getVideoSkipTime() {
        return this.T;
    }

    public void gonePlayingCloseView() {
        if (this.f && this.w.getVisibility() != 8) {
            this.w.setVisibility(8);
            this.ai = false;
        }
        if (!this.aW && !this.al && !this.aj) {
            this.aW = true;
            int i = this.T;
            if (i >= 0) {
                if (i == 0) {
                    this.al = true;
                } else {
                    new Handler().postDelayed(new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            MBridgeVideoView.this.al = true;
                        }
                    }, this.T * 1000);
                }
            }
        }
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void hideAlertView(int i) {
        if (this.Q) {
            this.Q = false;
            this.aw = true;
            setShowingAlertViewCover(false);
            com.mbridge.msdk.videocommon.d.b.a().a(com.mbridge.msdk.foundation.controller.c.m().k(), this.ab, false);
            q.a(this.a, this.b, com.mbridge.msdk.videocommon.d.c.a, this.ab, 1, i, 1);
            if (i == 0) {
                h();
                if (this.ao) {
                    int i2 = this.at;
                    if (i2 == com.mbridge.msdk.foundation.same.a.H || i2 == com.mbridge.msdk.foundation.same.a.G) {
                        this.ax = true;
                        com.mbridge.msdk.video.module.a.a aVar = this.e;
                        if (aVar != null) {
                            aVar.a(124, "");
                        }
                        CampaignEx campaignEx = this.b;
                        if (campaignEx != null && campaignEx.getRewardTemplateMode() != null && this.b.getRewardTemplateMode().f() == 5002010) {
                            j();
                            return;
                        }
                        this.aC = true;
                        gonePlayingCloseView();
                        return;
                    }
                    return;
                }
                return;
            }
            this.ay = true;
            boolean z = this.ao;
            if (z && this.at == com.mbridge.msdk.foundation.same.a.H) {
                h();
            } else if (z && this.at == com.mbridge.msdk.foundation.same.a.G) {
                com.mbridge.msdk.video.module.a.a aVar2 = this.e;
                if (aVar2 != null) {
                    this.aU = true;
                    aVar2.a(2, b(this.aA));
                }
            } else {
                com.mbridge.msdk.video.module.a.a aVar3 = this.e;
                if (aVar3 != null) {
                    this.aU = true;
                    aVar3.a(2, "");
                }
            }
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void init(Context context) {
    }

    @Override // com.mbridge.msdk.video.signal.j
    public boolean isH5Canvas() {
        if (getLayoutParams().height >= ai.e(this.a.getApplicationContext())) {
            return false;
        }
        return true;
    }

    public boolean isInstDialogShowing() {
        return this.aN;
    }

    public boolean isMiniCardShowing() {
        return this.ah;
    }

    public boolean isRewardPopViewShowing() {
        return this.R;
    }

    public boolean isShowingAlertView() {
        return this.Q;
    }

    public boolean isShowingTransparent() {
        return this.am;
    }

    public boolean isfront() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return false;
        }
        int indexOfChild = viewGroup.indexOfChild(this);
        int childCount = viewGroup.getChildCount();
        int i = indexOfChild + 1;
        boolean z = false;
        while (i <= childCount - 1) {
            if (viewGroup.getChildAt(i).getVisibility() == 0 && this.ah) {
                return false;
            }
            i++;
            z = true;
        }
        return z;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void notifyCloseBtn(int i) {
        if (i == 0) {
            this.aj = true;
            this.al = false;
        } else if (i == 1) {
            this.ak = true;
        }
    }

    public void notifyVideoClose() {
        this.aU = true;
        this.e.a(2, "");
    }

    public void onActivityPause() {
        try {
            MBAcquireRewardPopView mBAcquireRewardPopView = this.aM;
            if (mBAcquireRewardPopView != null) {
                mBAcquireRewardPopView.onPause();
            }
        } catch (Throwable th) {
            ad.b(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    public void onActivityResume() {
        try {
            MBAcquireRewardPopView mBAcquireRewardPopView = this.aM;
            if (mBAcquireRewardPopView != null) {
                mBAcquireRewardPopView.onResume();
            }
        } catch (Throwable th) {
            ad.b(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    public void onActivityStop() {
        try {
            MBAcquireRewardPopView mBAcquireRewardPopView = this.aM;
            if (mBAcquireRewardPopView != null) {
                mBAcquireRewardPopView.onStop();
            }
        } catch (Throwable th) {
            ad.b(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    public void onBackPress() {
        boolean z;
        if (this.ah || this.Q || this.ax) {
            return;
        }
        CampaignEx campaignEx = this.b;
        if (campaignEx != null && campaignEx.getRewardTemplateMode() != null && this.b.getRewardTemplateMode().f() == 5002010 && (z = this.aA)) {
            com.mbridge.msdk.video.module.a.a aVar = this.e;
            if (aVar != null) {
                this.aU = true;
                aVar.a(2, b(z));
            }
        } else if (this.ai) {
            e();
        } else {
            boolean z2 = this.aj;
            if (z2 && this.ak) {
                e();
            } else if (!z2 && this.al) {
                e();
            }
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        CampaignEx campaignEx = this.b;
        if ((campaignEx == null || !campaignEx.isDynamicView()) && this.f && this.ae) {
            k();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            if (this.aX != null) {
                getHandler().removeCallbacks(this.aX);
            }
            if (this.aH != 0) {
                removeCallbacks(this.aY);
            }
        } catch (Throwable th) {
            ad.b(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    public void preLoadData(com.mbridge.msdk.video.signal.factory.b bVar) {
        this.L = bVar;
        if (this.f) {
            if (!TextUtils.isEmpty(this.S) && this.b != null) {
                hc hcVar = this.aq;
                if (hcVar != null) {
                    hcVar.d(this.t);
                    SoundImageView soundImageView = this.u;
                    if (soundImageView != null) {
                        this.aq.a(soundImageView, FriendlyObstructionPurpose.OTHER, null);
                    }
                    this.aq.a(this.v, FriendlyObstructionPurpose.OTHER, null);
                    this.aq.a(this.w, FriendlyObstructionPurpose.VIDEO_CONTROLS, null);
                }
                CampaignEx campaignEx = this.b;
                if (campaignEx != null && an.b(campaignEx.getVideoResolution())) {
                    String videoResolution = this.b.getVideoResolution();
                    ad.c(MBridgeBaseView.TAG, "MBridgeBaseView videoResolution:" + videoResolution);
                    String[] split = videoResolution.split(SnapAdConstants.KEY_X);
                    if (split.length == 2) {
                        if (ai.m(split[0]) > 0.0d) {
                            this.ac = ai.m(split[0]);
                        }
                        if (ai.m(split[1]) > 0.0d) {
                            this.ad = ai.m(split[1]);
                        }
                        ad.c(MBridgeBaseView.TAG, "MBridgeBaseView mVideoW:" + this.ac + "  mVideoH:" + this.ad);
                    }
                    if (this.ac <= 0.0d) {
                        this.ac = 1280.0d;
                    }
                    if (this.ad <= 0.0d) {
                        this.ad = 720.0d;
                    }
                }
                this.t.initBufferIngParam(this.U);
                this.t.initVFPData(this.S, this.b.getVideoUrlEncode(), this.aV);
                soundOperate(this.ap, -1, null);
            }
        } else {
            com.mbridge.msdk.video.module.a.a aVar = this.e;
            if (aVar != null) {
                aVar.a(12, "MBridgeVideoView initSuccess false");
            }
        }
        s = false;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void progressBarOperate(int i) {
        ProgressBar progressBar;
        if (this.f) {
            if (i == 1) {
                ProgressBar progressBar2 = this.z;
                if (progressBar2 != null) {
                    progressBar2.setVisibility(8);
                }
            } else if (i == 2 && (progressBar = this.z) != null) {
                progressBar.setVisibility(0);
            }
        }
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void progressOperate(int i, int i2) {
        int i3;
        if (this.f) {
            ad.c(MBridgeBaseView.TAG, "progressOperate progress:" + i);
            CampaignEx campaignEx = this.b;
            if (campaignEx != null) {
                i3 = campaignEx.getVideoLength();
            } else {
                i3 = 0;
            }
            if (i > 0 && i <= i3 && this.t != null) {
                ad.c(MBridgeBaseView.TAG, "progressOperate progress:" + i);
                this.t.seekTo(i * 1000);
            }
            if (i2 == 1) {
                this.v.setVisibility(8);
            } else if (i2 == 2) {
                this.v.setVisibility(0);
            }
            if (this.v.getVisibility() == 0) {
                m();
            }
        }
    }

    public void releasePlayer() {
        try {
            PlayerView playerView = this.t;
            if (playerView != null && !this.ag) {
                playerView.release();
                d dVar = new d();
                dVar.a(IntentUtil.DURATION, Long.valueOf(System.currentTimeMillis() - aS));
                com.mbridge.msdk.foundation.same.report.d.c.a().a("2000146", this.b, dVar);
            }
            c cVar = this.aV;
            if (cVar != null) {
                cVar.c();
            }
            if (this.D != null) {
                this.D = null;
            }
        } catch (Exception e) {
            ad.b(MBridgeBaseView.TAG, e.getMessage());
        }
    }

    public void setAdSession(hc hcVar) {
        this.aq = hcVar;
    }

    public void setBufferTimeout(int i) {
        this.U = i;
    }

    public void setCTALayoutVisibleOrGone() {
        CampaignEx campaignEx = this.b;
        if (campaignEx == null || !campaignEx.isDynamicView() || this.J == null) {
            return;
        }
        int i = this.N;
        if (i != -5) {
            if (i == -3) {
                return;
            }
            if (this.K == null) {
                n();
            }
            if (this.N == -1) {
                if (this.J.getVisibility() != 0) {
                    this.J.setVisibility(0);
                    postDelayed(this.aX, 3000L);
                } else {
                    this.J.setVisibility(8);
                    getHandler().removeCallbacks(this.aX);
                }
            }
            if (this.N >= 0) {
                this.J.setVisibility(0);
            }
        } else if (this.M < -1) {
        } else {
            if (this.K == null) {
                n();
            }
            int i2 = this.M;
            if (i2 >= 0) {
                this.J.setVisibility(0);
            } else if (i2 == -1) {
                if (this.J.getVisibility() != 0) {
                    this.J.setVisibility(0);
                    postDelayed(this.aX, 3000L);
                    return;
                }
                this.J.setVisibility(8);
                getHandler().removeCallbacks(this.aX);
            }
        }
    }

    public void setCamPlayOrderCallback(com.mbridge.msdk.video.dynview.e.a aVar, List<CampaignEx> list, int i, int i2) {
        MBridgeSegmentsProgressBar mBridgeSegmentsProgressBar;
        this.G = aVar;
        this.mCampaignSize = list.size();
        this.mCurrPlayNum = i;
        this.H = i2;
        this.mCampOrderViewData = list;
        CampaignEx campaignEx = this.b;
        if (campaignEx != null && campaignEx.getDynamicTempCode() == 5) {
            MBridgeSegmentsProgressBar mBridgeSegmentsProgressBar2 = this.C;
            if (mBridgeSegmentsProgressBar2 != null && this.mCampOrderViewData != null) {
                if (this.mCampaignSize > 1) {
                    mBridgeSegmentsProgressBar2.setVisibility(0);
                    this.C.init(this.mCampaignSize, 2);
                    for (int i3 = 0; i3 < this.mCampOrderViewData.size(); i3++) {
                        int videoPlayProgress = this.mCampOrderViewData.get(i3).getVideoPlayProgress();
                        if (videoPlayProgress > 0) {
                            this.C.setProgress(videoPlayProgress, i3);
                        }
                        if (this.mCampOrderViewData.get(i3).isRewardPopViewShowed) {
                            this.P = true;
                        }
                    }
                    return;
                }
                CampaignEx campaignEx2 = this.b;
                if (campaignEx2 != null && campaignEx2.getProgressBarShow() == 1) {
                    MBridgeSegmentsProgressBar mBridgeSegmentsProgressBar3 = this.C;
                    if (mBridgeSegmentsProgressBar3 != null) {
                        mBridgeSegmentsProgressBar3.init(1, 3);
                        this.C.setVisibility(0);
                        return;
                    }
                    return;
                }
                this.C.setVisibility(8);
                return;
            }
            return;
        }
        CampaignEx campaignEx3 = this.b;
        if (campaignEx3 != null && campaignEx3.getProgressBarShow() == 1 && (mBridgeSegmentsProgressBar = this.C) != null) {
            mBridgeSegmentsProgressBar.init(1, 3);
            this.C.setVisibility(0);
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void setCampaign(CampaignEx campaignEx) {
        int r2;
        super.setCampaign(campaignEx);
        c cVar = this.aV;
        if (cVar != null) {
            cVar.a(campaignEx);
            c cVar2 = this.aV;
            if (campaignEx != null) {
                if (campaignEx.getReady_rate() != -1) {
                    r2 = campaignEx.getReady_rate();
                } else {
                    r2 = com.mbridge.msdk.videocommon.d.b.a().a(com.mbridge.msdk.foundation.controller.c.m().k(), this.ab, false).r();
                }
            } else {
                r2 = com.mbridge.msdk.videocommon.d.b.a().a(com.mbridge.msdk.foundation.controller.c.m().k(), this.ab, false).r();
            }
            cVar2.a(r2, com.mbridge.msdk.videocommon.d.b.a().a(com.mbridge.msdk.foundation.controller.c.m().k(), this.ab, false).s());
        }
    }

    public void setCloseAlert(int i) {
        this.V = i;
    }

    public void setContainerViewOnNotifyListener(com.mbridge.msdk.video.module.a.a aVar) {
        this.D = aVar;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void setCover(boolean z) {
        if (this.f) {
            this.t.setIsCovered(z);
        }
    }

    public void setDialogRole(int i) {
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        this.az = z;
        ad.b(MBridgeBaseView.TAG, i + " " + this.az);
    }

    public void setIVRewardEnable(int i, int i2, int i3) {
        this.at = i;
        this.au = i2;
        this.av = i3;
    }

    public void setInstDialogState(boolean z) {
        PlayerView playerView;
        this.aN = z;
        if (com.mbridge.msdk.f.b.a() && (playerView = this.t) != null) {
            playerView.setIsCovered(z);
        }
    }

    public void setIsIV(boolean z) {
        this.ao = z;
        c cVar = this.aV;
        if (cVar != null) {
            cVar.a(z);
        }
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void setMiniEndCardState(boolean z) {
        this.ah = z;
    }

    public void setNotchPadding(final int i, final int i2, final int i3, final int i4) {
        RelativeLayout relativeLayout;
        try {
            ad.b(MBridgeBaseView.TAG, "NOTCH VideoView " + String.format("%1s-%2s-%3s-%4s", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)));
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
            int i5 = layoutParams.leftMargin;
            int i6 = layoutParams.rightMargin;
            int i7 = layoutParams.topMargin;
            int i8 = layoutParams.bottomMargin;
            this.aT = i3;
            if (Math.max(Math.max(i5, i6), Math.max(i7, i8)) <= Math.max(Math.max(i, i2), Math.max(i3, i4)) && (relativeLayout = this.x) != null) {
                relativeLayout.postDelayed(new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (MBridgeVideoView.this.x == null) {
                            return;
                        }
                        MBridgeVideoView.this.x.setVisibility(0);
                        CampaignEx campaignEx = MBridgeVideoView.this.b;
                        if (campaignEx != null && campaignEx.getAdSpaceT() != 2) {
                            MBridgeVideoView.this.x.setPadding(i, i3, i2, i4);
                            MBridgeVideoView.this.x.startAnimation(MBridgeVideoView.this.aF);
                        }
                    }
                }, 200L);
            }
            if (this.v.getVisibility() == 0) {
                m();
            }
        } catch (Exception e) {
            ad.b(MBridgeBaseView.TAG, e.getMessage());
        }
    }

    public void setPlayURL(String str) {
        this.S = str;
    }

    public void setPlayerViewAttachListener(a aVar) {
        this.E = aVar;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void setScaleFitXY(int i) {
        this.an = i;
    }

    public void setShowingAlertViewCover(boolean z) {
        MBAcquireRewardPopView mBAcquireRewardPopView;
        if (z && (mBAcquireRewardPopView = this.aM) != null && this.R && this.Q) {
            mBAcquireRewardPopView.onPause();
        }
        this.t.setIsCovered(z);
    }

    public void setShowingTransparent(boolean z) {
        this.am = z;
    }

    public void setSoundState(int i) {
        this.ap = i;
    }

    public void setUnitId(String str) {
        this.ab = str;
        c cVar = this.aV;
        if (cVar != null) {
            cVar.a(str);
        }
    }

    public void setVideoEvents(zl4 zl4Var) {
        this.ar = zl4Var;
        c cVar = this.aV;
        if (cVar != null) {
            cVar.f = zl4Var;
        }
    }

    public void setVideoLayout(CampaignEx campaignEx) {
        if (campaignEx != null) {
            this.b = campaignEx;
            this.i = campaignEx.isDynamicView();
        }
        if (this.i) {
            final com.mbridge.msdk.video.dynview.c a2 = new com.mbridge.msdk.video.dynview.j.c().a(this, campaignEx);
            com.mbridge.msdk.video.dynview.b.a().a(a2, new com.mbridge.msdk.video.dynview.e.g() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.12
                @Override // com.mbridge.msdk.video.dynview.e.g
                public final void a(com.mbridge.msdk.video.dynview.a aVar) {
                    if (aVar != null) {
                        if (this != null && aVar.a() != null) {
                            aVar.a().setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                            this.addView(aVar.a());
                        }
                        if (aVar.b() != null) {
                            for (View view : aVar.b()) {
                                view.setOnClickListener(new com.mbridge.msdk.widget.a() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.12.1
                                    @Override // com.mbridge.msdk.widget.a
                                    public final void a(View view2) {
                                        if (view2 instanceof TextView) {
                                            MBridgeVideoView.this.b.setTriggerClickSource(1);
                                        } else {
                                            MBridgeVideoView.this.b.setTriggerClickSource(2);
                                        }
                                        MBridgeVideoView.a(MBridgeVideoView.this, "video_play_click");
                                    }
                                });
                            }
                        }
                        MBridgeVideoView.this.aE = aVar.c();
                        MBridgeVideoView.this.b();
                        boolean unused = MBridgeVideoView.s = false;
                        MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                        CampaignEx campaignEx2 = mBridgeVideoView.b;
                        if (campaignEx2 != null) {
                            campaignEx2.setTemplateRenderSucc(mBridgeVideoView.aE);
                        }
                        MBridgeVideoView.this.M = a2.j();
                        MBridgeVideoView.this.N = a2.m();
                    }
                }

                @Override // com.mbridge.msdk.video.dynview.e.g
                public final void a(com.mbridge.msdk.video.dynview.c.a aVar) {
                    ad.b(MBridgeBaseView.TAG, "errorMsg：" + aVar.b());
                }
            });
            return;
        }
        int findLayout = findLayout("mbridge_reward_videoview_item");
        if (findLayout > 0) {
            this.c.inflate(findLayout, this);
            b();
        }
        CampaignEx campaignEx2 = this.b;
        if (campaignEx2 != null) {
            campaignEx2.setTemplateRenderSucc(false);
        }
        s = false;
    }

    public void setVideoSkipTime(int i) {
        this.T = i;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void setVisible(int i) {
        setVisibility(i);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void showAlertView() {
        CampaignEx campaignEx;
        if (this.ah) {
            return;
        }
        if (this.aa == null) {
            this.aa = new com.mbridge.msdk.widget.dialog.a() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.19
                @Override // com.mbridge.msdk.widget.dialog.a
                public final void a() {
                    MBridgeVideoView.this.Q = false;
                    MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                    mBridgeVideoView.setShowingAlertViewCover(mBridgeVideoView.Q);
                    if (MBridgeVideoView.this.ao && (MBridgeVideoView.this.at == com.mbridge.msdk.foundation.same.a.H || MBridgeVideoView.this.at == com.mbridge.msdk.foundation.same.a.G)) {
                        MBridgeVideoView.this.ax = true;
                        com.mbridge.msdk.video.module.a.a aVar = MBridgeVideoView.this.e;
                        if (aVar != null) {
                            aVar.a(124, "");
                        }
                        MBridgeVideoView.this.aC = true;
                        MBridgeVideoView.this.gonePlayingCloseView();
                    }
                    MBridgeVideoView.this.h();
                    MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
                    q.a(mBridgeVideoView2.a, mBridgeVideoView2.b, mBridgeVideoView2.as, MBridgeVideoView.this.ab, 1, 0, 1);
                }

                @Override // com.mbridge.msdk.widget.dialog.a
                public final void b() {
                    MBridgeVideoView.this.Q = false;
                    MBridgeVideoView.this.ay = true;
                    MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                    mBridgeVideoView.setShowingAlertViewCover(mBridgeVideoView.Q);
                    MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
                    q.a(mBridgeVideoView2.a, mBridgeVideoView2.b, mBridgeVideoView2.as, MBridgeVideoView.this.ab, 1, 1, 1);
                    if (MBridgeVideoView.this.ao && MBridgeVideoView.this.at == com.mbridge.msdk.foundation.same.a.G) {
                        MBridgeVideoView mBridgeVideoView3 = MBridgeVideoView.this;
                        if (mBridgeVideoView3.e != null) {
                            mBridgeVideoView3.aU = true;
                            MBridgeVideoView mBridgeVideoView4 = MBridgeVideoView.this;
                            mBridgeVideoView4.e.a(2, mBridgeVideoView4.b(mBridgeVideoView4.aA));
                        }
                    } else if (MBridgeVideoView.this.ao && MBridgeVideoView.this.at == com.mbridge.msdk.foundation.same.a.H) {
                        MBridgeVideoView.this.h();
                    } else {
                        MBridgeVideoView mBridgeVideoView5 = MBridgeVideoView.this;
                        if (mBridgeVideoView5.e != null) {
                            mBridgeVideoView5.aU = true;
                            MBridgeVideoView.this.e.a(2, "");
                        }
                    }
                }

                @Override // com.mbridge.msdk.widget.dialog.a
                public final void c() {
                }
            };
        }
        if (this.W == null) {
            MBAlertDialog mBAlertDialog = new MBAlertDialog(getContext(), this.aa);
            this.W = mBAlertDialog;
            hc hcVar = this.aq;
            if (hcVar != null) {
                hcVar.a(mBAlertDialog.getWindow().getDecorView(), FriendlyObstructionPurpose.NOT_VISIBLE, null);
            }
        }
        if (this.ao) {
            this.W.makeIVAlertView(this.at, this.ab);
        } else {
            this.W.makeRVAlertView(this.ab);
        }
        PlayerView playerView = this.t;
        if (playerView != null) {
            if (!playerView.isComplete() || ((campaignEx = this.b) != null && campaignEx.getRewardTemplateMode() != null && this.b.getRewardTemplateMode().f() == 5002010)) {
                this.W.show();
                this.aw = true;
                this.Q = true;
                setShowingAlertViewCover(true);
                com.mbridge.msdk.videocommon.d.b.a().a(com.mbridge.msdk.foundation.controller.c.m().k(), this.ab, false);
                String str = com.mbridge.msdk.videocommon.d.c.a;
                this.as = str;
                q.a(this.a, this.b, str, this.ab, 1, 1);
            }
        }
    }

    public void showBaitClickView() {
        int parseInt;
        MBridgeBaitClickView mBridgeBaitClickView;
        CampaignEx campaignEx = this.b;
        if (campaignEx == null || !campaignEx.isDynamicView() || this.b.getRewardTemplateMode() == null) {
            return;
        }
        String e = this.b.getRewardTemplateMode().e();
        if (TextUtils.isEmpty(e)) {
            return;
        }
        try {
            String a2 = ao.a(e, "bait_click");
            if (!TextUtils.isEmpty(a2) && (parseInt = Integer.parseInt(a2)) != 0 && (mBridgeBaitClickView = this.aG) != null) {
                mBridgeBaitClickView.setVisibility(0);
                this.aG.init(parseInt);
                this.aG.startAnimation();
                this.aG.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.10
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                        if (mBridgeVideoView.e != null) {
                            mBridgeVideoView.b.setTriggerClickSource(2);
                            MBridgeVideoView.a(MBridgeVideoView.this, "bait_click_clicked");
                        }
                    }
                });
            }
        } catch (Exception e2) {
            ad.b(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void showIVRewardAlertView(String str) {
        this.e.a(8, "");
    }

    public void showMoreOfferInPlayTemplate() {
        CampaignEx campaignEx = this.b;
        if (campaignEx == null || this.O == null || !campaignEx.isDynamicView() || this.b.getRewardTemplateMode() == null) {
            return;
        }
        String e = this.b.getRewardTemplateMode().e();
        if (TextUtils.isEmpty(e)) {
            return;
        }
        try {
            String a2 = ao.a(e, "mof");
            if (!TextUtils.isEmpty(a2) && Integer.parseInt(a2) == 1) {
                com.mbridge.msdk.video.dynview.moffer.a.a().a(this.b, this, new com.mbridge.msdk.video.module.a.a.i(this.D), 1);
            }
        } catch (Exception e2) {
            ad.b(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    public void showRewardPopView() {
        AcquireRewardPopViewParameters acquireRewardPopViewParameters;
        MBAcquireRewardPopView mBAcquireRewardPopView = this.aM;
        if (mBAcquireRewardPopView == null || (acquireRewardPopViewParameters = this.aL) == null) {
            return;
        }
        try {
            mBAcquireRewardPopView.init(acquireRewardPopViewParameters);
            this.aM.setVisibility(0);
            setCover(true);
            g();
            this.R = true;
            CampaignEx campaignEx = this.b;
            if (campaignEx != null) {
                campaignEx.isRewardPopViewShowed = true;
            }
        } catch (Exception e) {
            ad.b(MBridgeBaseView.TAG, e.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void showVideoLocation(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        float f;
        ad.c(MBridgeBaseView.TAG, "showVideoLocation marginTop:" + i + " marginLeft:" + i2 + " width:" + i3 + "  height:" + i4 + " radius:" + i5 + " borderTop:" + i6 + " borderLeft:" + i7 + " borderWidth:" + i8 + " borderHeight:" + i9);
        if (this.f) {
            this.x.setPadding(0, 0, 0, 0);
            setVisibility(0);
            if (this.x.getVisibility() != 0) {
                this.x.setVisibility(0);
            }
            if (this.v.getVisibility() == 0) {
                m();
            }
            int f2 = ai.f(this.a);
            int e = ai.e(this.a);
            if (i3 > 0 && i4 > 0 && f2 >= i3 && e >= i4 && !this.ae) {
                f335o = i6;
                p = i7;
                q = i8 + 4;
                r = i9 + 4;
                float f3 = i3 / i4;
                try {
                    f = (float) (this.ac / this.ad);
                } catch (Throwable th) {
                    ad.a(MBridgeBaseView.TAG, th.getMessage(), th);
                    f = 0.0f;
                }
                if (i5 > 0) {
                    n = i5;
                    if (i5 > 0) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setCornerRadius(ai.a(getContext(), i5));
                        gradientDrawable.setColor(-1);
                        gradientDrawable.setStroke(1, 0);
                        setBackground(gradientDrawable);
                        this.t.setBackground(gradientDrawable);
                        setClipToOutline(true);
                        this.t.setClipToOutline(true);
                    }
                }
                if (Math.abs(f3 - f) > 0.1f && this.an != 1) {
                    k();
                    videoOperate(1);
                    return;
                }
                k();
                if (this.am) {
                    setLayoutCenter(i3, i4);
                    if (s) {
                        this.e.a(114, "");
                        return;
                    } else {
                        this.e.a(116, "");
                        return;
                    }
                }
                setLayoutParam(i2, i, i3, i4);
                return;
            }
            k();
        }
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void soundOperate(int i, int i2) {
        soundOperate(i, i2, MBridgeConstans.API_REUQEST_CATEGORY_APP);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void videoOperate(int i) {
        ad.a(MBridgeBaseView.TAG, "VideoView videoOperate:" + i);
        if (this.f) {
            if (i == 1) {
                if (getVisibility() == 0 && isfront()) {
                    ad.a(MBridgeBaseView.TAG, "VideoView videoOperate:play");
                    RelativeLayout relativeLayout = this.aQ;
                    if ((relativeLayout == null || relativeLayout.getVisibility() == 0) && !this.Q && !com.mbridge.msdk.foundation.d.b.c) {
                        if (com.mbridge.msdk.f.b.a()) {
                            if (!this.ah && !this.aN) {
                                h();
                                return;
                            }
                            return;
                        }
                        h();
                    }
                }
            } else if (i == 2) {
                if (getVisibility() == 0 && isfront()) {
                    ad.a(MBridgeBaseView.TAG, "VideoView videoOperate:pause");
                    g();
                }
            } else if (i == 3) {
                if (!this.ag) {
                    this.t.stop();
                    CampaignEx campaignEx = this.b;
                    if (campaignEx == null || campaignEx.getRewardTemplateMode() == null || this.b.getRewardTemplateMode().f() != 5002010) {
                        this.t.release();
                        this.ag = true;
                        d dVar = new d();
                        dVar.a(IntentUtil.DURATION, Long.valueOf(System.currentTimeMillis() - aS));
                        com.mbridge.msdk.foundation.same.report.d.c.a().a("2000146", this.b, dVar);
                    }
                }
            } else if (i == 5) {
                if (com.mbridge.msdk.f.b.a()) {
                    this.aN = true;
                    if (!this.ag) {
                        g();
                    }
                }
            } else if (i == 4) {
                if (com.mbridge.msdk.f.b.a()) {
                    this.aN = false;
                    if (!this.ag && !isMiniCardShowing()) {
                        h();
                    }
                }
            } else if (i == 6 && !this.ag) {
                this.t.release();
                this.ag = true;
                d dVar2 = new d();
                dVar2.a(IntentUtil.DURATION, Long.valueOf(System.currentTimeMillis() - aS));
                com.mbridge.msdk.foundation.same.report.d.c.a().a("2000146", this.b, dVar2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int o() {
        int p2;
        CampaignEx campaignEx;
        int i = 0;
        try {
            p2 = p();
            campaignEx = this.b;
        } catch (Throwable th) {
            ad.b(MBridgeBaseView.TAG, th.getMessage());
        }
        if (campaignEx == null) {
            return p2;
        }
        i = campaignEx.getVideoCompleteTime();
        if (this.b.getDynamicTempCode() != 5 && i > p2) {
            i = p2;
        }
        if (i <= 0) {
            return p2;
        }
        return i;
    }

    private int p() {
        try {
            c cVar = this.aV;
            int b2 = cVar != null ? cVar.b() : 0;
            return b2 == 0 ? this.b.getVideoLength() : b2;
        } catch (Throwable th) {
            ad.b(MBridgeBaseView.TAG, th.getMessage());
            return 0;
        }
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void soundOperate(int i, int i2, String str) {
        com.mbridge.msdk.video.module.a.a aVar;
        SoundImageView soundImageView;
        if (this.f) {
            this.ap = i;
            if (i == 1) {
                SoundImageView soundImageView2 = this.u;
                if (soundImageView2 != null) {
                    soundImageView2.setSoundStatus(false);
                }
                this.t.closeSound();
                try {
                    zl4 zl4Var = this.ar;
                    if (zl4Var != null) {
                        zl4Var.p(0.0f);
                    }
                } catch (IllegalArgumentException e) {
                    ad.a("OMSDK", e.getMessage());
                }
            } else if (i == 2) {
                SoundImageView soundImageView3 = this.u;
                if (soundImageView3 != null) {
                    soundImageView3.setSoundStatus(true);
                }
                this.t.openSound();
                try {
                    zl4 zl4Var2 = this.ar;
                    if (zl4Var2 != null) {
                        zl4Var2.p(1.0f);
                    }
                } catch (IllegalArgumentException e2) {
                    ad.a("OMSDK", e2.getMessage());
                }
            }
            CampaignEx campaignEx = this.b;
            if (campaignEx != null && campaignEx.isDynamicView()) {
                SoundImageView soundImageView4 = this.u;
                if (soundImageView4 != null) {
                    soundImageView4.setVisibility(0);
                }
            } else if (i2 == 1) {
                SoundImageView soundImageView5 = this.u;
                if (soundImageView5 != null) {
                    soundImageView5.setVisibility(8);
                }
            } else if (i2 == 2 && (soundImageView = this.u) != null) {
                soundImageView.setVisibility(0);
            }
        }
        if (str == null || !str.equals(MBridgeConstans.API_REUQEST_CATEGORY_APP) || (aVar = this.e) == null) {
            return;
        }
        aVar.a(7, Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x013d, code lost:
        if (r5 < r0) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x013f, code lost:
        if (r0 == 0) goto L115;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void e() {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.module.MBridgeVideoView.e():void");
    }

    private boolean f() {
        try {
            this.t = (PlayerView) findViewById(filterFindViewId(this.aE, "mbridge_vfpv"));
            this.u = (SoundImageView) findViewById(filterFindViewId(this.aE, "mbridge_sound_switch"));
            this.v = (TextView) findViewById(filterFindViewId(this.aE, "mbridge_tv_count"));
            View findViewById = findViewById(filterFindViewId(this.aE, "mbridge_rl_playing_close"));
            this.w = findViewById;
            if (findViewById != null) {
                findViewById.setVisibility(4);
            }
            this.x = (RelativeLayout) findViewById(filterFindViewId(this.aE, "mbridge_top_control"));
            this.y = (ImageView) findViewById(filterFindViewId(this.aE, "mbridge_videoview_bg"));
            this.z = (ProgressBar) findViewById(filterFindViewId(this.aE, "mbridge_video_progress_bar"));
            this.A = (FeedBackButton) findViewById(filterFindViewId(this.aE, "mbridge_native_endcard_feed_btn"));
            this.B = (ImageView) findViewById(filterFindViewId(this.aE, "mbridge_iv_link"));
            this.aO = (RelativeLayout) findViewById(filterFindViewId(this.aE, "mbridge_reward_scale_webview_layout"));
            this.aQ = (RelativeLayout) findViewById(filterFindViewId(this.aE, "mbridge_reward_header_layout"));
            if (this.aO != null) {
                CollapsibleWebView collapsibleWebView = new CollapsibleWebView(getContext());
                this.aP = collapsibleWebView;
                this.aO.addView(collapsibleWebView, new RelativeLayout.LayoutParams(-1, -1));
            }
            ai.a(1, this.B, this.b, this.a, false, new com.mbridge.msdk.foundation.d.a() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.20
                @Override // com.mbridge.msdk.foundation.d.a
                public final void a() {
                    MBridgeVideoView.this.g();
                }

                @Override // com.mbridge.msdk.foundation.d.a
                public final void b() {
                    MBridgeVideoView.this.h();
                }

                @Override // com.mbridge.msdk.foundation.d.a
                public final void a(String str) {
                    MBridgeVideoView.this.h();
                }
            });
            this.C = (MBridgeSegmentsProgressBar) findViewById(filterFindViewId(this.aE, "mbridge_reward_segment_progressbar"));
            this.J = (FrameLayout) findViewById(filterFindViewId(this.aE, "mbridge_reward_cta_layout"));
            this.aG = (MBridgeBaitClickView) findViewById(filterFindViewId(this.aE, "mbridge_animation_click_view"));
            this.O = (RelativeLayout) findViewById(filterFindViewId(this.aE, "mbridge_reward_moreoffer_layout"));
            this.aM = (MBAcquireRewardPopView) findViewById(filterFindViewId(this.aE, "mbridge_reward_popview"));
            return isNotNULL(this.t, this.u, this.v, this.w);
        } catch (Throwable th) {
            ad.a(MBridgeBaseView.TAG, th.getMessage(), th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        boolean z;
        try {
            PlayerView playerView = this.t;
            if (playerView != null) {
                playerView.onPause();
                CampaignEx campaignEx = this.b;
                if (campaignEx != null && !campaignEx.isRewardPopViewShowed) {
                    removeCallbacks(this.aY);
                }
                if (com.mbridge.msdk.f.b.a()) {
                    PlayerView playerView2 = this.t;
                    if (!this.aN && !this.Q && !this.R) {
                        z = false;
                        playerView2.setIsCovered(z);
                    }
                    z = true;
                    playerView2.setIsCovered(z);
                }
                CampaignEx campaignEx2 = this.b;
                if (campaignEx2 != null && campaignEx2.getNativeVideoTracking() != null && !this.b.isHasReportAdTrackPause()) {
                    this.b.setHasReportAdTrackPause(true);
                    Context c2 = com.mbridge.msdk.foundation.controller.c.m().c();
                    CampaignEx campaignEx3 = this.b;
                    com.mbridge.msdk.click.a.a(c2, campaignEx3, this.ab, campaignEx3.getNativeVideoTracking().m(), false, false);
                }
                zl4 zl4Var = this.ar;
                if (zl4Var != null) {
                    zl4Var.j();
                    ad.a("omsdk", "play:  videoEvents.pause()");
                }
            }
        } catch (Throwable th) {
            ad.a(MBridgeBaseView.TAG, th.getMessage(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        c cVar;
        CampaignEx campaignEx;
        RelativeLayout relativeLayout;
        try {
            CampaignEx campaignEx2 = this.b;
            if (campaignEx2 == null || campaignEx2.getRewardTemplateMode() == null || this.b.getRewardTemplateMode().f() != 5002010 || (relativeLayout = this.aQ) == null || relativeLayout.getVisibility() == 0) {
                if (!this.af) {
                    try {
                        if (this.ar != null) {
                            float duration = this.t.getDuration();
                            if (duration == 0.0f && (campaignEx = this.b) != null) {
                                duration = campaignEx.getVideoLength();
                            }
                            this.ar.n(duration, getMute() == 2 ? 1.0f : 0.0f);
                            ad.a("omsdk", "play: videoEvents.start()");
                        }
                    } catch (IllegalArgumentException e) {
                        ad.a(MBridgeBaseView.TAG, e.getMessage());
                    }
                    boolean playVideo = this.t.playVideo();
                    CampaignEx campaignEx3 = this.b;
                    if (campaignEx3 != null && campaignEx3.getPlayable_ads_without_video() != 2 && !playVideo && (cVar = this.aV) != null) {
                        cVar.onPlayError("play video failed");
                    }
                    this.af = true;
                    return;
                }
                MBAcquireRewardPopView mBAcquireRewardPopView = this.aM;
                if (mBAcquireRewardPopView != null && this.R) {
                    mBAcquireRewardPopView.onResume();
                }
                if (this.R) {
                    return;
                }
                if (com.mbridge.msdk.f.b.a()) {
                    if (this.aN || this.Q) {
                        return;
                    }
                    this.t.setIsCovered(false);
                    i();
                    return;
                }
                i();
            }
        } catch (Exception e2) {
            ad.a(MBridgeBaseView.TAG, e2.getMessage(), e2);
        }
    }

    private void i() {
        if (this.aA) {
            if (!this.aB) {
                this.t.seekToEndFrame();
            }
            this.aB = true;
        } else {
            this.t.onResume();
        }
        CampaignEx campaignEx = this.b;
        if (campaignEx != null && !campaignEx.isRewardPopViewShowed) {
            post(this.aY);
        }
        try {
            zl4 zl4Var = this.ar;
            if (zl4Var != null) {
                zl4Var.l();
                ad.a("omsdk", "play:  videoEvents.resume()");
            }
        } catch (IllegalArgumentException e) {
            ad.a(MBridgeBaseView.TAG, e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        if (!this.f || this.w.getVisibility() == 0) {
            return;
        }
        if (!this.i || this.I) {
            this.w.setVisibility(0);
        }
        this.ai = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0198 A[Catch: all -> 0x012f, TryCatch #0 {all -> 0x012f, blocks: (B:36:0x0108, B:38:0x010c, B:40:0x0112, B:42:0x011a, B:55:0x016a, B:57:0x0176, B:64:0x018c, B:66:0x0198, B:67:0x01a2, B:52:0x014e, B:53:0x015d, B:45:0x0132), top: B:73:0x0108 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01a2 A[Catch: all -> 0x012f, TRY_LEAVE, TryCatch #0 {all -> 0x012f, blocks: (B:36:0x0108, B:38:0x010c, B:40:0x0112, B:42:0x011a, B:55:0x016a, B:57:0x0176, B:64:0x018c, B:66:0x0198, B:67:0x01a2, B:52:0x014e, B:53:0x015d, B:45:0x0132), top: B:73:0x0108 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void k() {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.module.MBridgeVideoView.k():void");
    }

    private void l() {
        try {
            setLayoutParam(0, 0, -1, -1);
            if (isLandscape() || !this.f) {
                return;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.t.getLayoutParams();
            int f = ai.f(this.a);
            layoutParams.width = -1;
            layoutParams.height = (f * 9) / 16;
            layoutParams.gravity = 17;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        CampaignEx campaignEx = this.b;
        if (campaignEx != null) {
            campaignEx.setCampaignUnitId(this.ab);
            com.mbridge.msdk.foundation.d.b a2 = com.mbridge.msdk.foundation.d.b.a();
            a2.a(this.ab + "_1", this.b);
        }
        if (com.mbridge.msdk.foundation.d.b.a().b()) {
            if (this.A != null) {
                com.mbridge.msdk.foundation.d.b a3 = com.mbridge.msdk.foundation.d.b.a();
                a3.a(this.ab + "_1", this.A);
                return;
            }
            return;
        }
        FeedBackButton feedBackButton = this.A;
        if (feedBackButton != null) {
            feedBackButton.setVisibility(8);
        }
    }

    private void n() {
        if (this.J == null) {
            return;
        }
        if (this.K == null) {
            MBridgeClickCTAView mBridgeClickCTAView = new MBridgeClickCTAView(getContext());
            this.K = mBridgeClickCTAView;
            mBridgeClickCTAView.setCampaign(this.b);
            this.K.setUnitId(this.ab);
            com.mbridge.msdk.video.module.a.a aVar = this.D;
            if (aVar != null) {
                this.K.setNotifyListener(new com.mbridge.msdk.video.module.a.a.i(aVar));
            }
            this.K.preLoadData(this.L);
        }
        this.J.addView(this.K);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public final void c() {
        super.c();
        if (this.f) {
            if (this.i) {
                if (com.mbridge.msdk.video.dynview.i.a.a(this.b) == -1 || com.mbridge.msdk.video.dynview.i.a.a(this.b) == 100) {
                    this.t.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.15
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            if (MBridgeVideoView.this.e != null) {
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put(com.mbridge.msdk.foundation.same.a.j, MBridgeVideoView.this.t.buildH5JsonObject(0));
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                                MBridgeVideoView.this.b.setClickTempSource(1);
                                MBridgeVideoView.this.b.setTriggerClickSource(2);
                                MBridgeVideoView.this.e.a(1, jSONObject);
                            }
                            if (MBridgeVideoView.this.ar != null) {
                                MBridgeVideoView.this.ar.a(InteractionType.CLICK);
                            }
                            MBridgeVideoView.this.setCTALayoutVisibleOrGone();
                        }
                    });
                }
            } else {
                this.t.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.16
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        if (MBridgeVideoView.this.e != null) {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put(com.mbridge.msdk.foundation.same.a.j, MBridgeVideoView.this.t.buildH5JsonObject(0));
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            MBridgeVideoView.this.b.setClickTempSource(1);
                            MBridgeVideoView.this.b.setTriggerClickSource(2);
                            MBridgeVideoView.this.e.a(1, jSONObject);
                        }
                    }
                });
            }
            SoundImageView soundImageView = this.u;
            if (soundImageView != null) {
                soundImageView.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.17
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Integer num = 2;
                        if (MBridgeVideoView.this.t != null && MBridgeVideoView.this.t.isSilent()) {
                            num = 1;
                        }
                        if (num.intValue() == 1) {
                            MBridgeVideoView.this.mMuteSwitch = 2;
                        } else {
                            MBridgeVideoView.this.mMuteSwitch = 1;
                        }
                        com.mbridge.msdk.video.module.a.a aVar = MBridgeVideoView.this.e;
                        if (aVar != null) {
                            aVar.a(5, num);
                        }
                    }
                });
            }
            this.w.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.18
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    try {
                        d dVar = new d();
                        dVar.a("type", 1);
                        com.mbridge.msdk.foundation.same.report.d.c.a().a("2000152", dVar);
                        com.mbridge.msdk.foundation.same.report.d.c.a().a("2000148", MBridgeVideoView.this.b, dVar);
                    } catch (Exception e) {
                        if (MBridgeConstans.DEBUG) {
                            e.printStackTrace();
                        }
                    }
                    if (MBridgeVideoView.this.ao) {
                        MBridgeVideoView.this.aD = true;
                        CampaignEx campaignEx = MBridgeVideoView.this.b;
                        if (campaignEx != null && campaignEx.getRewardTemplateMode() != null && MBridgeVideoView.this.b.getRewardTemplateMode().f() == 5002010 && MBridgeVideoView.this.aA) {
                            MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                            if (mBridgeVideoView.e != null) {
                                mBridgeVideoView.aU = true;
                                MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
                                mBridgeVideoView2.e.a(2, mBridgeVideoView2.b(mBridgeVideoView2.aA));
                                return;
                            }
                            return;
                        } else if (MBridgeVideoView.this.az) {
                            MBridgeVideoView.this.e();
                            return;
                        } else {
                            com.mbridge.msdk.video.module.a.a aVar = MBridgeVideoView.this.e;
                            if (aVar != null) {
                                aVar.a(123, "");
                                return;
                            }
                            return;
                        }
                    }
                    CampaignEx campaignEx2 = MBridgeVideoView.this.b;
                    if (campaignEx2 == null || campaignEx2.getRewardTemplateMode() == null || MBridgeVideoView.this.b.getRewardTemplateMode().f() != 5002010 || !MBridgeVideoView.this.aA) {
                        MBridgeVideoView.this.e();
                        return;
                    }
                    MBridgeVideoView mBridgeVideoView3 = MBridgeVideoView.this;
                    if (mBridgeVideoView3.e != null) {
                        mBridgeVideoView3.aU = true;
                        MBridgeVideoView mBridgeVideoView4 = MBridgeVideoView.this;
                        mBridgeVideoView4.e.a(2, mBridgeVideoView4.b(mBridgeVideoView4.aA));
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        PlayerView playerView;
        boolean f = f();
        this.f = f;
        if (!f) {
            ad.b(MBridgeBaseView.TAG, "MBridgeVideoView init fail");
        }
        if (af.a().a("i_l_s_t_r_i", false) && (playerView = this.t) != null) {
            playerView.setNotifyListener(new PlayerView.OnPlayerViewVisibleListener() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.14
                @Override // com.mbridge.msdk.playercommon.PlayerView.OnPlayerViewVisibleListener
                public final void playerViewVisibleCallback() {
                    if (!MBridgeVideoView.this.F) {
                        MBridgeVideoView.this.F = true;
                        MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                        if (mBridgeVideoView.e != null && mBridgeVideoView.E != null) {
                            MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
                            mBridgeVideoView2.e.a(20, mBridgeVideoView2.E);
                        }
                    }
                }
            });
        }
        c();
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 100.0f);
        this.aF = alphaAnimation;
        alphaAnimation.setDuration(200L);
    }

    private String a(int i, int i2) {
        if (i2 != 0) {
            double d = i / i2;
            try {
                return ai.a(Double.valueOf(d)) + "";
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return i2 + "";
    }

    private void a(String str) {
        com.mbridge.msdk.foundation.same.c.b.a(com.mbridge.msdk.foundation.controller.c.m().c()).a(str, new AnonymousClass4());
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void a(com.mbridge.msdk.video.module.MBridgeVideoView r9, java.lang.String r10) {
        /*
            com.mbridge.msdk.video.module.a.a r0 = r9.D
            if (r0 == 0) goto L9c
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r9.b
            if (r0 == 0) goto L55
            r1 = 1
            r0.setClickTempSource(r1)
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r9.b     // Catch: java.lang.Exception -> L2b
            com.mbridge.msdk.foundation.entity.CampaignEx$c r0 = r0.getRewardTemplateMode()     // Catch: java.lang.Exception -> L2b
            java.lang.String r1 = ""
            if (r0 == 0) goto L29
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L2b
            r2.<init>()     // Catch: java.lang.Exception -> L2b
            int r0 = r0.f()     // Catch: java.lang.Exception -> L2b
            r2.append(r0)     // Catch: java.lang.Exception -> L2b
            r2.append(r1)     // Catch: java.lang.Exception -> L2b
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L2b
        L29:
            r7 = r1
            goto L2d
        L2b:
            r10 = move-exception
            goto L52
        L2d:
            android.content.Context r0 = r9.a     // Catch: java.lang.Exception -> L2b
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r9.b     // Catch: java.lang.Exception -> L2b
            java.lang.String r2 = r1.getCampaignUnitId()     // Catch: java.lang.Exception -> L2b
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r9.b     // Catch: java.lang.Exception -> L2b
            boolean r3 = r1.isBidCampaign()     // Catch: java.lang.Exception -> L2b
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r9.b     // Catch: java.lang.Exception -> L2b
            java.lang.String r4 = r1.getRequestId()     // Catch: java.lang.Exception -> L2b
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r9.b     // Catch: java.lang.Exception -> L2b
            java.lang.String r5 = r1.getRequestIdNotice()     // Catch: java.lang.Exception -> L2b
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r9.b     // Catch: java.lang.Exception -> L2b
            java.lang.String r6 = r1.getId()     // Catch: java.lang.Exception -> L2b
            r1 = r10
            com.mbridge.msdk.foundation.same.report.q.a(r0, r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L2b
            goto L55
        L52:
            r10.printStackTrace()
        L55:
            r10 = 0
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> L68
            r0.<init>()     // Catch: org.json.JSONException -> L68
            java.lang.String r10 = com.mbridge.msdk.foundation.same.a.j     // Catch: org.json.JSONException -> L66
            r1 = 0
            org.json.JSONObject r1 = r9.a(r1)     // Catch: org.json.JSONException -> L66
            r0.put(r10, r1)     // Catch: org.json.JSONException -> L66
            goto L6f
        L66:
            r10 = move-exception
            goto L6c
        L68:
            r0 = move-exception
            r8 = r0
            r0 = r10
            r10 = r8
        L6c:
            r10.printStackTrace()
        L6f:
            com.mbridge.msdk.video.module.a.a r10 = r9.D
            r1 = 105(0x69, float:1.47E-43)
            r10.a(r1, r0)
            com.mbridge.msdk.foundation.controller.c r10 = com.mbridge.msdk.foundation.controller.c.m()
            android.content.Context r10 = r10.c()
            if (r10 == 0) goto L9c
            com.mbridge.msdk.foundation.controller.c r10 = com.mbridge.msdk.foundation.controller.c.m()     // Catch: java.lang.Exception -> L92
            android.content.Context r10 = r10.c()     // Catch: java.lang.Exception -> L92
            android.content.Context r10 = r10.getApplicationContext()     // Catch: java.lang.Exception -> L92
            com.mbridge.msdk.foundation.entity.CampaignEx r9 = r9.b     // Catch: java.lang.Exception -> L92
            com.mbridge.msdk.video.module.b.b.d(r10, r9)     // Catch: java.lang.Exception -> L92
            goto L9c
        L92:
            r9 = move-exception
            java.lang.String r10 = "MBridgeBaseView"
            java.lang.String r9 = r9.getMessage()
            com.mbridge.msdk.foundation.tools.ad.b(r10, r9)
        L9c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.module.MBridgeVideoView.a(com.mbridge.msdk.video.module.MBridgeVideoView, java.lang.String):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b(boolean z) {
        if (this.ao) {
            try {
                JSONObject jSONObject = new JSONObject();
                if (!this.aw) {
                    jSONObject.put("Alert_window_status", com.mbridge.msdk.foundation.same.a.F);
                }
                if (this.ay) {
                    jSONObject.put("Alert_window_status", com.mbridge.msdk.foundation.same.a.D);
                }
                if (this.ax) {
                    jSONObject.put("Alert_window_status", com.mbridge.msdk.foundation.same.a.E);
                }
                jSONObject.put("complete_info", z ? 1 : 2);
                return jSONObject.toString();
            } catch (Exception unused) {
                ad.b(MBridgeBaseView.TAG, "getIVRewardStatusString ERROR");
                return "";
            }
        }
        return "";
    }

    public MBridgeVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mCampaignSize = 1;
        this.mCurrPlayNum = 1;
        this.mCurrentPlayProgressTime = 0;
        this.mMuteSwitch = 0;
        this.F = false;
        this.H = 0;
        this.P = false;
        this.Q = false;
        this.R = false;
        this.ab = "";
        this.ae = false;
        this.af = false;
        this.ag = false;
        this.ah = false;
        this.ai = false;
        this.aj = false;
        this.ak = false;
        this.al = false;
        this.am = false;
        this.ao = false;
        this.ap = 2;
        this.aw = false;
        this.ax = false;
        this.ay = false;
        this.az = true;
        this.aA = false;
        this.aB = false;
        this.aC = false;
        this.aD = false;
        this.aE = false;
        this.aH = 0;
        this.aI = 5;
        this.aJ = 5;
        this.aK = 5;
        this.aN = false;
        this.aR = false;
        this.aT = 0;
        this.aU = false;
        this.aV = new c(this);
        this.aW = false;
        this.aX = new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.1
            @Override // java.lang.Runnable
            public final void run() {
                if (MBridgeVideoView.this.J != null) {
                    MBridgeVideoView.this.J.setVisibility(8);
                }
            }
        };
        this.aY = new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeVideoView.13
            @Override // java.lang.Runnable
            public final void run() {
                if (MBridgeVideoView.this.aI <= 0) {
                    MBridgeVideoView.this.showRewardPopView();
                    MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                    mBridgeVideoView.removeCallbacks(mBridgeVideoView.aY);
                    return;
                }
                MBridgeVideoView.Z(MBridgeVideoView.this);
                MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
                mBridgeVideoView2.postDelayed(mBridgeVideoView2.aY, 1000L);
            }
        };
    }
}
