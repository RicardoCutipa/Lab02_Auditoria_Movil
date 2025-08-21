package com.bytedance.sdk.openadsdk.activity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.du;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.Zd.YB;
import com.bytedance.sdk.openadsdk.common.Jjt;
import com.bytedance.sdk.openadsdk.common.Mw;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.Wd;
import com.bytedance.sdk.openadsdk.common.ypP;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.Wd;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.oA.dZO;
import com.bytedance.sdk.openadsdk.core.oA.oIF;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.bytedance.sdk.openadsdk.utils.dms;
import com.bytedance.sdk.openadsdk.utils.jio;
import java.util.concurrent.atomic.AtomicBoolean;
import o.ui9;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class TTVideoLandingPageLink2Activity extends TTVideoLandingPageActivity implements com.bytedance.sdk.openadsdk.AJB.Zd {
    private View FEW;
    private View Jd;
    private long OfG;
    private Mw QK;
    TTAdDislikeToast XDO;
    private com.bytedance.sdk.openadsdk.common.Zd XN;
    private PAGLogoView XS;
    private TextView eUA;
    private ypP eZ;
    private LinearLayout gJT;
    private boolean ltG;
    Jjt oKp;
    private TextView ob;
    private boolean sq;
    private com.bytedance.sdk.openadsdk.core.widget.EW.oA yh;
    private boolean AVU = false;
    final AtomicBoolean vx = new AtomicBoolean(false);
    final AtomicBoolean Zw = new AtomicBoolean(false);

    private void Mw() {
        try {
            if (this.oKp == null) {
                Jjt jjt = new Jjt(this.oA, this.Mw);
                this.oKp = jjt;
                jjt.setDislikeSource("landing_page");
                this.oKp.setCallback(new Jjt.EW() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.6
                    @Override // com.bytedance.sdk.openadsdk.common.Jjt.EW
                    public void EW(View view) {
                        TTVideoLandingPageLink2Activity.this.vx.set(true);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.Jjt.EW
                    public void NP(View view) {
                        TTVideoLandingPageLink2Activity.this.vx.set(false);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.Jjt.EW
                    public void EW(FilterWord filterWord) {
                        if (TTVideoLandingPageLink2Activity.this.Zw.get() || filterWord == null || filterWord.hasSecondOptions()) {
                            return;
                        }
                        TTVideoLandingPageLink2Activity.this.Zw.set(true);
                        TTVideoLandingPageLink2Activity.this.PS();
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) findViewById(16908290);
            frameLayout.addView(this.oKp);
            if (this.XDO == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this.oA);
                this.XDO = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("initDislike error", "TTVideoLandingPageLink2Activity", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void PS() {
        TTAdDislikeToast tTAdDislikeToast;
        if (!isFinishing() && (tTAdDislikeToast = this.XDO) != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ypP ypp = this.eZ;
        if (ypp != null) {
            ypp.EW();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        UtC utC;
        com.bytedance.sdk.component.seu.Zd zd;
        long j;
        super.onCreate(bundle);
        if (Wd.oA() && (utC = this.Mw) != null && (zd = this.EW) != null) {
            com.bytedance.sdk.openadsdk.common.Zd EW = WDI.EW(utC, zd, this.oA, this.DF);
            this.XN = EW;
            if (EW != null) {
                EW.EW("landingpage_split_screen");
            }
            this.sq = PS.Zd().phC();
            if (this.EW.getWebView() != null && Build.VERSION.SDK_INT >= 23) {
                this.EW.getWebView().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.1
                    @Override // android.view.View.OnScrollChangeListener
                    public void onScrollChange(View view, int i, int i2, int i3, int i4) {
                        YB yb = TTVideoLandingPageLink2Activity.this.uZU;
                        if (yb != null) {
                            yb.NP(i2);
                        }
                    }
                });
            }
            com.bytedance.sdk.openadsdk.core.widget.EW.oA oAVar = new com.bytedance.sdk.openadsdk.core.widget.EW.oA(this.oA, this.AJB, this.dZO, this.XN, this.uZU, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.7
                @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    try {
                        if (TTVideoLandingPageLink2Activity.this.FEW != null && !TTVideoLandingPageLink2Activity.this.ltG) {
                            TTVideoLandingPageLink2Activity.this.FEW.setVisibility(8);
                        }
                        if (TTVideoLandingPageLink2Activity.this.gJT != null) {
                            TTVideoLandingPageLink2Activity.this.gJT.setVisibility(0);
                        }
                        TTVideoLandingPageLink2Activity.this.AVU = true;
                        TTVideoLandingPageLink2Activity.this.Wd();
                        TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity = TTVideoLandingPageLink2Activity.this;
                        com.bytedance.sdk.openadsdk.Zd.lc.EW(tTVideoLandingPageLink2Activity.Mw, tTVideoLandingPageLink2Activity.DF, System.currentTimeMillis() - TTVideoLandingPageLink2Activity.this.OfG, true);
                    } catch (Throwable unused) {
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
                public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                    super.onPageStarted(webView, str, bitmap);
                    TTVideoLandingPageLink2Activity.this.OfG = System.currentTimeMillis();
                }
            };
            this.yh = oAVar;
            oAVar.EW(this.Mw);
            this.EW.setWebViewClient(this.yh);
            this.EW.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.EW.Zd(this.AJB, this.uZU, this.XN) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.8
                @Override // com.bytedance.sdk.openadsdk.core.widget.EW.Zd, android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i) {
                    super.onProgressChanged(webView, i);
                    if (TTVideoLandingPageLink2Activity.this.sq && TTVideoLandingPageLink2Activity.this.QK != null && i == 100) {
                        TTVideoLandingPageLink2Activity.this.QK.EW(webView, TTVideoLandingPageLink2Activity.this.ktR);
                    }
                    if (TTVideoLandingPageLink2Activity.this.eZ != null) {
                        TTVideoLandingPageLink2Activity.this.eZ.EW(i);
                    }
                }
            });
            TextView textView = (TextView) findViewById(dms.oPi);
            if (textView != null && this.Mw.seu() != null) {
                textView.setText(this.Mw.seu().oA());
            }
            UtC utC2 = this.Mw;
            if (utC2 != null && utC2.seu() != null) {
                j = this.Mw.seu().EW() * 1000;
            } else {
                j = 10000;
            }
            Wd.lc().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.9
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        TTVideoLandingPageLink2Activity.this.ltG = true;
                        if (TTVideoLandingPageLink2Activity.this.eZ != null) {
                            TTVideoLandingPageLink2Activity.this.eZ.NP();
                        }
                        TTVideoLandingPageLink2Activity.this.Jd.setVisibility(0);
                        if (TTVideoLandingPageLink2Activity.this.XS != null) {
                            TTVideoLandingPageLink2Activity.this.XS.setVisibility(0);
                        }
                        if (!TTVideoLandingPageLink2Activity.this.AVU) {
                            TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity = TTVideoLandingPageLink2Activity.this;
                            com.bytedance.sdk.openadsdk.Zd.lc.EW(tTVideoLandingPageLink2Activity.Mw, tTVideoLandingPageLink2Activity.DF, System.currentTimeMillis() - TTVideoLandingPageLink2Activity.this.OfG, false);
                        }
                    } catch (Exception unused) {
                    }
                }
            }, j);
            return;
        }
        finish();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity, android.app.Activity
    public void onDestroy() {
        Wd();
        if (!this.ltG && this.uZU != null && this.EW != null && this.eZ.getVisibility() == 8) {
            this.uZU.EW(this.EW);
        }
        super.onDestroy();
    }

    private void Jjt() {
        TTAdDislikeToast tTAdDislikeToast = this.XDO;
        if (tTAdDislikeToast == null) {
            return;
        }
        tTAdDislikeToast.show(TTAdDislikeToast.getDislikeTip());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wd() {
        ypP ypp = this.eZ;
        if (ypp != null) {
            ypp.NP();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dms() {
        com.bytedance.sdk.openadsdk.Zd.lc.EW(this.Mw, "landingpage_split_screen", "click_video", (JSONObject) null);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    @SuppressLint({"ClickableViewAccessibility"})
    public void Zd() {
        if (oA()) {
            super.Zd();
            com.bytedance.sdk.openadsdk.core.Wd.NP.bTk btk = this.Wd;
            if (btk != null) {
                if (btk.getNativeVideoController() != null) {
                    this.Wd.getNativeVideoController().EW(false);
                    ((com.bytedance.sdk.openadsdk.core.Wd.NP.lc) this.Wd.getNativeVideoController()).oIF(false);
                    this.ypP.setClickable(true);
                    this.ypP.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.3
                        @Override // android.view.View.OnTouchListener
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            if (motionEvent.getAction() == 0) {
                                TTVideoLandingPageLink2Activity.this.dms();
                                return false;
                            }
                            return false;
                        }
                    });
                }
                this.Wd.getNativeVideoController().EW(new ui9.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.4
                    @Override // o.ui9.a
                    public void EW() {
                    }

                    @Override // o.ui9.a
                    public void NP(long j, int i) {
                    }

                    @Override // o.ui9.a
                    public void EW(long j, int i) {
                    }

                    @Override // o.ui9.a
                    public void EW(long j, long j2) {
                        if (TTVideoLandingPageLink2Activity.this.ob != null) {
                            int max = (int) Math.max(0L, (j2 - j) / 1000);
                            TTVideoLandingPageLink2Activity.this.ob.setText(String.valueOf(max));
                            if (max <= 0) {
                                TTVideoLandingPageLink2Activity.this.ob.setVisibility(8);
                            }
                        }
                    }
                });
                return;
            }
            return;
        }
        try {
            ImageView imageView = new ImageView(this);
            imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            com.bytedance.sdk.openadsdk.PS.lc.EW().EW(this.Mw.FEW().get(0), imageView, this.Mw);
            this.ypP.setVisibility(0);
            this.ypP.removeAllViews();
            this.ypP.addView(imageView);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    com.bytedance.sdk.openadsdk.Zd.lc.NP(TTVideoLandingPageLink2Activity.this.Mw, "landingpage_split_screen");
                }
            });
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    @SuppressLint({"ClickableViewAccessibility"})
    public void lc() {
        super.lc();
        TextView textView = (TextView) findViewById(520093713);
        if (textView != null) {
            textView.setText(du.EW(PS.EW(), "tt_reward_feedback"));
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.12
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTVideoLandingPageLink2Activity.this.ypP();
                }
            });
        }
        this.ob = (TextView) findViewById(520093714);
        this.eZ = (ypP) findViewById(dms.XDO);
        this.FEW = findViewById(dms.oKp);
        this.Jd = findViewById(dms.jio);
        TextView textView2 = (TextView) findViewById(dms.Zw);
        TextView textView3 = (TextView) findViewById(dms.eZ);
        com.bytedance.sdk.openadsdk.core.widget.PS ps = (com.bytedance.sdk.openadsdk.core.widget.PS) findViewById(dms.vx);
        this.eUA = (TextView) findViewById(dms.FEW);
        if (this.Mw.vx() != null && !TextUtils.isEmpty(this.Mw.vx().EW())) {
            com.bytedance.sdk.openadsdk.PS.lc.EW().EW(this.Mw.vx(), ps, this.Mw);
        }
        textView2.setText(this.Mw.pi());
        textView3.setText(this.Mw.AVU());
        findViewById(dms.Jd).setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.13
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity = TTVideoLandingPageLink2Activity.this;
                TTWebsiteActivity.EW(tTVideoLandingPageLink2Activity.oA, tTVideoLandingPageLink2Activity.Mw, tTVideoLandingPageLink2Activity.DF);
            }
        });
        com.bytedance.sdk.component.seu.Zd zd = this.EW;
        if (zd != null && zd.getWebView() != null) {
            WDI.EW(this.Mw, this.EW);
        }
        boolean phC = PS.Zd().phC();
        this.sq = phC;
        if (phC) {
            ((com.bytedance.sdk.openadsdk.common.Wd) findViewById(dms.ob)).setVisibility(0);
            LinearLayout linearLayout = (LinearLayout) findViewById(dms.Gx);
            this.gJT = linearLayout;
            linearLayout.setVisibility(8);
            this.QK = new Mw(this, this.gJT, this.EW, this.Mw, "landingpage_split_screen");
            if (this.EW.getWebView() != null) {
                this.EW.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.14
                    float EW = 0.0f;

                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        if (motionEvent.getAction() == 0) {
                            this.EW = motionEvent.getY();
                        }
                        YB yb = TTVideoLandingPageLink2Activity.this.uZU;
                        if (yb != null) {
                            yb.EW(motionEvent);
                        }
                        if (TTVideoLandingPageLink2Activity.this.XN != null) {
                            TTVideoLandingPageLink2Activity.this.XN.EW(motionEvent);
                        }
                        if (motionEvent.getAction() == 2) {
                            float y = motionEvent.getY();
                            float f = this.EW;
                            if (y - f > 8.0f) {
                                if (TTVideoLandingPageLink2Activity.this.QK != null) {
                                    TTVideoLandingPageLink2Activity.this.QK.EW();
                                }
                                return false;
                            } else if (y - f < -8.0f && TTVideoLandingPageLink2Activity.this.QK != null) {
                                TTVideoLandingPageLink2Activity.this.QK.NP();
                            }
                        }
                        return false;
                    }
                });
            }
        } else if (this.EW.getWebView() != null) {
            this.EW.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.2
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    YB yb = TTVideoLandingPageLink2Activity.this.uZU;
                    if (yb != null) {
                        yb.EW(motionEvent);
                    }
                    if (TTVideoLandingPageLink2Activity.this.XN != null) {
                        TTVideoLandingPageLink2Activity.this.XN.EW(motionEvent);
                        return false;
                    }
                    return false;
                }
            });
        }
        ypP ypp = this.eZ;
        if (ypp != null) {
            ypp.EW(this.Mw);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    public boolean oA() {
        int i = this.dms;
        return i == 5 || i == 15 || i == 50;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    @SuppressLint({"ClickableViewAccessibility"})
    public void seu() {
        super.seu();
        UtC utC = this.Mw;
        if (utC != null) {
            utC.bTk(true);
        }
        TextView textView = this.eUA;
        if (textView != null) {
            textView.setText(NP());
            this.eUA.setClickable(true);
            this.eUA.setOnClickListener(this.Yx);
            this.eUA.setOnTouchListener(this.Yx);
        }
    }

    public void ypP() {
        if (isFinishing()) {
            return;
        }
        if (this.Zw.get()) {
            Jjt();
            return;
        }
        if (this.oKp == null) {
            Mw();
        }
        Jjt jjt = this.oKp;
        if (jjt != null) {
            jjt.EW();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    public View EW() {
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar = new com.bytedance.sdk.openadsdk.core.oA.oA(this);
        if (Build.VERSION.SDK_INT >= 35) {
            oAVar.setFitsSystemWindows(true);
        }
        oAVar.setOrientation(1);
        oAVar.setBackgroundColor(-1);
        com.bytedance.sdk.openadsdk.core.oA.lc lcVar = new com.bytedance.sdk.openadsdk.core.oA.lc(this);
        oAVar.addView(lcVar, new LinearLayout.LayoutParams(-1, jio.lc(this, 220.0f)));
        View lcVar2 = new com.bytedance.sdk.openadsdk.core.oA.lc(this);
        lcVar2.setId(dms.Uo);
        lcVar.addView(lcVar2, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar2 = new com.bytedance.sdk.openadsdk.core.oA.oA(this);
        oAVar2.setOrientation(0);
        oAVar2.setPadding(0, jio.lc(this, 20.0f), 0, 0);
        lcVar.addView(oAVar2, new FrameLayout.LayoutParams(-1, -2));
        View view = new View(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, 0);
        layoutParams.weight = 1.0f;
        oAVar2.addView(view, layoutParams);
        com.bytedance.sdk.openadsdk.core.widget.Jjt jjt = new com.bytedance.sdk.openadsdk.core.widget.Jjt(this);
        jjt.setId(520093713);
        jjt.setGravity(17);
        jjt.setText(du.EW(this, "tt_reward_feedback"));
        jjt.setTextColor(-1);
        jjt.setTextSize(2, 14.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, jio.lc(this, 28.0f));
        int lc = jio.lc(this, 16.0f);
        layoutParams2.rightMargin = lc;
        layoutParams2.leftMargin = lc;
        oAVar2.addView(jjt, layoutParams2);
        com.bytedance.sdk.openadsdk.core.widget.Wd wd = new com.bytedance.sdk.openadsdk.core.widget.Wd(this);
        wd.setId(dms.vWG);
        wd.setPadding(jio.lc(this, 7.0f), jio.lc(this, 7.0f), jio.lc(this, 7.0f), jio.lc(this, 7.0f));
        wd.setImageResource(du.Zd(this, "tt_video_close_drawable"));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(jio.lc(this, 28.0f), jio.lc(this, 28.0f));
        layoutParams3.rightMargin = jio.lc(this, 12.0f);
        oAVar2.addView(wd, layoutParams3);
        oIF oif = new oIF(this);
        oif.setVisibility(8);
        oif.setId(dms.uZU);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = jio.lc(this, 10.0f);
        oAVar.addView(oif, layoutParams4);
        com.bytedance.sdk.openadsdk.core.widget.EW ew = new com.bytedance.sdk.openadsdk.core.widget.EW(this);
        ew.setId(dms.qcH);
        ew.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        ew.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(jio.lc(this, 44.0f), jio.lc(this, 44.0f));
        layoutParams5.addRule(9);
        layoutParams5.leftMargin = jio.lc(this, 5.0f);
        oif.addView(ew, layoutParams5);
        dZO dzo = new dZO(this);
        int i = dms.kso;
        dzo.setId(i);
        dzo.setBackground(com.bytedance.sdk.openadsdk.utils.dZO.EW(this, "tt_circle_solid_mian"));
        dzo.setGravity(17);
        dzo.setTextColor(-1);
        dzo.setTextSize(2, 19.0f);
        dzo.setTypeface(Typeface.DEFAULT_BOLD);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(jio.lc(this, 44.0f), jio.lc(this, 44.0f));
        layoutParams6.addRule(9);
        layoutParams6.leftMargin = jio.lc(this, 5.0f);
        oif.addView(dzo, layoutParams6);
        dZO dzo2 = new dZO(this);
        dzo2.setId(dms.pi);
        dzo2.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        dzo2.setEllipsize(truncateAt);
        dzo2.setTextColor(Color.parseColor("#e5000000"));
        dzo2.setTextSize(2, 12.0f);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(15);
        layoutParams7.leftMargin = jio.lc(this, 5.0f);
        layoutParams7.rightMargin = jio.lc(this, 80.0f);
        layoutParams7.addRule(1, i);
        oif.addView(dzo2, layoutParams7);
        dZO dzo3 = new dZO(this);
        dzo3.setId(dms.ktR);
        dzo3.setClickable(true);
        dzo3.setMaxLines(1);
        dzo3.setEllipsize(truncateAt);
        dzo3.setFocusable(true);
        dzo3.setGravity(17);
        dzo3.setText(du.EW(this, "tt_video_mobile_go_detail"));
        dzo3.setTextColor(-1);
        dzo3.setTextSize(2, 14.0f);
        dzo3.setPadding(jio.lc(this, 2.0f), jio.lc(this, 2.0f), jio.lc(this, 2.0f), jio.lc(this, 2.0f));
        dzo3.setBackground(com.bytedance.sdk.openadsdk.utils.dZO.EW(this, "tt_ad_cover_btn_begin_bg"));
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(jio.lc(this, 90.0f), jio.lc(this, 36.0f));
        layoutParams8.addRule(11);
        layoutParams8.addRule(15);
        layoutParams8.rightMargin = jio.lc(this, 5.0f);
        oif.addView(dzo3, layoutParams8);
        com.bytedance.sdk.openadsdk.core.oA.lc lcVar3 = new com.bytedance.sdk.openadsdk.core.oA.lc(this);
        oAVar.addView(lcVar3, new LinearLayout.LayoutParams(-1, -1));
        View zd = new com.bytedance.sdk.component.seu.Zd(this);
        zd.setId(dms.Yx);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams9.topMargin = jio.lc(this, 2.0f);
        lcVar3.addView(zd, layoutParams9);
        oIF oif2 = new oIF(this);
        oif2.setId(dms.oKp);
        oif2.setBackgroundColor(Color.parseColor("#F8F8F8"));
        lcVar3.addView(oif2, new FrameLayout.LayoutParams(-1, -1));
        View ypp = new ypP(this);
        ypp.setId(dms.XDO);
        oif2.addView(ypp, new RelativeLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar3 = new com.bytedance.sdk.openadsdk.core.oA.oA(this);
        oAVar3.setId(dms.jio);
        oAVar3.setOrientation(1);
        oAVar3.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams10.addRule(13);
        oif2.addView(oAVar3, layoutParams10);
        com.bytedance.sdk.openadsdk.core.widget.PS ps = new com.bytedance.sdk.openadsdk.core.widget.PS(this);
        ps.setId(dms.vx);
        LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(jio.lc(this, 80.0f), jio.lc(this, 80.0f));
        layoutParams11.gravity = 17;
        oAVar3.addView(ps, layoutParams11);
        dZO dzo4 = new dZO(this);
        dzo4.setId(dms.Zw);
        dzo4.setTextColor(Color.parseColor("#161823"));
        dzo4.setTextSize(0, jio.lc(this, 24.0f));
        LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams12.gravity = 17;
        layoutParams12.topMargin = jio.lc(this, 12.0f);
        oAVar3.addView(dzo4, layoutParams12);
        dZO dzo5 = new dZO(this);
        dzo5.setId(dms.eZ);
        dzo5.setTextColor(Color.parseColor("#80161823"));
        dzo5.setTextSize(0, jio.lc(this, 16.0f));
        dzo5.setTextAlignment(4);
        LinearLayout.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams13.gravity = 17;
        int lc2 = jio.lc(this, 60.0f);
        layoutParams13.rightMargin = lc2;
        layoutParams13.leftMargin = lc2;
        layoutParams13.topMargin = jio.lc(this, 8.0f);
        oAVar3.addView(dzo5, layoutParams13);
        dZO dzo6 = new dZO(this);
        dzo6.setId(dms.FEW);
        dzo6.setGravity(17);
        dzo6.setTextColor(-1);
        dzo6.setText(du.EW(this, "tt_video_mobile_go_detail"));
        dzo6.setBackground(com.bytedance.sdk.openadsdk.utils.dZO.EW(this, "tt_reward_video_download_btn_bg"));
        LinearLayout.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(jio.lc(this, 255.0f), jio.lc(this, 44.0f));
        layoutParams14.gravity = 17;
        layoutParams14.topMargin = jio.lc(this, 32.0f);
        oAVar3.addView(dzo6, layoutParams14);
        PAGLogoView pAGLogoView = new PAGLogoView(this);
        this.XS = pAGLogoView;
        pAGLogoView.setId(dms.Jd);
        this.XS.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams15 = new RelativeLayout.LayoutParams(-2, jio.lc(this, 14.0f));
        layoutParams15.addRule(12);
        layoutParams15.leftMargin = jio.lc(this, 18.0f);
        layoutParams15.bottomMargin = jio.lc(this, 61.0f);
        oif2.addView(this.XS, layoutParams15);
        View wd2 = new com.bytedance.sdk.openadsdk.common.Wd(this, new Wd.EW() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.10
            @Override // com.bytedance.sdk.openadsdk.common.Wd.EW
            public View EW(Context context) {
                return new com.bytedance.sdk.openadsdk.common.oIF(context);
            }
        });
        wd2.setId(dms.ltG);
        FrameLayout.LayoutParams layoutParams16 = new FrameLayout.LayoutParams(-1, jio.lc(this, 48.0f));
        layoutParams16.gravity = 81;
        lcVar3.addView(wd2, layoutParams16);
        View wd3 = new com.bytedance.sdk.openadsdk.common.Wd(this, new Wd.EW() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.11
            @Override // com.bytedance.sdk.openadsdk.common.Wd.EW
            public View EW(Context context) {
                return new com.bytedance.sdk.openadsdk.common.dZO(context);
            }
        });
        wd3.setId(dms.ob);
        FrameLayout.LayoutParams layoutParams17 = new FrameLayout.LayoutParams(-1, jio.lc(this, 44.0f));
        layoutParams17.gravity = 80;
        lcVar3.addView(wd3, layoutParams17);
        return oAVar;
    }
}
