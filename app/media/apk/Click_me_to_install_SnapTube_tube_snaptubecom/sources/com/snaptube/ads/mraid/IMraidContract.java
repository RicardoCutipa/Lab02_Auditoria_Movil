package com.snaptube.ads.mraid;

import android.view.View;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import o.aa;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/snaptube/ads/mraid/IMraidContract;", "", "IMraidAdPresenter", "IMraidAdView", "ads_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface IMraidContract {

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H&¢\u0006\u0004\b\u0018\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/snaptube/ads/mraid/IMraidContract$IMraidAdPresenter;", "", "Lcom/snaptube/ads/mraid/IMraidContract$IMraidAdView;", "t", "Lo/dd8;", "attach", "(Lcom/snaptube/ads/mraid/IMraidContract$IMraidAdView;)V", "detach", "()V", "closeAd", CampaignEx.JSON_NATIVE_VIDEO_RESUME, CampaignEx.JSON_NATIVE_VIDEO_PAUSE, "Landroid/webkit/WebView;", "webView", "bindWebView", "(Landroid/webkit/WebView;)V", "showWebViewAd", "Lo/aa;", "adListener", "setAdListener", "(Lo/aa;)V", "", "isViewAttached", "()Z", "isSourceReady", "ads_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes3.dex */
    public interface IMraidAdPresenter {
        void attach(@NotNull IMraidAdView iMraidAdView);

        void bindWebView(@NotNull WebView webView);

        void closeAd();

        void detach();

        boolean isSourceReady();

        boolean isViewAttached();

        void pause();

        void resume();

        void setAdListener(@NotNull aa aaVar);

        void showWebViewAd(@NotNull WebView webView);
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0005H&¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H&¢\u0006\u0004\b\u0011\u0010\u0007J\u000f\u0010\u0012\u001a\u00020\u0005H&¢\u0006\u0004\b\u0012\u0010\u0007J!\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/snaptube/ads/mraid/IMraidContract$IMraidAdView;", "", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Lo/dd8;", "destroyAdView", "()V", "pauseWeb", "resumeWeb", "Lo/aa;", "adListener", "setAdListener", "(Lo/aa;)V", "", "isSourceReady", "()Z", "showAd", "onBackPressed", "", "code", "", "message", "onError", "(ILjava/lang/String;)V", "ads_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes3.dex */
    public interface IMraidAdView {
        void destroyAdView();

        @NotNull
        View getView();

        boolean isSourceReady();

        void onBackPressed();

        void onError(int i, @Nullable String str);

        void pauseWeb();

        void resumeWeb();

        void setAdListener(@NotNull aa aaVar);

        void showAd();
    }
}
