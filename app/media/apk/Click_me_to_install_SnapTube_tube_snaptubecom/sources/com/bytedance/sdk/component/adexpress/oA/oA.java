package com.bytedance.sdk.component.adexpress.oA;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.bytedance.sdk.component.EW.XiW;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class oA {
    private static int bTk = 10;
    private static int dZO = 10;
    private static final byte[] oA = new byte[0];
    private static volatile oA seu;
    private final AtomicBoolean oIF = new AtomicBoolean(false);
    private List<com.bytedance.sdk.component.seu.Zd> EW = new ArrayList();
    private List<com.bytedance.sdk.component.seu.Zd> NP = new ArrayList();
    private Map<Integer, lc> lc = new HashMap();
    private Map<Integer, Zd> Zd = new HashMap();

    private oA() {
        com.bytedance.sdk.component.adexpress.EW.EW.lc lc = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc();
        if (lc != null) {
            bTk = lc.AJB();
            dZO = lc.YB();
        }
    }

    public static oA EW() {
        if (seu == null) {
            synchronized (oA.class) {
                try {
                    if (seu == null) {
                        seu = new oA();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return seu;
    }

    private void oIF(com.bytedance.sdk.component.seu.Zd zd) {
        zd.removeAllViews();
        zd.lc();
        zd.setWebChromeClient(null);
        zd.setWebViewClient(null);
        zd.setDownloadListener(null);
        zd.setJavaScriptEnabled(true);
        zd.setAppCacheEnabled(false);
        zd.setSupportZoom(false);
        zd.setUseWideViewPort(true);
        zd.setJavaScriptCanOpenWindowsAutomatically(true);
        zd.setDomStorageEnabled(true);
        zd.setBuiltInZoomControls(false);
        zd.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
        zd.setLoadWithOverviewMode(false);
        zd.setDefaultTextEncodingName("UTF-8");
        zd.setDefaultFontSize(16);
    }

    @UiThread
    public void NP(com.bytedance.sdk.component.seu.Zd zd) {
        if (zd == null) {
            return;
        }
        oIF(zd);
        zd.b_("SDK_INJECT_GLOBAL");
        bTk(zd);
        EW(zd);
    }

    public void Zd(com.bytedance.sdk.component.seu.Zd zd) {
        if (zd == null) {
            return;
        }
        if (this.EW.size() >= bTk) {
            try {
                Context context = zd.getContext();
                if (context instanceof MutableContextWrapper) {
                    ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
                }
                zd.ypP();
            } catch (Throwable th) {
                th.getMessage();
            }
        } else if (this.EW.contains(zd)) {
        } else {
            try {
                Context context2 = zd.getContext();
                if (context2 instanceof MutableContextWrapper) {
                    ((MutableContextWrapper) context2).setBaseContext(context2.getApplicationContext());
                    zd.setRecycler(true);
                    this.EW.add(zd);
                    lc();
                }
            } catch (Throwable th2) {
                lc();
                th2.getMessage();
            }
        }
    }

    public void bTk(com.bytedance.sdk.component.seu.Zd zd) {
        if (zd == null) {
            return;
        }
        lc lcVar = this.lc.get(Integer.valueOf(zd.hashCode()));
        if (lcVar != null) {
            lcVar.EW(null);
        }
        zd.b_("SDK_INJECT_GLOBAL");
    }

    @UiThread
    public void lc(com.bytedance.sdk.component.seu.Zd zd) {
        if (zd == null) {
            return;
        }
        oIF(zd);
        zd.b_("SDK_INJECT_GLOBAL");
        bTk(zd);
        Zd(zd);
    }

    public boolean oA(com.bytedance.sdk.component.seu.Zd zd) {
        if (zd == null) {
            return false;
        }
        try {
            Context context = zd.getContext();
            if (context instanceof MutableContextWrapper) {
                ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
            }
            zd.ypP();
            return true;
        } catch (Throwable th) {
            th.getMessage();
            return true;
        }
    }

    @Nullable
    public com.bytedance.sdk.component.seu.Zd NP(Context context, String str) {
        if (lc() <= 0) {
            return null;
        }
        if (com.bytedance.sdk.component.adexpress.Zd.oA.EW(str) && lc() <= 1) {
            lc();
            return null;
        }
        com.bytedance.sdk.component.seu.Zd remove = this.EW.remove(0);
        if (remove == null) {
            return null;
        }
        try {
            Context context2 = remove.getContext();
            if (context2 instanceof MutableContextWrapper) {
                ((MutableContextWrapper) context2).setBaseContext(context.getApplicationContext());
                remove.setRecycler(false);
                lc();
            }
            return remove;
        } catch (Throwable unused) {
            lc();
            return null;
        }
    }

    public int lc() {
        return this.EW.size();
    }

    @Nullable
    public com.bytedance.sdk.component.seu.Zd EW(Context context, String str) {
        if (Zd() <= 0) {
            return null;
        }
        if (com.bytedance.sdk.component.adexpress.Zd.oA.EW(str) && Zd() <= 1) {
            Zd();
            return null;
        }
        com.bytedance.sdk.component.seu.Zd remove = this.NP.remove(0);
        if (remove == null) {
            return null;
        }
        try {
            Context context2 = remove.getContext();
            if (context2 instanceof MutableContextWrapper) {
                ((MutableContextWrapper) context2).setBaseContext(context.getApplicationContext());
                remove.setRecycler(false);
                Zd();
            }
            return remove;
        } catch (Throwable unused) {
            Zd();
            return null;
        }
    }

    public void NP() {
        for (com.bytedance.sdk.component.seu.Zd zd : this.EW) {
            if (zd != null) {
                try {
                    Context context = zd.getContext();
                    if (context instanceof MutableContextWrapper) {
                        ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
                    }
                    zd.ypP();
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
        }
        this.EW.clear();
        for (com.bytedance.sdk.component.seu.Zd zd2 : this.NP) {
            if (zd2 != null) {
                try {
                    Context context2 = zd2.getContext();
                    if (context2 instanceof MutableContextWrapper) {
                        ((MutableContextWrapper) context2).setBaseContext(context2.getApplicationContext());
                    }
                    zd2.ypP();
                } catch (Throwable th2) {
                    th2.getMessage();
                }
            }
        }
        this.NP.clear();
    }

    public int Zd() {
        return this.NP.size();
    }

    public void EW(com.bytedance.sdk.component.seu.Zd zd) {
        if (zd == null) {
            return;
        }
        if (this.NP.size() >= dZO) {
            try {
                Context context = zd.getContext();
                if (context instanceof MutableContextWrapper) {
                    ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
                }
                zd.ypP();
            } catch (Throwable th) {
                th.getMessage();
            }
        } else if (this.NP.contains(zd)) {
        } else {
            try {
                Context context2 = zd.getContext();
                if (context2 instanceof MutableContextWrapper) {
                    ((MutableContextWrapper) context2).setBaseContext(context2.getApplicationContext());
                    zd.setRecycler(true);
                    this.NP.add(zd);
                    Zd();
                }
            } catch (Throwable th2) {
                Zd();
                th2.getMessage();
            }
        }
    }

    public void NP(int i) {
        synchronized (oA) {
            dZO = i;
        }
    }

    @SuppressLint({"JavascriptInterface"})
    public void EW(com.bytedance.sdk.component.seu.Zd zd, NP np) {
        if (zd == null || np == null) {
            return;
        }
        lc lcVar = this.lc.get(Integer.valueOf(zd.hashCode()));
        if (lcVar != null) {
            lcVar.EW(np);
        } else {
            lcVar = new lc(np);
            this.lc.put(Integer.valueOf(zd.hashCode()), lcVar);
        }
        zd.EW(lcVar, "SDK_INJECT_GLOBAL");
    }

    @SuppressLint({"JavascriptInterface"})
    public void EW(WebView webView, XiW xiW, String str) {
        if (webView == null || xiW == null || TextUtils.isEmpty(str)) {
            return;
        }
        Zd zd = this.Zd.get(Integer.valueOf(webView.hashCode()));
        if (zd != null) {
            zd.EW(xiW);
        } else {
            zd = new Zd(xiW);
            this.Zd.put(Integer.valueOf(webView.hashCode()), zd);
        }
        webView.addJavascriptInterface(zd, str);
    }

    public void EW(WebView webView, String str) {
        if (webView == null || TextUtils.isEmpty(str)) {
            return;
        }
        Zd zd = this.Zd.get(Integer.valueOf(webView.hashCode()));
        if (zd != null) {
            zd.EW(null);
        }
        webView.removeJavascriptInterface(str);
    }

    public void EW(int i) {
        synchronized (oA) {
            bTk = i;
        }
    }
}
