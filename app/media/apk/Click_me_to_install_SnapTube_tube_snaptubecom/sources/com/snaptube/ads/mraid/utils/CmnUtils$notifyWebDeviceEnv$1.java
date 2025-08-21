package com.snaptube.ads.mraid.utils;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.google.firebase.remoteconfig.RemoteConfigConstants$RequestFieldKey;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineDispatcher;
import net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import o.nn1;
import o.xd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.ads.mraid.utils.CmnUtils$notifyWebDeviceEnv$1", f = "CmnUtils.kt", i = {0}, l = {82}, m = "invokeSuspend", n = {"jsonObject"}, s = {"L$0"})
/* loaded from: classes3.dex */
public final class CmnUtils$notifyWebDeviceEnv$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ WebView $webView;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CmnUtils$notifyWebDeviceEnv$1(Context context, WebView webView, Continuation<? super CmnUtils$notifyWebDeviceEnv$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$webView = webView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new CmnUtils$notifyWebDeviceEnv$1(this.$context, this.$webView, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        JSONObject jSONObject;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                jSONObject = (JSONObject) this.L$0;
                c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            c.b(obj);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("version", "3.0");
            jSONObject2.put("sdk", SnaptubeNativeAdModel.NETWORK_NAME);
            jSONObject2.put(RemoteConfigConstants$RequestFieldKey.SDK_VERSION, "1.0.0");
            jSONObject2.put(RemoteConfigConstants$RequestFieldKey.APP_ID, this.$context.getPackageName());
            CoroutineDispatcher b = nn1.b();
            CmnUtils$notifyWebDeviceEnv$1$googleId$1 cmnUtils$notifyWebDeviceEnv$1$googleId$1 = new CmnUtils$notifyWebDeviceEnv$1$googleId$1(null);
            this.L$0 = jSONObject2;
            this.label = 1;
            Object g = xd0.g(b, cmnUtils$notifyWebDeviceEnv$1$googleId$1, this);
            if (g == f) {
                return f;
            }
            jSONObject = jSONObject2;
            obj = g;
        }
        String str = (String) obj;
        jSONObject.put("ifa", str);
        jSONObject.put("limitAdTracking", TextUtils.isEmpty(str));
        jSONObject.put("coppa", false);
        WebView webView = this.$webView;
        webView.loadUrl("javascript:window.MRAID_ENV=" + jSONObject);
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((CmnUtils$notifyWebDeviceEnv$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
