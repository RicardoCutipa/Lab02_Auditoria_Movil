package com.bytedance.sdk.openadsdk.activity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.utils.Jjt;
import com.bytedance.sdk.component.utils.du;
import com.bytedance.sdk.component.utils.rHn;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.UtC.EW.EW.oIF;
import com.bytedance.sdk.openadsdk.Zd.AJB;
import com.bytedance.sdk.openadsdk.Zd.YB;
import com.bytedance.sdk.openadsdk.Zd.lc;
import com.bytedance.sdk.openadsdk.common.Wd;
import com.bytedance.sdk.openadsdk.core.DF;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.WDI;
import com.bytedance.sdk.openadsdk.core.XiW;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.widget.EW.bTk;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.Mw;
import com.bytedance.sdk.openadsdk.utils.dms;
import com.bytedance.sdk.openadsdk.utils.jio;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import o.d05;
import o.g02;
import o.ui9;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public abstract class TTVideoLandingPageActivity extends TTBaseActivity implements com.bytedance.sdk.openadsdk.AJB.Zd {
    protected DF AJB;
    protected String DF;
    protected com.bytedance.sdk.component.seu.Zd EW;
    private int FEW;
    protected long Jjt;
    protected com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk KW;
    protected Button MsH;
    protected UtC Mw;
    protected ImageView NP;
    protected Wd PVN;
    protected RelativeLayout Ps;
    protected int Uo;
    protected com.bytedance.sdk.openadsdk.core.Wd.NP.bTk Wd;
    protected TextView XiW;
    protected int YB;
    protected TextView Zd;
    protected int bTk;
    protected String dZO;
    private int eZ;
    protected com.bytedance.sdk.openadsdk.core.widget.EW fH;
    protected bTk.EW ktR;
    protected ImageView lc;
    protected Context oA;
    private ILoader oKp;
    protected String pi;
    protected TextView rHn;
    protected TextView rkJ;
    protected String seu;
    protected YB uZU;
    protected com.bytedance.sdk.openadsdk.multipro.NP.EW vWG;
    protected FrameLayout ypP;
    protected int dms = -1;
    protected int PS = 0;
    protected int UtC = 0;
    protected int du = 0;
    protected int fg = 0;
    protected String phC = "ダウンロード";
    protected boolean nY = false;
    protected boolean MP = false;
    protected boolean xW = true;
    protected boolean WDI = false;
    protected String jio = null;
    protected AtomicBoolean qcH = new AtomicBoolean(true);
    protected JSONArray kso = null;
    private final AtomicInteger XDO = new AtomicInteger(0);
    private final AtomicInteger vx = new AtomicInteger(0);
    private final AtomicInteger Zw = new AtomicInteger(0);
    protected com.bytedance.sdk.openadsdk.core.NP.EW Yx = null;
    private final ui9.b Jd = new ui9.b() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.11
        @Override // o.ui9.b
        public void EW(boolean z) {
            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
            tTVideoLandingPageActivity.nY = z;
            if (!tTVideoLandingPageActivity.isFinishing()) {
                if (z) {
                    jio.EW((View) TTVideoLandingPageActivity.this.EW, 8);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.ypP.getLayoutParams();
                    TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                    tTVideoLandingPageActivity2.UtC = marginLayoutParams.leftMargin;
                    tTVideoLandingPageActivity2.PS = marginLayoutParams.topMargin;
                    tTVideoLandingPageActivity2.du = marginLayoutParams.width;
                    tTVideoLandingPageActivity2.fg = marginLayoutParams.height;
                    marginLayoutParams.width = -1;
                    marginLayoutParams.height = -1;
                    marginLayoutParams.topMargin = 0;
                    marginLayoutParams.leftMargin = 0;
                    tTVideoLandingPageActivity2.ypP.setLayoutParams(marginLayoutParams);
                    return;
                }
                jio.EW((View) TTVideoLandingPageActivity.this.EW, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.ypP.getLayoutParams();
                TTVideoLandingPageActivity tTVideoLandingPageActivity3 = TTVideoLandingPageActivity.this;
                marginLayoutParams2.width = tTVideoLandingPageActivity3.du;
                marginLayoutParams2.height = tTVideoLandingPageActivity3.fg;
                marginLayoutParams2.leftMargin = tTVideoLandingPageActivity3.UtC;
                marginLayoutParams2.topMargin = tTVideoLandingPageActivity3.PS;
                tTVideoLandingPageActivity3.ypP.setLayoutParams(marginLayoutParams2);
            }
        }
    };
    private final rHn.EW ltG = new rHn.EW() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.2
        @Override // com.bytedance.sdk.component.utils.rHn.EW
        public void EW(Context context, Intent intent, boolean z, final int i) {
            MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.2.1
                @Override // java.lang.Runnable
                public void run() {
                    EW(i);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void EW(int i) {
            com.bytedance.sdk.component.seu.Zd zd;
            String str;
            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
            if (tTVideoLandingPageActivity.Uo == 0 && i != 0 && (zd = tTVideoLandingPageActivity.EW) != null && (str = tTVideoLandingPageActivity.jio) != null) {
                zd.a_(str);
            }
            com.bytedance.sdk.openadsdk.core.Wd.NP.bTk btk = TTVideoLandingPageActivity.this.Wd;
            if (btk != null && btk.getNativeVideoController() != null) {
                TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                if (!tTVideoLandingPageActivity2.MP && tTVideoLandingPageActivity2.Uo != i) {
                    ((com.bytedance.sdk.openadsdk.core.Wd.NP.lc) tTVideoLandingPageActivity2.Wd.getNativeVideoController()).lc(i);
                }
            }
            TTVideoLandingPageActivity.this.Uo = i;
        }
    };

    @SuppressLint({"StaticFieldLeak"})
    /* loaded from: classes.dex */
    public static class EW extends AsyncTask<Void, Void, Drawable> {
        private final Bitmap EW;
        private final WeakReference<d05> NP;

        @Override // android.os.AsyncTask
        /* renamed from: EW */
        public Drawable doInBackground(Void... voidArr) {
            try {
                Bitmap EW = com.bytedance.sdk.component.adexpress.Zd.EW.EW(PS.EW(), this.EW, 25);
                if (EW == null) {
                    return null;
                }
                return new BitmapDrawable(PS.EW().getResources(), EW);
            } catch (Throwable th) {
                ypP.EW("TTVideoLandingPage", th.getMessage());
                return null;
            }
        }

        private EW(Bitmap bitmap, d05 d05Var) {
            this.EW = bitmap;
            this.NP = new WeakReference<>(d05Var);
        }

        @Override // android.os.AsyncTask
        /* renamed from: EW */
        public void onPostExecute(Drawable drawable) {
            WeakReference<d05> weakReference;
            if (drawable == null || (weakReference = this.NP) == null || weakReference.get() == null) {
                return;
            }
            this.NP.get().EW(drawable);
        }
    }

    private void Jjt() {
        if (this.Wd != null && !Mw()) {
            this.Wd.dms();
        }
    }

    private boolean Mw() {
        com.bytedance.sdk.openadsdk.core.Wd.NP.bTk btk = this.Wd;
        if (btk != null && btk.getNativeVideoController() != null) {
            return this.Wd.getNativeVideoController().Jjt();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean PS() {
        if (!TextUtils.isEmpty(this.jio) && this.jio.contains("__luban_sdk")) {
            return true;
        }
        return false;
    }

    private void UtC() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isBackIntercept", true);
            this.AJB.EW("temai_back_event", jSONObject);
        } catch (Exception unused) {
        }
    }

    private void Wd() {
        com.bytedance.sdk.openadsdk.core.Wd.NP.bTk btk = this.Wd;
        if (btk != null && btk.getNativeVideoController() != null && !Mw()) {
            this.Wd.dms();
        }
    }

    private void dms() {
        DF df = new DF(this);
        this.AJB = df;
        df.NP(this.EW).lc(this.dZO).Zd(this.seu).NP(this.YB).EW(this.Mw).EW(this.Mw.jio()).EW(this.EW).NP("landingpage_split_screen").oA(this.Mw.NG());
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void ypP() {
        UtC utC = this.Mw;
        if (utC != null && utC.ktR() == 4) {
            this.PVN.setVisibility(0);
            Button button = (Button) findViewById(dms.Fs);
            this.MsH = button;
            if (button != null) {
                EW(NP());
                this.MsH.setOnClickListener(this.Yx);
                this.MsH.setOnTouchListener(this.Yx);
            }
        }
    }

    public void AJB() {
        rHn.EW(this.ltG, this.oA);
    }

    public abstract View EW();

    public void YB() {
        try {
            rHn.EW(this.ltG);
        } catch (Exception unused) {
        }
    }

    public void dZO() {
        String str;
        UtC utC = this.Mw;
        if (utC != null && utC.ktR() == 4) {
            jio.EW((View) this.Ps, 0);
            if (!TextUtils.isEmpty(this.Mw.OfG())) {
                str = this.Mw.OfG();
            } else if (!TextUtils.isEmpty(this.Mw.AVU())) {
                str = this.Mw.AVU();
            } else if (!TextUtils.isEmpty(this.Mw.pi())) {
                str = this.Mw.pi();
            } else {
                str = "";
            }
            if (this.Mw.vx() != null && this.Mw.vx().EW() != null) {
                jio.EW((View) this.fH, 0);
                jio.EW((View) this.rHn, 4);
                com.bytedance.sdk.openadsdk.PS.lc.EW().EW(this.Mw.vx(), this.fH, this.Mw);
            } else if (!TextUtils.isEmpty(str)) {
                jio.EW((View) this.fH, 4);
                jio.EW((View) this.rHn, 0);
                this.rHn.setText(str.substring(0, 1));
            }
            if (!TextUtils.isEmpty(this.Mw.sq())) {
                this.XiW.setText(this.Mw.sq());
            }
            if (!TextUtils.isEmpty(str)) {
                this.rkJ.setText(str);
            }
            jio.EW((View) this.rkJ, 0);
            jio.EW((View) this.XiW, 0);
        }
    }

    public abstract boolean oA();

    public int oIF() {
        com.bytedance.sdk.openadsdk.core.Wd.NP.bTk btk = this.Wd;
        if (btk != null && btk.getNativeVideoController() != null) {
            return this.Wd.getNativeVideoController().AJB();
        }
        return 0;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        com.bytedance.sdk.openadsdk.core.Wd.NP.bTk btk;
        if (this.nY && (btk = this.Wd) != null && btk.getNativeVideoController() != null) {
            ((g02) this.Wd.getNativeVideoController()).oA(null, null);
            this.nY = false;
        } else if (PS() && !this.qcH.getAndSet(true)) {
            UtC();
            EW(0);
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ypP();
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        int i;
        super.onCreate(bundle);
        if (!com.bytedance.sdk.openadsdk.core.Wd.oA()) {
            finish();
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            getWindow().addFlags(16777216);
        } catch (Throwable unused) {
        }
        try {
            PS.NP(this);
        } catch (Throwable unused2) {
        }
        this.Uo = Jjt.lc(getApplicationContext());
        try {
            setContentView(EW());
            this.oA = this;
            Intent intent = getIntent();
            this.bTk = intent.getIntExtra("sdk_version", 1);
            this.dZO = intent.getStringExtra("adid");
            this.seu = intent.getStringExtra("log_extra");
            this.YB = intent.getIntExtra("source", -1);
            this.jio = intent.getStringExtra("url");
            String stringExtra = intent.getStringExtra("web_title");
            this.DF = intent.getStringExtra("event_tag");
            this.pi = intent.getStringExtra("gecko_id");
            this.WDI = intent.getBooleanExtra("video_is_auto_play", true);
            if (bundle != null && bundle.getLong("video_play_position") > 0) {
                this.Jjt = bundle.getLong("video_play_position", 0L);
            }
            String stringExtra2 = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_DATA);
            if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                String stringExtra3 = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra3 != null) {
                    try {
                        this.Mw = com.bytedance.sdk.openadsdk.core.NP.EW(new JSONObject(stringExtra3));
                    } catch (Exception unused3) {
                    }
                }
                UtC utC = this.Mw;
                if (utC != null) {
                    this.dms = utC.Gx();
                }
            } else {
                UtC NP = XiW.EW().NP();
                this.Mw = NP;
                if (NP != null) {
                    this.dms = NP.Gx();
                }
                XiW.EW().bTk();
            }
            if (this.Mw == null) {
                finish();
                return;
            }
            if (!TextUtils.isEmpty(this.pi)) {
                this.oKp = com.bytedance.sdk.openadsdk.oIF.NP.EW().NP();
                int EW2 = com.bytedance.sdk.openadsdk.oIF.NP.EW().EW(this.oKp, this.pi);
                this.eZ = EW2;
                if (EW2 > 0) {
                    i = 2;
                } else {
                    i = 0;
                }
                this.FEW = i;
            }
            if (stringExtra2 != null) {
                try {
                    this.vWG = com.bytedance.sdk.openadsdk.multipro.NP.EW.EW(new JSONObject(stringExtra2));
                } catch (Exception unused4) {
                }
                com.bytedance.sdk.openadsdk.multipro.NP.EW ew = this.vWG;
                if (ew != null) {
                    this.Jjt = ew.oIF;
                }
            }
            if (bundle != null) {
                String string = bundle.getString("material_meta");
                if (this.Mw == null) {
                    try {
                        this.Mw = com.bytedance.sdk.openadsdk.core.NP.EW(new JSONObject(string));
                    } catch (Throwable unused5) {
                    }
                }
                long j = bundle.getLong("video_play_position");
                if (j > 0) {
                    this.Jjt = j;
                }
            }
            lc();
            seu();
            dms();
            EW(4);
            if (this.EW != null) {
                com.bytedance.sdk.openadsdk.core.widget.EW.lc.EW(this.oA).EW(true).NP(false).EW(this.EW.getWebView());
                YB EW3 = new YB(this.Mw, this.EW.getWebView(), new AJB() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.1
                    @Override // com.bytedance.sdk.openadsdk.Zd.AJB
                    public void EW(int i2) {
                        lc.EW.EW(TTVideoLandingPageActivity.this.eZ, TTVideoLandingPageActivity.this.Zw.get(), TTVideoLandingPageActivity.this.vx.get(), TTVideoLandingPageActivity.this.XDO.get() - TTVideoLandingPageActivity.this.vx.get(), TTVideoLandingPageActivity.this.Mw, "landingpage_split_screen", i2);
                    }
                }, this.FEW).EW(true);
                this.uZU = EW3;
                this.ktR = EW3.EW;
                EW3.EW("landingpage_split_screen");
            }
            com.bytedance.sdk.component.seu.Zd zd = this.EW;
            if (zd != null) {
                zd.setLandingPage(true);
                this.EW.setTag("landingpage_split_screen");
                this.EW.setMaterialMeta(this.Mw.yf());
                this.EW.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.EW.oA(this.oA, this.AJB, this.dZO, this.uZU, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.4
                    @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
                    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                        try {
                            if (TextUtils.isEmpty(TTVideoLandingPageActivity.this.pi)) {
                                return super.shouldInterceptRequest(webView, str);
                            }
                            TTVideoLandingPageActivity.this.XDO.incrementAndGet();
                            WebResourceResponseModel EW4 = com.bytedance.sdk.openadsdk.oIF.NP.EW().EW(TTVideoLandingPageActivity.this.oKp, TTVideoLandingPageActivity.this.pi, str);
                            if (EW4 != null && EW4.getWebResourceResponse() != null) {
                                TTVideoLandingPageActivity.this.vx.incrementAndGet();
                                return EW4.getWebResourceResponse();
                            }
                            if (EW4 != null && EW4.getMsg() == 2) {
                                TTVideoLandingPageActivity.this.Zw.incrementAndGet();
                            }
                            return super.shouldInterceptRequest(webView, str);
                        } catch (Throwable th) {
                            ypP.EW("TTVideoLandingPage", "shouldInterceptRequest url error", th);
                            return super.shouldInterceptRequest(webView, str);
                        }
                    }
                });
                com.bytedance.sdk.component.seu.Zd zd2 = this.EW;
                zd2.setUserAgentString(Mw.EW(zd2.getWebView(), this.bTk));
            }
            com.bytedance.sdk.component.seu.Zd zd3 = this.EW;
            if (zd3 != null) {
                zd3.setMixedContentMode(0);
            }
            com.bytedance.sdk.openadsdk.Zd.lc.EW(this.Mw, "landingpage_split_screen", this.FEW);
            com.bytedance.sdk.openadsdk.utils.UtC.EW(this.EW, this.jio);
            this.EW.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.EW.Zd(this.AJB, this.uZU) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.5
                @Override // com.bytedance.sdk.openadsdk.core.widget.EW.Zd, android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i2) {
                    super.onProgressChanged(webView, i2);
                }
            });
            this.EW.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.6
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j2) {
                    com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk btk = TTVideoLandingPageActivity.this.KW;
                    if (btk != null) {
                        btk.Zd();
                    }
                }
            });
            TextView textView = this.Zd;
            if (textView != null) {
                if (TextUtils.isEmpty(stringExtra)) {
                    stringExtra = du.EW(this, "tt_web_title_default");
                }
                textView.setText(stringExtra);
            }
            AJB();
            Zd();
            ypP();
            lc.EW.EW(SystemClock.elapsedRealtime() - elapsedRealtime, this.Mw, "landingpage_split_screen", this.oKp, this.pi);
        } catch (Throwable unused6) {
            finish();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        YB();
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
            this.Mw.bTk(false);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.component.seu.Zd zd = this.EW;
        if (zd != null) {
            WDI.EW(zd.getWebView());
        }
        this.EW = null;
        DF df = this.AJB;
        if (df != null) {
            df.YB();
        }
        com.bytedance.sdk.openadsdk.core.Wd.NP.bTk btk = this.Wd;
        if (btk != null && btk.getNativeVideoController() != null) {
            this.Wd.getNativeVideoController().Zd();
        }
        this.Wd = null;
        this.Mw = null;
        YB yb = this.uZU;
        if (yb != null) {
            yb.lc(true);
        }
        if (!TextUtils.isEmpty(this.pi)) {
            lc.EW.EW(this.vx.get(), this.XDO.get(), this.Mw);
        }
        com.bytedance.sdk.openadsdk.oIF.NP.EW().EW(this.oKp);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        Jjt();
        com.bytedance.sdk.openadsdk.core.Wd.NP.bTk btk = this.Wd;
        if (btk != null && btk.getNativeVideoController() != null) {
            EW(this.Wd.getNativeVideoController());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (!this.xW) {
            Wd();
        }
        this.xW = false;
        DF df = this.AJB;
        if (df != null) {
            df.AJB();
        }
        YB yb = this.uZU;
        if (yb != null) {
            yb.oIF();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        String str;
        if (bundle == null) {
            bundle = new Bundle();
        }
        UtC utC = this.Mw;
        if (utC != null) {
            str = utC.Xlf().toString();
        } else {
            str = null;
        }
        bundle.putString("material_meta", str);
        bundle.putLong("video_play_position", this.Jjt);
        bundle.putBoolean("is_complete", this.MP);
        long j = this.Jjt;
        com.bytedance.sdk.openadsdk.core.Wd.NP.bTk btk = this.Wd;
        if (btk != null && btk.getNativeVideoController() != null) {
            j = this.Wd.getNativeVideoController().oA();
        }
        bundle.putLong("video_play_position", j);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        com.bytedance.sdk.openadsdk.utils.lc.EW(this, this.Mw);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        YB yb = this.uZU;
        if (yb != null) {
            yb.dZO();
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void seu() {
        UtC utC = this.Mw;
        if (utC == null) {
            return;
        }
        this.KW = oIF.EW(this, utC, this.DF);
        com.bytedance.sdk.openadsdk.core.NP.EW ew = new com.bytedance.sdk.openadsdk.core.NP.EW(this, this.Mw, this.DF, this.YB);
        this.Yx = ew;
        ew.EW(false);
        this.Yx.lc(true);
        this.XiW.setOnClickListener(this.Yx);
        this.XiW.setOnTouchListener(this.Yx);
        this.Yx.EW(this.KW);
    }

    private void EW(final String str) {
        Button button;
        if (TextUtils.isEmpty(str) || (button = this.MsH) == null) {
            return;
        }
        button.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.7
            @Override // java.lang.Runnable
            public void run() {
                TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                if (tTVideoLandingPageActivity.MsH != null && !tTVideoLandingPageActivity.isFinishing()) {
                    TTVideoLandingPageActivity.this.MsH.setText(str);
                }
            }
        });
    }

    public String NP() {
        UtC utC = this.Mw;
        if (utC != null && !TextUtils.isEmpty(utC.sq())) {
            this.phC = this.Mw.sq();
        }
        return this.phC;
    }

    public void Zd() {
        if (oA()) {
            try {
                com.bytedance.sdk.openadsdk.core.Wd.NP.bTk btk = new com.bytedance.sdk.openadsdk.core.Wd.NP.bTk(this.oA, this.Mw, true, null);
                this.Wd = btk;
                if (btk.getNativeVideoController() != null) {
                    this.Wd.getNativeVideoController().EW(false);
                }
                if (this.MP) {
                    this.ypP.setVisibility(0);
                    this.ypP.removeAllViews();
                    this.ypP.addView(this.Wd);
                    this.Wd.NP(true);
                } else {
                    if (!this.WDI) {
                        this.Jjt = 0L;
                    }
                    if (this.vWG != null && this.Wd.getNativeVideoController() != null) {
                        this.Wd.getNativeVideoController().NP(this.vWG.oIF);
                        this.Wd.getNativeVideoController().lc(this.vWG.oA);
                        this.Wd.setIsQuiet(PS.Zd().lc(String.valueOf(this.Mw.KO())));
                    }
                    if (this.Wd.EW(this.Jjt, this.xW, this.MP)) {
                        this.ypP.setVisibility(0);
                        this.ypP.removeAllViews();
                        this.ypP.addView(this.Wd);
                    }
                    if (this.Wd.getNativeVideoController() != null) {
                        this.Wd.getNativeVideoController().EW(false);
                        this.Wd.getNativeVideoController().EW(this.Jd);
                    }
                }
                String EW2 = this.Mw.FEW().get(0).EW();
                com.bytedance.sdk.openadsdk.seu.Zd.EW().EW(EW2).EW(this.Mw.FEW().get(0).NP()).NP(this.Mw.FEW().get(0).lc()).oA(jio.Zd(PS.EW())).Zd(jio.lc(PS.EW())).lc(2).EW(new com.bytedance.sdk.openadsdk.seu.NP(this.Mw, EW2, new com.bytedance.sdk.component.oA.Mw<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.10
                    @Override // com.bytedance.sdk.component.oA.Mw
                    public void EW(int i, String str, @Nullable Throwable th) {
                    }

                    @Override // com.bytedance.sdk.component.oA.Mw
                    public void EW(com.bytedance.sdk.component.oA.YB<Bitmap> yb) {
                        try {
                            new EW(yb.NP(), TTVideoLandingPageActivity.this.Wd.getNativeVideoController().dms()).execute(new Void[0]);
                        } catch (Exception unused) {
                        }
                    }
                }), 4);
                this.Wd.findViewById(520093726).setOnTouchListener(null);
                this.Wd.findViewById(520093726).setOnClickListener(null);
            } catch (Exception e) {
                ypP.EW("TTVideoLandingPage", e.getMessage());
                if (this.Wd == null) {
                    ApmHelper.reportCustomError("mNativeVideoTsView is null", "FUNCTION EXCEPTION", e);
                }
            }
            if (this.Uo == 0) {
                try {
                    Toast.makeText(this, du.EW(this, "tt_no_network"), 0).show();
                } catch (Throwable unused) {
                }
            }
        }
    }

    public long bTk() {
        com.bytedance.sdk.openadsdk.core.Wd.NP.bTk btk = this.Wd;
        if (btk == null || btk.getNativeVideoController() == null) {
            return 0L;
        }
        return this.Wd.getNativeVideoController().dZO();
    }

    public void lc() {
        this.PVN = (Wd) findViewById(dms.ltG);
        this.EW = (com.bytedance.sdk.component.seu.Zd) findViewById(dms.Yx);
        ImageView imageView = (ImageView) findViewById(520093720);
        this.NP = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.8
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    JSONObject jSONObject;
                    TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                    if (tTVideoLandingPageActivity.EW != null) {
                        bTk.EW ew = tTVideoLandingPageActivity.ktR;
                        if (ew != null) {
                            ew.EW();
                        }
                        if (TTVideoLandingPageActivity.this.EW.oA()) {
                            TTVideoLandingPageActivity.this.EW.bTk();
                        } else if (TTVideoLandingPageActivity.this.PS()) {
                            TTVideoLandingPageActivity.this.onBackPressed();
                        } else {
                            com.bytedance.sdk.openadsdk.core.Wd.NP.bTk btk = TTVideoLandingPageActivity.this.Wd;
                            if (btk != null && btk.getNativeVideoController() != null) {
                                TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                                jSONObject = com.bytedance.sdk.openadsdk.utils.WDI.EW(tTVideoLandingPageActivity2.Mw, tTVideoLandingPageActivity2.Wd.getNativeVideoController().bTk(), TTVideoLandingPageActivity.this.Wd.getNativeVideoController().ypP());
                            } else {
                                jSONObject = null;
                            }
                            JSONObject jSONObject2 = jSONObject;
                            TTVideoLandingPageActivity tTVideoLandingPageActivity3 = TTVideoLandingPageActivity.this;
                            com.bytedance.sdk.openadsdk.Zd.lc.EW(tTVideoLandingPageActivity3.Mw, "embeded_ad", "detail_back", tTVideoLandingPageActivity3.bTk(), TTVideoLandingPageActivity.this.oIF(), jSONObject2, (com.bytedance.sdk.openadsdk.Zd.oIF) null);
                            TTVideoLandingPageActivity.this.finish();
                        }
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.Wd.NP.bTk btk = this.Wd;
        if (btk != null) {
            btk.setIsAutoPlay(this.WDI);
        }
        ImageView imageView2 = (ImageView) findViewById(dms.vWG);
        this.lc = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.9
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    JSONObject jSONObject;
                    com.bytedance.sdk.openadsdk.core.Wd.NP.bTk btk2 = TTVideoLandingPageActivity.this.Wd;
                    if (btk2 != null) {
                        if (btk2.getNativeVideoController() != null) {
                            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                            jSONObject = com.bytedance.sdk.openadsdk.utils.WDI.EW(tTVideoLandingPageActivity.Mw, tTVideoLandingPageActivity.Wd.getNativeVideoController().bTk(), TTVideoLandingPageActivity.this.Wd.getNativeVideoController().ypP());
                        } else {
                            jSONObject = null;
                        }
                        JSONObject jSONObject2 = jSONObject;
                        TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                        com.bytedance.sdk.openadsdk.Zd.lc.EW(tTVideoLandingPageActivity2.Mw, "embeded_ad", "detail_skip", tTVideoLandingPageActivity2.bTk(), TTVideoLandingPageActivity.this.oIF(), jSONObject2, (com.bytedance.sdk.openadsdk.Zd.oIF) null);
                    }
                    TTVideoLandingPageActivity.this.finish();
                }
            });
        }
        this.Zd = (TextView) findViewById(dms.Prr);
        this.ypP = (FrameLayout) findViewById(dms.Uo);
        this.Ps = (RelativeLayout) findViewById(dms.uZU);
        this.rHn = (TextView) findViewById(dms.kso);
        this.rkJ = (TextView) findViewById(dms.pi);
        this.XiW = (TextView) findViewById(dms.ktR);
        this.fH = (com.bytedance.sdk.openadsdk.core.widget.EW) findViewById(dms.qcH);
        dZO();
    }

    private void EW(ui9 ui9Var) {
        this.MP = this.MP || ui9Var.Jjt();
        Boolean bool = Boolean.TRUE;
        com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("sp_multi_native_video_data", "key_video_is_update_flag", bool);
        com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("sp_multi_native_video_data", "key_video_isfromvideodetailpage", bool);
        com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("sp_multi_native_video_data", "key_native_video_complete", Boolean.valueOf(this.MP));
        com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("sp_multi_native_video_data", "key_video_current_play_position", Long.valueOf(ui9Var.oA()));
        com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("sp_multi_native_video_data", "key_video_total_play_duration", Long.valueOf(ui9Var.dZO() + ui9Var.bTk()));
        com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("sp_multi_native_video_data", "key_video_duration", Long.valueOf(ui9Var.dZO()));
    }

    private void EW(final int i) {
        if (this.lc == null || !PS()) {
            return;
        }
        MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.3
            @Override // java.lang.Runnable
            public void run() {
                jio.EW((View) TTVideoLandingPageActivity.this.lc, i);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.AJB.Zd
    public void EW(boolean z, JSONArray jSONArray) {
        if (!z || jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        this.kso = jSONArray;
    }
}
