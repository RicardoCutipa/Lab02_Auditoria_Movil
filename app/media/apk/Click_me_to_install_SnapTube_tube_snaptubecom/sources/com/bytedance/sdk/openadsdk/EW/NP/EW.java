package com.bytedance.sdk.openadsdk.EW.NP;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView;
import com.bytedance.sdk.openadsdk.core.NP.lc;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.model.Jjt;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.settings.dms;
import com.bytedance.sdk.openadsdk.core.seu.du;
import com.bytedance.sdk.openadsdk.core.seu.seu;
import com.bytedance.sdk.openadsdk.utils.jio;
import java.lang.ref.WeakReference;
import java.util.List;
/* loaded from: classes.dex */
public class EW {
    private PAGMediaView AJB;
    protected final UtC EW;
    private final Context NP;
    private WeakReference<com.bytedance.sdk.openadsdk.core.dms.bTk> Wd;
    private com.bytedance.sdk.openadsdk.core.NP.EW YB;
    private boolean Zd;
    private NP bTk;
    private PAGMediaView dZO;
    private boolean dms = false;
    private final String lc;
    private WeakReference<com.bytedance.sdk.openadsdk.core.Wd.NP.bTk> oA;
    private com.bytedance.sdk.openadsdk.EW.NP.EW.lc oIF;
    private du seu;
    private com.bytedance.sdk.openadsdk.core.NP.NP ypP;

    public EW(Context context, UtC utC, String str) {
        this.NP = context;
        this.EW = utC;
        this.lc = str;
    }

    private PAGMediaView Wd() {
        if (UtC.oA(this.EW)) {
            com.bytedance.sdk.openadsdk.EW.NP.EW.lc lcVar = this.oIF;
            if (lcVar != null && (lcVar instanceof com.bytedance.sdk.openadsdk.EW.NP.EW.NP)) {
                com.bytedance.sdk.openadsdk.core.seu.UtC utC = (com.bytedance.sdk.openadsdk.core.seu.UtC) lcVar.Zd();
                utC.setTag(520093762, Boolean.TRUE);
                if (!this.dms) {
                    this.oIF.oA();
                }
                this.dms = true;
                return EW(utC);
            }
            return null;
        }
        com.bytedance.sdk.openadsdk.EW.NP.EW.lc lcVar2 = this.oIF;
        if (lcVar2 != null) {
            du Zd = lcVar2.Zd();
            Zd.setTag(520093762, Boolean.TRUE);
            if (!this.dms) {
                this.oIF.oA();
            }
            this.dms = true;
            return EW(Zd);
        }
        return null;
    }

