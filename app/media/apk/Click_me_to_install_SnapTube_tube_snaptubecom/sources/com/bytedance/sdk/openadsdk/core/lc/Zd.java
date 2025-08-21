package com.bytedance.sdk.openadsdk.core.lc;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.dZO.dZO;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.core.NP.NP;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.oIF;
import com.bytedance.sdk.openadsdk.core.seu.du;
import com.bytedance.sdk.openadsdk.core.seu.seu;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.MsH;
import com.bytedance.sdk.openadsdk.utils.Uo;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.bytedance.sdk.openadsdk.utils.jio;
import com.bytedance.sdk.openadsdk.utils.rHn;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Zd extends PAGBannerAd {
    protected lc EW;
    private boolean Mw;
    protected final Context NP;
    private du Wd;
    private boolean YB;
    protected AdSlot Zd;
    private PAGBannerAdWrapperListener dZO;
    protected UtC lc;
    TTDislikeDialogAbstract oA;
    private final boolean oIF;
    private com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk seu;
    private boolean ypP;
    private final Queue<Long> AJB = new LinkedList();
    private String dms = "banner_ad";
    private final AtomicBoolean Jjt = new AtomicBoolean(false);
    protected final View.OnAttachStateChangeListener bTk = new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.lc.Zd.1
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            if (!Zd.this.Mw) {
                Zd zd = Zd.this;
                zd.EW(zd.EW.getCurView(), Zd.this.lc);
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            Zd.this.EW.lc();
        }
    };

    /* loaded from: classes.dex */
    public interface EW {
        void EW();
    }

    /* loaded from: classes.dex */
    public static class NP extends dZO {
        boolean EW;
        UtC NP;
        WeakReference<Zd> lc;

        public NP(boolean z, UtC utC, Zd zd) {
            super("ReportWindowFocusChangedAdShow");
            this.EW = z;
            this.NP = utC;
            this.lc = new WeakReference<>(zd);
        }

        @Override // java.lang.Runnable
        public void run() {
            WeakReference<Zd> weakReference = this.lc;
            if (weakReference != null && weakReference.get() != null) {
                this.lc.get().NP(this.EW, this.NP);
            }
        }
    }

    public Zd(Context context, UtC utC, AdSlot adSlot) {
        this.NP = context;
        this.lc = utC;
        this.Zd = adSlot;
        EW(context, utC, adSlot);
        this.oIF = false;
        this.Mw = false;
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void destroy() {
        lc lcVar = this.EW;
        if (lcVar != null) {
            try {
                lcVar.lc();
                this.EW.removeOnAttachStateChangeListener(this.bTk);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public View getBannerView() {
        com.bytedance.sdk.openadsdk.utils.NP.EW(this.lc);
        IPMiBroadcastReceiver.EW(this.NP, this.lc);
        return this.EW;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        UtC utC = this.lc;
        if (utC != null && utC.Fs() != null) {
            try {
                return this.lc.Fs().get(str);
            } catch (Throwable th) {
                ypP.EW("PAGBannerAdImpl", th.getMessage());
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        UtC utC = this.lc;
        if (utC != null) {
            return utC.Fs();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public PAGRevenueInfo getPAGRevenueInfo() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public boolean isReady() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
        if (!this.ypP) {
            MsH.EW(this.lc, d, str, str2);
            this.ypP = true;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void setAdInteractionCallback(PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback) {
        oA oAVar = new oA(pAGBannerAdInteractionCallback);
        this.dZO = oAVar;
        this.EW.setExpressInteractionListener(oAVar);
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void setAdInteractionListener(PAGBannerAdInteractionListener pAGBannerAdInteractionListener) {
        oA oAVar = new oA(pAGBannerAdInteractionListener);
        this.dZO = oAVar;
        this.EW.setExpressInteractionListener(oAVar);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
        if (!this.YB) {
            MsH.EW(this.lc, d);
            this.YB = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lc() {
        NP();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(boolean z, UtC utC) {
        Long poll;
        try {
            if (z) {
                this.AJB.offer(Long.valueOf(System.currentTimeMillis()));
            } else if (this.AJB.size() <= 0 || this.Wd == null || (poll = this.AJB.poll()) == null) {
            } else {
                com.bytedance.sdk.openadsdk.Zd.lc.EW(String.valueOf(System.currentTimeMillis() - poll.longValue()), utC, this.dms, this.Wd.getAdShowTime());
            }
        } catch (Exception e) {
            ypP.EW("PAGBannerAdImpl", e.getMessage());
        }
    }

    public void EW(Context context, UtC utC, AdSlot adSlot) {
        lc lcVar = new lc(context, utC, adSlot);
        this.EW = lcVar;
        lcVar.addOnAttachStateChangeListener(this.bTk);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void EW(@NonNull final du duVar, @NonNull final UtC utC) {
        final com.bytedance.sdk.openadsdk.core.oIF oif;
        if (duVar == null || utC == null) {
            return;
        }
        this.lc = utC;
        this.seu = EW(utC);
        this.Wd = duVar;
        final String EW2 = rHn.EW();
        final EW EW3 = EW();
        duVar.setClosedListenerKey(EW2);
        duVar.setBannerClickClosedListener(EW3);
        duVar.setBackupListener(new com.bytedance.sdk.component.adexpress.NP.lc() { // from class: com.bytedance.sdk.openadsdk.core.lc.Zd.2
            @Override // com.bytedance.sdk.component.adexpress.NP.lc
            public boolean EW(ViewGroup viewGroup, int i) {
                try {
                    duVar.ypP();
                    if (Zd.this.lc.ZdT()) {
                        oIF oif2 = new oIF(duVar.getContext());
                        oif2.setClosedListenerKey(EW2);
                        Zd zd = Zd.this;
                        oif2.EW(zd.lc, duVar, zd.seu);
                        oif2.setDislikeOuter(Zd.this.oA);
                        oif2.setAdInteractionListener(Zd.this.dZO);
                        duVar.setVastVideoHelper(oif2);
                        return true;
                    }
                    com.bytedance.sdk.openadsdk.core.lc.EW ew = new com.bytedance.sdk.openadsdk.core.lc.EW(duVar.getContext());
                    ew.setClosedListenerKey(EW2);
                    Zd zd2 = Zd.this;
                    ew.EW(zd2.lc, duVar, zd2.seu);
                    ew.setDislikeOuter(Zd.this.oA);
                    ew.setAdInteractionListener(Zd.this.dZO);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
        });
        if (!this.oIF) {
            com.bytedance.sdk.openadsdk.core.oIF EW4 = EW(duVar);
            if (EW4 == null) {
                EW4 = new com.bytedance.sdk.openadsdk.core.oIF(this.NP, duVar);
                duVar.addView(EW4);
            }
            oif = EW4;
            oif.setCallback(new oIF.EW() { // from class: com.bytedance.sdk.openadsdk.core.lc.Zd.3
                @Override // com.bytedance.sdk.openadsdk.core.oIF.EW
                public void EW(boolean z) {
                    Zd.this.EW(z, utC);
                }

                @Override // com.bytedance.sdk.openadsdk.core.oIF.EW
                public void NP() {
                    Zd.this.EW(oif, false, utC);
                }

                @Override // com.bytedance.sdk.openadsdk.core.oIF.EW
                public void EW() {
                    Zd.this.lc();
                }

                @Override // com.bytedance.sdk.openadsdk.core.oIF.EW
                public void EW(View view) {
                    if (Zd.this.Jjt.compareAndSet(false, true)) {
                        Zd.this.EW(view, duVar, utC, EW2, EW3);
                    }
                }
            });
        } else {
            Uo.EW(duVar, true, 1, new Uo.NP() { // from class: com.bytedance.sdk.openadsdk.core.lc.Zd.4
                @Override // com.bytedance.sdk.openadsdk.utils.Uo.NP
                public void EW(boolean z) {
                    Zd.this.EW(z, utC);
                }

                @Override // com.bytedance.sdk.openadsdk.utils.Uo.NP
                public void NP() {
                    Zd.this.EW((com.bytedance.sdk.openadsdk.core.oIF) null, true, utC);
                }

                @Override // com.bytedance.sdk.openadsdk.utils.Uo.NP
                public void EW() {
                    Zd.this.lc();
                }

                @Override // com.bytedance.sdk.openadsdk.utils.Uo.NP
                public void EW(View view, boolean z) {
                    if (z && Zd.this.Jjt.compareAndSet(false, true)) {
                        Zd.this.EW(view, duVar, utC, EW2, EW3);
                    }
                }
            }, null);
            oif = null;
        }
        Context EW5 = com.bytedance.sdk.component.utils.NP.EW(duVar);
        if (EW5 == null) {
            EW5 = this.NP;
        }
        seu seuVar = new seu(EW5, utC, this.dms, 2);
        seuVar.EW(duVar);
        seuVar.EW(this);
        seuVar.EW(this.seu);
        seuVar.EW(new NP.EW() { // from class: com.bytedance.sdk.openadsdk.core.lc.Zd.5
            @Override // com.bytedance.sdk.openadsdk.core.NP.NP.EW
            public void EW(View view, int i) {
                if (Zd.this.dZO != null) {
                    Zd.this.dZO.onAdClicked();
                }
            }
        });
        duVar.setClickListener(seuVar);
        com.bytedance.sdk.openadsdk.core.seu.dZO dzo = new com.bytedance.sdk.openadsdk.core.seu.dZO(this.NP, utC, this.dms, 2);
        dzo.EW((View) duVar);
        dzo.EW(this);
        dzo.EW(new NP.EW() { // from class: com.bytedance.sdk.openadsdk.core.lc.Zd.6
            @Override // com.bytedance.sdk.openadsdk.core.NP.NP.EW
            public void EW(View view, int i) {
                if (Zd.this.dZO != null) {
                    Zd.this.dZO.onAdClicked();
                }
            }
        });
        du duVar2 = this.Wd;
        if (duVar2 instanceof com.bytedance.sdk.openadsdk.core.seu.UtC) {
            dzo.EW(((com.bytedance.sdk.openadsdk.core.seu.UtC) duVar2).getVideoController());
        }
        dzo.EW(this.seu);
        duVar.setClickCreativeListener(dzo);
        if (this.oIF) {
            return;
        }
        oif.setNeedCheckingShow(true);
    }

    private void NP(UtC utC) {
        Queue<Long> queue = this.AJB;
        if (queue == null || queue.size() <= 0 || utC == null) {
            return;
        }
        try {
            long longValue = this.AJB.poll().longValue();
            if (longValue <= 0 || this.Wd == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.Zd.lc.EW(String.valueOf(System.currentTimeMillis() - longValue), utC, this.dms, this.Wd.getAdShowTime());
        } catch (Exception e) {
            ypP.EW("PAGBannerAdImpl", e.getMessage());
        }
    }

    public void NP() {
        this.lc.EW(SystemClock.elapsedRealtime());
        this.EW.NP();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(boolean z, UtC utC) {
        if (z && this.lc.bG() && !this.lc.Fm()) {
            this.lc.oIF(true);
            UtC utC2 = this.lc;
            com.bytedance.sdk.openadsdk.Zd.lc.EW(utC2, this.dms, utC2.GQq());
        }
        MP.NP(new NP(z, utC, this), 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(com.bytedance.sdk.openadsdk.core.oIF oif, boolean z, UtC utC) {
        NP(utC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(View view, du duVar, UtC utC, String str, EW ew) {
        com.bytedance.sdk.openadsdk.core.seu.NP().EW(str, ew);
        Queue<Long> queue = this.AJB;
        if (queue != null) {
            queue.offer(Long.valueOf(System.currentTimeMillis()));
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (duVar != null) {
                jSONObject.put("dynamic_show_type", duVar.getDynamicShowType());
                duVar.EW(jSONObject, utC);
            }
            if (view != null) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("width", view.getWidth());
                    jSONObject2.put("height", view.getHeight());
                    jSONObject2.put("alpha", view.getAlpha());
                } catch (Throwable unused) {
                }
                jSONObject.put("root_view", jSONObject2.toString());
            }
            com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, this.dms, jSONObject);
        } catch (JSONException unused2) {
            ypP.EW("PAGBannerAdImpl", "onShowFun json error");
        }
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.dZO;
        if (pAGBannerAdWrapperListener != null) {
            pAGBannerAdWrapperListener.onAdShow(view, utC.ktR());
        }
        if (utC.ds()) {
            WDI.EW(utC, view);
        }
        lc lcVar = this.EW;
        if (lcVar == null || lcVar.getCurView() == null) {
            return;
        }
        this.EW.getCurView().AJB();
        this.EW.getCurView().dZO();
    }

    private com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk EW(UtC utC) {
        if (utC.ktR() == 4) {
            return com.bytedance.sdk.openadsdk.UtC.EW.EW.oIF.EW(this.NP, utC, this.dms);
        }
        return null;
    }

    private com.bytedance.sdk.openadsdk.core.oIF EW(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return null;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            try {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof com.bytedance.sdk.openadsdk.core.oIF) {
                    return (com.bytedance.sdk.openadsdk.core.oIF) childAt;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public EW EW() {
        return new EW() { // from class: com.bytedance.sdk.openadsdk.core.lc.Zd.7
            @Override // com.bytedance.sdk.openadsdk.core.lc.Zd.EW
            public void EW() {
                int width = Zd.this.Wd.getWidth();
                int height = Zd.this.Wd.getHeight();
                View EW2 = EW(((double) height) >= Math.floor((((double) width) * 450.0d) / 600.0d));
                Zd.this.Wd.Wd();
                Zd.this.Wd.removeAllViews();
                Zd.this.Wd.addView(EW2, new ViewGroup.LayoutParams(width, height));
                Zd.this.Wd.setClickCreativeListener(null);
                Zd.this.Wd.setClickListener(null);
                if (Zd.this.dZO != null) {
                    Zd.this.dZO.onAdDismissed();
                }
                Zd.this.Mw = true;
            }

            private View EW(boolean z) {
                com.bytedance.sdk.openadsdk.core.oA.lc lcVar = new com.bytedance.sdk.openadsdk.core.oA.lc(Zd.this.NP);
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                lcVar.setBackgroundColor(-1);
                lcVar.setLayoutParams(layoutParams);
                View view = new View(Zd.this.NP);
                ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                view.setAlpha(0.3f);
                view.setBackgroundColor(Color.parseColor("#F3F7F8"));
                lcVar.addView(view, layoutParams2);
                com.bytedance.sdk.openadsdk.core.oA.lc lcVar2 = new com.bytedance.sdk.openadsdk.core.oA.lc(Zd.this.NP);
                ViewGroup.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
                if (z) {
                    lcVar2.setBackground(com.bytedance.sdk.component.utils.du.lc(Zd.this.NP, "tt_ad_closed_background_300_250"));
                } else {
                    lcVar2.setBackground(com.bytedance.sdk.component.utils.du.lc(Zd.this.NP, "tt_ad_closed_background_320_50"));
                }
                lcVar.addView(lcVar2, layoutParams3);
                com.bytedance.sdk.openadsdk.core.oA.Zd zd = new com.bytedance.sdk.openadsdk.core.oA.Zd(Zd.this.NP);
                zd.setId(520093739);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
                if (z) {
                    int lc = jio.lc(Zd.this.NP, 16.0f);
                    layoutParams4.width = jio.lc(Zd.this.NP, 77.0f);
                    layoutParams4.height = jio.lc(Zd.this.NP, 14.0f);
                    layoutParams4.leftMargin = lc;
                    layoutParams4.topMargin = lc;
                } else {
                    int lc2 = jio.lc(Zd.this.NP, 8.0f);
                    layoutParams4.width = jio.lc(Zd.this.NP, 45.0f);
                    layoutParams4.height = jio.lc(Zd.this.NP, 8.18f);
                    layoutParams4.leftMargin = lc2;
                    layoutParams4.topMargin = lc2;
                }
                zd.setImageResource(com.bytedance.sdk.component.utils.du.Zd(Zd.this.NP, "tt_ad_closed_logo_red"));
                lcVar2.addView(zd, layoutParams4);
                com.bytedance.sdk.openadsdk.core.oA.dZO dzo = new com.bytedance.sdk.openadsdk.core.oA.dZO(Zd.this.NP);
                FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams5.gravity = 17;
                dzo.setAlpha(0.5f);
                dzo.setLines(1);
                dzo.setText(com.bytedance.sdk.component.utils.du.EW(Zd.this.NP, "tt_ad_is_closed"));
                if (z) {
                    dzo.setTextSize(18.0f);
                } else {
                    dzo.setTextSize(12.0f);
                }
                lcVar2.addView(dzo, layoutParams5);
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.lc.Zd.7.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Zd zd2 = Zd.this;
                        TTWebsiteActivity.EW(zd2.NP, zd2.lc, zd2.dms);
                    }
                };
                zd.setOnClickListener(onClickListener);
                dzo.setOnClickListener(onClickListener);
                return lcVar;
            }
        };
    }
}
