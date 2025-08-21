package com.snaptube.ads.mraid.handler;

import android.content.Context;
import com.dywx.hybrid.bridge.HandlerMethod;
import com.dywx.hybrid.bridge.Parameter;
import com.dywx.hybrid.handler.base.BaseUrlHandler;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.c.h;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.ads.mraid.data.OrientationPropertiesData;
import com.snaptube.ads.mraid.data.PositionData;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.player_guide.f;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import kotlin.Metadata;
import o.cr3;
import o.de1;
import o.j24;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\f2\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0017¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\fH\u0017¢\u0006\u0004\b\u0012\u0010\u0010J3\u0010\u0018\u001a\u00020\f2\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u00132\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\fH\u0017¢\u0006\u0004\b\u001a\u0010\u0010J\u000f\u0010\u001b\u001a\u00020\fH\u0017¢\u0006\u0004\b\u001b\u0010\u0010J\u001b\u0010\u001c\u001a\u00020\f2\n\b\u0001\u0010\u001c\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0017¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\fH\u0017¢\u0006\u0004\b!\u0010\u0010J\u000f\u0010\"\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0017¢\u0006\u0004\b%\u0010&J'\u0010)\u001a\u00020\f2\n\b\u0001\u0010'\u001a\u0004\u0018\u00010\u001e2\n\b\u0001\u0010(\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0013H\u0017¢\u0006\u0004\b+\u0010#J\u0011\u0010-\u001a\u0004\u0018\u00010,H\u0017¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\fH\u0017¢\u0006\u0004\b/\u0010\u0010J\u000f\u00100\u001a\u00020\fH\u0017¢\u0006\u0004\b0\u0010\u0010J'\u00103\u001a\u00020\f2\n\b\u0001\u00101\u001a\u0004\u0018\u00010\u00132\n\b\u0001\u00102\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b3\u00104J\u0011\u00106\u001a\u0004\u0018\u000105H\u0017¢\u0006\u0004\b6\u00107R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001c\u0010G\u001a\n D*\u0004\u0018\u00010\u00130\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006H"}, d2 = {"Lcom/snaptube/ads/mraid/handler/MraidAdHandler;", "Lcom/dywx/hybrid/handler/base/BaseUrlHandler;", "Lcom/snaptube/ads/mraid/handler/IMraidAdHandler;", "Landroid/content/Context;", "context", "Lo/j24;", "lifecycleOwner", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Landroid/content/Context;Lo/j24;Lcom/snaptube/ads/mraid/handler/IMraidAdHandler;)V", "", "costTime", "Lo/dd8;", "render", "(Ljava/lang/Long;)V", "playableStart", "()V", "playableEnd", "complete", "", "url", "pkgName", "", "type", MRAIDPresenter.OPEN, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "showAdFeedback", "close", "error", "(Ljava/lang/String;)V", "", "isViewable", "()Z", "unload", "getPlacementType", "()Ljava/lang/String;", "Lcom/snaptube/ads/mraid/data/OrientationPropertiesData;", "getOrientationProperties", "()Lcom/snaptube/ads/mraid/data/OrientationPropertiesData;", SnapAdConstants.KEY_ALLOW_ORI_CHANGE, SnapAdConstants.KEY_FORCE_ORI, MRAIDPresenter.SET_ORIENTATION_PROPERTIES, "(Ljava/lang/Boolean;Ljava/lang/String;)V", "getState", "Lcom/snaptube/ads/mraid/data/PositionData;", "getCurrentPosition", "()Lcom/snaptube/ads/mraid/data/PositionData;", "startDownload", "pauseDownload", "action", "json", "commonTrackEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/snaptube/ads_log_v2/AdLogV2Event;", "getAdMetaInfo", "()Lcom/snaptube/ads_log_v2/AdLogV2Event;", f.c, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "g", "Lo/j24;", "getLifecycleOwner", "()Lo/j24;", h.a, "Lcom/snaptube/ads/mraid/handler/IMraidAdHandler;", "getListener", "()Lcom/snaptube/ads/mraid/handler/IMraidAdHandler;", "kotlin.jvm.PlatformType", "i", "Ljava/lang/String;", Format.Fields.TAG, "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class MraidAdHandler extends BaseUrlHandler implements IMraidAdHandler {
    public final Context f;
    public final j24 g;
    public final IMraidAdHandler h;
    public final String i;

    public MraidAdHandler(@NotNull Context context, @NotNull j24 j24Var, @NotNull IMraidAdHandler iMraidAdHandler) {
        cr3.f(context, "context");
        cr3.f(j24Var, "lifecycleOwner");
        cr3.f(iMraidAdHandler, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f = context;
        this.g = j24Var;
        this.h = iMraidAdHandler;
        this.i = MraidAdHandler.class.getSimpleName();
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    public void close() {
        ProductionEnv.d(this.i, "close...");
        de1.f(this.b, "[console] close...", -65536);
        this.h.close();
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    public void commonTrackEvent(@Parameter("action") @Nullable String str, @Parameter("json") @Nullable String str2) {
        String str3 = this.i;
        ProductionEnv.d(str3, "commonTrackEvent..." + str + " " + str2);
        this.h.commonTrackEvent(str, str2);
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    public void complete() {
        ProductionEnv.d(this.i, "complete...");
        this.h.complete();
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    public void error(@Parameter("error") @Nullable String str) {
        this.h.error(str);
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    @Nullable
    public AdLogV2Event getAdMetaInfo() {
        ProductionEnv.d(this.i, "getAdMetaInfo...");
        return this.h.getAdMetaInfo();
    }

    @NotNull
    public final Context getContext() {
        return this.f;
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    @Nullable
    public PositionData getCurrentPosition() {
        ProductionEnv.d(this.i, "getCurrentPosition...");
        return this.h.getCurrentPosition();
    }

    @NotNull
    public final j24 getLifecycleOwner() {
        return this.g;
    }

    @NotNull
    public final IMraidAdHandler getListener() {
        return this.h;
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    @NotNull
    public OrientationPropertiesData getOrientationProperties() {
        ProductionEnv.d(this.i, "getOrientationProperties...");
        return this.h.getOrientationProperties();
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    @NotNull
    /* renamed from: getPlacementType */
    public String mo54getPlacementType() {
        ProductionEnv.d(this.i, "getPlacementType...");
        return this.h.mo54getPlacementType();
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    @NotNull
    public String getState() {
        ProductionEnv.d(this.i, "getState...");
        return this.h.getState();
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    public boolean isViewable() {
        ProductionEnv.d(this.i, "isViewable...");
        return this.h.isViewable();
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    public void open(@Parameter("url") @Nullable String str, @Parameter("pkgName") @Nullable String str2, @Parameter("type") @Nullable Integer num) {
        String str3 = this.i;
        ProductionEnv.d(str3, "open..." + str + " " + str2 + " " + num);
        this.h.open(str, str2, num);
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    public void pauseDownload() {
        ProductionEnv.d(this.i, "pauseDownload...");
        this.h.pauseDownload();
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    public void playableEnd() {
        ProductionEnv.d(this.i, "playableEnd...");
        this.h.playableEnd();
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    public void playableStart() {
        ProductionEnv.d(this.i, "playableStart...");
        this.h.playableStart();
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    public void render(@Parameter("costTime") @Nullable Long l) {
        ProductionEnv.d(this.i, "render...");
        this.h.render(l);
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    public void setOrientationProperties(@Parameter("allowOrientationChange") @Nullable Boolean bool, @Parameter("forceOrientation") @Nullable String str) {
        ProductionEnv.d(this.i, "setOrientationProperties...");
        this.h.setOrientationProperties(bool, str);
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    public void showAdFeedback() {
        ProductionEnv.d(this.i, "showAdFeedback...");
        this.h.showAdFeedback();
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    public void startDownload() {
        ProductionEnv.d(this.i, "startDownload...");
        this.h.startDownload();
    }

    @Override // com.snaptube.ads.mraid.handler.IMraidAdHandler
    @HandlerMethod
    public void unload() {
        ProductionEnv.d(this.i, "unload...");
        this.h.unload();
    }
}
