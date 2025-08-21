package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomMessengerAppCardBinding implements es8 {
    @NonNull
    public final ProgressBar loadingView;
    @NonNull
    public final FrameLayout messengerCardLayout;
    @NonNull
    private final FrameLayout rootView;

    private IntercomMessengerAppCardBinding(@NonNull FrameLayout frameLayout, @NonNull ProgressBar progressBar, @NonNull FrameLayout frameLayout2) {
        this.rootView = frameLayout;
        this.loadingView = progressBar;
        this.messengerCardLayout = frameLayout2;
    }

    @NonNull
    public static IntercomMessengerAppCardBinding bind(@NonNull View view) {
        int i = R.id.loading_view;
        ProgressBar progressBar = (ProgressBar) fs8.a(view, i);
        if (progressBar != null) {
            FrameLayout frameLayout = (FrameLayout) view;
            return new IntercomMessengerAppCardBinding(frameLayout, progressBar, frameLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomMessengerAppCardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomMessengerAppCardBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_messenger_app_card, viewGroup, false);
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
