package com.snaptube.ads.mraid.handler;

import android.text.TextUtils;
import android.webkit.WebView;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.snaptube.ads.mraid.data.NetWorkData;
import com.snaptube.ads.mraid.event.EventManager;
import com.snaptube.util.ProductionEnv;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.bu3;
import o.c61;
import o.cr3;
import o.dd8;
import o.di6;
import o.dr3;
import o.ee5;
import o.fh4;
import o.fi6;
import o.fp4;
import o.gk6;
import o.hk6;
import o.jv2;
import o.nn1;
import o.wq7;
import o.xd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Token;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.ads.mraid.handler.NativeApiUrlHandler$makeNetworkRequest$1", f = "NativeApiUrlHandler.kt", i = {1}, l = {137, Token.GET}, m = "invokeSuspend", n = {"t"}, s = {"L$0"})
/* loaded from: classes3.dex */
public final class NativeApiUrlHandler$makeNetworkRequest$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ String $method;
    final /* synthetic */ String $params;
    final /* synthetic */ String $req_sn;
    final /* synthetic */ String $url;
    Object L$0;
    int label;
    final /* synthetic */ NativeApiUrlHandler this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.snaptube.ads.mraid.handler.NativeApiUrlHandler$makeNetworkRequest$1$1", f = "NativeApiUrlHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.snaptube.ads.mraid.handler.NativeApiUrlHandler$makeNetworkRequest$1$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements jv2 {
        final /* synthetic */ String $result;
        int label;
        final /* synthetic */ NativeApiUrlHandler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(NativeApiUrlHandler nativeApiUrlHandler, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = nativeApiUrlHandler;
            this.$result = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$result, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String str;
            dr3.f();
            if (this.label == 0) {
                c.b(obj);
                WebView webView = this.this$0.getWebView();
                cr3.e(webView, "webView");
                String name = NativeApiUrlHandler.class.getName();
                cr3.e(name, "NativeApiUrlHandler::class.java.name");
                bu3.a(webView, name, "makeNetworkRequest", this.$result);
                str = this.this$0.h;
                String str2 = this.$result;
                ProductionEnv.d(str, "javascript:SnappeaJS.invokeWeb('com.snaptube.ads.mraid.handler.NativeApiUrlHandler/makeNetworkRequest', '" + str2 + "')");
                return dd8.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        @Override // o.jv2
        @Nullable
        public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
            return ((AnonymousClass1) create(c61Var, continuation)).invokeSuspend(dd8.a);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.snaptube.ads.mraid.handler.NativeApiUrlHandler$makeNetworkRequest$1$2", f = "NativeApiUrlHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.snaptube.ads.mraid.handler.NativeApiUrlHandler$makeNetworkRequest$1$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements jv2 {
        final /* synthetic */ String $result;
        int label;
        final /* synthetic */ NativeApiUrlHandler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(NativeApiUrlHandler nativeApiUrlHandler, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = nativeApiUrlHandler;
            this.$result = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$result, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            dr3.f();
            if (this.label == 0) {
                c.b(obj);
                WebView webView = this.this$0.getWebView();
                cr3.e(webView, "webView");
                String name = NativeApiUrlHandler.class.getName();
                cr3.e(name, "NativeApiUrlHandler::class.java.name");
                bu3.a(webView, name, "makeNetworkRequest", this.$result);
                return dd8.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        @Override // o.jv2
        @Nullable
        public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
            return ((AnonymousClass2) create(c61Var, continuation)).invokeSuspend(dd8.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeApiUrlHandler$makeNetworkRequest$1(NativeApiUrlHandler nativeApiUrlHandler, String str, String str2, String str3, String str4, Continuation<? super NativeApiUrlHandler$makeNetworkRequest$1> continuation) {
        super(2, continuation);
        this.this$0 = nativeApiUrlHandler;
        this.$params = str;
        this.$url = str2;
        this.$method = str3;
        this.$req_sn = str4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new NativeApiUrlHandler$makeNetworkRequest$1(this.this$0, this.$params, this.$url, this.$method, this.$req_sn, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        String str;
        Throwable th;
        String str2;
        fi6 fi6Var;
        ee5 okHttpClient;
        String str3;
        Object f = dr3.f();
        int i = this.label;
        try {
        } catch (Throwable th2) {
            String str4 = this.$req_sn;
            cr3.c(str4);
            String netWorkData = new NetWorkData(str4, 500, wq7.G(th2.toString(), "\"", "", false, 4, null), null, 8, null).toString();
            str = this.this$0.h;
            ProductionEnv.errorLog(str, th2);
            fh4 c = nn1.c();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, netWorkData, null);
            this.L$0 = th2;
            this.label = 2;
            if (xd0.g(c, anonymousClass2, this) == f) {
                return f;
            }
            th = th2;
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    th = (Throwable) this.L$0;
                    c.b(obj);
                    EventManager.Companion.getInstance().onError("makeNetworkRequest", wq7.G(th.toString(), "\"", "", false, 4, null));
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                c.b(obj);
            }
        } else {
            c.b(obj);
            str2 = this.this$0.h;
            ProductionEnv.d(str2, "currentThread=" + Thread.currentThread());
            if (!TextUtils.isEmpty(this.$params)) {
                fi6.a aVar = fi6.Companion;
                fp4 b = fp4.e.b("application/json;charset=utf8");
                String str5 = this.$params;
                cr3.c(str5);
                fi6Var = aVar.d(b, str5);
            } else {
                fi6Var = null;
            }
            di6.a aVar2 = new di6.a();
            String str6 = this.$url;
            cr3.c(str6);
            di6.a s = aVar2.s(str6);
            String str7 = this.$method;
            cr3.c(str7);
            Locale locale = Locale.ROOT;
            cr3.e(locale, "ROOT");
            String upperCase = str7.toUpperCase(locale);
            cr3.e(upperCase, "this as java.lang.String).toUpperCase(locale)");
            di6 b2 = s.j(upperCase, fi6Var).b();
            okHttpClient = this.this$0.getOkHttpClient();
            gk6 execute = FirebasePerfOkHttpClient.execute(okHttpClient.a(b2));
            str3 = this.this$0.h;
            ProductionEnv.d(str3, "makeNetworkRequest...response = " + execute);
            String str8 = this.$req_sn;
            cr3.c(str8);
            int f2 = execute.f();
            String v = execute.v();
            hk6 a = execute.a();
            String netWorkData2 = new NetWorkData(str8, f2, v, (a == null || (r14 = a.string()) == null) ? "" : "").toString();
            fh4 c2 = nn1.c();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, netWorkData2, null);
            this.label = 1;
            if (xd0.g(c2, anonymousClass1, this) == f) {
                return f;
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((NativeApiUrlHandler$makeNetworkRequest$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
