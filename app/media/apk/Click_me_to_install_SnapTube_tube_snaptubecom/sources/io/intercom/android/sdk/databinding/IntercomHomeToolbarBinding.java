package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import io.intercom.android.sdk.R;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomHomeToolbarBinding implements es8 {
    @NonNull
    public final Space bottomPadding;
    @NonNull
    public final AppCompatTextView intercomToolbarGreeting;
    @NonNull
    public final AppCompatTextView intercomToolbarIntro;
    @NonNull
    public final ImageView intercomToolbarLogo;
    @NonNull
    private final FrameLayout rootView;
    @NonNull
    public final RelativeLayout toolbarContentContainer;
    @NonNull
    public final Space topPadding;
    @NonNull
    public final ImageView wallpaperImage;

    private IntercomHomeToolbarBinding(@NonNull FrameLayout frameLayout, @NonNull Space space, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull ImageView imageView, @NonNull RelativeLayout relativeLayout, @NonNull Space space2, @NonNull ImageView imageView2) {
        this.rootView = frameLayout;
        this.bottomPadding = space;
        this.intercomToolbarGreeting = appCompatTextView;
        this.intercomToolbarIntro = appCompatTextView2;
        this.intercomToolbarLogo = imageView;
        this.toolbarContentContainer = relativeLayout;
        this.topPadding = space2;
        this.wallpaperImage = imageView2;
    }

    @NonNull
    public static IntercomHomeToolbarBinding bind(@NonNull View view) {
        int i = R.id.bottom_padding;
        Space space = (Space) fs8.a(view, i);
        if (space != null) {
            i = R.id.intercom_toolbar_greeting;
            AppCompatTextView appCompatTextView = (AppCompatTextView) fs8.a(view, i);
            if (appCompatTextView != null) {
                i = R.id.intercom_toolbar_intro;
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) fs8.a(view, i);
                if (appCompatTextView2 != null) {
                    i = R.id.intercom_toolbar_logo;
                    ImageView imageView = (ImageView) fs8.a(view, i);
                    if (imageView != null) {
                        i = R.id.toolbar_content_container;
                        RelativeLayout relativeLayout = (RelativeLayout) fs8.a(view, i);
                        if (relativeLayout != null) {
                            i = R.id.top_padding;
                            Space space2 = (Space) fs8.a(view, i);
                            if (space2 != null) {
                                i = R.id.wallpaper_image;
                                ImageView imageView2 = (ImageView) fs8.a(view, i);
                                if (imageView2 != null) {
                                    return new IntercomHomeToolbarBinding((FrameLayout) view, space, appCompatTextView, appCompatTextView2, imageView, relativeLayout, space2, imageView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomHomeToolbarBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomHomeToolbarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_home_toolbar, viewGroup, false);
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
