package io.intercom.android.sdk.blocks;

import android.text.TextUtils;
import android.widget.ImageView;
import io.intercom.android.sdk.api.Api;
import io.intercom.android.sdk.metrics.MetricTracker;
import io.intercom.android.sdk.utilities.LinkOpener;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011¨\u0006\u0012"}, d2 = {"Lio/intercom/android/sdk/blocks/CarouselImageClickListener;", "Lio/intercom/android/sdk/blocks/ImageClickListener;", "Lio/intercom/android/sdk/api/Api;", MetricTracker.Place.API, "<init>", "(Lio/intercom/android/sdk/api/Api;)V", "", "imageUrl", "linkUrl", "Landroid/widget/ImageView;", "imageView", "", "width", "height", "Lo/dd8;", "onImageClicked", "(Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;II)V", "Lio/intercom/android/sdk/api/Api;", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public final class CarouselImageClickListener implements ImageClickListener {
    @NotNull
    private final Api api;

    public CarouselImageClickListener(@NotNull Api api) {
        cr3.f(api, MetricTracker.Place.API);
        this.api = api;
    }

    @Override // io.intercom.android.sdk.blocks.ImageClickListener
    public void onImageClicked(@NotNull String str, @NotNull String str2, @NotNull ImageView imageView, int i, int i2) {
        cr3.f(str, "imageUrl");
        cr3.f(str2, "linkUrl");
        cr3.f(imageView, "imageView");
        if (!TextUtils.isEmpty(str2)) {
            LinkOpener.handleUrl(str2, imageView.getContext(), this.api);
        }
    }
}
