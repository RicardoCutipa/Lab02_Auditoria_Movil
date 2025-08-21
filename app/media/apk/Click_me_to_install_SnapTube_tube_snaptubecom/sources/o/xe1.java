package o;

import net.pubnative.mediation.request.model.PubnativeAdModel;
/* loaded from: classes3.dex */
public class xe1 implements aa {
    @Override // o.aa
    public /* synthetic */ void onAdImpression(String str, String str2, String str3, PubnativeAdModel pubnativeAdModel) {
        z9.a(this, str, str2, str3, pubnativeAdModel);
    }

    @Override // o.aa
    public /* synthetic */ void onAdResourceReady(int i) {
        z9.b(this, i);
    }

    @Override // o.aa
    public void onAdImpression(String str, String str2, String str3) {
    }

    @Override // o.aa
    public void onAdClose(String str) {
    }

    @Override // o.aa
    public void onAdRequest(String str) {
    }

    @Override // o.aa
    public void onAdRewarded(String str) {
    }

    @Override // o.aa
    public void onAdSkip(String str) {
    }

    @Override // o.aa
    public void onAdError(String str, Throwable th) {
    }

    @Override // o.aa
    public void onAdClick(String str, String str2, String str3) {
    }

    @Override // o.aa
    public void onAdFill(String str, String str2, String str3) {
    }

    @Override // o.aa
    public void onAdNetworkRequest(String str, String str2, String str3) {
    }
}
