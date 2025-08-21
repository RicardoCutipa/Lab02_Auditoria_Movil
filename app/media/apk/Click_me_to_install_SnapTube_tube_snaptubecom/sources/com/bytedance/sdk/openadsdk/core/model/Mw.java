package com.bytedance.sdk.openadsdk.core.model;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.http.SslError;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.Zd.lc;
import com.bytedance.sdk.openadsdk.core.DF;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.bytedance.sdk.openadsdk.utils.jio;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import io.intercom.android.sdk.models.carousel.AppearanceType;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import o.ui9;
/* loaded from: classes.dex */
public class Mw implements Handler.Callback {
    ObjectAnimator AJB;
    private final Activity DF;
    ImageView EW;
    private com.bytedance.sdk.openadsdk.common.Zd FEW;
    private Handler Jjt;
    private long KW;
    private String MP;
    private View MsH;
    private View Mw;
    FrameLayout NP;
    private View PS;
    private ImageView PVN;
    private DF Ps;
    private com.bytedance.sdk.openadsdk.UtC.EW.EW.bTk Uo;
    private TextView UtC;
    private final View WDI;
    com.bytedance.sdk.openadsdk.core.NP.NP Wd;
    private View XiW;
    ObjectAnimator YB;
    private ILoader Yx;
    FrameLayout Zd;
    private int Zw;
    RelativeLayout bTk;
    FrameLayout dZO;
    com.bytedance.sdk.openadsdk.core.NP.EW dms;
    private TextView du;
    private int eZ;
    private FrameLayout fH;
    private com.bytedance.sdk.openadsdk.core.widget.PS fg;
    private int jio;
    private boolean kso;
    private String ktR;
    TextView lc;
    View oA;
    final UtC oIF;
    private TextView phC;
    private com.bytedance.sdk.openadsdk.core.widget.EW.oA pi;
    private com.bytedance.sdk.component.seu.Zd rHn;
    private com.bytedance.sdk.openadsdk.common.ypP rkJ;
    ObjectAnimator seu;
    private boolean uZU;
    private com.bytedance.sdk.openadsdk.Zd.YB vWG;
    private final com.bytedance.sdk.openadsdk.core.Wd.Zd.NP xW;
    ui9.a ypP;
    private final AtomicBoolean nY = new AtomicBoolean(false);
    private final AtomicBoolean qcH = new AtomicBoolean(false);
    private volatile int oKp = 0;
    private volatile int XDO = 0;
    private volatile int vx = 0;

    /* loaded from: classes.dex */
    public static class EW implements com.bytedance.sdk.component.oA.dZO {
        @Override // com.bytedance.sdk.component.oA.dZO
        public Bitmap EW(Bitmap bitmap) {
            return com.bytedance.sdk.component.adexpress.Zd.EW.EW(com.bytedance.sdk.openadsdk.core.PS.EW(), bitmap, 25);
        }
    }

    /* loaded from: classes.dex */
    public static class NP implements com.bytedance.sdk.openadsdk.Zd.AJB {
        private final int EW;
        private final UtC NP;
        private final WeakReference<Mw> Zd;
        private final String lc;

        public NP(int i, UtC utC, String str, Mw mw) {
            this.EW = i;
            this.NP = utC;
            this.lc = str;
            this.Zd = new WeakReference<>(mw);
        }

        @Override // com.bytedance.sdk.openadsdk.Zd.AJB
        public void EW(int i) {
            Mw mw = this.Zd.get();
            if (mw != null) {
                lc.EW.EW(this.EW, mw.vx, mw.XDO, mw.oKp - mw.XDO, this.NP, this.lc, i);
            }
        }
    }

