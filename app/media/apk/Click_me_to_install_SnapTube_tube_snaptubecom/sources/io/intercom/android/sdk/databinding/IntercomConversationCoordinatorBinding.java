package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.views.IntercomLinkView;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomConversationCoordinatorBinding implements es8 {
    @NonNull
    public final AppBarLayout appBarLayout;
    @NonNull
    public final CoordinatorLayout conversationCoordinatorLayout;
    @NonNull
    public final RecyclerView conversationList;
    @NonNull
    public final IntercomLinkView intercomLink;
    @NonNull
    public final Toolbar profileToolbar;
    @NonNull
    public final FrameLayout profileToolbarCoordinator;
    @NonNull
    public final FrameLayout replyOptions;
    @NonNull
    private final CoordinatorLayout rootView;
    @NonNull
    public final View toolbarShadow;

    private IntercomConversationCoordinatorBinding(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull CoordinatorLayout coordinatorLayout2, @NonNull RecyclerView recyclerView, @NonNull IntercomLinkView intercomLinkView, @NonNull Toolbar toolbar, @NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull View view) {
        this.rootView = coordinatorLayout;
        this.appBarLayout = appBarLayout;
        this.conversationCoordinatorLayout = coordinatorLayout2;
        this.conversationList = recyclerView;
        this.intercomLink = intercomLinkView;
        this.profileToolbar = toolbar;
        this.profileToolbarCoordinator = frameLayout;
        this.replyOptions = frameLayout2;
        this.toolbarShadow = view;
    }

    @NonNull
    public static IntercomConversationCoordinatorBinding bind(@NonNull View view) {
        View a;
        int i = R.id.app_bar_layout;
        AppBarLayout appBarLayout = (AppBarLayout) fs8.a(view, i);
        if (appBarLayout != null) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
            i = R.id.conversation_list;
            RecyclerView recyclerView = (RecyclerView) fs8.a(view, i);
            if (recyclerView != null) {
                i = R.id.intercom_link;
                IntercomLinkView intercomLinkView = (IntercomLinkView) fs8.a(view, i);
                if (intercomLinkView != null) {
                    i = R.id.profile_toolbar;
                    Toolbar toolbar = (Toolbar) fs8.a(view, i);
                    if (toolbar != null) {
                        i = R.id.profile_toolbar_coordinator;
                        FrameLayout frameLayout = (FrameLayout) fs8.a(view, i);
                        if (frameLayout != null) {
                            i = R.id.reply_options;
                            FrameLayout frameLayout2 = (FrameLayout) fs8.a(view, i);
                            if (frameLayout2 != null && (a = fs8.a(view, (i = R.id.toolbar_shadow))) != null) {
                                return new IntercomConversationCoordinatorBinding(coordinatorLayout, appBarLayout, coordinatorLayout, recyclerView, intercomLinkView, toolbar, frameLayout, frameLayout2, a);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomConversationCoordinatorBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomConversationCoordinatorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_conversation_coordinator, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @NonNull
    public CoordinatorLayout getRoot() {
        return this.rootView;
    }
}
