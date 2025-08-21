package com.bytedance.sdk.component.seu;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.DownloadListener;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import com.bytedance.sdk.component.seu.EW;
import com.bytedance.sdk.component.utils.fg;
import com.bytedance.sdk.component.utils.ypP;
import com.snaptube.extractor.pluginlib.models.Format;
import com.vungle.ads.internal.model.AdPayload;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Zd extends FrameLayout {
    private static lc MsH;
    private boolean AJB;
    private com.bytedance.sdk.component.seu.NP.EW EW;
    private List<String> Jjt;
    private long KW;
    private float Mw;
    private String NP;
    private float PS;
    private InterfaceC0125Zd PVN;
    private AttributeSet Ps;
    private float UtC;
    private com.bytedance.sdk.component.seu.EW Wd;
    private AtomicBoolean XiW;
    private volatile WebView YB;
    private boolean Zd;
    private float bTk;
    private long dZO;
    private EW.InterfaceC0124EW dms;
    private int du;
    private AtomicBoolean fH;
    private NP fg;
    private JSONObject lc;
    private long nY;
    private float oA;
    private long oIF;
    private fg phC;
    private Context rHn;
    private AtomicBoolean rkJ;
    private long seu;
    private View ypP;

    /* loaded from: classes.dex */
    public static class EW extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(final WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            if (Build.VERSION.SDK_INT < 26) {
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
            }
            if (webView != null) {
                webView.post(new Runnable() { // from class: com.bytedance.sdk.component.seu.Zd.EW.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            ViewGroup viewGroup = (ViewGroup) webView.getParent();
                            if (viewGroup != null) {
                                viewGroup.removeView(webView);
                            }
                            webView.destroy();
                        } catch (Exception unused) {
                        }
                    }
                });
                return true;
            }
            return true;
        }
    }

    /* loaded from: classes.dex */
    public interface NP {
    }

    /* renamed from: com.bytedance.sdk.component.seu.Zd$Zd  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0125Zd {
    }

    /* loaded from: classes.dex */
    public interface lc {
        WebView createWebView(Context context, AttributeSet attributeSet, int i);
    }

    public Zd(Context context) {
        this(EW(context), false);
    }

    private void Jjt() {
        if (this.YB == null) {
            return;
        }
        try {
            this.YB.removeJavascriptInterface("searchBoxJavaBridge_");
            this.YB.removeJavascriptInterface("accessibility");
            this.YB.removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable unused) {
        }
    }

    private void Mw() {
        try {
            WebSettings settings = this.YB.getSettings();
            if (settings != null) {
                settings.setSavePassword(false);
            }
        } catch (Throwable unused) {
        }
    }

    private void PS() {
        if (this.phC == null) {
            this.XiW.set(false);
            this.phC = new fg(getContext());
        }
        new Object() { // from class: com.bytedance.sdk.component.seu.Zd.1
        };
        this.XiW.set(true);
    }

    private static void lc(Context context) {
    }

    public static void setDataDirectorySuffix(String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            WebView.setDataDirectorySuffix(str);
        }
    }

    public static void setWebViewProvider(lc lcVar) {
        MsH = lcVar;
    }

    public void AJB() {
        try {
            this.YB.clearHistory();
        } catch (Throwable unused) {
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void EW(boolean z, int i, int i2, List<Integer> list, int i3, List<String> list2) {
        if (z && this.YB != null && (this.YB instanceof com.bytedance.sdk.component.seu.lc)) {
            this.Wd = new com.bytedance.sdk.component.seu.EW(this.rHn, i, i2, list, i3);
            this.Jjt = list2;
            if (!TextUtils.isEmpty(this.NP)) {
                this.Wd.EW(this.NP);
            }
            ((com.bytedance.sdk.component.seu.lc) this.YB).setArbitrageTouchListener(this.Wd);
            this.dms = this.Wd.EW();
        }
    }

    public void NP() {
        if (this.YB != null) {
            removeAllViews();
            setBackground(null);
            try {
                this.YB.setId(520093704);
            } catch (Throwable unused) {
            }
            addView(this.YB, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public void Wd() {
        try {
            this.YB.pauseTimers();
        } catch (Throwable unused) {
        }
    }

    public void YB() {
        if (this.YB == null) {
            return;
        }
        try {
            this.YB.onPause();
        } catch (Throwable unused) {
        }
    }

    public void Zd() {
        try {
            this.YB.reload();
        } catch (Throwable unused) {
        }
    }

    public void a_(String str) {
        try {
            setJavaScriptEnabled(str);
            this.YB.loadUrl(str);
        } catch (Throwable unused) {
        }
    }

    public void bTk() {
        try {
            this.YB.goBack();
        } catch (Throwable unused) {
        }
    }

    public void b_(String str) {
        try {
            this.YB.removeJavascriptInterface(str);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.YB == null) {
            return;
        }
        try {
            this.YB.computeScroll();
        } catch (Throwable unused) {
        }
    }

    public void dZO() {
        try {
            this.YB.goForward();
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    public void dms() {
        try {
            this.YB.clearView();
        } catch (Throwable unused) {
        }
    }

    public void f_() {
        try {
            this.YB = EW(this.Ps, 0);
            NP();
            NP(EW(this.rHn));
        } catch (Throwable th) {
            ypP.EW("SSWebView.TAG", "initWebview: " + th.getMessage());
        }
    }

    public View getArbitrageLoadingView() {
        return this.ypP;
    }

    public int getContentHeight() {
        if (this.YB == null) {
            return 0;
        }
        try {
            return this.YB.getContentHeight();
        } catch (Throwable unused) {
            return 1;
        }
    }

    public long getLandingPageClickBegin() {
        return this.KW;
    }

    public long getLandingPageClickEnd() {
        return this.nY;
    }

    public com.bytedance.sdk.component.seu.NP.EW getMaterialMeta() {
        return this.EW;
    }

    public String getOriginalUrl() {
        String url;
        if (this.YB == null) {
            return null;
        }
        try {
            String originalUrl = this.YB.getOriginalUrl();
            if (originalUrl != null && originalUrl.startsWith("data:text/html") && (url = this.YB.getUrl()) != null) {
                if (url.startsWith(AdPayload.FILE_SCHEME)) {
                    return url;
                }
                return originalUrl;
            }
            return originalUrl;
        } catch (Throwable unused) {
            return null;
        }
    }

    public int getProgress() {
        if (this.YB == null) {
            return 0;
        }
        try {
            return this.YB.getProgress();
        } catch (Throwable unused) {
            return 100;
        }
    }

    public String getUrl() {
        if (this.YB == null) {
            return null;
        }
        try {
            return this.YB.getUrl();
        } catch (Throwable unused) {
            return null;
        }
    }

    public String getUserAgentString() {
        if (this.YB == null) {
            return "";
        }
        try {
            return this.YB.getSettings().getUserAgentString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public WebView getWebView() {
        return this.YB;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    public boolean oA() {
        if (this.YB == null) {
            return false;
        }
        try {
            return this.YB.canGoBack();
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean oIF() {
        if (this.YB == null) {
            return false;
        }
        try {
            return this.YB.canGoForward();
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.fH.set(true);
        if (this.rkJ.get() && !this.XiW.get()) {
            PS();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.fH.set(false);
    }

    @Override // android.view.ViewGroup
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ViewParent EW2;
        try {
            EW(motionEvent);
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            if ((motionEvent.getActionMasked() == 2 || motionEvent.getActionMasked() == 0) && this.AJB && (EW2 = EW(this)) != null) {
                EW2.requestDisallowInterceptTouchEvent(true);
            }
            return onInterceptTouchEvent;
        } catch (Throwable unused) {
            return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        try {
            this.YB.removeAllViews();
        } catch (Throwable unused) {
        }
    }

    public void setAllowFileAccess(boolean z) {
        try {
            this.YB.getSettings().setAllowFileAccess(z);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        try {
            super.setAlpha(f);
            this.YB.setAlpha(f);
        } catch (Throwable unused) {
        }
    }

    public void setAppCacheEnabled(boolean z) {
        try {
            this.YB.getSettings().setAppCacheEnabled(z);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        try {
            this.YB.setBackgroundColor(i);
        } catch (Throwable unused) {
        }
    }

    public void setBuiltInZoomControls(boolean z) {
        try {
            this.YB.getSettings().setBuiltInZoomControls(z);
        } catch (Throwable unused) {
        }
    }

    public void setCacheMode(int i) {
        try {
            this.YB.getSettings().setCacheMode(i);
        } catch (Throwable unused) {
        }
    }

    public void setCalculationMethod(int i) {
        this.du = i;
    }

    public void setDatabaseEnabled(boolean z) {
        try {
            this.YB.getSettings().setDatabaseEnabled(z);
        } catch (Throwable unused) {
        }
    }

    public void setDeepShakeValue(float f) {
        this.PS = f;
    }

    public void setDefaultFontSize(int i) {
        try {
            this.YB.getSettings().setDefaultFontSize(i);
        } catch (Throwable unused) {
        }
    }

    public void setDefaultTextEncodingName(String str) {
        try {
            this.YB.getSettings().setDefaultTextEncodingName(str);
        } catch (Throwable unused) {
        }
    }

    public void setDisplayZoomControls(boolean z) {
        try {
            this.YB.getSettings().setDisplayZoomControls(z);
        } catch (Throwable unused) {
        }
    }

    public void setDomStorageEnabled(boolean z) {
        try {
            this.YB.getSettings().setDomStorageEnabled(z);
        } catch (Throwable unused) {
        }
    }

    public void setDownloadListener(DownloadListener downloadListener) {
        try {
            this.YB.setDownloadListener(downloadListener);
        } catch (Throwable unused) {
        }
    }

    public void setIsPreventTouchEvent(boolean z) {
        this.AJB = z;
    }

    public void setJavaScriptCanOpenWindowsAutomatically(boolean z) {
        try {
            this.YB.getSettings().setJavaScriptCanOpenWindowsAutomatically(z);
        } catch (Throwable unused) {
        }
    }

    public void setJavaScriptEnabled(boolean z) {
        try {
            this.YB.getSettings().setJavaScriptEnabled(z);
        } catch (Throwable unused) {
        }
    }

    public void setLandingPage(boolean z) {
        this.Zd = z;
    }

    public void setLandingPageClickBegin(long j) {
        this.KW = j;
    }

    public void setLandingPageClickEnd(long j) {
        this.nY = j;
    }

    @Override // android.view.View
    public void setLayerType(int i, Paint paint) {
        try {
            this.YB.setLayerType(i, paint);
        } catch (Throwable unused) {
        }
    }

    public void setLayoutAlgorithm(WebSettings.LayoutAlgorithm layoutAlgorithm) {
        try {
            this.YB.getSettings().setLayoutAlgorithm(layoutAlgorithm);
        } catch (Throwable unused) {
        }
    }

    public void setLoadWithOverviewMode(boolean z) {
        try {
            this.YB.getSettings().setLoadWithOverviewMode(z);
        } catch (Throwable unused) {
        }
    }

    public void setMaterialMeta(com.bytedance.sdk.component.seu.NP.EW ew) {
        this.EW = ew;
    }

    public void setMixedContentMode(int i) {
        try {
            this.YB.getSettings().setMixedContentMode(i);
        } catch (Throwable unused) {
        }
    }

    public void setNetworkAvailable(boolean z) {
        try {
            this.YB.setNetworkAvailable(z);
        } catch (Throwable unused) {
        }
    }

    public void setOnShakeListener(NP np) {
        this.fg = np;
    }

    @Override // android.view.View
    public void setOverScrollMode(int i) {
        try {
            this.YB.setOverScrollMode(i);
            super.setOverScrollMode(i);
        } catch (Throwable unused) {
        }
    }

    public void setRecycler(boolean z) {
        if (this.YB != null && (this.YB instanceof com.bytedance.sdk.component.seu.lc)) {
            ((com.bytedance.sdk.component.seu.lc) this.YB).setRecycler(z);
        }
    }

    public void setShakeValue(float f) {
        this.Mw = f;
    }

    public void setSupportZoom(boolean z) {
        try {
            this.YB.getSettings().setSupportZoom(z);
        } catch (Throwable unused) {
        }
    }

    public void setTag(String str) {
        this.NP = str;
        com.bytedance.sdk.component.seu.EW ew = this.Wd;
        if (ew != null) {
            ew.EW(str);
        }
    }

    public void setTouchStateListener(InterfaceC0125Zd interfaceC0125Zd) {
        this.PVN = interfaceC0125Zd;
    }

    public void setUseWideViewPort(boolean z) {
        try {
            this.YB.getSettings().setUseWideViewPort(z);
        } catch (Throwable unused) {
        }
    }

    public void setUserAgentString(String str) {
        try {
            this.YB.getSettings().setUserAgentString(str);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        try {
            super.setVisibility(i);
            this.YB.setVisibility(i);
        } catch (Throwable unused) {
        }
    }

    public void setWebChromeClient(WebChromeClient webChromeClient) {
        try {
            this.YB.setWebChromeClient(webChromeClient);
        } catch (Throwable unused) {
        }
    }

    public void setWebViewClient(WebViewClient webViewClient) {
        try {
            if (webViewClient instanceof InterfaceC0125Zd) {
                setTouchStateListener((InterfaceC0125Zd) webViewClient);
            } else {
                setTouchStateListener(null);
            }
            if (webViewClient == null) {
                webViewClient = new EW();
            }
            this.YB.setWebViewClient(new oA(this.dms, webViewClient, this.Jjt));
        } catch (Throwable unused) {
        }
    }

    public void setWriggleValue(float f) {
        this.UtC = f;
    }

    public void seu() {
        if (this.YB != null) {
            this.YB.onResume();
        }
    }

    public void ypP() {
        if (this.YB == null) {
            return;
        }
        try {
            this.YB.destroy();
        } catch (Throwable unused) {
        }
    }

    public Zd(Context context, boolean z) {
        super(EW(context));
        this.oA = 0.0f;
        this.bTk = 0.0f;
        this.oIF = 0L;
        this.dZO = 0L;
        this.seu = 0L;
        this.AJB = false;
        this.Mw = 20.0f;
        this.UtC = 50.0f;
        this.fH = new AtomicBoolean();
        this.rkJ = new AtomicBoolean();
        this.XiW = new AtomicBoolean();
        this.rHn = context;
        if (z) {
            return;
        }
        try {
            this.YB = EW((AttributeSet) null, 0);
            NP();
        } catch (Throwable unused) {
        }
        NP(EW(context));
    }

    private void setJavaScriptEnabled(String str) {
        WebSettings settings;
        try {
            if (TextUtils.isEmpty(str) || (settings = this.YB.getSettings()) == null) {
                return;
            }
            if (Uri.parse(str).getScheme().equalsIgnoreCase("file")) {
                settings.setJavaScriptEnabled(false);
            } else {
                settings.setJavaScriptEnabled(true);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public String getTag() {
        return this.NP;
    }

    public void lc() {
        try {
            this.YB.stopLoading();
        } catch (Throwable unused) {
        }
    }

    private static boolean lc(View view) {
        try {
            Class<?> loadClass = view.getClass().getClassLoader().loadClass("android.support.v4.view.ScrollingView");
            if (loadClass != null) {
                if (loadClass.isInstance(view)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        try {
            Class<?> loadClass2 = view.getClass().getClassLoader().loadClass("androidx.core.view.ScrollingView");
            if (loadClass2 != null) {
                return loadClass2.isInstance(view);
            }
            return false;
        } catch (Throwable unused2) {
            return false;
        }
    }

    private void NP(Context context) {
        lc(context);
        Mw();
        Jjt();
    }

    public void EW(boolean z, View view) {
        if (z) {
            this.ypP = view;
            if (view == null || view.getParent() != null) {
                return;
            }
            addView(this.ypP, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    private static boolean NP(View view) {
        try {
            Class<?> loadClass = view.getClass().getClassLoader().loadClass("android.support.v4.view.ViewPager");
            if (loadClass != null) {
                if (loadClass.isInstance(view)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        try {
            Class<?> loadClass2 = view.getClass().getClassLoader().loadClass("androidx.viewpager.widget.ViewPager");
            if (loadClass2 != null) {
                return loadClass2.isInstance(view);
            }
            return false;
        } catch (Throwable unused2) {
            return false;
        }
    }

    private WebView EW(AttributeSet attributeSet, int i) {
        lc lcVar = MsH;
        if (lcVar != null) {
            return lcVar.createWebView(getContext(), attributeSet, i);
        }
        if (attributeSet == null) {
            return new WebView(EW(this.rHn));
        }
        return new WebView(EW(this.rHn), attributeSet);
    }

    private static Context EW(Context context) {
        return Build.VERSION.SDK_INT < 23 ? context.createConfigurationContext(new Configuration()) : context;
    }

    @TargetApi(19)
    public void EW(String str, Map<String, String> map) {
        try {
            setJavaScriptEnabled(str);
            this.YB.loadUrl(str, map);
        } catch (Throwable unused) {
        }
    }

    public void EW(String str, String str2, String str3, String str4, String str5) {
        try {
            setJavaScriptEnabled(str);
            this.YB.loadDataWithBaseURL(str, str2, str3, str4, str5);
        } catch (Throwable unused) {
        }
    }

    public void EW(boolean z) {
        try {
            this.YB.clearCache(z);
        } catch (Throwable unused) {
        }
    }

    public ViewParent EW(View view) {
        ViewParent parent = view.getParent();
        if ((parent instanceof AbsListView) || (parent instanceof ScrollView) || (parent instanceof HorizontalScrollView) || !(parent instanceof View)) {
            return parent;
        }
        View view2 = (View) parent;
        return (NP(view2) || lc(view2)) ? parent : EW(view2);
    }

    @SuppressLint({"JavascriptInterface"})
    public void EW(Object obj, String str) {
        try {
            this.YB.addJavascriptInterface(obj, str);
        } catch (Throwable unused) {
        }
    }

    private void EW(MotionEvent motionEvent) {
        if (!this.Zd || this.EW == null) {
            return;
        }
        if ((this.NP != null || this.lc != null) && motionEvent != null) {
            try {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action == 1 || action == 3) {
                        this.lc.put("start_x", String.valueOf(this.oA));
                        this.lc.put("start_y", String.valueOf(this.bTk));
                        this.lc.put("offset_x", String.valueOf(motionEvent.getRawX() - this.oA));
                        this.lc.put("offset_y", String.valueOf(motionEvent.getRawY() - this.bTk));
                        this.lc.put("url", String.valueOf(getUrl()));
                        this.lc.put(Format.Fields.TAG, "");
                        this.dZO = System.currentTimeMillis();
                        if (this.YB != null) {
                            this.nY = this.dZO;
                        }
                        this.lc.put("down_time", this.oIF);
                        this.lc.put("up_time", this.dZO);
                        if (com.bytedance.sdk.component.seu.EW.EW.EW().NP() != null) {
                            long j = this.seu;
                            long j2 = this.oIF;
                            if (j != j2) {
                                this.seu = j2;
                                com.bytedance.sdk.component.seu.EW.EW.EW().NP().EW(this.EW, this.NP, "in_web_click", this.lc, this.dZO - this.oIF);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.oA = motionEvent.getRawX();
                this.bTk = motionEvent.getRawY();
                this.oIF = System.currentTimeMillis();
                this.lc = new JSONObject();
                if (this.YB == null) {
                    return;
                }
                this.KW = this.oIF;
            } catch (Throwable unused) {
            }
        }
    }
}
