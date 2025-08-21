package com.tencent.shadow.core.runtime;

import android.content.Context;
import android.util.Pair;
import android.view.LayoutInflater;
import com.tencent.shadow.core.runtime.container.PluginContainerActivity;
/* loaded from: classes.dex */
public class ShadowWebViewLayoutInflater extends FixedContextLayoutInflater {
    private static final String AndroidWebView = "android.webkit.WebView";
    private static final String ShadowPackagePrefix = "com.tencent.shadow.core.expand.";
    private static final String ShadowWebView = "ExpandShadowWebView";

    public ShadowWebViewLayoutInflater(LayoutInflater layoutInflater, Context context) {
        super(layoutInflater, context);
    }

    @Override // com.tencent.shadow.core.runtime.FixedContextLayoutInflater
    public Pair<String, String> changeViewNameAndPrefix(String str, String str2) {
        if (AndroidWebView.equals(str + str2)) {
            str = ShadowPackagePrefix;
            str2 = ShadowWebView;
        }
        return new Pair<>(str2, str);
    }

    @Override // com.tencent.shadow.core.runtime.FixedContextLayoutInflater
    public LayoutInflater createNewContextLayoutInflater(Context context) {
        if (context instanceof PluginContainerActivity) {
            return new ShadowWebViewLayoutInflater(this, PluginActivity.get((PluginContainerActivity) context));
        }
        return new ShadowWebViewLayoutInflater(this, context);
    }
}