    public Mw(Activity activity, final UtC utC, String str, FrameLayout frameLayout, com.bytedance.sdk.openadsdk.core.Wd.Zd.NP np, View view) {
        int i;
        this.DF = activity;
        this.oIF = utC;
        this.MP = str;
        this.xW = np;
        this.WDI = view;
        this.jio = WDI.EW(str);
        if (utC != null) {
            this.ktR = utC.Dz();
        }
        if (!TextUtils.isEmpty(this.ktR)) {
            this.Yx = com.bytedance.sdk.openadsdk.oIF.NP.EW().NP();
            int EW2 = com.bytedance.sdk.openadsdk.oIF.NP.EW().EW(this.Yx, this.ktR);
            this.Zw = EW2;
            if (EW2 > 0) {
                i = 2;
            } else {
                i = 0;
            }
            this.eZ = i;
        }
        boolean lc = lc(utC);
        boolean Zd = Zd(utC);
        if (NP(utC)) {
            this.MP = "landingpage_split_screen";
        } else if (lc) {
            this.MP = "landingpage_direct";
        } else if (Zd) {
            this.MP = "aggregate_page";
        }
        this.dms = new com.bytedance.sdk.openadsdk.core.NP.EW(com.bytedance.sdk.openadsdk.core.PS.EW(), utC, this.MP, WDI.EW(str));
        HashMap hashMap = new HashMap();
        hashMap.put("click_scence", 1);
        this.dms.EW(hashMap);
        View findViewById = activity.findViewById(16908290);
        this.dms.EW(findViewById);
        com.bytedance.sdk.openadsdk.core.NP.NP np2 = new com.bytedance.sdk.openadsdk.core.NP.NP(activity, utC, this.MP, WDI.EW(str), true) { // from class: com.bytedance.sdk.openadsdk.core.model.Mw.1
            @Override // com.bytedance.sdk.openadsdk.core.NP.NP
            public boolean EW(AJB ajb, Map<String, Object> map) {
                if (Mw.oIF(utC) && Mw.this.pi != null) {
                    Mw.this.pi.EW(ajb);
                    Mw.this.pi.EW(map);
                    if (Mw.bTk(Mw.this.oIF) || Mw.this.kso) {
                        return true;
                    }
                }
                return super.EW(ajb, map);
            }
        };
        this.Wd = np2;
        np2.EW(hashMap);
        this.Wd.EW(findViewById);
        this.dZO = frameLayout;
        if (lc || Zd) {
            try {
                Handler handler = new Handler(Looper.getMainLooper(), this);
                this.Jjt = handler;
                handler.sendMessage(handler.obtainMessage(100, 0, 0));
            } catch (Exception e) {
                Log.e("LandingPageModel", "LandingPageModel: ", e);
            }
        }
    }

    public static /* synthetic */ int AJB(Mw mw) {
        int i = mw.oKp;
        mw.oKp = i + 1;
        return i;
    }

    public static /* synthetic */ int dms(Mw mw) {
        int i = mw.vx;
        mw.vx = i + 1;
        return i;
    }

