package net.pubnative.mediation.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lnet/pubnative/mediation/utils/AdQualityTrackingListener;", "", "Lo/dd8;", "onAdActivityStart", "()V", "onAdClickCallback", "Lorg/json/JSONObject;", "getAdQualityTrackingInfo", "()Lorg/json/JSONObject;", "mediation_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public interface AdQualityTrackingListener {
    @Nullable
    JSONObject getAdQualityTrackingInfo();

    void onAdActivityStart();

    void onAdClickCallback();
}
