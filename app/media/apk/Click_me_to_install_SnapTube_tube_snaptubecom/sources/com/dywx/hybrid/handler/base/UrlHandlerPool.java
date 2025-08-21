package com.dywx.hybrid.handler.base;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import com.dywx.hybrid.BaseHybrid;
import com.dywx.hybrid.event.EventBase;
import java.util.HashMap;
import o.d29;
import o.de1;
/* loaded from: classes2.dex */
public class UrlHandlerPool extends HashMap<String, BaseUrlHandler> {
    public static final String a = "UrlHandlerPool";
    private Activity mActivity;
    private WebView mWebView;

    public UrlHandlerPool(BaseHybrid baseHybrid) {
        this.mActivity = baseHybrid.getActivity();
        this.mWebView = baseHybrid.getWebView();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        for (BaseUrlHandler baseUrlHandler : values()) {
            if (baseUrlHandler != null) {
                baseUrlHandler.onDestroy();
            }
        }
        super.clear();
    }

    public BaseUrlHandler getHandler(String str) {
        if (!TextUtils.isEmpty(str)) {
            return get(str);
        }
        return null;
    }

    public boolean handleUrl(Uri uri) {
        BaseUrlHandler handler = getHandler(uri.getHost());
        if (handler != null) {
            if (d29.b(this.mActivity).c(this.mWebView.getUrl())) {
                handler.handleUrl(uri);
                return true;
            }
            String str = a;
            de1.b(str, "illegal url: " + this.mWebView.getUrl());
            return false;
        }
        String str2 = a;
        de1.b(str2, "does not find handler host " + uri.getHost());
        return false;
    }

    public void registerEvent(EventBase eventBase) {
        if (eventBase != null) {
            eventBase.setActivity(this.mActivity);
            eventBase.setWebView(this.mWebView);
            put(eventBase.getHandlerKey(), (BaseUrlHandler) eventBase);
        }
    }

    public void registerUrlHandler(BaseUrlHandler baseUrlHandler) {
        if (baseUrlHandler != null) {
            baseUrlHandler.setActivity(this.mActivity);
            baseUrlHandler.setWebView(this.mWebView);
            put(baseUrlHandler.getHandlerKey(), baseUrlHandler);
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public BaseUrlHandler put(String str, BaseUrlHandler baseUrlHandler) {
        if (baseUrlHandler != null) {
            baseUrlHandler.onStart();
        }
        return (BaseUrlHandler) super.put((UrlHandlerPool) str, (String) baseUrlHandler);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public BaseUrlHandler remove(Object obj) {
        BaseUrlHandler baseUrlHandler = (BaseUrlHandler) super.remove(obj);
        if (baseUrlHandler != null) {
            baseUrlHandler.onDestroy();
        }
        return baseUrlHandler;
    }
}
