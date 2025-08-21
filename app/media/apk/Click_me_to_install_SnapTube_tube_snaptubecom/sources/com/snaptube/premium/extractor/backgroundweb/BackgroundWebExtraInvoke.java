package com.snaptube.premium.extractor.backgroundweb;

import android.webkit.WebView;
import androidx.annotation.Keep;
import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/snaptube/premium/extractor/backgroundweb/BackgroundWebExtraInvoke;", "", "<init>", "()V", "", "url", "", "loadUrl", "(Ljava/lang/String;)Z", "Landroid/webkit/WebView;", "getWebView", "()Landroid/webkit/WebView;", "Companion", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class BackgroundWebExtraInvoke {
    @NotNull
    public static final a Companion = new a(null);
    @NotNull
    private static final String TAG = "BackgroundWebViewExtractManager#BackgroundWebExtraInvoke";

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Nullable
    public final WebView getWebView() {
        ProductionEnv.d(TAG, "getWebView");
        return BackgroundWebViewExtractManager.a.g();
    }

    public final boolean loadUrl(@Nullable String str) {
        if (str == null) {
            return false;
        }
        ProductionEnv.d(TAG, "loadUrl");
        BackgroundWebViewExtractManager backgroundWebViewExtractManager = BackgroundWebViewExtractManager.a;
        backgroundWebViewExtractManager.o(str);
        return backgroundWebViewExtractManager.f();
    }
}
