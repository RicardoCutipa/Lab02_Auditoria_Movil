package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.views.FullscreenFrameLayout;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomActivityMessengerBinding implements es8 {
    @NonNull
    public final FrameLayout inboxFragment;
    @NonNull
    public final FullscreenFrameLayout messengerContainer;
    @NonNull
    private final FullscreenFrameLayout rootView;

    private IntercomActivityMessengerBinding(@NonNull FullscreenFrameLayout fullscreenFrameLayout, @NonNull FrameLayout frameLayout, @NonNull FullscreenFrameLayout fullscreenFrameLayout2) {
        this.rootView = fullscreenFrameLayout;
        this.inboxFragment = frameLayout;
        this.messengerContainer = fullscreenFrameLayout2;
    }

    @NonNull
    public static IntercomActivityMessengerBinding bind(@NonNull View view) {
        int i = R.id.inbox_fragment;
        FrameLayout frameLayout = (FrameLayout) fs8.a(view, i);
        if (frameLayout != null) {
            FullscreenFrameLayout fullscreenFrameLayout = (FullscreenFrameLayout) view;
            return new IntercomActivityMessengerBinding(fullscreenFrameLayout, frameLayout, fullscreenFrameLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomActivityMessengerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomActivityMessengerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_activity_messenger, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @NonNull
    public FullscreenFrameLayout getRoot() {
        return this.rootView;
    }
}
