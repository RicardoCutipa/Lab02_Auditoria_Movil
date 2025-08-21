package com.snaptube.extractor.pluginlib.youtube.potoken;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.webkit.ConsoleMessage;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.snaptube.extractor.pluginlib.youtube.potoken.PoTokenWebView;
import com.snaptube.extractor.pluginlib.youtube.potoken.exception.BadWebViewException;
import com.snaptube.extractor.pluginlib.youtube.potoken.exception.PoTokenException;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import kotlin.Pair;
import kotlin.Result;
import kotlin.c;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.d;
import kotlin.text.StringsKt__StringsKt;
import o.ca8;
import o.cr3;
import o.cz5;
import o.dd8;
import o.dz5;
import o.j73;
import o.jv2;
import o.nf1;
import o.o18;
import o.p73;
import o.vu2;
import o.vy5;
import o.wq7;
import o.xy5;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class PoTokenWebView implements xy5 {
    public static final Companion e = new Companion(null);
    public static final ScheduledExecutorService f = Executors.newScheduledThreadPool(1);
    public final CompletableFuture a;
    public final WebView b;
    public final List c;
    public long d;

    /* loaded from: classes3.dex */
    public static final class Companion {
        public Companion() {
        }

        public static final void j(Context context, CompletableFuture completableFuture) {
            cr3.f(context, "$context");
            cr3.f(completableFuture, "$future");
            new PoTokenWebView(context, completableFuture).Y();
        }

        public static final void m(Runnable runnable, vu2 vu2Var) {
            cr3.f(runnable, "$task");
            cr3.f(vu2Var, "$onFailure");
            PoTokenWebView.e.k(runnable, vu2Var);
        }

        public static final void o(Runnable runnable, vu2 vu2Var) {
            cr3.f(runnable, "$task");
            cr3.f(vu2Var, "$onFailure");
            PoTokenWebView.e.k(runnable, vu2Var);
        }

        public static /* synthetic */ void q(Companion companion, CompletableFuture completableFuture, long j, TimeUnit timeUnit, Runnable runnable, int i, Object obj) {
            if ((i & 4) != 0) {
                runnable = null;
            }
            companion.p(completableFuture, j, timeUnit, runnable);
        }

        public static final void r(CompletableFuture completableFuture, Runnable runnable) {
            boolean isDone;
            cr3.f(completableFuture, "$this_withTimeout");
            isDone = completableFuture.isDone();
            if (!isDone) {
                if (runnable == null) {
                    completableFuture.completeExceptionally(new PoTokenException("generate timeout"));
                    completableFuture.cancel(true);
                    return;
                }
                runnable.run();
            }
        }

        public static final void s(jv2 jv2Var, Object obj, Object obj2) {
            cr3.f(jv2Var, "$tmp0");
            jv2Var.invoke(obj, obj2);
        }

        public Future i(final Context context) {
            cr3.f(context, "context");
            final CompletableFuture a = cz5.a();
            n(new vu2() { // from class: com.snaptube.extractor.pluginlib.youtube.potoken.PoTokenWebView$Companion$newPoTokenGenerator$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return dd8.a;
                }

                public final void invoke(@NotNull Throwable th) {
                    cr3.f(th, "it");
                    a.completeExceptionally(new PoTokenException("newPoTokenGenerator fail"));
                }
            }, new Runnable() { // from class: o.qz5
                @Override // java.lang.Runnable
                public final void run() {
                    PoTokenWebView.Companion.j(context, a);
                }
            });
            return a;
        }

        public final void k(Runnable runnable, vu2 vu2Var) {
            Object m508constructorimpl;
            try {
                Result.a aVar = Result.Companion;
                runnable.run();
                m508constructorimpl = Result.m508constructorimpl(dd8.a);
            } catch (Throwable th) {
                Result.a aVar2 = Result.Companion;
                m508constructorimpl = Result.m508constructorimpl(c.a(th));
            }
            Throwable m511exceptionOrNullimpl = Result.m511exceptionOrNullimpl(m508constructorimpl);
            if (m511exceptionOrNullimpl != null) {
                vu2Var.invoke(m511exceptionOrNullimpl);
            }
        }

        public final void l(final vu2 vu2Var, final Runnable runnable) {
            o18.h(new Runnable() { // from class: o.tz5
                @Override // java.lang.Runnable
                public final void run() {
                    PoTokenWebView.Companion.m(runnable, vu2Var);
                }
            });
        }

        public final void n(final vu2 vu2Var, final Runnable runnable) {
            o18.k(new Runnable() { // from class: o.pz5
                @Override // java.lang.Runnable
                public final void run() {
                    PoTokenWebView.Companion.o(runnable, vu2Var);
                }
            });
        }

        public final void p(final CompletableFuture completableFuture, long j, TimeUnit timeUnit, final Runnable runnable) {
            final ScheduledFuture<?> schedule = PoTokenWebView.f.schedule(new Runnable() { // from class: o.rz5
                @Override // java.lang.Runnable
                public final void run() {
                    PoTokenWebView.Companion.r(completableFuture, runnable);
                }
            }, j, timeUnit);
            final jv2 jv2Var = new jv2() { // from class: com.snaptube.extractor.pluginlib.youtube.potoken.PoTokenWebView$Companion$withTimeout$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // o.jv2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke(obj, (Throwable) obj2);
                    return dd8.a;
                }

                public final void invoke(Object obj, Throwable th) {
                    schedule.cancel(true);
                    if (th != null) {
                        completableFuture.completeExceptionally(th);
                    } else {
                        completableFuture.complete(obj);
                    }
                }
            };
            completableFuture.whenComplete(new BiConsumer() { // from class: o.sz5
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    PoTokenWebView.Companion.s(jv2.this, obj, obj2);
                }
            });
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    public PoTokenWebView(Context context, CompletableFuture completableFuture) {
        cr3.f(context, "context");
        cr3.f(completableFuture, "generatorFuture");
        this.a = completableFuture;
        WebView webView = new WebView(context);
        this.b = webView;
        this.c = new ArrayList();
        this.d = -1L;
        WebSettings settings = webView.getSettings();
        cr3.e(settings, "webView.settings");
        settings.setJavaScriptEnabled(true);
        if (Build.VERSION.SDK_INT >= 26) {
            settings.setSafeBrowsingEnabled(false);
        }
        settings.setUserAgentString("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.3");
        settings.setBlockNetworkLoads(true);
        webView.addJavascriptInterface(this, "PoTokenWebView");
        webView.setWebChromeClient(new WebChromeClient() { // from class: com.snaptube.extractor.pluginlib.youtube.potoken.PoTokenWebView.1
            @Override // android.webkit.WebChromeClient
            public boolean onConsoleMessage(@NotNull ConsoleMessage consoleMessage) {
                cr3.f(consoleMessage, "m");
                String message = consoleMessage.message();
                cr3.e(message, "m.message()");
                if (StringsKt__StringsKt.R(message, "Uncaught", false, 2, null)) {
                    BadWebViewException badWebViewException = new BadWebViewException('\"' + consoleMessage.message() + "\", source: " + consoleMessage.sourceId() + " (" + consoleMessage.lineNumber() + ')');
                    PoTokenWebView.this.g0(badWebViewException);
                    for (Pair pair : PoTokenWebView.this.n0()) {
                        dz5.a(pair.component2()).completeExceptionally(badWebViewException);
                    }
                }
                return super.onConsoleMessage(consoleMessage);
            }
        });
        e.p(completableFuture, 20L, TimeUnit.SECONDS, new Runnable() { // from class: o.jz5
            @Override // java.lang.Runnable
            public final void run() {
                PoTokenWebView.k(PoTokenWebView.this);
            }
        });
    }

    public static final void U(String str) {
    }

    public static final void d0(String str, String str2, final PoTokenWebView poTokenWebView, final vu2 vu2Var) {
        cr3.f(str, "$url");
        cr3.f(str2, "$data");
        cr3.f(poTokenWebView, "this$0");
        cr3.f(vu2Var, "$handleResponseBody");
        final j73 f2 = p73.f(str, d.j(ca8.a("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.3"), ca8.a(HttpHeader.KEY_ACCEPT, "application/json"), ca8.a("Content-Type", "application/json+protobuf"), ca8.a("x-goog-api-key", "AIzaSyDyT5W0Jh49F30Pqqtyfdf7pDLFKLJoAnw"), ca8.a("x-user-agent", "grpc-web-javascript/0.1")), str2, null);
        e.n(new vu2() { // from class: com.snaptube.extractor.pluginlib.youtube.potoken.PoTokenWebView$makeBotguardServiceRequest$2$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull Throwable th) {
                cr3.f(th, "it");
                PoTokenWebView.this.g0(th);
            }
        }, new Runnable() { // from class: o.hz5
            @Override // java.lang.Runnable
            public final void run() {
                PoTokenWebView.e0(j73.this, poTokenWebView, vu2Var);
            }
        });
    }

    public static final void e0(j73 j73Var, PoTokenWebView poTokenWebView, vu2 vu2Var) {
        cr3.f(poTokenWebView, "this$0");
        cr3.f(vu2Var, "$handleResponseBody");
        if (j73Var != null && j73Var.h() == 200) {
            String j = j73Var.j();
            cr3.e(j, "response.stringContent");
            vu2Var.invoke(j);
            return;
        }
        poTokenWebView.g0(new PoTokenException("Invalid response code: " + j73Var.h()));
    }

    public static final void k(PoTokenWebView poTokenWebView) {
        cr3.f(poTokenWebView, "this$0");
        poTokenWebView.g0(new PoTokenException("generator timeout"));
    }

    public static final void l0(PoTokenWebView poTokenWebView, Throwable th) {
        cr3.f(poTokenWebView, "this$0");
        cr3.f(th, "$error");
        poTokenWebView.close();
        poTokenWebView.a.completeExceptionally(th);
    }

    public static final void y(CompletableFuture completableFuture, PoTokenWebView poTokenWebView, String str) {
        cr3.f(completableFuture, "$future");
        cr3.f(poTokenWebView, "this$0");
        cr3.f(str, "$identifier");
        Companion.q(e, completableFuture, 5L, TimeUnit.SECONDS, null, 4, null);
        poTokenWebView.x(str, completableFuture);
        String h = JavaScripUtilKt.h(str);
        WebView webView = poTokenWebView.b;
        webView.evaluateJavascript("try {\n            identifier = \"" + str + "\"\n            u8Identifier = " + h + "\n            poTokenU8 = obtainPoToken(webPoSignalOutput, integrityToken, u8Identifier)\n            poTokenU8String = \"\"\n            for (i = 0; i < poTokenU8.length; i++) {\n                if (i != 0) poTokenU8String += \",\"\n                poTokenU8String += poTokenU8[i]\n            }\n            PoTokenWebView.onObtainPoTokenResult(identifier, poTokenU8String)\n        } catch (error) {\n            PoTokenWebView.onObtainPoTokenError(identifier, error + \"\\n\" + error.stack)\n        }", new ValueCallback() { // from class: o.mz5
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                PoTokenWebView.U((String) obj);
            }
        });
    }

    public final void Y() {
        this.b.loadDataWithBaseURL("https://www.youtube.com", wq7.I("<!DOCTYPE html>\n<html lang=en><head><title></title><script>function loadBotGuard(a){this.vm=this[a.globalName];this.program=a.program;this.vmFunctions={};this.syncSnapshotFunction=null;if(!this.vm){throw new Error(\"[BotGuardClient]: VM not found in the global object\")}if(!this.vm.a){throw new Error(\"[BotGuardClient]: Could not load program\")}const b=function(c,e,f,d){this.vmFunctions={asyncSnapshotFunction:c,shutdownFunction:e,passEventFunction:f,checkCameraFunction:d}};this.syncSnapshotFunction=this.vm.a(this.program,b,true,this.userInteractionElement,function(){},[[],[]])[0];return new Promise(function(d,c){i=0;refreshIntervalId=setInterval(function(){if(!!this.vmFunctions.asyncSnapshotFunction){d(this);clearInterval(refreshIntervalId)}if(i>=10000){c(\"asyncSnapshotFunction is null even after 10 seconds\");clearInterval(refreshIntervalId)}i+=1},1)})}function snapshot(a){return new Promise(function(c,b){if(!this.vmFunctions.asyncSnapshotFunction){return b(new Error(\"[BotGuardClient]: Async snapshot function not found\"))}this.vmFunctions.asyncSnapshotFunction(function(d){c(d)},[a.contentBinding,a.signedTimestamp,a.webPoSignalOutput,a.skipPrivacyBuffer])})}function runBotGuard(c){const b=c.interpreterJavascript.privateDoNotAccessOrElseSafeScriptWrappedValue;if(b){new Function(b)()}else{throw new Error(\"Could not load VM\")}const a=[];return loadBotGuard({globalName:c.globalName,globalObj:this,program:c.program}).then(function(d){return d.snapshot({webPoSignalOutput:a})}).then(function(d){return{webPoSignalOutput:a,botguardResponse:d}})}function obtainPoToken(c,f,d){const b=c[0];if(!b){throw new Error(\"PMD:Undefined\")}const e=b(f);if(!(e instanceof Function)){throw new Error(\"APF:Failed\")}const a=e(d);if(!a){throw new Error(\"YNJ:Undefined\")}if(!(a instanceof Uint8Array)){throw new Error(\"ODM:Invalid\")}return a};</script></head><body></body></html>", "</script>", "\nPoTokenWebView.downloadAndRunBotguard()</script>", false, 4, null), "text/html", "utf-8", null);
    }

    public final void Z(final String str, final String str2, final vu2 vu2Var) {
        e.l(new vu2() { // from class: com.snaptube.extractor.pluginlib.youtube.potoken.PoTokenWebView$makeBotguardServiceRequest$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull Throwable th) {
                cr3.f(th, "it");
                PoTokenWebView.this.g0(th);
            }
        }, new Runnable() { // from class: o.lz5
            @Override // java.lang.Runnable
            public final void run() {
                PoTokenWebView.d0(str, str2, this, vu2Var);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.b.removeJavascriptInterface("PoTokenWebView");
        this.b.clearHistory();
        this.b.clearCache(false);
        this.b.loadUrl("about:blank");
        this.b.onPause();
        this.b.removeAllViews();
        this.b.destroy();
    }

    @JavascriptInterface
    public final void downloadAndRunBotguard() {
        boolean isDone;
        isDone = this.a.isDone();
        if (isDone) {
            return;
        }
        Z("https://www.youtube.com/api/jnn/v1/Create", "[ \"O43z0dpjhgX20SCx4KAo\" ]", new vu2() { // from class: com.snaptube.extractor.pluginlib.youtube.potoken.PoTokenWebView$downloadAndRunBotguard$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull String str) {
                WebView webView;
                cr3.f(str, "responseBody");
                String f2 = JavaScripUtilKt.f(str);
                webView = PoTokenWebView.this.b;
                webView.evaluateJavascript("try {\n                    data = " + f2 + "\n                    runBotGuard(data).then(function (result) {\n                        this.webPoSignalOutput = result.webPoSignalOutput\n                        PoTokenWebView.onRunBotguardResult(result.botguardResponse)\n                    }, function (error) {\n                        PoTokenWebView.onJsInitializationError(error + \"\\n\" + error.stack)\n                    })\n                } catch (error) {\n                    PoTokenWebView.onJsInitializationError(error + \"\\n\" + error.stack)\n                }", null);
            }
        });
    }

    public final void g0(final Throwable th) {
        e.n(new vu2() { // from class: com.snaptube.extractor.pluginlib.youtube.potoken.PoTokenWebView$onInitializationErrorCloseAndCancel$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull Throwable th2) {
                CompletableFuture completableFuture;
                cr3.f(th2, "it");
                completableFuture = PoTokenWebView.this.a;
                completableFuture.completeExceptionally(th2);
            }
        }, new Runnable() { // from class: o.iz5
            @Override // java.lang.Runnable
            public final void run() {
                PoTokenWebView.l0(PoTokenWebView.this, th);
            }
        });
    }

    @Override // o.xy5
    public boolean isExpired() {
        if (SystemClock.elapsedRealtime() > this.d) {
            return true;
        }
        return false;
    }

    public final List n0() {
        List J0;
        synchronized (this.c) {
            J0 = CollectionsKt___CollectionsKt.J0(this.c);
            this.c.clear();
        }
        return J0;
    }

    public final CompletableFuture o0(String str) {
        CompletableFuture completableFuture;
        synchronized (this.c) {
            try {
                Iterator it2 = this.c.iterator();
                int i = 0;
                while (true) {
                    if (it2.hasNext()) {
                        if (cr3.a(((Pair) it2.next()).getFirst(), str)) {
                            break;
                        }
                        i++;
                    } else {
                        i = -1;
                        break;
                    }
                }
                Integer valueOf = Integer.valueOf(i);
                completableFuture = null;
                if (valueOf.intValue() < 0) {
                    valueOf = null;
                }
                if (valueOf != null) {
                    completableFuture = dz5.a(((Pair) this.c.remove(valueOf.intValue())).getSecond());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return completableFuture;
    }

    @JavascriptInterface
    public final void onJsInitializationError(@NotNull String str) {
        cr3.f(str, "error");
        g0(vy5.a(str));
    }

    @JavascriptInterface
    public final void onObtainPoTokenError(@NotNull String str, @NotNull String str2) {
        cr3.f(str, "identifier");
        cr3.f(str2, "error");
        CompletableFuture o0 = o0(str);
        if (o0 != null) {
            o0.completeExceptionally(vy5.a(str2));
        }
    }

    @JavascriptInterface
    public final void onObtainPoTokenResult(@NotNull String str, @NotNull String str2) {
        cr3.f(str, "identifier");
        cr3.f(str2, "poTokenU8");
        try {
            String i = JavaScripUtilKt.i(str2);
            CompletableFuture o0 = o0(str);
            if (o0 != null) {
                o0.complete(i);
            }
        } catch (Throwable th) {
            CompletableFuture o02 = o0(str);
            if (o02 != null) {
                o02.completeExceptionally(th);
            }
        }
    }

    @JavascriptInterface
    public final void onRunBotguardResult(@NotNull String str) {
        boolean isDone;
        cr3.f(str, "botguardResponse");
        isDone = this.a.isDone();
        if (isDone) {
            return;
        }
        Z("https://www.youtube.com/api/jnn/v1/GenerateIT", "[ \"O43z0dpjhgX20SCx4KAo\", \"" + str + "\" ]", new PoTokenWebView$onRunBotguardResult$1(this));
    }

    @Override // o.xy5
    public Future q(final String str) {
        cr3.f(str, "identifier");
        final CompletableFuture a = cz5.a();
        e.n(new vu2() { // from class: com.snaptube.extractor.pluginlib.youtube.potoken.PoTokenWebView$generatePoToken$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull Throwable th) {
                CompletableFuture o0;
                cr3.f(th, "it");
                o0 = PoTokenWebView.this.o0(str);
                if (o0 != null) {
                    o0.completeExceptionally(th);
                }
            }
        }, new Runnable() { // from class: o.kz5
            @Override // java.lang.Runnable
            public final void run() {
                PoTokenWebView.y(a, this, str);
            }
        });
        return a;
    }

    public final void x(String str, CompletableFuture completableFuture) {
        synchronized (this.c) {
            this.c.add(new Pair(str, completableFuture));
        }
    }
}