    public static /* synthetic */ int ypP(Mw mw) {
        int i = mw.XDO;
        mw.XDO = i + 1;
        return i;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        long j;
        UtC utC;
        UtC utC2;
        if (message.what == 100) {
            int i = message.arg1;
            if (lc(this.oIF) && (utC2 = this.oIF) != null && utC2.seu() != null) {
                j = this.oIF.seu().NP();
            } else if (Zd(this.oIF) && (utC = this.oIF) != null && utC.seu() != null) {
                j = this.oIF.seu().Zd();
            } else {
                j = 20;
            }
            ui9.a aVar = this.ypP;
            if (aVar != null) {
                aVar.EW(i * 1000, j * 1000);
            }
            int i2 = (i > j ? 1 : (i == j ? 0 : -1));
            if (i2 >= 0) {
                ui9.a aVar2 = this.ypP;
                if (aVar2 != null) {
                    aVar2.EW(j * 1000, 100);
                }
            } else if (i2 < 0 && this.Jjt != null) {
                Message obtain = Message.obtain();
                obtain.what = 100;
                obtain.arg1 = i + 1;
                this.Jjt.sendMessageDelayed(obtain, 1000L);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void AJB() {
        if (this.nY.get() || this.qcH.get()) {
            return;
        }
        this.nY.set(true);
        com.bytedance.sdk.openadsdk.Zd.lc.EW(this.oIF, this.MP, System.currentTimeMillis() - this.KW, true);
        YB();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Jjt() {
        return UtC.oA(this.oIF);
    }

    private void Wd() {
        if (lc()) {
            this.XiW.setVisibility(0);
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.PVN, "translationY", 16.0f, 0.0f).setDuration(500L);
            this.seu = duration;
            duration.setRepeatMode(2);
            this.seu.setRepeatCount(-1);
            this.seu.start();
            this.XiW.setClickable(true);
            this.XiW.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.model.Mw.3
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (!Mw.this.kso) {
                        Mw.this.Wd.onTouch(view, motionEvent);
                    }
                    if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1) {
                        return false;
                    }
                    Mw.this.AJB = ObjectAnimator.ofFloat(this, "timeSlide", 0.0f, 1.0f);
                    Mw.this.AJB.setDuration(200L);
                    Mw.this.AJB.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.Mw.3.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) Mw.this.fH.getLayoutParams();
                            layoutParams.weight = (float) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * 2.07f) + 0.25d);
                            Mw.this.EW((float) (0.800000011920929d - (((Float) valueAnimator.getAnimatedValue()).floatValue() * 0.5d)));
                            Mw.this.fH.setLayoutParams(layoutParams);
                        }
                    });
                    if (Mw.this.Wd.oIF()) {
                        Mw.this.XiW.performClick();
                        Mw.this.kso = true;
                    }
                    Mw.this.AJB.start();
                    Mw.this.XiW.setVisibility(8);
                    return true;
                }
            });
            this.XiW.setOnClickListener(this.Wd);
        }
        if (!Jjt()) {
            this.dZO.setVisibility(8);
            this.NP.setVisibility(0);
            this.EW.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.EW.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.model.Mw.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Mw mw = Mw.this;
                    com.bytedance.sdk.openadsdk.Zd.lc.NP(mw.oIF, mw.MP);
                }
            });
            UtC utC = this.oIF;
            if (utC != null && utC.FEW() != null && this.oIF.FEW().size() > 0 && this.oIF.FEW().get(0) != null && !TextUtils.isEmpty(this.oIF.FEW().get(0).EW())) {
                com.bytedance.sdk.openadsdk.PS.lc.EW().EW(this.oIF.FEW().get(0), this.EW, this.oIF);
            }
        }
        try {
            String EW2 = this.oIF.FEW().get(0).EW();
            com.bytedance.sdk.openadsdk.seu.Zd.EW().EW(EW2).EW(this.oIF.FEW().get(0).NP()).NP(this.oIF.FEW().get(0).lc()).oA(jio.Zd(com.bytedance.sdk.openadsdk.core.PS.EW())).Zd(jio.lc(com.bytedance.sdk.openadsdk.core.PS.EW())).lc(2).EW(new EW()).EW(new com.bytedance.sdk.openadsdk.seu.NP(this.oIF, EW2, new com.bytedance.sdk.component.oA.Mw<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.core.model.Mw.5
                @Override // com.bytedance.sdk.component.oA.Mw
                public void EW(int i, String str, @Nullable Throwable th) {
                }

                @Override // com.bytedance.sdk.component.oA.Mw
                public void EW(com.bytedance.sdk.component.oA.YB<Bitmap> yb) {
                    try {
                        Bitmap NP2 = yb.NP();
                        if (NP2 != null && yb.lc() != null) {
                            BitmapDrawable bitmapDrawable = new BitmapDrawable(com.bytedance.sdk.openadsdk.core.PS.EW().getResources(), NP2);
                            if (!Mw.this.Jjt()) {
                                Mw.this.NP.setBackground(bitmapDrawable);
                                return;
                            }
                            Mw.this.Zd.setBackground(bitmapDrawable);
                            View AJB = Mw.this.xW.AJB();
                            if (AJB == null || !(AJB.getParent() instanceof View)) {
                                return;
                            }
                            ((View) AJB.getParent()).setBackground(bitmapDrawable);
                        }
                    } catch (Exception unused) {
                    }
                }
            }));
        } catch (Exception unused) {
        }
    }

    private void YB() {
        this.bTk.setVisibility(8);
        if (lc(this.oIF) || Zd(this.oIF) || !lc()) {
            return;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "timeVisible", 0.0f, 1.0f);
        this.YB = ofFloat;
        ofFloat.setDuration(100L);
        this.YB.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.Mw.13
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) Mw.this.fH.getLayoutParams();
                layoutParams.weight = (float) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 0.25d);
                Mw.this.EW((float) (1.0d - (((Float) valueAnimator.getAnimatedValue()).floatValue() * 0.2d)));
                Mw.this.fH.setLayoutParams(layoutParams);
            }
        });
        this.YB.start();
    }

    public static boolean Zd(UtC utC) {
        return utC != null && utC.Mw() == 33;
    }

    public static boolean bTk(UtC utC) {
        return (utC == null || utC.vn() == 1 || !oIF(utC)) ? false : true;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void dZO() {
        com.bytedance.sdk.openadsdk.common.ypP ypp;
        com.bytedance.sdk.component.seu.Zd zd = this.rHn;
        if (zd != null && zd.getWebView() != null) {
            com.bytedance.sdk.openadsdk.core.widget.EW.lc.EW(com.bytedance.sdk.openadsdk.core.PS.EW()).EW(false).NP(false).EW(this.rHn.getWebView());
            com.bytedance.sdk.component.seu.Zd zd2 = this.rHn;
            if (zd2 != null && zd2.getWebView() != null) {
                com.bytedance.sdk.openadsdk.Zd.YB EW2 = new com.bytedance.sdk.openadsdk.Zd.YB(this.oIF, this.rHn.getWebView(), new NP(this.Zw, this.oIF, this.MP, this), this.eZ).EW(true);
                this.vWG = EW2;
                EW2.EW(this.MP);
                com.bytedance.sdk.openadsdk.common.Zd EW3 = WDI.EW(this.oIF, this.rHn, this.DF, this.MP);
                this.FEW = EW3;
                if (EW3 != null) {
                    EW3.EW(this.MP);
                }
                WDI.EW(this.oIF, this.rHn);
            }
            seu();
            this.rHn.setLandingPage(true);
            this.rHn.setTag(this.MP);
            this.rHn.setMaterialMeta(this.oIF.yf());
            com.bytedance.sdk.openadsdk.core.widget.EW.oA oAVar = new com.bytedance.sdk.openadsdk.core.widget.EW.oA(com.bytedance.sdk.openadsdk.core.PS.EW(), this.Ps, this.oIF.QK(), this.FEW, this.vWG, true) { // from class: com.bytedance.sdk.openadsdk.core.model.Mw.7
                @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    Mw.this.AJB();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
                public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                    super.onPageStarted(webView, str, bitmap);
                    Mw.this.xW.YB();
                    Mw.this.KW = System.currentTimeMillis();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i, String str, String str2) {
                    boolean z;
                    boolean z2;
                    super.onReceivedError(webView, i, str, str2);
                    String Zd = com.bytedance.sdk.openadsdk.core.widget.EW.oA.Zd(str2);
                    boolean z3 = false;
                    if (this.bTk != null) {
                        if (webView != null && str2 != null && str2.equals(webView.getUrl())) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.bTk.EW(webView, i, str, str2, com.bytedance.sdk.openadsdk.core.widget.EW.oA.Zd(str2), z2);
                    }
                    if (Zd != null && Zd.startsWith(AppearanceType.IMAGE)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (Zd != null && Zd.startsWith(DownloadInfo.EXT_MP4)) {
                        z3 = true;
                    }
                    if (!z && !z3 && !Mw.this.nY.get()) {
                        Mw.this.ypP();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
                public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                    if (sslErrorHandler != null) {
                        Mw.this.ypP();
                    }
                    super.onReceivedSslError(webView, sslErrorHandler, sslError);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                    try {
                        if (TextUtils.isEmpty(Mw.this.ktR)) {
                            return super.shouldInterceptRequest(webView, str);
                        }
                        Mw.AJB(Mw.this);
                        WebResourceResponseModel EW4 = com.bytedance.sdk.openadsdk.oIF.NP.EW().EW(Mw.this.Yx, Mw.this.ktR, str);
                        if (EW4 != null && EW4.getWebResourceResponse() != null) {
                            Mw.ypP(Mw.this);
                            return EW4.getWebResourceResponse();
                        }
                        if (EW4 != null && EW4.getMsg() == 2) {
                            Mw.dms(Mw.this);
                        }
                        return super.shouldInterceptRequest(webView, str);
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.ypP.EW("LandingPageModel", "shouldInterceptRequest url error", th);
                        return super.shouldInterceptRequest(webView, str);
                    }
                }
            };
            this.pi = oAVar;
            this.rHn.setWebViewClient(oAVar);
            this.pi.EW(this.oIF);
            this.pi.EW(this.MP);
            this.rHn.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.EW.Zd(this.Ps, this.vWG, this.FEW) { // from class: com.bytedance.sdk.openadsdk.core.model.Mw.8
                @Override // com.bytedance.sdk.openadsdk.core.widget.EW.Zd, android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i) {
                    super.onProgressChanged(webView, i);
                    if (Mw.this.DF != null && !Mw.this.DF.isFinishing() && i == 100) {
                        Mw.this.AJB();
                    }
                    if (Mw.this.rkJ != null) {
                        Mw.this.rkJ.EW(i);
                    }
                }
            });
            if (this.Uo == null) {
                this.Uo = com.bytedance.sdk.openadsdk.UtC.EW.EW.oIF.EW(com.bytedance.sdk.openadsdk.core.PS.EW(), this.oIF, this.MP);
            }
            this.rHn.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.core.model.Mw.9
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                    if (Mw.this.Uo != null) {
                        Mw.this.Uo.Zd();
                    }
                }
            });
            com.bytedance.sdk.component.seu.Zd zd3 = this.rHn;
            zd3.setUserAgentString(com.bytedance.sdk.openadsdk.utils.Mw.EW(zd3.getWebView(), (int) BuildConfig.VERSION_CODE));
            int i = Build.VERSION.SDK_INT;
            this.rHn.setMixedContentMode(0);
            if (i >= 23) {
                this.rHn.getWebView().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.model.Mw.10
                    @Override // android.view.View.OnScrollChangeListener
                    public void onScrollChange(View view, int i2, int i3, int i4, int i5) {
                        if (Mw.this.vWG != null) {
                            Mw.this.vWG.NP(i3);
                        }
                    }
                });
            }
            this.rHn.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.model.Mw.11
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if ((!Mw.this.kso || Mw.oIF(Mw.this.oIF)) && !Mw.Zd(Mw.this.oIF)) {
                        Mw.this.Wd.onTouch(view, motionEvent);
                    }
                    if ((!Mw.this.kso || Mw.oIF(Mw.this.oIF)) && !Mw.Zd(Mw.this.oIF) && motionEvent.getAction() == 1 && Mw.this.Wd.oIF()) {
                        Mw.this.rHn.getWebView().performClick();
                        Mw.this.kso = true;
                    }
                    if (Mw.this.vWG != null) {
                        Mw.this.vWG.EW(motionEvent);
                    }
                    if (Mw.this.FEW != null) {
                        Mw.this.FEW.EW(motionEvent);
                        return false;
                    }
                    return false;
                }
            });
            this.rHn.getWebView().setOnClickListener(this.Wd);
            com.bytedance.sdk.openadsdk.Zd.lc.EW(this.oIF, this.MP, this.eZ);
            com.bytedance.sdk.openadsdk.utils.UtC.EW(this.rHn, this.oIF.eZ());
            this.uZU = true;
        }
        if (this.rHn == null || (ypp = this.rkJ) == null) {
            return;
        }
        ypp.EW();
    }

    private void dms() {
        if ((lc(this.oIF) || Zd(this.oIF)) && (this.DF instanceof com.bytedance.sdk.openadsdk.core.Wd.Zd.NP)) {
            this.xW.YB();
            this.xW.ypP();
        }
    }

    public static boolean oA(UtC utC) {
        return lc(utC) && !dZO(utC);
    }

    public static boolean oIF(UtC utC) {
        if (utC != null) {
            return utC.Mw() == 19 || utC.Mw() == 20;
        }
        return false;
    }

    private void seu() {
        DF df = new DF(this.DF);
        this.Ps = df;
        df.NP(this.rHn).lc(this.oIF.QK()).Zd(this.oIF.yh()).EW(this.oIF).NP(Zd(this.oIF) ? this.jio : -1).EW(this.oIF.jio()).NP(this.MP).oA(this.oIF.NG()).EW(this.rHn).EW(new com.bytedance.sdk.openadsdk.core.widget.bTk() { // from class: com.bytedance.sdk.openadsdk.core.model.Mw.12
            @Override // com.bytedance.sdk.openadsdk.core.widget.bTk
            public void EW() {
                if (Mw.Zd(Mw.this.oIF) && (Mw.this.DF instanceof com.bytedance.sdk.openadsdk.core.Wd.Zd.NP)) {
                    ((com.bytedance.sdk.openadsdk.core.Wd.Zd.NP) Mw.this.DF).c_();
                } else if (Mw.this.pi != null) {
                    Mw.this.pi.NP();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    public void ypP() {
        if (this.nY.get()) {
            return;
        }
        dms();
        this.qcH.set(true);
        this.xW.dZO();
        com.bytedance.sdk.openadsdk.common.ypP ypp = this.rkJ;
        if (ypp != null) {
            ypp.NP();
        }
        if (Zd(this.oIF)) {
            com.bytedance.sdk.openadsdk.Zd.lc.EW(System.currentTimeMillis(), this.oIF, this.MP, "show_agg_backup");
            View view = this.PS;
            if (view != null) {
                view.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.PS.getLayoutParams();
                layoutParams.addRule(13);
                layoutParams.addRule(10, 0);
                this.PS.setLayoutParams(layoutParams);
                RelativeLayout relativeLayout = this.bTk;
                if (relativeLayout != null) {
                    relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.model.Mw.2
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        this.Mw.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.Mw.getLayoutParams();
        layoutParams2.addRule(13);
        layoutParams2.addRule(10, 0);
        this.Mw.setLayoutParams(layoutParams2);
        if (this.oIF.vx() != null && !TextUtils.isEmpty(this.oIF.vx().EW())) {
            com.bytedance.sdk.openadsdk.PS.lc.EW().EW(this.oIF.vx().EW(), this.oIF.vx().NP(), this.oIF.vx().lc(), this.fg, this.oIF);
        }
        this.UtC.setText(this.oIF.pi());
        this.du.setText(this.oIF.AVU());
        if (this.phC != null) {
            NP();
            this.phC.setClickable(true);
            this.phC.setOnClickListener(this.dms);
            this.phC.setOnTouchListener(this.dms);
        }
    }

    public void NP() {
        UtC utC = this.oIF;
        if (utC == null || TextUtils.isEmpty(utC.sq())) {
            return;
        }
        this.phC.setText(this.oIF.sq());
    }

    public boolean lc() {
        return this.oIF.Gx() == 15 || this.oIF.Gx() == 16;
    }

    public void Zd() {
        FrameLayout frameLayout = this.fH;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
            View view = this.MsH;
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    public void oA() {
        com.bytedance.sdk.component.seu.Zd zd;
        com.bytedance.sdk.openadsdk.Zd.YB yb = this.vWG;
        if (yb != null && (zd = this.rHn) != null) {
            yb.EW(zd);
        }
        Handler handler = this.Jjt;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        ObjectAnimator objectAnimator = this.AJB;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.AJB.cancel();
        }
        ObjectAnimator objectAnimator2 = this.YB;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllUpdateListeners();
            this.YB.cancel();
        }
        com.bytedance.sdk.openadsdk.common.ypP ypp = this.rkJ;
        if (ypp != null) {
            ypp.NP();
        }
        ObjectAnimator objectAnimator3 = this.seu;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
        }
        com.bytedance.sdk.component.seu.Zd zd2 = this.rHn;
        if (zd2 != null) {
            com.bytedance.sdk.openadsdk.core.WDI.EW(zd2.getWebView());
        }
        this.rHn = null;
        DF df = this.Ps;
        if (df != null) {
            df.YB();
        }
        com.bytedance.sdk.openadsdk.Zd.YB yb2 = this.vWG;
        if (yb2 != null) {
            yb2.lc(true);
        }
        if (!TextUtils.isEmpty(this.ktR) && this.uZU) {
            lc.EW.EW(this.XDO, this.oKp, this.oIF);
        }
        com.bytedance.sdk.openadsdk.oIF.NP.EW().EW(this.Yx);
    }

    public static boolean NP(UtC utC) {
        return utC != null && utC.ktR() == 3 && utC.Mw() == 6 && !rHn.NP(utC) && utC.Prr() == 1 && (utC.sZ() == 0.0f || utC.sZ() == 100.0f);
    }

    public static boolean lc(UtC utC) {
        if (utC == null) {
            return false;
        }
        if (dZO(utC)) {
            return true;
        }
        return utC.ktR() == 3 && utC.Mw() == 5 && !rHn.NP(utC) && (utC.sZ() == 0.0f || utC.sZ() == 100.0f);
    }

    public void EW(ui9.a aVar) {
        this.ypP = aVar;
    }

    public void bTk() {
        DF df = this.Ps;
        if (df != null) {
            df.AJB();
        }
        com.bytedance.sdk.openadsdk.Zd.YB yb = this.vWG;
        if (yb != null) {
            yb.oIF();
        }
    }

    public void oIF() {
        com.bytedance.sdk.openadsdk.Zd.YB yb = this.vWG;
        if (yb != null) {
            yb.dZO();
        }
    }

    public void EW() {
        long EW2;
        View view;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        com.bytedance.sdk.component.seu.Zd zd = (com.bytedance.sdk.component.seu.Zd) this.WDI.findViewById(com.bytedance.sdk.openadsdk.utils.dms.phC);
        this.rHn = zd;
        if (zd != null && !UtC.EW(this.oIF)) {
            this.rHn.f_();
        } else {
            jio.EW((View) this.rHn, 8);
        }
        this.fH = (FrameLayout) this.WDI.findViewById(com.bytedance.sdk.openadsdk.utils.dms.fg);
        this.rkJ = (com.bytedance.sdk.openadsdk.common.ypP) this.WDI.findViewById(com.bytedance.sdk.openadsdk.utils.dms.rkJ);
        this.XiW = this.WDI.findViewById(com.bytedance.sdk.openadsdk.utils.dms.Ps);
        this.PVN = (ImageView) this.WDI.findViewById(com.bytedance.sdk.openadsdk.utils.dms.rHn);
        this.MsH = this.WDI.findViewById(com.bytedance.sdk.openadsdk.utils.dms.xW);
        this.NP = (FrameLayout) this.WDI.findViewById(com.bytedance.sdk.openadsdk.utils.dms.UtC);
        this.EW = (ImageView) this.WDI.findViewById(com.bytedance.sdk.openadsdk.utils.dms.du);
        this.bTk = (RelativeLayout) this.WDI.findViewById(com.bytedance.sdk.openadsdk.utils.dms.fH);
        this.lc = (TextView) this.WDI.findViewById(com.bytedance.sdk.openadsdk.utils.dms.oPi);
        this.Zd = (FrameLayout) this.WDI.findViewById(com.bytedance.sdk.openadsdk.utils.dms.AJB);
        View findViewById = this.WDI.findViewById(com.bytedance.sdk.openadsdk.utils.dms.XiW);
        this.Mw = findViewById;
        if (findViewById == null) {
            this.Mw = this.WDI.findViewById(com.bytedance.sdk.openadsdk.utils.dms.jio);
        }
        this.PS = this.DF.findViewById(com.bytedance.sdk.openadsdk.utils.dms.PVN);
        this.UtC = (TextView) this.WDI.findViewById(com.bytedance.sdk.openadsdk.utils.dms.KW);
        this.du = (TextView) this.WDI.findViewById(com.bytedance.sdk.openadsdk.utils.dms.nY);
        this.fg = (com.bytedance.sdk.openadsdk.core.widget.PS) this.WDI.findViewById(com.bytedance.sdk.openadsdk.utils.dms.MsH);
        this.phC = (TextView) this.WDI.findViewById(com.bytedance.sdk.openadsdk.utils.dms.DF);
        if (this.lc != null && this.oIF.seu() != null) {
            this.lc.setText(this.oIF.seu().oA());
        }
        this.oA = this.WDI.findViewById(com.bytedance.sdk.openadsdk.utils.dms.MP);
        if ((lc(this.oIF) || NP(this.oIF) || Zd(this.oIF)) && this.oIF.seu() != null) {
            View view2 = this.oA;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            if (Zd(this.oIF)) {
                EW2 = this.oIF.seu().lc();
            } else {
                EW2 = this.oIF.seu().EW();
            }
            com.bytedance.sdk.openadsdk.core.Wd.lc().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.model.Mw.6
                @Override // java.lang.Runnable
                public void run() {
                    if (!Mw.this.nY.get()) {
                        Mw mw = Mw.this;
                        com.bytedance.sdk.openadsdk.Zd.lc.EW(mw.oIF, mw.MP, System.currentTimeMillis() - Mw.this.KW, false);
                        Mw.this.ypP();
                    }
                }
            }, EW2 * 1000);
        }
        dZO();
        if (NP(this.oIF)) {
            Wd();
            if (!lc()) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.fH.getLayoutParams();
                layoutParams.weight = 2.33f;
                this.fH.setLayoutParams(layoutParams);
            }
        }
        if ((lc(this.oIF) || Zd(this.oIF)) && (view = this.MsH) != null) {
            view.setVisibility(8);
        }
        com.bytedance.sdk.openadsdk.common.ypP ypp = this.rkJ;
        if (ypp != null) {
            ypp.EW(this.oIF);
        }
        lc.EW.EW(SystemClock.elapsedRealtime() - elapsedRealtime, this.oIF, this.MP, this.Yx, this.ktR);
    }

    public static boolean seu(UtC utC) {
        return (utC == null || !com.bytedance.sdk.openadsdk.core.PS.Zd().phC() || !utC.WDI() || NP(utC) || lc(utC) || Zd(utC)) ? false : true;
    }

    public static boolean dZO(UtC utC) {
        return utC != null && utC.Mw() == 19;
    }

    public static boolean EW(UtC utC) {
        if (utC == null || dZO(utC)) {
            return false;
        }
        return lc(utC) || NP(utC) || Zd(utC);
    }

    public void EW(float f) {
        try {
            this.xW.seu();
        } catch (Throwable unused) {
        }
    }
}
