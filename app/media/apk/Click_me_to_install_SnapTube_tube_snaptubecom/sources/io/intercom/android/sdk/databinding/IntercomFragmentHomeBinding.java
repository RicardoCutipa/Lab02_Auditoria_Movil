package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.views.HomeToolbar;
import io.intercom.android.sdk.views.IntercomLinkView;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomFragmentHomeBinding implements es8 {
    @NonNull
    public final AppBarLayout appBarLayout;
    @NonNull
    public final RecyclerView cardList;
    @NonNull
    public final ConstraintLayout homeCoordinatorLayout;
    @NonNull
    public final View intercomCloseBackground;
    @NonNull
    public final ConstraintLayout intercomHomeCloseContainer;
    @NonNull
    public final IntercomEmptyScreenBinding intercomHomeEmpty;
    @NonNull
    public final IntercomErrorHomeScreenBinding intercomHomeError;
    @NonNull
    public final FrameLayout intercomHomeLinkContainer;
    @NonNull
    public final View intercomHomeLinkShadow;
    @NonNull
    public final ProgressBar intercomHomeLoader;
    @NonNull
    public final IntercomLinkView intercomLink;
    @NonNull
    public final HomeToolbar intercomToolbar;
    @NonNull
    public final ImageButton intercomToolbarClose;
    @NonNull
    private final ConstraintLayout rootView;
    @NonNull
    public final View toolbarShadow;

    private IntercomFragmentHomeBinding(@NonNull ConstraintLayout constraintLayout, @NonNull AppBarLayout appBarLayout, @NonNull RecyclerView recyclerView, @NonNull ConstraintLayout constraintLayout2, @NonNull View view, @NonNull ConstraintLayout constraintLayout3, @NonNull IntercomEmptyScreenBinding intercomEmptyScreenBinding, @NonNull IntercomErrorHomeScreenBinding intercomErrorHomeScreenBinding, @NonNull FrameLayout frameLayout, @NonNull View view2, @NonNull ProgressBar progressBar, @NonNull IntercomLinkView intercomLinkView, @NonNull HomeToolbar homeToolbar, @NonNull ImageButton imageButton, @NonNull View view3) {
        this.rootView = constraintLayout;
        this.appBarLayout = appBarLayout;
        this.cardList = recyclerView;
        this.homeCoordinatorLayout = constraintLayout2;
        this.intercomCloseBackground = view;
        this.intercomHomeCloseContainer = constraintLayout3;
        this.intercomHomeEmpty = intercomEmptyScreenBinding;
        this.intercomHomeError = intercomErrorHomeScreenBinding;
        this.intercomHomeLinkContainer = frameLayout;
        this.intercomHomeLinkShadow = view2;
        this.intercomHomeLoader = progressBar;
        this.intercomLink = intercomLinkView;
        this.intercomToolbar = homeToolbar;
        this.intercomToolbarClose = imageButton;
        this.toolbarShadow = view3;
    }

    @NonNull
    public static IntercomFragmentHomeBinding bind(@NonNull View view) {
        View a;
        View a2;
        View a3;
        int i = R.id.app_bar_layout;
        AppBarLayout appBarLayout = (AppBarLayout) fs8.a(view, i);
        if (appBarLayout != null) {
            i = R.id.card_list;
            RecyclerView recyclerView = (RecyclerView) fs8.a(view, i);
            if (recyclerView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i = R.id.intercom_close_background;
                View a4 = fs8.a(view, i);
                if (a4 != null) {
                    i = R.id.intercom_home_close_container;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) fs8.a(view, i);
                    if (constraintLayout2 != null && (a = fs8.a(view, (i = R.id.intercom_home_empty))) != null) {
                        IntercomEmptyScreenBinding bind = IntercomEmptyScreenBinding.bind(a);
                        i = R.id.intercom_home_error;
                        View a5 = fs8.a(view, i);
                        if (a5 != null) {
                            IntercomErrorHomeScreenBinding bind2 = IntercomErrorHomeScreenBinding.bind(a5);
                            i = R.id.intercom_home_link_container;
                            FrameLayout frameLayout = (FrameLayout) fs8.a(view, i);
                            if (frameLayout != null && (a2 = fs8.a(view, (i = R.id.intercom_home_link_shadow))) != null) {
                                i = R.id.intercom_home_loader;
                                ProgressBar progressBar = (ProgressBar) fs8.a(view, i);
                                if (progressBar != null) {
                                    i = R.id.intercom_link;
                                    IntercomLinkView intercomLinkView = (IntercomLinkView) fs8.a(view, i);
                                    if (intercomLinkView != null) {
                                        i = R.id.intercom_toolbar;
                                        HomeToolbar homeToolbar = (HomeToolbar) fs8.a(view, i);
                                        if (homeToolbar != null) {
                                            i = R.id.intercom_toolbar_close;
                                            ImageButton imageButton = (ImageButton) fs8.a(view, i);
                                            if (imageButton != null && (a3 = fs8.a(view, (i = R.id.toolbar_shadow))) != null) {
                                                return new IntercomFragmentHomeBinding(constraintLayout, appBarLayout, recyclerView, constraintLayout, a4, constraintLayout2, bind, bind2, frameLayout, a2, progressBar, intercomLinkView, homeToolbar, imageButton, a3);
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
    public static IntercomFragmentHomeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomFragmentHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_fragment_home, viewGroup, false);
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
