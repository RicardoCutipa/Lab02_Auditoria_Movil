package com.vungle.ads.internal.network;

import androidx.annotation.VisibleForTesting;
import com.google.firebase.remoteconfig.RemoteConfigConstants$RequestFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.b;
import com.snaptube.extractor.pluginlib.models.Format;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.model.CommonRequestBody;
import com.vungle.ads.internal.model.ConfigPayload;
import com.vungle.ads.internal.network.converters.EmptyResponseConverter;
import com.vungle.ads.internal.network.converters.JsonConverter;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.b23;
import o.b47;
import o.cr3;
import o.dd8;
import o.di6;
import o.fi6;
import o.ig0;
import o.iv3;
import o.m73;
import o.nf1;
import o.nu3;
import o.qu3;
import o.ux3;
import o.ve6;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 22\u00020\u0001:\u00012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JC\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ/\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u001aJM\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J-\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b&\u0010'J-\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b(\u0010'J%\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00172\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b)\u0010*R\u001a\u0010\u0003\u001a\u00020\u00028\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010-R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/vungle/ads/internal/network/VungleApiImpl;", "Lcom/vungle/ads/internal/network/VungleApi;", "Lo/ig0$a;", "okHttpClient", "<init>", "(Lo/ig0$a;)V", "", "ua", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "placementReferenceId", "", Format.Fields.HEADERS, "Lo/di6$a;", "defaultBuilder", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lo/di6$a;", "defaultProtoBufBuilder", "(Ljava/lang/String;Ljava/lang/String;)Lo/di6$a;", RemoteConfigConstants$RequestFieldKey.APP_ID, "Lo/dd8;", "setAppId", "(Ljava/lang/String;)V", "Lcom/vungle/ads/internal/model/CommonRequestBody;", "body", "Lcom/vungle/ads/internal/network/Call;", "Lcom/vungle/ads/internal/model/ConfigPayload;", "config", "(Ljava/lang/String;Ljava/lang/String;Lcom/vungle/ads/internal/model/CommonRequestBody;)Lcom/vungle/ads/internal/network/Call;", "Lcom/vungle/ads/internal/model/AdPayload;", b.JSON_KEY_ADS, "Ljava/lang/Void;", "ri", "url", "Lcom/vungle/ads/internal/network/HttpMethod;", "requestType", "Lo/fi6;", "requestBody", "pingTPAT", "(Ljava/lang/String;Ljava/lang/String;Lcom/vungle/ads/internal/network/HttpMethod;Ljava/util/Map;Lo/fi6;)Lcom/vungle/ads/internal/network/Call;", "sendMetrics", "(Ljava/lang/String;Ljava/lang/String;Lo/fi6;)Lcom/vungle/ads/internal/network/Call;", "sendErrors", "sendAdMarkup", "(Ljava/lang/String;Lo/fi6;)Lcom/vungle/ads/internal/network/Call;", "Lo/ig0$a;", "getOkHttpClient$vungle_ads_release", "()Lo/ig0$a;", "Ljava/lang/String;", "Lcom/vungle/ads/internal/network/converters/EmptyResponseConverter;", "emptyResponseConverter", "Lcom/vungle/ads/internal/network/converters/EmptyResponseConverter;", "Companion", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes4.dex */
public final class VungleApiImpl implements VungleApi {
    @NotNull
    private static final String VUNGLE_VERSION = "7.1.0";
    @Nullable
    private String appId;
    @NotNull
    private final EmptyResponseConverter emptyResponseConverter;
    @NotNull
    private final ig0.a okHttpClient;
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static final nu3 json = iv3.b(null, new vu2() { // from class: com.vungle.ads.internal.network.VungleApiImpl$Companion$json$1
        @Override // o.vu2
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((qu3) obj);
            return dd8.a;
        }

        public final void invoke(@NotNull qu3 qu3Var) {
            cr3.f(qu3Var, "$this$Json");
            qu3Var.f(true);
            qu3Var.d(true);
            qu3Var.e(false);
            qu3Var.c(true);
        }
    }, 1, null);

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/vungle/ads/internal/network/VungleApiImpl$Companion;", "", "<init>", "()V", "", "VUNGLE_VERSION", "Ljava/lang/String;", "Lo/nu3;", "json", "Lo/nu3;", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
    /* loaded from: classes4.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* loaded from: classes4.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HttpMethod.values().length];
            iArr[HttpMethod.GET.ordinal()] = 1;
            iArr[HttpMethod.POST.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public VungleApiImpl(@NotNull ig0.a aVar) {
        cr3.f(aVar, "okHttpClient");
        this.okHttpClient = aVar;
        this.emptyResponseConverter = new EmptyResponseConverter();
    }

    private final di6.a defaultBuilder(String str, String str2, String str3, Map<String, String> map) {
        di6.a a = new di6.a().s(str2).a("User-Agent", str).a("Vungle-Version", VUNGLE_VERSION).a("Content-Type", "application/json");
        String str4 = this.appId;
        if (str4 != null) {
            a.a("X-Vungle-App-Id", str4);
        }
        if (map != null) {
            a.i(b23.b.g(map));
        }
        if (str3 != null) {
            a.a("X-Vungle-Placement-Ref-Id", str3);
        }
        return a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ di6.a defaultBuilder$default(VungleApiImpl vungleApiImpl, String str, String str2, String str3, Map map, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            map = null;
        }
        return vungleApiImpl.defaultBuilder(str, str2, str3, map);
    }

    private final di6.a defaultProtoBufBuilder(String str, String str2) {
        di6.a a = new di6.a().s(str2).a("User-Agent", str).a("Vungle-Version", VUNGLE_VERSION).a("Content-Type", "application/x-protobuf");
        String str3 = this.appId;
        if (str3 != null) {
            a.a("X-Vungle-App-Id", str3);
        }
        return a;
    }

    @Override // com.vungle.ads.internal.network.VungleApi
    @Nullable
    public Call<AdPayload> ads(@NotNull String str, @NotNull String str2, @NotNull CommonRequestBody commonRequestBody) {
        String str3;
        List<String> placements;
        cr3.f(str, "ua");
        cr3.f(str2, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        cr3.f(commonRequestBody, "body");
        try {
            nu3 nu3Var = json;
            ux3 c = b47.c(nu3Var.a(), ve6.l(CommonRequestBody.class));
            cr3.d(c, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            String c2 = nu3Var.c(c, commonRequestBody);
            CommonRequestBody.RequestParam request = commonRequestBody.getRequest();
            if (request != null && (placements = request.getPlacements()) != null) {
                str3 = (String) CollectionsKt___CollectionsKt.a0(placements);
            } else {
                str3 = null;
            }
            return new OkHttpCall(this.okHttpClient.a(defaultBuilder$default(this, str, str2, str3, null, 8, null).k(fi6.Companion.b(c2, null)).b()), new JsonConverter(ve6.l(AdPayload.class)));
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.vungle.ads.internal.network.VungleApi
    @Nullable
    public Call<ConfigPayload> config(@NotNull String str, @NotNull String str2, @NotNull CommonRequestBody commonRequestBody) {
        cr3.f(str, "ua");
        cr3.f(str2, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        cr3.f(commonRequestBody, "body");
        try {
            nu3 nu3Var = json;
            ux3 c = b47.c(nu3Var.a(), ve6.l(CommonRequestBody.class));
            cr3.d(c, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            return new OkHttpCall(this.okHttpClient.a(defaultBuilder$default(this, str, str2, null, null, 12, null).k(fi6.Companion.b(nu3Var.c(c, commonRequestBody), null)).b()), new JsonConverter(ve6.l(ConfigPayload.class)));
        } catch (Exception unused) {
            return null;
        }
    }

    @VisibleForTesting
    @NotNull
    public final ig0.a getOkHttpClient$vungle_ads_release() {
        return this.okHttpClient;
    }

    @Override // com.vungle.ads.internal.network.VungleApi
    @NotNull
    public Call<Void> pingTPAT(@NotNull String str, @NotNull String str2, @NotNull HttpMethod httpMethod, @Nullable Map<String, String> map, @Nullable fi6 fi6Var) {
        di6 b;
        cr3.f(str, "ua");
        cr3.f(str2, "url");
        cr3.f(httpMethod, "requestType");
        di6.a defaultBuilder$default = defaultBuilder$default(this, str, m73.k.d(str2).k().f().toString(), null, map, 4, null);
        int i = WhenMappings.$EnumSwitchMapping$0[httpMethod.ordinal()];
        if (i != 1) {
            if (i == 2) {
                if (fi6Var == null) {
                    fi6Var = fi6.a.p(fi6.Companion, new byte[0], null, 0, 0, 6, null);
                }
                b = defaultBuilder$default.k(fi6Var).b();
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            b = defaultBuilder$default.d().b();
        }
        return new OkHttpCall(this.okHttpClient.a(b), this.emptyResponseConverter);
    }

    @Override // com.vungle.ads.internal.network.VungleApi
    @Nullable
    public Call<Void> ri(@NotNull String str, @NotNull String str2, @NotNull CommonRequestBody commonRequestBody) {
        cr3.f(str, "ua");
        cr3.f(str2, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        cr3.f(commonRequestBody, "body");
        try {
            nu3 nu3Var = json;
            ux3 c = b47.c(nu3Var.a(), ve6.l(CommonRequestBody.class));
            cr3.d(c, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            return new OkHttpCall(this.okHttpClient.a(defaultBuilder$default(this, str, str2, null, null, 12, null).k(fi6.Companion.b(nu3Var.c(c, commonRequestBody), null)).b()), this.emptyResponseConverter);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.vungle.ads.internal.network.VungleApi
    @NotNull
    public Call<Void> sendAdMarkup(@NotNull String str, @NotNull fi6 fi6Var) {
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        cr3.f(fi6Var, "requestBody");
        return new OkHttpCall(this.okHttpClient.a(defaultBuilder$default(this, "debug", m73.k.d(str).k().f().toString(), null, null, 12, null).k(fi6Var).b()), this.emptyResponseConverter);
    }

    @Override // com.vungle.ads.internal.network.VungleApi
    @NotNull
    public Call<Void> sendErrors(@NotNull String str, @NotNull String str2, @NotNull fi6 fi6Var) {
        cr3.f(str, "ua");
        cr3.f(str2, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        cr3.f(fi6Var, "requestBody");
        return new OkHttpCall(this.okHttpClient.a(defaultProtoBufBuilder(str, m73.k.d(str2).k().f().toString()).k(fi6Var).b()), this.emptyResponseConverter);
    }

    @Override // com.vungle.ads.internal.network.VungleApi
    @NotNull
    public Call<Void> sendMetrics(@NotNull String str, @NotNull String str2, @NotNull fi6 fi6Var) {
        cr3.f(str, "ua");
        cr3.f(str2, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        cr3.f(fi6Var, "requestBody");
        return new OkHttpCall(this.okHttpClient.a(defaultProtoBufBuilder(str, m73.k.d(str2).k().f().toString()).k(fi6Var).b()), this.emptyResponseConverter);
    }

    @Override // com.vungle.ads.internal.network.VungleApi
    public void setAppId(@NotNull String str) {
        cr3.f(str, RemoteConfigConstants$RequestFieldKey.APP_ID);
        this.appId = str;
    }
}
