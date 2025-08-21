package com.snaptube.ads.mraid.handler;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.lifecycle.LiveData;
import com.dywx.hybrid.bridge.HandlerMethod;
import com.dywx.hybrid.bridge.Parameter;
import com.dywx.hybrid.handler.base.BaseUrlHandler;
import com.mbridge.msdk.c.h;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.ads.mraid.data.NetWorkData;
import com.snaptube.ads.mraid.event.EventManager;
import com.snaptube.ads.mraid.handler.NativeApiUrlHandler;
import com.snaptube.ads.mraid.utils.CmnUtils;
import com.snaptube.base.http.a;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.player_guide.f;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.protos.Sdk;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.b;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel;
import o.bc;
import o.bu3;
import o.c61;
import o.cr3;
import o.d61;
import o.dd8;
import o.de1;
import o.dr3;
import o.ee5;
import o.ej3;
import o.fb1;
import o.fh4;
import o.i14;
import o.j24;
import o.j83;
import o.jv2;
import o.mv2;
import o.nc0;
import o.nn1;
import o.no5;
import o.qa;
import o.rd5;
import o.tu2;
import o.uv2;
import o.vs4;
import o.vu2;
import o.wq7;
import o.xd0;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001<B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\n\u0010\u000bJ?\u0010\u0011\u001a\u00020\u00102\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\t2\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\t2\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0014\u001a\u00020\u00102\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\t2\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u00020\u00172\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001b\u001a\u00020\u00172\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b\u001b\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010'\u001a\n $*\u0004\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00100\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001b\u0010;\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:¨\u0006="}, d2 = {"Lcom/snaptube/ads/mraid/handler/NativeApiUrlHandler;", "Lcom/dywx/hybrid/handler/base/BaseUrlHandler;", "Lcom/snaptube/ads/mraid/handler/INativeApiHandler;", "Landroid/content/Context;", "context", "Lo/j24;", "lifecycleOwner", "<init>", "(Landroid/content/Context;Lo/j24;)V", "", "getVersion", "()Ljava/lang/String;", "url", "method", SnapAdConstants.KEY_PARAMS, "req_sn", "Lo/dd8;", "makeNetworkRequest", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "pic_name", SnapAdConstants.VALUE_FEATURE_STORE_PICTURE, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "feature", "", "support", "(Ljava/lang/String;)Z", "packageName", "isPackageInstalled", f.c, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "g", "Lo/j24;", "getLifecycleOwner", "()Lo/j24;", "kotlin.jvm.PlatformType", h.a, "Ljava/lang/String;", Format.Fields.TAG, "Lo/qa;", "networkProvider", "Lo/qa;", "getNetworkProvider", "()Lo/qa;", "setNetworkProvider", "(Lo/qa;)V", "Lo/j83;", "adPreloadSource", "Lo/j83;", "getAdPreloadSource", "()Lo/j83;", "setAdPreloadSource", "(Lo/j83;)V", "Lo/ee5;", "i", "Lo/i14;", "getOkHttpClient", "()Lo/ee5;", "okHttpClient", "Injector", "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class NativeApiUrlHandler extends BaseUrlHandler implements INativeApiHandler {
    @Inject
    public j83 adPreloadSource;
    public final Context f;
    public final j24 g;
    public final String h;
    public final i14 i;
    @Inject
    public qa networkProvider;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/snaptube/ads/mraid/handler/NativeApiUrlHandler$Injector;", "", "Lcom/snaptube/ads/mraid/handler/NativeApiUrlHandler;", "nativeApiUrlHandler", "Lo/dd8;", "inject", "(Lcom/snaptube/ads/mraid/handler/NativeApiUrlHandler;)V", "ads_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes3.dex */
    public interface Injector {
        void inject(@NotNull NativeApiUrlHandler nativeApiUrlHandler);
    }

    /* loaded from: classes3.dex */
    public static final class a implements rd5, uv2 {
        public final /* synthetic */ vu2 a;

        public a(vu2 vu2Var) {
            cr3.f(vu2Var, "function");
            this.a = vu2Var;
        }

        @Override // o.uv2
        public final mv2 a() {
            return this.a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof rd5) && (obj instanceof uv2)) {
                return cr3.a(a(), ((uv2) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }

        @Override // o.rd5
        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    public NativeApiUrlHandler(@NotNull Context context, @NotNull j24 j24Var) {
        cr3.f(context, "context");
        cr3.f(j24Var, "lifecycleOwner");
        this.f = context;
        this.g = j24Var;
        this.h = NativeApiUrlHandler.class.getCanonicalName();
        this.i = b.b(new tu2() { // from class: com.snaptube.ads.mraid.handler.NativeApiUrlHandler$okHttpClient$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final ee5 invoke() {
                NativeApiUrlHandler nativeApiUrlHandler = NativeApiUrlHandler.this;
                if (nativeApiUrlHandler.networkProvider != null && nativeApiUrlHandler.getNetworkProvider().b()) {
                    return NativeApiUrlHandler.this.getNetworkProvider().a();
                }
                ee5.a aVar = new ee5.a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                ee5.a S = aVar.e(10L, timeUnit).S(10L, timeUnit);
                a a2 = a.a();
                cr3.e(a2, "getInstance()");
                return S.h(a2).c();
            }
        });
        ((Injector) fb1.a(context.getApplicationContext())).inject(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ee5 getOkHttpClient() {
        return (ee5) this.i.getValue();
    }

    @NotNull
    public final j83 getAdPreloadSource() {
        j83 j83Var = this.adPreloadSource;
        if (j83Var != null) {
            return j83Var;
        }
        cr3.w("adPreloadSource");
        return null;
    }

    @NotNull
    public final Context getContext() {
        return this.f;
    }

    @NotNull
    public final j24 getLifecycleOwner() {
        return this.g;
    }

    @NotNull
    public final qa getNetworkProvider() {
        qa qaVar = this.networkProvider;
        if (qaVar != null) {
            return qaVar;
        }
        cr3.w("networkProvider");
        return null;
    }

    @Override // com.snaptube.ads.mraid.handler.INativeApiHandler
    @HandlerMethod
    @NotNull
    public String getVersion() {
        return "3.0";
    }

    @Override // com.snaptube.ads.mraid.handler.INativeApiHandler
    @HandlerMethod
    public boolean isPackageInstalled(@Parameter("packageName") @Nullable String str) {
        WebView webView = this.b;
        de1.f(webView, "[console] packageName packageName = " + str, -65536);
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return CmnUtils.INSTANCE.isPackageInstalled(this.f, str);
    }

    @Override // com.snaptube.ads.mraid.handler.INativeApiHandler
    @HandlerMethod
    public void makeNetworkRequest(@Parameter("url") @Nullable String str, @Parameter("method") @Nullable String str2, @Parameter("params") @Nullable String str3, @Parameter("req_sn") @Nullable String str4) {
        String str5 = this.h;
        ProductionEnv.d(str5, "makeNetworkRequest..." + str + "  method=" + str2 + " params=" + str3 + " req_sn=" + str4);
        WebView webView = this.b;
        de1.f(webView, "[console] makeNetworkRequest " + str + "  method=" + str2 + " params=" + str3 + " req_sn=" + str4 + "...", -65536);
        if (getWebView() != null && !TextUtils.isEmpty(str4)) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                zd0.d(d61.a(nn1.b()), null, null, new NativeApiUrlHandler$makeNetworkRequest$1(this, str3, str, str2, str4, null), 3, null);
                return;
            }
            cr3.c(str4);
            String netWorkData = new NetWorkData(str4, 400, "url=" + str + " or method=" + str2 + " can not be null", null, 8, null).toString();
            WebView webView2 = getWebView();
            cr3.e(webView2, "webView");
            String name = NativeApiUrlHandler.class.getName();
            cr3.e(name, "NativeApiUrlHandler::class.java.name");
            bu3.a(webView2, name, "makeNetworkRequest", netWorkData);
            return;
        }
        EventManager companion = EventManager.Companion.getInstance();
        WebView webView3 = getWebView();
        companion.onError("makeNetworkRequest", "webView=" + webView3 + " or req_sn=" + str4 + " is null");
    }

    public final void setAdPreloadSource(@NotNull j83 j83Var) {
        cr3.f(j83Var, "<set-?>");
        this.adPreloadSource = j83Var;
    }

    public final void setNetworkProvider(@NotNull qa qaVar) {
        cr3.f(qaVar, "<set-?>");
        this.networkProvider = qaVar;
    }

    @Override // com.snaptube.ads.mraid.handler.INativeApiHandler
    @HandlerMethod
    public void storePicture(@Parameter("url") @Nullable final String str, @Parameter("req_sn") @Nullable final String str2, @Parameter("pic_name") @Nullable final String str3) {
        String str4 = this.h;
        String name = NativeApiUrlHandler.class.getName();
        ProductionEnv.d(str4, "url = " + str + " req_sn=" + str2 + "  className=" + name);
        WebView webView = this.b;
        de1.f(webView, "[console] storePicture url = " + str + " req_sn=" + str2 + " ", -65536);
        if (getWebView() != null && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            j83 adPreloadSource = getAdPreloadSource();
            cr3.c(str);
            j83.a.b(adPreloadSource, str, 8000L, 0L, 4, null).i(this.g, new a(new vu2() { // from class: com.snaptube.ads.mraid.handler.NativeApiUrlHandler$storePicture$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Boolean) obj);
                    return dd8.a;
                }

                public final void invoke(Boolean bool) {
                    cr3.e(bool, "it");
                    if (bool.booleanValue()) {
                        LiveData a2 = j83.a.a(NativeApiUrlHandler.this.getAdPreloadSource(), str, 0L, 2, null);
                        j24 lifecycleOwner = NativeApiUrlHandler.this.getLifecycleOwner();
                        final String str5 = str2;
                        final NativeApiUrlHandler nativeApiUrlHandler = NativeApiUrlHandler.this;
                        final String str6 = str3;
                        final String str7 = str;
                        a2.i(lifecycleOwner, new NativeApiUrlHandler.a(new vu2() { // from class: com.snaptube.ads.mraid.handler.NativeApiUrlHandler$storePicture$1.1

                            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
                            @DebugMetadata(c = "com.snaptube.ads.mraid.handler.NativeApiUrlHandler$storePicture$1$1$1", f = "NativeApiUrlHandler.kt", i = {1}, l = {211, Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE}, m = "invokeSuspend", n = {"t"}, s = {"L$0"})
                            /* renamed from: com.snaptube.ads.mraid.handler.NativeApiUrlHandler$storePicture$1$1$1  reason: invalid class name and collision with other inner class name */
                            /* loaded from: classes3.dex */
                            public static final class C03711 extends SuspendLambda implements jv2 {
                                final /* synthetic */ bc $adResponse;
                                final /* synthetic */ String $pic_name;
                                final /* synthetic */ String $req_sn;
                                final /* synthetic */ String $url;
                                Object L$0;
                                int label;
                                final /* synthetic */ NativeApiUrlHandler this$0;

                                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
                                @DebugMetadata(c = "com.snaptube.ads.mraid.handler.NativeApiUrlHandler$storePicture$1$1$1$1", f = "NativeApiUrlHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                                /* renamed from: com.snaptube.ads.mraid.handler.NativeApiUrlHandler$storePicture$1$1$1$1  reason: invalid class name and collision with other inner class name */
                                /* loaded from: classes3.dex */
                                public static final class C03721 extends SuspendLambda implements jv2 {
                                    final /* synthetic */ String $result;
                                    int label;
                                    final /* synthetic */ NativeApiUrlHandler this$0;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public C03721(NativeApiUrlHandler nativeApiUrlHandler, String str, Continuation<? super C03721> continuation) {
                                        super(2, continuation);
                                        this.this$0 = nativeApiUrlHandler;
                                        this.$result = str;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    @NotNull
                                    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                                        return new C03721(this.this$0, this.$result, continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    @Nullable
                                    public final Object invokeSuspend(@NotNull Object obj) {
                                        WebView webView;
                                        dr3.f();
                                        if (this.label == 0) {
                                            c.b(obj);
                                            webView = this.this$0.b;
                                            cr3.e(webView, "mWebView");
                                            String name = NativeApiUrlHandler.class.getName();
                                            cr3.e(name, "NativeApiUrlHandler::class.java.name");
                                            bu3.a(webView, name, SnapAdConstants.VALUE_FEATURE_STORE_PICTURE, this.$result);
                                            return dd8.a;
                                        }
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }

                                    @Override // o.jv2
                                    @Nullable
                                    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
                                        return ((C03721) create(c61Var, continuation)).invokeSuspend(dd8.a);
                                    }
                                }

                                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
                                @DebugMetadata(c = "com.snaptube.ads.mraid.handler.NativeApiUrlHandler$storePicture$1$1$1$2", f = "NativeApiUrlHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                                /* renamed from: com.snaptube.ads.mraid.handler.NativeApiUrlHandler$storePicture$1$1$1$2  reason: invalid class name */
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
                                            bu3.a(webView, name, SnapAdConstants.VALUE_FEATURE_STORE_PICTURE, this.$result);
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
                                public C03711(bc bcVar, NativeApiUrlHandler nativeApiUrlHandler, String str, String str2, String str3, Continuation<? super C03711> continuation) {
                                    super(2, continuation);
                                    this.$adResponse = bcVar;
                                    this.this$0 = nativeApiUrlHandler;
                                    this.$pic_name = str;
                                    this.$req_sn = str2;
                                    this.$url = str3;
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                @NotNull
                                public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                                    return new C03711(this.$adResponse, this.this$0, this.$pic_name, this.$req_sn, this.$url, continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                @Nullable
                                public final Object invokeSuspend(@NotNull Object obj) {
                                    String str;
                                    Throwable th;
                                    String str2;
                                    Object obj2;
                                    int i;
                                    String str3;
                                    Object f = dr3.f();
                                    int i2 = this.label;
                                    try {
                                    } catch (Throwable th2) {
                                        str = this.this$0.h;
                                        ProductionEnv.errorLog(str, th2);
                                        String str4 = this.$req_sn;
                                        cr3.c(str4);
                                        String netWorkData = new NetWorkData(str4, 500, wq7.G(th2.toString(), "\"", "", false, 4, null), null, 8, null).toString();
                                        fh4 c = nn1.c();
                                        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, netWorkData, null);
                                        this.L$0 = th2;
                                        this.label = 2;
                                        if (xd0.g(c, anonymousClass2, this) == f) {
                                            return f;
                                        }
                                        th = th2;
                                    }
                                    if (i2 != 0) {
                                        if (i2 != 1) {
                                            if (i2 == 2) {
                                                th = (Throwable) this.L$0;
                                                c.b(obj);
                                                EventManager.Companion.getInstance().onError(SnapAdConstants.VALUE_FEATURE_STORE_PICTURE, wq7.G(th.toString(), "\"", "", false, 4, null));
                                                return dd8.a;
                                            }
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        c.b(obj);
                                    } else {
                                        c.b(obj);
                                        String a = vs4.c().a(this.$adResponse.a());
                                        if (a == null) {
                                            a = "png";
                                        }
                                        str2 = this.this$0.h;
                                        String a2 = this.$adResponse.a();
                                        ProductionEnv.d(str2, a2 + "   " + a);
                                        InputStream b = this.$adResponse.b();
                                        Context context = this.this$0.getContext();
                                        if (TextUtils.isEmpty(this.$pic_name)) {
                                            obj2 = nc0.d(System.currentTimeMillis());
                                        } else {
                                            obj2 = this.$pic_name;
                                        }
                                        Uri f2 = ej3.f(b, context, obj2 + "." + a, SnaptubeNativeAdModel.NETWORK_NAME);
                                        String str5 = this.$req_sn;
                                        cr3.c(str5);
                                        if (f2 == null) {
                                            i = 500;
                                        } else {
                                            i = 200;
                                        }
                                        if (f2 == null) {
                                            str3 = "saveToAlbum error";
                                        } else {
                                            str3 = "saveToAlbum success";
                                        }
                                        String netWorkData2 = new NetWorkData(str5, i, str3, (f2 == null || (r13 = f2.toString()) == null) ? "" : "").toString();
                                        fh4 c2 = nn1.c();
                                        C03721 c03721 = new C03721(this.this$0, netWorkData2, null);
                                        this.label = 1;
                                        if (xd0.g(c2, c03721, this) == f) {
                                            return f;
                                        }
                                    }
                                    this.this$0.getAdPreloadSource().delete(this.$url);
                                    return dd8.a;
                                }

                                @Override // o.jv2
                                @Nullable
                                public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
                                    return ((C03711) create(c61Var, continuation)).invokeSuspend(dd8.a);
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // o.vu2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((bc) obj);
                                return dd8.a;
                            }

                            public final void invoke(@Nullable bc bcVar) {
                                if (bcVar != null) {
                                    zd0.d(d61.a(nn1.b()), null, null, new C03711(bcVar, nativeApiUrlHandler, str6, str5, str7, null), 3, null);
                                    return;
                                }
                                String str8 = str5;
                                cr3.c(str8);
                                String netWorkData = new NetWorkData(str8, 500, "adPreloadSource.load response is null", null, 8, null).toString();
                                WebView webView2 = nativeApiUrlHandler.getWebView();
                                cr3.e(webView2, "webView");
                                String name2 = NativeApiUrlHandler.class.getName();
                                cr3.e(name2, "NativeApiUrlHandler::class.java.name");
                                bu3.a(webView2, name2, SnapAdConstants.VALUE_FEATURE_STORE_PICTURE, netWorkData);
                            }
                        }));
                        return;
                    }
                    String str8 = str2;
                    cr3.c(str8);
                    String netWorkData = new NetWorkData(str8, 500, "adPreloadSource.preload error", null, 8, null).toString();
                    WebView webView2 = NativeApiUrlHandler.this.getWebView();
                    cr3.e(webView2, "webView");
                    String name2 = NativeApiUrlHandler.class.getName();
                    cr3.e(name2, "NativeApiUrlHandler::class.java.name");
                    bu3.a(webView2, name2, SnapAdConstants.VALUE_FEATURE_STORE_PICTURE, netWorkData);
                }
            }));
            return;
        }
        EventManager companion = EventManager.Companion.getInstance();
        WebView webView2 = getWebView();
        companion.onError(SnapAdConstants.VALUE_FEATURE_STORE_PICTURE, "webView=" + webView2 + " or req_sn=" + str2 + " or url=" + str + " is null or invalid");
    }

    @Override // com.snaptube.ads.mraid.handler.INativeApiHandler
    @HandlerMethod
    public boolean support(@Parameter("feature") @Nullable String str) {
        WebView webView = this.b;
        de1.f(webView, "[console] support feature = " + str, -65536);
        String str2 = this.h;
        ProductionEnv.d(str2, "support = " + str);
        if (str != null) {
            switch (str.hashCode()) {
                case -1647691422:
                    if (str.equals(SnapAdConstants.VALUE_FEATURE_INLINE_VIDEO)) {
                        return true;
                    }
                    break;
                case -178324674:
                    if (str.equals(SnapAdConstants.VALUE_FEATURE_CALENDAR)) {
                        return no5.n("android.permission.WRITE_CALENDAR");
                    }
                    break;
                case 114009:
                    if (str.equals(SnapAdConstants.VALUE_FEATURE_SMS)) {
                        return no5.n("android.permission.SEND_SMS");
                    }
                    break;
                case 114715:
                    if (str.equals(SnapAdConstants.VALUE_FEATURE_TEL)) {
                        return no5.n("android.permission.CALL_PHONE");
                    }
                    break;
                case 459238621:
                    if (!str.equals(SnapAdConstants.VALUE_FEATURE_STORE_PICTURE) || !no5.c() || !no5.n("android.permission.INTERNET")) {
                        return false;
                    }
                    return true;
                case 1901043637:
                    if (str.equals(SnapAdConstants.VALUE_FEATURE_LOCATION)) {
                        return no5.a();
                    }
                    break;
            }
        }
        return false;
    }
}
