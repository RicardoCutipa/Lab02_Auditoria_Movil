package com.snaptube.premium.web;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.webkit.WebView;
import com.snaptube.util.ProductionEnv;
import java.lang.ref.WeakReference;
import java.util.Locale;
import o.oh4;
import o.q18;
import o.rb3;
import o.v45;
import o.v70;
/* loaded from: classes4.dex */
public class NoCrashWebView extends WebView {
    WeakReference<Activity> activity;

    public NoCrashWebView(Context context) {
        super(b(context));
        c(context);
    }

    public static void a() {
        if (q18.b()) {
            return;
        }
        throw new IllegalStateException("WebView must init in UI thread!!!");
    }

    public static Context b(Context context) {
        int i;
        a();
        Configuration configuration = context.getResources().getConfiguration();
        if (configuration != null) {
            Locale appLocale = getAppLocale();
            if (appLocale != null) {
                configuration.locale = appLocale;
            }
            if (v45.b(context)) {
                i = 32;
            } else {
                i = 16;
            }
            configuration.uiMode = i;
            context.createConfigurationContext(configuration);
        }
        return context;
    }

    private void c(Context context) {
        if (context instanceof Activity) {
            this.activity = new WeakReference<>((Activity) context);
        }
        setWebViewClient(new v70());
    }

    private static Locale getAppLocale() {
        rb3 rb3Var = (rb3) oh4.b("ILanguageProvider");
        if (rb3Var != null) {
            return rb3Var.f();
        }
        return null;
    }

    @Override // android.webkit.WebView
    public void destroy() {
        WeakReference<Activity> weakReference = this.activity;
        if (weakReference != null) {
            weakReference.clear();
            this.activity = null;
        }
        super.destroy();
    }

    public Activity getActivity() {
        WeakReference<Activity> weakReference = this.activity;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // android.webkit.WebView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        v45.g(getContext(), configuration, getAppLocale());
    }

    @Override // android.webkit.WebView, android.view.View
    public void setOverScrollMode(int i) {
        try {
            super.setOverScrollMode(i);
        } catch (Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
        }
    }

    public NoCrashWebView(Context context, AttributeSet attributeSet) {
        super(b(context), attributeSet);
        c(context);
    }

    public NoCrashWebView(Context context, AttributeSet attributeSet, int i) {
        super(b(context), attributeSet, i);
        c(context);
    }
}
