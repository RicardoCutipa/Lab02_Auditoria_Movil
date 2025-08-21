package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.VideoView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.views.IntercomToolbar;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomActivityVideoBinding implements es8 {
    @NonNull
    public final FrameLayout fullscreenVideoLayout;
    @NonNull
    public final IntercomToolbar intercomToolbar;
    @NonNull
    public final ProgressBar loadingView;
    @NonNull
    private final FrameLayout rootView;
    @NonNull
    public final VideoView videoView;
    @NonNull
    public final FrameLayout videoViewOverlay;

    private IntercomActivityVideoBinding(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull IntercomToolbar intercomToolbar, @NonNull ProgressBar progressBar, @NonNull VideoView videoView, @NonNull FrameLayout frameLayout3) {
        this.rootView = frameLayout;
        this.fullscreenVideoLayout = frameLayout2;
        this.intercomToolbar = intercomToolbar;
        this.loadingView = progressBar;
        this.videoView = videoView;
        this.videoViewOverlay = frameLayout3;
    }

    @NonNull
    public static IntercomActivityVideoBinding bind(@NonNull View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i = R.id.intercom_toolbar;
        IntercomToolbar intercomToolbar = (IntercomToolbar) fs8.a(view, i);
        if (intercomToolbar != null) {
            i = R.id.loading_view;
            ProgressBar progressBar = (ProgressBar) fs8.a(view, i);
            if (progressBar != null) {
                i = R.id.video_view;
                VideoView videoView = (VideoView) fs8.a(view, i);
                if (videoView != null) {
                    i = R.id.video_view_overlay;
                    FrameLayout frameLayout2 = (FrameLayout) fs8.a(view, i);
                    if (frameLayout2 != null) {
                        return new IntercomActivityVideoBinding(frameLayout, frameLayout, intercomToolbar, progressBar, videoView, frameLayout2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomActivityVideoBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomActivityVideoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_activity_video, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
