package io.intercom.android.sdk.blocks;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.intercom.commons.utilities.HtmlCompat;
import io.intercom.android.sdk.Provider;
import io.intercom.android.sdk.activities.IntercomVideoActivity;
import io.intercom.android.sdk.blocks.lib.BlockAlignment;
import io.intercom.android.sdk.blocks.lib.interfaces.VideoFileBlock;
import io.intercom.android.sdk.blocks.lib.models.BlockMetadata;
import io.intercom.android.sdk.blocks.views.ParagraphView;
import io.intercom.android.sdk.blocks.views.VideoPreviewView;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.metrics.MetricTracker;
/* loaded from: classes5.dex */
public class VideoFile implements VideoFileBlock {
    private final Provider<AppConfig> appConfigProvider;
    private final MetricTracker metricTracker;
    private final StyleType style;

    public VideoFile(StyleType styleType, Provider<AppConfig> provider, MetricTracker metricTracker) {
        this.style = styleType;
        this.appConfigProvider = provider;
        this.metricTracker = metricTracker;
    }

    private void addClickListenerOnThumbnailView(final ImageView imageView, final String str) {
        if (this.style != StyleType.CHAT_FULL) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: io.intercom.android.sdk.blocks.VideoFile.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    VideoFile.this.metricTracker.startedToPlayVideo();
                    Context context = imageView.getContext();
                    context.startActivity(IntercomVideoActivity.buildIntent(context, str));
                }
            });
        }
    }

    private View textFallback(String str, ViewGroup viewGroup) {
        ParagraphView paragraphView = new ParagraphView(viewGroup.getContext(), StyleType.ADMIN, BlockAlignment.LEFT, this.appConfigProvider.get());
        paragraphView.setText(HtmlCompat.fromHtml(str));
        return paragraphView;
    }

    @Override // io.intercom.android.sdk.blocks.lib.interfaces.VideoFileBlock
    public View addVideoFile(String str, String str2, String str3, BlockMetadata blockMetadata, ViewGroup viewGroup) {
        if (TextUtils.isEmpty(str2)) {
            return textFallback(str, viewGroup);
        }
        VideoPreviewView videoPreviewView = new VideoPreviewView(viewGroup.getContext(), this.appConfigProvider, this.style);
        ImageView thumbnailImageView = videoPreviewView.getThumbnailImageView();
        videoPreviewView.displayThumbnail(str3);
        addClickListenerOnThumbnailView(thumbnailImageView, str2);
        return videoPreviewView;
    }
}
