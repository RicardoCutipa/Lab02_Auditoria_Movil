package com.bytedance.sdk.openadsdk.activity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.utils.du;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.Zd.AJB;
import com.bytedance.sdk.openadsdk.Zd.YB;
import com.bytedance.sdk.openadsdk.Zd.lc;
import com.bytedance.sdk.openadsdk.common.Jjt;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.Wd;
import com.bytedance.sdk.openadsdk.common.oIF;
import com.bytedance.sdk.openadsdk.common.ypP;
import com.bytedance.sdk.openadsdk.core.DF;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.XiW;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.widget.EW.bTk;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.Mw;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.bytedance.sdk.openadsdk.utils.bTk;
import com.bytedance.sdk.openadsdk.utils.dZO;
import com.bytedance.sdk.openadsdk.utils.dms;
import com.bytedance.sdk.openadsdk.utils.jio;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class TTLandingPageActivity extends TTBaseActivity {
    private Context AJB;
    private boolean DF;
    YB EW;
    private String Jjt;
    private com.bytedance.sdk.openadsdk.utils.YB MP;
    private int MsH;
    private DF Mw;
    Jjt NP;
    private int PS;
    private int PVN;
    private String UtC;
    private com.bytedance.sdk.openadsdk.common.Zd WDI;
    private String Wd;
    private Wd YB;
    private com.bytedance.sdk.component.seu.Zd bTk;
    private ImageView dZO;
    private com.bytedance.sdk.openadsdk.core.oA.bTk dms;
    private UtC du;
    private ILoader fH;
    private com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk fg;
    private com.bytedance.sdk.openadsdk.core.widget.EW.oA jio;
    TTAdDislikeToast lc;
    private ypP nY;
    private String phC;
    private String rHn;
    private TextView seu;
    private bTk.EW xW;
    private Button ypP;
    private final AtomicBoolean Ps = new AtomicBoolean(true);
    private final AtomicInteger rkJ = new AtomicInteger(0);
    private final AtomicInteger XiW = new AtomicInteger(0);
    private final AtomicInteger KW = new AtomicInteger(0);
    final AtomicBoolean Zd = new AtomicBoolean(false);
    final AtomicBoolean oA = new AtomicBoolean(false);
    private String Uo = "ダウンロード";

    /* loaded from: classes.dex */
    public static class EW implements AJB {
        private final int EW;
        private final UtC NP;
        private final WeakReference<TTLandingPageActivity> Zd;
        private final String lc;

        public EW(int i, UtC utC, String str, TTLandingPageActivity tTLandingPageActivity) {
            this.EW = i;
            this.NP = utC;
            this.lc = str;
            this.Zd = new WeakReference<>(tTLandingPageActivity);
        }

        @Override // com.bytedance.sdk.openadsdk.Zd.AJB
        public void EW(int i) {
            TTLandingPageActivity tTLandingPageActivity = this.Zd.get();
            if (tTLandingPageActivity != null) {
                lc.EW.EW(this.EW, tTLandingPageActivity.XiW.get(), tTLandingPageActivity.KW.get(), tTLandingPageActivity.rkJ.get() - tTLandingPageActivity.KW.get(), this.NP, this.lc, i);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class NP implements View.OnScrollChangeListener {
        private final WeakReference<YB> EW;

        public NP(YB yb) {
            this.EW = new WeakReference<>(yb);
        }

        @Override // android.view.View.OnScrollChangeListener
        public void onScrollChange(View view, int i, int i2, int i3, int i4) {
            YB yb = this.EW.get();
            if (yb != null) {
                yb.NP(i2);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class lc implements View.OnTouchListener {
        private final WeakReference<YB> EW;
        private final WeakReference<com.bytedance.sdk.openadsdk.common.Zd> NP;

        public lc(YB yb, com.bytedance.sdk.openadsdk.common.Zd zd) {
            this.EW = new WeakReference<>(yb);
            this.NP = new WeakReference<>(zd);
        }

        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View view, MotionEvent motionEvent) {
            YB yb = this.EW.get();
            if (yb != null) {
                yb.EW(motionEvent);
            }
            com.bytedance.sdk.openadsdk.common.Zd zd = this.NP.get();
            if (zd != null) {
                zd.EW(motionEvent);
                return false;
            }
            return false;
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (oIF() && !this.Ps.getAndSet(true)) {
            dZO();
            NP(0);
            return;
        }
        try {
            super.onBackPressed();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.LandingPageAct", "onBackPressed: ", th.getMessage());
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        try {
            super.onConfigurationChanged(configuration);
        } catch (Throwable unused) {
        }
        lc();
    }

    @Override // android.app.Activity
    @SuppressLint({"ClickableViewAccessibility"})
    public void onCreate(@Nullable Bundle bundle) {
        int i;
        EW(3);
        super.onCreate(bundle);
        if (!com.bytedance.sdk.openadsdk.core.Wd.oA()) {
            finish();
            return;
        }
        try {
            PS.NP(this);
        } catch (Throwable unused) {
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            setContentView(NP());
            Intent intent = getIntent();
            int intExtra = intent.getIntExtra("sdk_version", 1);
            this.Wd = intent.getStringExtra("adid");
            this.Jjt = intent.getStringExtra("log_extra");
            this.PS = intent.getIntExtra("source", -1);
            String stringExtra = intent.getStringExtra("url");
            this.phC = stringExtra;
            NP(4);
            String stringExtra2 = intent.getStringExtra("web_title");
            this.UtC = intent.getStringExtra("event_tag");
            this.rHn = intent.getStringExtra("gecko_id");
            if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                String stringExtra3 = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra3 != null) {
                    try {
                        this.du = com.bytedance.sdk.openadsdk.core.NP.EW(new JSONObject(stringExtra3));
                    } catch (Exception e) {
                        com.bytedance.sdk.component.utils.ypP.EW("TTAD.LandingPageAct", "TTLandingPageActivity - onCreate MultiGlobalInfo : ", e);
                    }
                }
            } else {
                this.du = XiW.EW().NP();
                XiW.EW().bTk();
            }
            if (this.du == null) {
                finish();
                return;
            }
            oA();
            if (!TextUtils.isEmpty(this.rHn)) {
                this.fH = com.bytedance.sdk.openadsdk.oIF.NP.EW().NP();
                int EW2 = com.bytedance.sdk.openadsdk.oIF.NP.EW().EW(this.fH, this.rHn);
                this.PVN = EW2;
                if (EW2 > 0) {
                    i = 2;
                } else {
                    i = 0;
                }
                this.MsH = i;
            }
            this.AJB = this;
            if (this.bTk != null) {
                com.bytedance.sdk.openadsdk.core.widget.EW.lc.EW(this).EW(false).NP(false).EW(this.bTk.getWebView());
            }
            com.bytedance.sdk.component.seu.Zd zd = this.bTk;
            if (zd != null && zd.getWebView() != null) {
                YB EW3 = new YB(this.du, this.bTk.getWebView(), new EW(this.PVN, this.du, "landingpage", this), this.MsH).EW(true);
                this.EW = EW3;
                this.xW = EW3.EW;
                this.WDI = WDI.EW(this.du, this.bTk, this.AJB, this.UtC);
            }
            bTk();
            this.bTk.setLandingPage(true);
            this.bTk.setTag("landingpage");
            this.bTk.setMaterialMeta(this.du.yf());
            com.bytedance.sdk.openadsdk.core.widget.EW.oA oAVar = new com.bytedance.sdk.openadsdk.core.widget.EW.oA(this.AJB, this.Mw, this.Wd, this.WDI, this.EW, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.1
                @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    try {
                        if (TTLandingPageActivity.this.dms != null && !TTLandingPageActivity.this.isFinishing()) {
                            TTLandingPageActivity.this.dms.setVisibility(8);
                        }
                    } catch (Throwable unused2) {
                    }
                    if (TTLandingPageActivity.this.nY != null) {
                        TTLandingPageActivity.this.nY.NP();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                    try {
                        if (TextUtils.isEmpty(TTLandingPageActivity.this.rHn)) {
                            return super.shouldInterceptRequest(webView, str);
                        }
                        TTLandingPageActivity.this.rkJ.incrementAndGet();
                        WebResourceResponseModel EW4 = com.bytedance.sdk.openadsdk.oIF.NP.EW().EW(TTLandingPageActivity.this.fH, TTLandingPageActivity.this.rHn, str);
                        if (EW4 != null && EW4.getWebResourceResponse() != null) {
                            TTLandingPageActivity.this.KW.incrementAndGet();
                            return EW4.getWebResourceResponse();
                        }
                        if (EW4 != null && EW4.getMsg() == 2) {
                            TTLandingPageActivity.this.XiW.incrementAndGet();
                        }
                        return super.shouldInterceptRequest(webView, str);
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.ypP.EW("TTAD.LandingPageAct", "shouldInterceptRequest url error", th);
                        return super.shouldInterceptRequest(webView, str);
                    }
                }
            };
            this.jio = oAVar;
            oAVar.EW(this.du);
            this.bTk.setWebViewClient(this.jio);
            com.bytedance.sdk.component.seu.Zd zd2 = this.bTk;
            if (zd2 != null) {
                zd2.setUserAgentString(Mw.EW(zd2.getWebView(), intExtra));
            }
            int i2 = Build.VERSION.SDK_INT;
            com.bytedance.sdk.component.seu.Zd zd3 = this.bTk;
            if (zd3 != null) {
                zd3.setMixedContentMode(0);
            }
            com.bytedance.sdk.openadsdk.Zd.lc.EW(this.du, "landingpage", this.MsH);
            com.bytedance.sdk.openadsdk.utils.UtC.EW(this.bTk, stringExtra);
            this.bTk.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.EW.Zd(this.Mw, this.EW, this.WDI) { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.5
                @Override // com.bytedance.sdk.openadsdk.core.widget.EW.Zd, android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i3) {
                    super.onProgressChanged(webView, i3);
                    if (TTLandingPageActivity.this.nY != null) {
                        TTLandingPageActivity.this.nY.EW(i3);
                    }
                    if (TTLandingPageActivity.this.dms != null && !TTLandingPageActivity.this.isFinishing()) {
                        if (i3 == 100 && TTLandingPageActivity.this.dms.isShown()) {
                            TTLandingPageActivity.this.dms.setVisibility(8);
                        } else {
                            TTLandingPageActivity.this.dms.setProgress(i3);
                        }
                    }
                }
            });
            if (this.bTk.getWebView() != null) {
                if (i2 >= 23) {
                    this.bTk.getWebView().setOnScrollChangeListener(new NP(this.EW));
                }
                this.bTk.getWebView().setOnTouchListener(new lc(this.EW, this.WDI));
            }
            this.bTk.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.6
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                    if (TTLandingPageActivity.this.fg != null) {
                        TTLandingPageActivity.this.fg.Zd();
                    }
                }
            });
            TextView textView = this.seu;
            if (textView != null) {
                if (TextUtils.isEmpty(stringExtra2)) {
                    stringExtra2 = du.EW(this, "tt_web_title_default");
                }
                textView.setText(stringExtra2);
            }
            lc();
            com.bytedance.sdk.openadsdk.utils.YB EW4 = com.bytedance.sdk.openadsdk.utils.bTk.EW(this, new bTk.EW() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.7
                @Override // com.bytedance.sdk.openadsdk.utils.bTk.EW
                public View EW() {
                    return TTLandingPageActivity.this.dZO;
                }

                @Override // com.bytedance.sdk.openadsdk.utils.bTk.EW
                public void NP() {
                }
            });
            this.MP = EW4;
            EW4.EW(0L);
            lc.EW.EW(SystemClock.elapsedRealtime() - elapsedRealtime, this.du, "landingpage", this.fH, this.rHn);
        } catch (Throwable unused2) {
            finish();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        com.bytedance.sdk.component.seu.Zd zd;
        super.onDestroy();
        YB yb = this.EW;
        if (yb != null && (zd = this.bTk) != null) {
            yb.EW(zd);
        }
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.component.seu.Zd zd2 = this.bTk;
        if (zd2 != null) {
            com.bytedance.sdk.openadsdk.core.WDI.EW(zd2.getWebView());
        }
        this.bTk = null;
        DF df = this.Mw;
        if (df != null) {
            df.YB();
        }
        YB yb2 = this.EW;
        if (yb2 != null) {
            yb2.lc(true);
        }
        if (!TextUtils.isEmpty(this.rHn)) {
            lc.EW.EW(this.KW.get(), this.rkJ.get(), this.du);
        }
        com.bytedance.sdk.openadsdk.oIF.NP.EW().EW(this.fH);
        com.bytedance.sdk.openadsdk.utils.YB yb3 = this.MP;
        if (yb3 != null) {
            yb3.lc();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.bytedance.sdk.openadsdk.utils.YB yb = this.MP;
        if (yb != null) {
            yb.NP();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        DF df = this.Mw;
        if (df != null) {
            df.AJB();
        }
        YB yb = this.EW;
        if (yb != null) {
            yb.oIF();
        }
        if (!this.DF) {
            this.DF = true;
            EW(4);
        }
        com.bytedance.sdk.openadsdk.utils.YB yb2 = this.MP;
        if (yb2 != null) {
            yb2.EW();
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        com.bytedance.sdk.openadsdk.utils.lc.EW(this, this.du);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        YB yb = this.EW;
        if (yb != null) {
            yb.dZO();
        }
    }

    private void AJB() {
        TTAdDislikeToast tTAdDislikeToast = this.lc;
        if (tTAdDislikeToast == null) {
            return;
        }
        tTAdDislikeToast.show(TTAdDislikeToast.getDislikeTip());
    }

    private void EW(int i) {
        int i2;
        if (i == 1 || (i2 = Build.VERSION.SDK_INT) == 26) {
            return;
        }
        if (i2 == 27) {
            try {
                setRequestedOrientation(i);
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        setRequestedOrientation(i);
    }

    private View NP() {
        com.bytedance.sdk.openadsdk.core.oA.lc lcVar = new com.bytedance.sdk.openadsdk.core.oA.lc(this);
        if (Build.VERSION.SDK_INT >= 35) {
            lcVar.setFitsSystemWindows(true);
        }
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar = new com.bytedance.sdk.openadsdk.core.oA.oA(this);
        oAVar.setOrientation(1);
        lcVar.addView(oAVar, new FrameLayout.LayoutParams(-1, -1));
        View wd = new Wd(this, new Wd.EW() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.8
            @Override // com.bytedance.sdk.openadsdk.common.Wd.EW
            public View EW(Context context) {
                return new com.bytedance.sdk.openadsdk.common.AJB(context);
            }
        });
        wd.setId(dms.eUA);
        oAVar.addView(wd, new LinearLayout.LayoutParams(-1, jio.lc(this, 44.0f)));
        com.bytedance.sdk.openadsdk.core.oA.lc lcVar2 = new com.bytedance.sdk.openadsdk.core.oA.lc(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        oAVar.addView(lcVar2, layoutParams);
        com.bytedance.sdk.component.seu.Zd zd = new com.bytedance.sdk.component.seu.Zd(this);
        zd.setId(dms.Yx);
        lcVar2.addView(zd, new FrameLayout.LayoutParams(-1, -1));
        Wd wd2 = new Wd(this, new Wd.EW() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.9
            @Override // com.bytedance.sdk.openadsdk.common.Wd.EW
            public View EW(Context context) {
                return new oIF(context);
            }
        });
        wd2.setId(dms.ltG);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 81;
        lcVar2.addView(wd2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.oA.bTk btk = new com.bytedance.sdk.openadsdk.core.oA.bTk(this, null, 16973855);
        btk.setId(dms.sq);
        btk.setProgress(1);
        btk.setVisibility(8);
        btk.setProgressDrawable(dZO.EW(this, "tt_browser_progress_style"));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, jio.lc(this, 3.0f));
        layoutParams3.gravity = 49;
        lcVar2.addView(btk, layoutParams3);
        View ypp = new ypP(this);
        ypp.setId(520093721);
        lcVar.addView(ypp, new FrameLayout.LayoutParams(-1, -1));
        return lcVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YB() {
        TTAdDislikeToast tTAdDislikeToast;
        if (isFinishing() || (tTAdDislikeToast = this.lc) == null) {
            return;
        }
        tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
    }

    private String Zd() {
        UtC utC = this.du;
        if (utC != null && !TextUtils.isEmpty(utC.sq())) {
            this.Uo = this.du.sq();
        }
        return this.Uo;
    }

    private void bTk() {
        DF df = new DF(this);
        this.Mw = df;
        df.NP(this.bTk).lc(this.Wd).Zd(this.Jjt).EW(this.du).NP(this.PS).EW(this.du.jio()).oA(this.du.NG()).EW(this.bTk).NP("landingpage");
    }

    private void dZO() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isBackIntercept", true);
            this.Mw.EW("temai_back_event", jSONObject);
        } catch (Exception unused) {
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void lc() {
        UtC utC = this.du;
        if (utC == null || utC.ktR() != 4) {
            return;
        }
        Wd wd = this.YB;
        if (wd != null) {
            wd.setVisibility(0);
        }
        Button button = (Button) findViewById(dms.Fs);
        this.ypP = button;
        if (button != null) {
            EW(Zd());
            if (this.fg == null) {
                this.fg = com.bytedance.sdk.openadsdk.UtC.EW.EW.oIF.EW(this, this.du, TextUtils.isEmpty(this.UtC) ? WDI.NP(this.PS) : this.UtC);
            }
            com.bytedance.sdk.openadsdk.core.NP.EW ew = new com.bytedance.sdk.openadsdk.core.NP.EW(this, this.du, this.UtC, this.PS);
            ew.EW(false);
            this.ypP.setOnClickListener(ew);
            this.ypP.setOnTouchListener(ew);
            ew.lc(true);
            ew.EW(this.fg);
        }
    }

    private void oA() {
        com.bytedance.sdk.component.seu.Zd zd = (com.bytedance.sdk.component.seu.Zd) findViewById(dms.Yx);
        this.bTk = zd;
        WDI.EW(this.du, zd);
        this.YB = (Wd) findViewById(dms.ltG);
        Wd wd = (Wd) findViewById(dms.eUA);
        ypP ypp = (ypP) findViewById(520093721);
        this.nY = ypp;
        if (ypp != null) {
            ypp.EW(this.du);
            this.nY.EW();
        }
        if (wd != null) {
            wd.setVisibility(0);
        }
        ImageView imageView = (ImageView) findViewById(520093720);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.11
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTLandingPageActivity.this.bTk != null) {
                        if (TTLandingPageActivity.this.xW != null) {
                            TTLandingPageActivity.this.xW.EW();
                        }
                        if (TTLandingPageActivity.this.bTk.oA()) {
                            TTLandingPageActivity.this.bTk.bTk();
                        } else if (TTLandingPageActivity.this.oIF()) {
                            TTLandingPageActivity.this.onBackPressed();
                        } else {
                            TTLandingPageActivity.this.finish();
                        }
                    }
                }
            });
        }
        ImageView imageView2 = (ImageView) findViewById(520093716);
        this.dZO = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.12
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTLandingPageActivity.this.finish();
                }
            });
        }
        this.seu = (TextView) findViewById(dms.Prr);
        com.bytedance.sdk.openadsdk.core.oA.bTk btk = (com.bytedance.sdk.openadsdk.core.oA.bTk) findViewById(dms.sq);
        this.dms = btk;
        if (btk != null) {
            btk.setVisibility(0);
        }
        View findViewById = findViewById(dms.fYV);
        if (findViewById != null) {
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTLandingPageActivity.this.EW();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean oIF() {
        return !TextUtils.isEmpty(this.phC) && this.phC.contains("__luban_sdk");
    }

    private void seu() {
        try {
            if (this.NP == null) {
                Jjt jjt = new Jjt(this.AJB, this.du);
                this.NP = jjt;
                jjt.setDislikeSource("landing_page");
                this.NP.setCallback(new Jjt.EW() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.4
                    @Override // com.bytedance.sdk.openadsdk.common.Jjt.EW
                    public void EW(View view) {
                        TTLandingPageActivity.this.Zd.set(true);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.Jjt.EW
                    public void NP(View view) {
                        TTLandingPageActivity.this.Zd.set(false);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.Jjt.EW
                    public void EW(FilterWord filterWord) {
                        if (TTLandingPageActivity.this.oA.get() || filterWord == null || filterWord.hasSecondOptions()) {
                            return;
                        }
                        TTLandingPageActivity.this.oA.set(true);
                        TTLandingPageActivity.this.YB();
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) findViewById(16908290);
            frameLayout.addView(this.NP);
            if (this.lc == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this.AJB);
                this.lc = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("initDislike error", "LandingPageActivity", th);
        }
    }

    private void EW(final String str) {
        Button button;
        if (TextUtils.isEmpty(str) || (button = this.ypP) == null) {
            return;
        }
        button.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.10
            @Override // java.lang.Runnable
            public void run() {
                if (TTLandingPageActivity.this.ypP != null && !TTLandingPageActivity.this.isFinishing()) {
                    TTLandingPageActivity.this.ypP.setText(str);
                }
            }
        });
    }

    public void EW() {
        if (isFinishing()) {
            return;
        }
        if (this.oA.get()) {
            AJB();
            return;
        }
        if (this.NP == null) {
            seu();
        }
        Jjt jjt = this.NP;
        if (jjt != null) {
            jjt.EW();
        }
    }

    private void NP(final int i) {
        if (this.dZO == null || !oIF()) {
            return;
        }
        MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.3
            @Override // java.lang.Runnable
            public void run() {
                jio.EW((View) TTLandingPageActivity.this.dZO, i);
            }
        });
    }
}
