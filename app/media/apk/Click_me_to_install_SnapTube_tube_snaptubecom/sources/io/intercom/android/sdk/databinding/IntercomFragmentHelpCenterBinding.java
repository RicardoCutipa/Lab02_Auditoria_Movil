package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.views.IntercomShimmerLayout;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomFragmentHelpCenterBinding implements es8 {
    @NonNull
    public final TextView collectionListErrorTextView;
    @NonNull
    public final Group collectionListErrorViews;
    @NonNull
    public final IntercomShimmerLayout collectionListLoadingView;
    @NonNull
    public final RecyclerView collectionListRecyclerView;
    @NonNull
    public final TextView collectionListRetryButton;
    @NonNull
    public final Toolbar collectionListToolbar;
    @NonNull
    private final ConstraintLayout rootView;
    @NonNull
    public final View toolbarDivider;

    private IntercomFragmentHelpCenterBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull Group group, @NonNull IntercomShimmerLayout intercomShimmerLayout, @NonNull RecyclerView recyclerView, @NonNull TextView textView2, @NonNull Toolbar toolbar, @NonNull View view) {
        this.rootView = constraintLayout;
        this.collectionListErrorTextView = textView;
        this.collectionListErrorViews = group;
        this.collectionListLoadingView = intercomShimmerLayout;
        this.collectionListRecyclerView = recyclerView;
        this.collectionListRetryButton = textView2;
        this.collectionListToolbar = toolbar;
        this.toolbarDivider = view;
    }

    @NonNull
    public static IntercomFragmentHelpCenterBinding bind(@NonNull View view) {
        View a;
        int i = R.id.collection_list_error_text_view;
        TextView textView = (TextView) fs8.a(view, i);
        if (textView != null) {
            i = R.id.collection_list_error_views;
            Group group = (Group) fs8.a(view, i);
            if (group != null) {
                i = R.id.collection_list_loading_view;
                IntercomShimmerLayout intercomShimmerLayout = (IntercomShimmerLayout) fs8.a(view, i);
                if (intercomShimmerLayout != null) {
                    i = R.id.collection_list_recycler_view;
                    RecyclerView recyclerView = (RecyclerView) fs8.a(view, i);
                    if (recyclerView != null) {
                        i = R.id.collection_list_retry_button;
                        TextView textView2 = (TextView) fs8.a(view, i);
                        if (textView2 != null) {
                            i = R.id.collection_list_toolbar;
                            Toolbar toolbar = (Toolbar) fs8.a(view, i);
                            if (toolbar != null && (a = fs8.a(view, (i = R.id.toolbar_divider))) != null) {
                                return new IntercomFragmentHelpCenterBinding((ConstraintLayout) view, textView, group, intercomShimmerLayout, recyclerView, textView2, toolbar, a);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomFragmentHelpCenterBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomFragmentHelpCenterBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_fragment_help_center, viewGroup, false);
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
