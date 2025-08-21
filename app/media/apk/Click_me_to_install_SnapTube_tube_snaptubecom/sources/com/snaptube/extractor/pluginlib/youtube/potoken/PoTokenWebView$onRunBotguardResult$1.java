package com.snaptube.extractor.pluginlib.youtube.potoken;

import android.os.SystemClock;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Lambda;
import o.cr3;
import o.dd8;
import o.vu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "responseBody", "Lo/dd8;", "invoke", "(Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class PoTokenWebView$onRunBotguardResult$1 extends Lambda implements vu2 {
    final /* synthetic */ PoTokenWebView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoTokenWebView$onRunBotguardResult$1(PoTokenWebView poTokenWebView) {
        super(1);
        this.this$0 = poTokenWebView;
    }

    public static final void b(PoTokenWebView poTokenWebView, String str) {
        CompletableFuture completableFuture;
        cr3.f(poTokenWebView, "this$0");
        completableFuture = poTokenWebView.a;
        completableFuture.complete(poTokenWebView);
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return dd8.a;
    }

    public final void invoke(@NotNull String str) {
        Pair g;
        WebView webView;
        cr3.f(str, "responseBody");
        this.this$0.d = SystemClock.elapsedRealtime() + TimeUnit.SECONDS.toMillis(((Number) JavaScripUtilKt.g(str).component2()).longValue() - ((long) Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE));
        webView = this.this$0.b;
        final PoTokenWebView poTokenWebView = this.this$0;
        webView.evaluateJavascript("this.integrityToken = " + ((String) g.component1()), new ValueCallback() { // from class: com.snaptube.extractor.pluginlib.youtube.potoken.a
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                PoTokenWebView$onRunBotguardResult$1.b(PoTokenWebView.this, (String) obj);
            }
        });
    }
}
