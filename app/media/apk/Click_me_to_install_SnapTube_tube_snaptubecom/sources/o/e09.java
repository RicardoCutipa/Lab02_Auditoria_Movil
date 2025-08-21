package o;

import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes2.dex */
public class e09 {
    public static void a(Context context, WebView webView) {
        Object g;
        try {
            AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
            Iterator it2 = ((CopyOnWriteArrayList) new jb6(AccessibilityManager.class, accessibilityManager).g("mAccessibilityStateChangeListeners")).iterator();
            while (it2.hasNext()) {
                AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener = (AccessibilityManager.AccessibilityStateChangeListener) it2.next();
                if (((WebView) new jb6(accessibilityStateChangeListener.getClass(), accessibilityStateChangeListener).g("mContainerView")) == webView) {
                    accessibilityManager.removeAccessibilityStateChangeListener(accessibilityStateChangeListener);
                    break;
                }
            }
        } catch (Exception e) {
            Log.e("WebViewUtils", "reflectDestroyWebview1: " + e);
        }
        try {
            Application application = (Application) context.getApplicationContext();
            Iterator it3 = ((ArrayList) new jb6(Application.class, application).g("mComponentCallbacks")).iterator();
            while (it3.hasNext()) {
                ComponentCallbacks componentCallbacks = (ComponentCallbacks) it3.next();
                try {
                    g = new jb6(componentCallbacks.getClass(), componentCallbacks).g("this$0");
                } catch (Exception unused) {
                }
                if (((WebView) new jb6(g.getClass(), g).g("mContainerView")) == webView) {
                    application.unregisterComponentCallbacks(componentCallbacks);
                    return;
                }
            }
        } catch (Exception e2) {
            Log.e("WebViewUtils", "reflectDestroyWebview2: " + e2);
        }
    }

    public static void b(View view) {
        if (view != null && (view.getParent() instanceof ViewGroup)) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
    }

    public static void c(WebView webView) {
        if (Build.VERSION.SDK_INT > 21) {
            CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true);
            return;
        }
        try {
            new jb6(WebSettings.class, webView.getSettings()).a("setAcceptThirdPartyCookies", new Object[]{Boolean.TYPE, Boolean.TRUE});
        } catch (Exception e) {
            Log.e("WebViewUtils", "setAcceptThirdPartyCookies: " + e);
        }
    }
}
