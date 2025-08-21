package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomToolbarBinding implements es8 {
    @NonNull
    public final FrameLayout intercomLeftItemLayout;
    @NonNull
    public final ImageView intercomToolbarAvatar;
    @NonNull
    public final View intercomToolbarAvatarActiveState;
    @NonNull
    public final ImageButton intercomToolbarClose;
    @NonNull
    public final View intercomToolbarDivider;
    @NonNull
    public final ImageButton intercomToolbarInbox;
    @NonNull
    public final TextView intercomToolbarSubtitle;
    @NonNull
    public final TextView intercomToolbarTitle;
    @NonNull
    public final LinearLayout intercomToolbarTitleContainer;
    @NonNull
    private final FrameLayout rootView;
    @NonNull
    public final RelativeLayout toolbarContentContainer;
    @NonNull
    public final ProgressBar toolbarProgressBar;
    @NonNull
    public final ImageView wallpaperImage;

    private IntercomToolbarBinding(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull ImageView imageView, @NonNull View view, @NonNull ImageButton imageButton, @NonNull View view2, @NonNull ImageButton imageButton2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull LinearLayout linearLayout, @NonNull RelativeLayout relativeLayout, @NonNull ProgressBar progressBar, @NonNull ImageView imageView2) {
        this.rootView = frameLayout;
        this.intercomLeftItemLayout = frameLayout2;
        this.intercomToolbarAvatar = imageView;
        this.intercomToolbarAvatarActiveState = view;
        this.intercomToolbarClose = imageButton;
        this.intercomToolbarDivider = view2;
        this.intercomToolbarInbox = imageButton2;
        this.intercomToolbarSubtitle = textView;
        this.intercomToolbarTitle = textView2;
        this.intercomToolbarTitleContainer = linearLayout;
        this.toolbarContentContainer = relativeLayout;
        this.toolbarProgressBar = progressBar;
        this.wallpaperImage = imageView2;
    }

    @NonNull
    public static IntercomToolbarBinding bind(@NonNull View view) {
        View a;
        View a2;
        int i = R.id.intercom_left_item_layout;
        FrameLayout frameLayout = (FrameLayout) fs8.a(view, i);
        if (frameLayout != null) {
            i = R.id.intercom_toolbar_avatar;
            ImageView imageView = (ImageView) fs8.a(view, i);
            if (imageView != null && (a = fs8.a(view, (i = R.id.intercom_toolbar_avatar_active_state))) != null) {
                i = R.id.intercom_toolbar_close;
                ImageButton imageButton = (ImageButton) fs8.a(view, i);
                if (imageButton != null && (a2 = fs8.a(view, (i = R.id.intercom_toolbar_divider))) != null) {
                    i = R.id.intercom_toolbar_inbox;
                    ImageButton imageButton2 = (ImageButton) fs8.a(view, i);
                    if (imageButton2 != null) {
                        i = R.id.intercom_toolbar_subtitle;
                        TextView textView = (TextView) fs8.a(view, i);
                        if (textView != null) {
                            i = R.id.intercom_toolbar_title;
                            TextView textView2 = (TextView) fs8.a(view, i);
                            if (textView2 != null) {
                                i = R.id.intercom_toolbar_title_container;
                                LinearLayout linearLayout = (LinearLayout) fs8.a(view, i);
                                if (linearLayout != null) {
                                    i = R.id.toolbar_content_container;
                                    RelativeLayout relativeLayout = (RelativeLayout) fs8.a(view, i);
                                    if (relativeLayout != null) {
                                        i = R.id.toolbar_progress_bar;
                                        ProgressBar progressBar = (ProgressBar) fs8.a(view, i);
                                        if (progressBar != null) {
                                            i = R.id.wallpaper_image;
                                            ImageView imageView2 = (ImageView) fs8.a(view, i);
                                            if (imageView2 != null) {
                                                return new IntercomToolbarBinding((FrameLayout) view, frameLayout, imageView, a, imageButton, a2, imageButton2, textView, textView2, linearLayout, relativeLayout, progressBar, imageView2);
                                            }
                                        }
                                    }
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
    public static IntercomToolbarBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomToolbarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_toolbar, viewGroup, false);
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