    public View AJB() {
        if (PS.EW() == null) {
            ypP.EW("TTNativeAdImpl", "getAdLogoView mContext == null");
            return null;
        }
        ImageView imageView = new ImageView(PS.EW());
        imageView.setImageResource(com.bytedance.sdk.component.utils.du.Zd(PS.EW(), "tt_ad_logo_new"));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.EW.NP.EW.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EW.this.ypP();
            }
        });
        return imageView;
    }

    public void EW(NP np) {
        this.bTk = np;
    }

    public du NP() {
        return this.seu;
    }

    public View YB() {
        UtC utC;
        if (PS.EW() != null && (utC = this.EW) != null) {
            if (!utC.ZdT() || !this.EW.dZO()) {
                return null;
            }
            ImageView imageView = new ImageView(PS.EW());
            com.bytedance.sdk.openadsdk.PS.lc.EW().EW((int) jio.EW(PS.EW(), 14.0f, true), imageView, this.EW);
            return imageView;
        }
        ypP.EW("TTNativeAdImpl", "getAdChoicesView mContext == null");
        return null;
    }

    public String Zd() {
        UtC utC = this.EW;
        if (utC != null) {
            return EW(utC);
        }
        return null;
    }

    public String bTk() {
        UtC utC = this.EW;
        if (utC != null) {
            return utC.sq();
        }
        return null;
    }

    public PAGMediaView dZO() {
        return this.AJB;
    }

    public void dms() {
        com.bytedance.sdk.openadsdk.core.dms.bTk btk;
        WeakReference<com.bytedance.sdk.openadsdk.core.dms.bTk> weakReference = this.Wd;
        if (weakReference != null && (btk = weakReference.get()) != null) {
            btk.EW(13);
        }
    }

    public PAGImageItem lc() {
        UtC utC = this.EW;
        if (utC != null && utC.vx() != null) {
            return new PAGImageItem(this.EW.vx().lc(), this.EW.vx().NP(), this.EW.vx().EW(), (float) this.EW.vx().Zd());
        }
        return null;
    }

    public String oA() {
        UtC utC = this.EW;
        if (utC != null) {
            return NP(utC);
        }
        return null;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public PAGMediaView oIF() {
        PAGMediaView seu;
        com.bytedance.sdk.openadsdk.utils.NP.EW(this.EW);
        if (this.EW.Ps() == 2) {
            seu = Wd();
            EW(seu);
        } else {
            seu = seu();
        }
        if (seu != null) {
            seu.setMrcTrackerKey(com.bytedance.sdk.openadsdk.rHn.EW.oA.NP(this.EW));
        } else {
            seu = new PAGMediaView(this.NP) { // from class: com.bytedance.sdk.openadsdk.EW.NP.EW.1
                @Override // android.view.ViewGroup, android.view.View
                public void onAttachedToWindow() {
                    super.onAttachedToWindow();
                    com.bytedance.sdk.openadsdk.utils.lc.EW(this, EW.this.EW);
                }
            };
        }
        if (seu instanceof PAGVideoMediaView) {
            ((PAGVideoMediaView) seu).setMaterialMeta(this.EW);
        }
        this.AJB = seu;
        return seu;
    }

    public PAGMediaView seu() {
        if (UtC.oA(this.EW)) {
            NP np = this.bTk;
            if (np != null) {
                View oA = np.oA();
                if (oA != null) {
                    if (oA.getParent() instanceof ViewGroup) {
                        ((ViewGroup) oA.getParent()).removeView(oA);
                    }
                    PAGMediaView pAGMediaView = this.dZO;
                    if (pAGMediaView != null) {
                        pAGMediaView.setOnClickListener(null);
                        this.dZO.setOnTouchListener(null);
                    }
                    PAGVideoMediaView pAGVideoMediaView = new PAGVideoMediaView(this.NP, oA, this);
                    pAGVideoMediaView.setTag(520093762, Boolean.TRUE);
                    if (this.YB != null && dms.YeO().Zd(String.valueOf(this.EW.KO()))) {
                        pAGVideoMediaView.setOnClickListener(this.YB);
                        pAGVideoMediaView.setOnTouchListener(this.YB);
                    } else {
                        com.bytedance.sdk.openadsdk.core.NP.lc lcVar = new com.bytedance.sdk.openadsdk.core.NP.lc() { // from class: com.bytedance.sdk.openadsdk.EW.NP.EW.2
                            @Override // com.bytedance.sdk.openadsdk.core.NP.lc
                            public void EW(View view, float f, float f2, float f3, float f4, SparseArray<lc.EW> sparseArray, boolean z) {
                                try {
                                    ((PAGVideoMediaView) view).handleInterruptVideo();
                                } catch (Exception unused) {
                                }
                            }
                        };
                        pAGVideoMediaView.setOnClickListener(lcVar);
                        pAGVideoMediaView.setOnTouchListener(lcVar);
                    }
                    this.dZO = pAGVideoMediaView;
                    pAGVideoMediaView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                    return pAGVideoMediaView;
                }
                ApmHelper.reportCustomError("adVideoView null", "getMediaView return null", new RuntimeException());
                return null;
            }
            ApmHelper.reportCustomError("mPAGFeedVideoAdImpl null", "getMediaView return null", new RuntimeException());
            return null;
        }
        List<Jjt> FEW = this.EW.FEW();
        if (FEW != null && !FEW.isEmpty()) {
            ImageView imageView = new ImageView(this.NP);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            Jjt jjt = FEW.get(0);
            if (jjt != null) {
                com.bytedance.sdk.openadsdk.seu.Zd.EW(jjt).lc(2).EW(com.bytedance.sdk.openadsdk.seu.lc.EW(this.EW, jjt.EW(), imageView));
            }
            PAGMediaView EW = EW(imageView);
            if (this.YB != null && dms.YeO().Zd(String.valueOf(this.EW.KO()))) {
                EW.setOnClickListener(this.YB);
                EW.setOnTouchListener(this.YB);
            } else {
                EW.setOnClickListener(null);
                EW.setOnTouchListener(null);
            }
            EW.setTag(520093762, Boolean.TRUE);
            PAGMediaView pAGMediaView2 = this.dZO;
            if (pAGMediaView2 != null) {
                pAGMediaView2.setOnClickListener(null);
                this.dZO.setOnTouchListener(null);
            }
            this.dZO = EW;
            return EW;
        }
        ApmHelper.reportCustomError("images empty", "getMediaView return null", new RuntimeException());
        return null;
    }

    public void ypP() {
        Context context = this.NP;
        if (context != null) {
            TTWebsiteActivity.EW(context, this.EW, this.lc);
        }
    }

    private String NP(UtC utC) {
        if (!TextUtils.isEmpty(utC.OfG())) {
            return utC.OfG();
        }
        if (!TextUtils.isEmpty(utC.AVU())) {
            return utC.AVU();
        }
        return "";
    }

    public void EW(com.bytedance.sdk.openadsdk.EW.NP.EW.lc lcVar) {
        this.oIF = lcVar;
    }

    public void EW(com.bytedance.sdk.openadsdk.core.Wd.NP.bTk btk) {
        this.oA = new WeakReference<>(btk);
    }

    public void EW(boolean z) {
        this.Zd = z;
    }

    public PAGMediaView EW() {
        return this.dZO;
    }

    public void EW(com.bytedance.sdk.openadsdk.core.NP.EW ew) {
        this.YB = ew;
    }

    private String EW(UtC utC) {
        if (utC.XN() != null && !TextUtils.isEmpty(utC.XN().NP())) {
            return utC.XN().NP();
        }
        if (!TextUtils.isEmpty(utC.pi())) {
            return utC.pi();
        }
        if (!TextUtils.isEmpty(utC.OfG())) {
            return utC.OfG();
        }
        return "";
    }

    private lc NP(final PAGVideoAdListener pAGVideoAdListener) {
        return new lc() { // from class: com.bytedance.sdk.openadsdk.EW.NP.EW.5
            @Override // com.bytedance.sdk.openadsdk.EW.NP.lc
            public void EW(int i, int i2) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoError();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.EW.NP.lc
            public void NP(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPaused();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.EW.NP.lc
            public void lc(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdComplete();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.EW.NP.lc
            public void EW(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPlay();
                }
            }
        };
    }

    public void EW(com.bytedance.sdk.openadsdk.core.NP.NP np) {
        this.ypP = np;
    }

    private void EW(PAGMediaView pAGMediaView) {
        if (pAGMediaView == null) {
            return;
        }
        try {
            pAGMediaView.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        } catch (Exception unused) {
        }
    }

    private PAGMediaView EW(final View view) {
        int i;
        if (view == null) {
            return null;
        }
        if (view.getParent() instanceof ViewGroup) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        du duVar = this.seu;
        if (duVar != null) {
            duVar.setClickListener(null);
            this.seu.setClickCreativeListener(null);
        }
        com.bytedance.sdk.openadsdk.core.NP.NP np = this.ypP;
        if (np != null && (np instanceof seu) && (view instanceof du)) {
            ((du) view).setClickListener((seu) np);
        }
        com.bytedance.sdk.openadsdk.core.NP.EW ew = this.YB;
        if (ew != null && (ew instanceof com.bytedance.sdk.openadsdk.core.seu.dZO) && (view instanceof du)) {
            ((du) view).setClickCreativeListener((com.bytedance.sdk.openadsdk.core.seu.dZO) ew);
        }
        PAGMediaView pAGMediaView = new PAGMediaView(this.NP) { // from class: com.bytedance.sdk.openadsdk.EW.NP.EW.3
            private void EW(boolean z) {
                int i2;
                Integer num = this.EW;
                if (num != null) {
                    com.bytedance.sdk.openadsdk.rHn.EW.NP EW = com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(num);
                    if (z) {
                        i2 = 4;
                    } else {
                        i2 = 8;
                    }
                    com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(EW, i2);
                }
            }

            @Override // android.view.ViewGroup, android.view.View
            public void onAttachedToWindow() {
                super.onAttachedToWindow();
                com.bytedance.sdk.openadsdk.utils.lc.EW(this, EW.this.EW);
            }

            @Override // android.view.View
            public void onWindowFocusChanged(boolean z) {
                super.onWindowFocusChanged(z);
                if (!(view instanceof du)) {
                    EW(z);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
            public void setVideoAdListener(PAGVideoAdListener pAGVideoAdListener) {
                super.setVideoAdListener(pAGVideoAdListener);
                EW.this.EW(pAGVideoAdListener);
            }
        };
        int i2 = -1;
        pAGMediaView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            i2 = layoutParams.width;
            i = layoutParams.height;
        } else {
            i = -1;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i2, i);
        layoutParams2.gravity = 17;
        pAGMediaView.addView(view, layoutParams2);
        if (view instanceof du) {
            this.seu = (du) view;
        }
        return pAGMediaView;
    }

    public void EW(PAGVideoAdListener pAGVideoAdListener) {
        com.bytedance.sdk.openadsdk.EW.NP.EW.lc lcVar;
        if (this.EW.Ps() == 2 && UtC.oA(this.EW) && (lcVar = this.oIF) != null && (lcVar instanceof com.bytedance.sdk.openadsdk.EW.NP.EW.NP)) {
            com.bytedance.sdk.openadsdk.core.seu.UtC utC = (com.bytedance.sdk.openadsdk.core.seu.UtC) lcVar.Zd();
            if (utC != null) {
                utC.setVideoAdListener(NP(pAGVideoAdListener));
                return;
            }
            return;
        }
        NP np = this.bTk;
        if (np != null) {
            np.EW(NP(pAGVideoAdListener));
        }
    }

    public void EW(com.bytedance.sdk.openadsdk.core.dms.bTk btk) {
        this.Wd = new WeakReference<>(btk);
    }
}
