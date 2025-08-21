package com.snaptube.ads.mraid.handler;

import com.dywx.hybrid.bridge.Parameter;
import com.snaptube.ads.mraid.SnapAdConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0010\u0010\bJ?\u0010\u0013\u001a\u00020\f2\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/snaptube/ads/mraid/handler/INativeApiHandler;", "", "", "getVersion", "()Ljava/lang/String;", "feature", "", "support", "(Ljava/lang/String;)Z", "url", "req_sn", "pic_name", "Lo/dd8;", SnapAdConstants.VALUE_FEATURE_STORE_PICTURE, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "packageName", "isPackageInstalled", "method", SnapAdConstants.KEY_PARAMS, "makeNetworkRequest", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public interface INativeApiHandler {
    @NotNull
    String getVersion();

    boolean isPackageInstalled(@Nullable String str);

    void makeNetworkRequest(@Parameter("url") @Nullable String str, @Parameter("method") @Nullable String str2, @Parameter("params") @Nullable String str3, @Parameter("req_sn") @Nullable String str4);

    void storePicture(@Nullable String str, @Parameter("req_sn") @Nullable String str2, @Parameter("pic_name") @Nullable String str3);

    boolean support(@Nullable String str);
}
