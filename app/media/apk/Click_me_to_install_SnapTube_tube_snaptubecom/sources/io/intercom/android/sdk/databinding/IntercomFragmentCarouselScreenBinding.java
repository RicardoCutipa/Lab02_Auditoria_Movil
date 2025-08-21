package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.views.ContentAwareScrollView;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomFragmentCarouselScreenBinding implements es8 {
    @NonNull
    public final LinearLayout intercomCarouselActionLayout;
    @NonNull
    public final FrameLayout intercomCarouselContentContainer;
    @NonNull
    public final LinearLayout intercomCarouselFragmentRoot;
    @NonNull
    public final View intercomCarouselGradient;
    @NonNull
    public final ContentAwareScrollView intercomCarouselScrollView;
    @NonNull
    private final LinearLayout rootView;

    private IntercomFragmentCarouselScreenBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull FrameLayout frameLayout, @NonNull LinearLayout linearLayout3, @NonNull View view, @NonNull ContentAwareScrollView contentAwareScrollView) {
        this.rootView = linearLayout;
        this.intercomCarouselActionLayout = linearLayout2;
        this.intercomCarouselContentContainer = frameLayout;
        this.intercomCarouselFragmentRoot = linearLayout3;
        this.intercomCarouselGradient = view;
        this.intercomCarouselScrollView = contentAwareScrollView;
    }

    @NonNull
    public static IntercomFragmentCarouselScreenBinding bind(@NonNull View view) {
        int i = R.id.intercom_carousel_action_layout;
        LinearLayout linearLayout = (LinearLayout) fs8.a(view, i);
        if (linearLayout != null) {
            i = R.id.intercom_carousel_content_container;
            FrameLayout frameLayout = (FrameLayout) fs8.a(view, i);
            if (frameLayout != null) {
                LinearLayout linearLayout2 = (LinearLayout) view;
                i = R.id.intercom_carousel_gradient;
                View a = fs8.a(view, i);
                if (a != null) {
                    i = R.id.intercom_carousel_scroll_view;
                    ContentAwareScrollView contentAwareScrollView = (ContentAwareScrollView) fs8.a(view, i);
                    if (contentAwareScrollView != null) {
                        return new IntercomFragmentCarouselScreenBinding(linearLayout2, linearLayout, frameLayout, linearLayout2, a, contentAwareScrollView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomFragmentCarouselScreenBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomFragmentCarouselScreenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_fragment_carousel_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
