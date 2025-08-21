package net.pubnative.mediation.adapter.model;

import android.content.Context;
import android.view.ViewGroup;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.ads_log_v2.AdRequestType;
import java.util.Map;
import kotlin.Metadata;
import o.cr3;
import o.md2;
import o.nf1;
import o.uu0;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 %2\u00020\u00012\u00020\u0002:\u0001%Bd\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u000e\u0012\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0002\b\u0012¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\u00112\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0018\u001a\u00020\u00112\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ#\u0010!\u001a\u00020\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010#R$\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010$R$\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010$¨\u0006&"}, d2 = {"Lnet/pubnative/mediation/adapter/model/FallbackNativeAdModel;", "Lnet/pubnative/mediation/adapter/model/SnaptubeNativeAdModel;", "", "Lo/md2;", "ad", "", "placementId", AdFbPostKey.AD_POS, "", "requestTimeStamp", "", "filledOrder", "Lcom/snaptube/ads_log_v2/AdRequestType;", "requestType", "", "reportMap", "Lkotlin/Function1;", "Lo/dd8;", "Lkotlin/ExtensionFunctionType;", "build", "<init>", "(Lo/md2;Ljava/lang/String;Ljava/lang/String;JILcom/snaptube/ads_log_v2/AdRequestType;Ljava/util/Map;Lo/vu2;)V", "onRendered", "(Lo/vu2;)V", "onDestroy", "()V", "getNetworkName", "()Ljava/lang/String;", "getProvider", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "adView", "startTracking", "(Landroid/content/Context;Landroid/view/ViewGroup;)V", "Lo/md2;", "Lo/vu2;", "Companion", "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public class FallbackNativeAdModel extends SnaptubeNativeAdModel {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    public static final String NETWORK_NAME = "fallback";
    @NotNull
    public static final String NETWORK_NAME_NATIVE = "fallback_native";
    @NotNull
    private final md2 ad;
    @Nullable
    private vu2 onDestroy;
    @Nullable
    private vu2 onRendered;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lnet/pubnative/mediation/adapter/model/FallbackNativeAdModel$Companion;", "", "()V", "NETWORK_NAME", "", "NETWORK_NAME_NATIVE", "ads_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FallbackNativeAdModel(@NotNull md2 md2Var, @NotNull String str, @NotNull String str2, long j, int i, @NotNull AdRequestType adRequestType, @NotNull Map<String, ? extends Object> map, @NotNull vu2 vu2Var) {
        super(uu0.d(md2Var.a()), str, str2, j, i, str2, false, map, adRequestType);
        cr3.f(md2Var, "ad");
        cr3.f(str, "placementId");
        cr3.f(str2, AdFbPostKey.AD_POS);
        cr3.f(adRequestType, "requestType");
        cr3.f(map, "reportMap");
        cr3.f(vu2Var, "build");
        this.ad = md2Var;
        vu2Var.invoke(this);
    }

    @Override // net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel, net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @NotNull
    public String getNetworkName() {
        return NETWORK_NAME_NATIVE;
    }

    @Override // net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel, net.pubnative.mediation.request.model.PubnativeAdModel
    @NotNull
    public String getProvider() {
        return NETWORK_NAME;
    }

    public final void onDestroy(@NotNull vu2 vu2Var) {
        cr3.f(vu2Var, "onDestroy");
        this.onDestroy = vu2Var;
    }

    public final void onRendered(@NotNull vu2 vu2Var) {
        cr3.f(vu2Var, "onRendered");
        this.onRendered = vu2Var;
    }

    @Override // net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel, net.pubnative.mediation.request.model.PubnativeAdModel
    public void startTracking(@Nullable Context context, @Nullable ViewGroup viewGroup) {
        super.startTracking(context, viewGroup);
        vu2 vu2Var = this.onRendered;
        if (vu2Var != null) {
            vu2Var.invoke(this.ad);
        }
    }

    public void onDestroy() {
        vu2 vu2Var = this.onDestroy;
        if (vu2Var != null) {
            vu2Var.invoke(this.ad.c());
        }
    }
}
