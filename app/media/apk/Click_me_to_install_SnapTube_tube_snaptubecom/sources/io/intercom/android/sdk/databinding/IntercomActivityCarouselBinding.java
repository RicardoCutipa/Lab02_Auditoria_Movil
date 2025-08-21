package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import io.intercom.android.sdk.R;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomActivityCarouselBinding implements es8 {
    @NonNull
    public final ConstraintLayout intercomCarouselCloseContainer;
    @NonNull
    public final ConstraintLayout intercomCarouselRoot;
    @NonNull
    public final ImageButton intercomClose;
    @NonNull
    public final View intercomCloseBackground;
    @NonNull
    public final LinearLayout intercomPageNavigationLayout;
    @NonNull
    public final FrameLayout intercomStateContainer;
    @NonNull
    public final ViewPager intercomViewPager;
    @NonNull
    private final ConstraintLayout rootView;

    private IntercomActivityCarouselBinding(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3, @NonNull ImageButton imageButton, @NonNull View view, @NonNull LinearLayout linearLayout, @NonNull FrameLayout frameLayout, @NonNull ViewPager viewPager) {
        this.rootView = constraintLayout;
        this.intercomCarouselCloseContainer = constraintLayout2;
        this.intercomCarouselRoot = constraintLayout3;
        this.intercomClose = imageButton;
        this.intercomCloseBackground = view;
        this.intercomPageNavigationLayout = linearLayout;
        this.intercomStateContainer = frameLayout;
        this.intercomViewPager = viewPager;
    }

    @NonNull
    public static IntercomActivityCarouselBinding bind(@NonNull View view) {
        View a;
        int i = R.id.intercom_carousel_close_container;
        ConstraintLayout constraintLayout = (ConstraintLayout) fs8.a(view, i);
        if (constraintLayout != null) {
            ConstraintLayout constraintLayout2 = (ConstraintLayout) view;
            i = R.id.intercom_close;
            ImageButton imageButton = (ImageButton) fs8.a(view, i);
            if (imageButton != null && (a = fs8.a(view, (i = R.id.intercom_close_background))) != null) {
                i = R.id.intercom_page_navigation_layout;
                LinearLayout linearLayout = (LinearLayout) fs8.a(view, i);
                if (linearLayout != null) {
                    i = R.id.intercom_state_container;
                    FrameLayout frameLayout = (FrameLayout) fs8.a(view, i);
                    if (frameLayout != null) {
                        i = R.id.intercom_view_pager;
                        ViewPager viewPager = (ViewPager) fs8.a(view, i);
                        if (viewPager != null) {
                            return new IntercomActivityCarouselBinding(constraintLayout2, constraintLayout, constraintLayout2, imageButton, a, linearLayout, frameLayout, viewPager);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomActivityCarouselBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomActivityCarouselBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_activity_carousel, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
