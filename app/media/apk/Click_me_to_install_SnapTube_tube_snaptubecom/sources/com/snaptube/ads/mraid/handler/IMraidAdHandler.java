package com.snaptube.ads.mraid.handler;

import com.dywx.hybrid.bridge.HandlerMethod;
import com.dywx.hybrid.bridge.Parameter;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.ads.mraid.data.OrientationPropertiesData;
import com.snaptube.ads.mraid.data.PositionData;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\bJ3\u0010\u0010\u001a\u00020\u00042\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H&¢\u0006\u0004\b\u0012\u0010\bJ\u000f\u0010\u0013\u001a\u00020\u0004H&¢\u0006\u0004\b\u0013\u0010\bJ\u001b\u0010\u0014\u001a\u00020\u00042\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H&¢\u0006\u0004\b\u0019\u0010\bJ\u000f\u0010\u001a\u001a\u00020\u000bH&¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010!\u001a\u00020\u00042\n\b\u0001\u0010\u001f\u001a\u0004\u0018\u00010\u00162\n\b\u0001\u0010 \u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000bH&¢\u0006\u0004\b#\u0010\u001bJ\u0011\u0010%\u001a\u0004\u0018\u00010$H&¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0004H'¢\u0006\u0004\b'\u0010\bJ\u000f\u0010(\u001a\u00020\u0004H&¢\u0006\u0004\b(\u0010\bJ#\u0010+\u001a\u00020\u00042\b\u0010)\u001a\u0004\u0018\u00010\u000b2\b\u0010*\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b+\u0010,J\u0011\u0010.\u001a\u0004\u0018\u00010-H&¢\u0006\u0004\b.\u0010/¨\u00060"}, d2 = {"Lcom/snaptube/ads/mraid/handler/IMraidAdHandler;", "", "", "costTime", "Lo/dd8;", "render", "(Ljava/lang/Long;)V", "playableStart", "()V", "playableEnd", "complete", "", "url", "pkgName", "", "type", MRAIDPresenter.OPEN, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "showAdFeedback", "close", "error", "(Ljava/lang/String;)V", "", "isViewable", "()Z", "unload", "getPlacementType", "()Ljava/lang/String;", "Lcom/snaptube/ads/mraid/data/OrientationPropertiesData;", "getOrientationProperties", "()Lcom/snaptube/ads/mraid/data/OrientationPropertiesData;", SnapAdConstants.KEY_ALLOW_ORI_CHANGE, "properties", MRAIDPresenter.SET_ORIENTATION_PROPERTIES, "(Ljava/lang/Boolean;Ljava/lang/String;)V", "getState", "Lcom/snaptube/ads/mraid/data/PositionData;", "getCurrentPosition", "()Lcom/snaptube/ads/mraid/data/PositionData;", "startDownload", "pauseDownload", "action", "json", "commonTrackEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/snaptube/ads_log_v2/AdLogV2Event;", "getAdMetaInfo", "()Lcom/snaptube/ads_log_v2/AdLogV2Event;", "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public interface IMraidAdHandler {
    void close();

    void commonTrackEvent(@Nullable String str, @Nullable String str2);

    void complete();

    void error(@Parameter("error") @Nullable String str);

    @Nullable
    AdLogV2Event getAdMetaInfo();

    @Nullable
    PositionData getCurrentPosition();

    @NotNull
    OrientationPropertiesData getOrientationProperties();

    @NotNull
    /* renamed from: getPlacementType */
    String mo54getPlacementType();

    @NotNull
    String getState();

    boolean isViewable();

    void open(@Parameter("url") @Nullable String str, @Parameter("pkgName") @Nullable String str2, @Parameter("type") @Nullable Integer num);

    void pauseDownload();

    void playableEnd();

    void playableStart();

    void render(@Nullable Long l);

    void setOrientationProperties(@Parameter("allowOrientationChange") @Nullable Boolean bool, @Parameter("forceOrientation") @Nullable String str);

    void showAdFeedback();

    @HandlerMethod
    void startDownload();

    void unload();
}
