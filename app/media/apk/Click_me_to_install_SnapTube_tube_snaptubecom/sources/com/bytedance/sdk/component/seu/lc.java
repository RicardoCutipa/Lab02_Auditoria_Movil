package com.bytedance.sdk.component.seu;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.seu.Zd;
import com.bytedance.sdk.component.utils.ypP;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
public class lc extends WebView {
    public long EW;
    private final HashSet<String> NP;
    private boolean Zd;
    private EW bTk;
    private boolean lc;
    private boolean oA;

    public lc(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.NP = new HashSet<>();
        this.EW = System.currentTimeMillis();
        EW();
    }

    private void EW() {
        WebSettings settings = getSettings();
        settings.setSupportZoom(false);
        settings.setDisplayZoomControls(false);
        settings.setBuiltInZoomControls(false);
        settings.setSupportMultipleWindows(false);
        settings.setAllowFileAccess(false);
        settings.setSavePassword(false);
        setWebViewClient(new Zd.EW());
    }

    private void NP() {
        if (this.lc) {
            return;
        }
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this);
        }
        setOnClickListener(null);
        setOnTouchListener(null);
        Iterator<String> it2 = this.NP.iterator();
        while (it2.hasNext()) {
            super.removeJavascriptInterface(it2.next());
        }
    }

    @Override // android.webkit.WebView
    public void addJavascriptInterface(Object obj, String str) {
        toString();
        if (!this.lc && !this.oA) {
            super.addJavascriptInterface(obj, str);
            this.NP.add(str);
            return;
        }
        ypP.EW("TTAD.PangleWebView", "addJavascriptInterface: has destroyed or has recycler");
    }

    @Override // android.webkit.WebView
    public void clearCache(boolean z) {
        if (!this.lc && !this.oA) {
            super.clearCache(z);
        } else {
            ypP.EW("TTAD.PangleWebView", "clearCache: has destroyed or recycler");
        }
    }

    @Override // android.webkit.WebView
    public void destroy() {
        toString();
        if (this.lc) {
            return;
        }
        this.lc = true;
        NP();
        super.destroy();
    }

    @Override // android.webkit.WebView
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        if (!this.lc && !this.oA) {
            super.evaluateJavascript(str, valueCallback);
        } else if (valueCallback != null) {
            ypP.EW("TTAD.PangleWebView", "evaluateJavascript: has destroyed or recycler, ".concat(String.valueOf(str)));
            valueCallback.onReceiveValue("");
        }
    }

    @Override // android.webkit.WebView
    public void goBack() {
        if (!this.lc && !this.oA) {
            super.goBack();
        } else {
            ypP.EW("TTAD.PangleWebView", "goBack: has destroyed or recycler");
        }
    }

    @Override // android.webkit.WebView
    public void goBackOrForward(int i) {
        if (!this.lc && !this.oA) {
            super.goBackOrForward(i);
        } else {
            ypP.EW("TTAD.PangleWebView", "goBackOrForward: has destroyed or recycler");
        }
    }

    @Override // android.webkit.WebView
    public void goForward() {
        if (!this.lc && !this.oA) {
            super.goForward();
        } else {
            ypP.EW("TTAD.PangleWebView", "goForward: has destroyed or recycler");
        }
    }

    @Override // android.webkit.WebView
    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (!this.lc && !this.oA) {
            super.loadDataWithBaseURL(str, str2, str3, str4, str5);
        } else {
            ypP.EW("TTAD.PangleWebView", "loadDataWithBaseURL: has destroyed or recycler");
        }
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        if (!this.lc && !this.oA) {
            try {
                super.loadUrl(str);
                return;
            } catch (Exception | IncompatibleClassChangeError | NoClassDefFoundError e) {
                ypP.EW("TTAD.PangleWebView", "loadUrl: ", e);
                return;
            }
        }
        ypP.EW("TTAD.PangleWebView", "loadUrl: has destroyed or recycler");
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        toString();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        toString();
        if (this.Zd) {
            destroy();
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void onDraw(Canvas canvas) {
        if (!this.lc && !this.oA) {
            super.onDraw(canvas);
        }
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (!this.lc && !this.oA) {
            super.onMeasure(i, i2);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.webkit.WebView
    public void onPause() {
        if (!this.lc && !this.oA) {
            try {
                super.onPause();
                return;
            } catch (Exception e) {
                ypP.EW("TTAD.PangleWebView", "onPause: ", e);
                return;
            }
        }
        ypP.EW("TTAD.PangleWebView", "onPause: has destroyed or recycler");
    }

    @Override // android.webkit.WebView
    public void onResume() {
        if (!this.lc && !this.oA) {
            try {
                super.onResume();
                return;
            } catch (Exception e) {
                ypP.EW("TTAD.PangleWebView", "onResume: ", e);
                return;
            }
        }
        ypP.EW("TTAD.PangleWebView", "onResume: has destroyed or recycler");
    }

    @Override // android.webkit.WebView
    public void pauseTimers() {
        if (!this.lc && !this.oA) {
            super.pauseTimers();
        }
    }

    @Override // android.webkit.WebView
    public void reload() {
        if (!this.lc && !this.oA) {
            super.reload();
        } else {
            ypP.EW("TTAD.PangleWebView", "reload: has destroyed or recycler");
        }
    }

    @Override // android.webkit.WebView
    public void removeJavascriptInterface(String str) {
        if (!this.lc && !this.oA) {
            super.removeJavascriptInterface(str);
            this.NP.remove(str);
        }
    }

    @Override // android.webkit.WebView
    public void resumeTimers() {
        if (!this.lc && !this.oA) {
            super.resumeTimers();
        }
    }

    public void setArbitrageTouchListener(EW ew) {
        this.bTk = ew;
    }

    public void setDestroyOnDetached(boolean z) {
        this.Zd = z;
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        EW ew = this.bTk;
        if (ew == null) {
            super.setOnTouchListener(onTouchListener);
            return;
        }
        ew.EW(onTouchListener);
        super.setOnTouchListener(this.bTk);
    }

    public void setRecycler(boolean z) {
        this.oA = z;
    }

    @Override // android.webkit.WebView
    public void stopLoading() {
        if (!this.lc && !this.oA) {
            try {
                super.stopLoading();
                return;
            } catch (Exception e) {
                ypP.EW("TTAD.PangleWebView", "stopLoading: ", e);
                return;
            }
        }
        ypP.EW("TTAD.PangleWebView", "stopLoading: has destroyed or recycler");
    }

    public lc(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.NP = new HashSet<>();
        this.EW = System.currentTimeMillis();
        EW();
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str, Map<String, String> map) {
        if (!this.lc && !this.oA) {
            try {
                super.loadUrl(str, map);
                return;
            } catch (Exception | IncompatibleClassChangeError | NoClassDefFoundError e) {
                ypP.EW("TTAD.PangleWebView", "loadUrl: ", e);
                return;
            }
        }
        ypP.EW("TTAD.PangleWebView", "loadUrl: has destroyed or recycler");
    }
}
