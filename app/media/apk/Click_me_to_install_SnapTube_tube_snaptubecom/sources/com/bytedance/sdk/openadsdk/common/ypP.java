package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.du;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.bytedance.sdk.openadsdk.utils.XiW;
import com.bytedance.sdk.openadsdk.utils.jio;
import o.c02;
/* loaded from: classes.dex */
public class ypP extends com.bytedance.sdk.openadsdk.core.oA.lc {
    protected YB EW;
    protected boolean NP;
    private long Zd;
    private Runnable bTk;
    private int dZO;
    private int lc;
    private Runnable oA;
    private com.bytedance.sdk.openadsdk.core.oA.Zd oIF;

    public ypP(@NonNull Context context) {
        super(context);
        this.Zd = 10L;
        this.NP = true;
        this.dZO = 1;
        lc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(int i) {
        YB yb = this.EW;
        if (yb != null) {
            yb.EW(i);
        }
        if (i == 100 && this.NP) {
            NP();
        }
    }

    private void lc() {
        setBackgroundColor(Color.parseColor("#2E2E2E"));
        setVisibility(8);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        lc(configuration.orientation);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.oA;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.oA = null;
        }
    }

    private void lc(int i) {
        if (this.dZO != i) {
            this.dZO = i;
            com.bytedance.sdk.openadsdk.core.oA.Zd zd = this.oIF;
            if (zd != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) zd.getLayoutParams();
                if (this.dZO == 1) {
                    marginLayoutParams.width = jio.lc(getContext(), 64.0f);
                    marginLayoutParams.height = jio.lc(getContext(), 24.0f);
                    marginLayoutParams.bottomMargin = jio.lc(getContext(), 60.0f);
                } else {
                    marginLayoutParams.width = jio.lc(getContext(), 41.0f);
                    marginLayoutParams.height = jio.lc(getContext(), 15.0f);
                    marginLayoutParams.bottomMargin = jio.lc(getContext(), 24.0f);
                }
                this.oIF.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public void EW(final com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        com.bytedance.sdk.openadsdk.core.model.PS seu;
        if (utC != null && (seu = utC.seu()) != null) {
            this.Zd = seu.EW();
        }
        YB yb = new YB(getContext());
        this.EW = yb;
        View EW = yb.EW();
        if (EW.getParent() instanceof ViewGroup) {
            ((ViewGroup) EW.getParent()).removeView(EW);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        EW.setLayoutParams(layoutParams);
        if (utC != null) {
            boolean oKp = utC.oKp();
            com.bytedance.sdk.openadsdk.core.widget.PS NP = this.EW.NP();
            if (NP != null) {
                if (oKp) {
                    NP.setVisibility(8);
                } else {
                    com.bytedance.sdk.openadsdk.core.model.Jjt vx = (utC.vx() == null || TextUtils.isEmpty(utC.vx().EW())) ? null : utC.vx();
                    if (vx != null && !TextUtils.isEmpty(vx.EW())) {
                        try {
                            com.bytedance.sdk.openadsdk.seu.Zd.EW(vx).EW(new com.bytedance.sdk.openadsdk.seu.NP(utC, vx.EW(), new XiW(NP)));
                        } catch (Throwable unused) {
                        }
                    }
                    NP.setVisibility(8);
                }
            }
            com.bytedance.sdk.openadsdk.core.oA.dZO lc = this.EW.lc();
            if (lc != null) {
                if (oKp) {
                    lc.setText("Loading");
                } else if (!TextUtils.isEmpty(utC.OfG())) {
                    lc.setText(utC.OfG());
                } else {
                    lc.setVisibility(8);
                }
            }
        }
        addView(EW);
        com.bytedance.sdk.openadsdk.core.oA.Zd zd = new com.bytedance.sdk.openadsdk.core.oA.Zd(getContext());
        this.oIF = zd;
        zd.setImageDrawable(du.lc(getContext(), "tt_ad_logo_big"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(jio.lc(getContext(), 64.0f), jio.lc(getContext(), 24.0f));
        layoutParams2.bottomMargin = jio.lc(getContext(), 60.0f);
        layoutParams2.gravity = 81;
        this.oIF.setLayoutParams(layoutParams2);
        addView(this.oIF);
        this.oIF.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.ypP.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Context context = ypP.this.getContext();
                com.bytedance.sdk.openadsdk.core.model.UtC utC2 = utC;
                TTWebsiteActivity.EW(context, utC2, WDI.EW(utC2));
            }
        });
        lc(getResources().getConfiguration().orientation);
    }

    public void NP() {
        this.lc = 0;
        YB yb = this.EW;
        if (yb != null) {
            removeView(yb.EW);
            this.EW.Zd();
        }
        setVisibility(8);
        this.EW = null;
        Runnable runnable = this.oA;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        Runnable runnable2 = this.bTk;
        if (runnable2 != null) {
            removeCallbacks(runnable2);
        }
        this.bTk = null;
        this.oA = null;
    }

    public void EW() {
        post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.ypP.2
            @Override // java.lang.Runnable
            public void run() {
                ypP ypp = ypP.this;
                if (ypp.EW != null) {
                    ypp.setVisibility(0);
                }
            }
        });
        if (this.oA == null) {
            this.oA = new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.ypP.3
                @Override // java.lang.Runnable
                public void run() {
                    ypP.this.NP();
                }
            };
        }
        postDelayed(this.oA, this.Zd * 1000);
    }

    public void EW(int i) {
        if (i == 100 || Math.abs(i - this.lc) >= 7) {
            this.lc = i;
            if (c02.w()) {
                NP(this.lc);
                return;
            }
            if (this.bTk == null) {
                this.bTk = new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.ypP.4
                    @Override // java.lang.Runnable
                    public void run() {
                        ypP ypp = ypP.this;
                        ypp.NP(ypp.lc);
                    }
                };
            }
            post(this.bTk);
        }
    }
}
