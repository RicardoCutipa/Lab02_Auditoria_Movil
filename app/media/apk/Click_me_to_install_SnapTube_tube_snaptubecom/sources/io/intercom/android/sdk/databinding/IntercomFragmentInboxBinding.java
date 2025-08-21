package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.views.IntercomToolbar;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomFragmentInboxBinding implements es8 {
    @NonNull
    public final FrameLayout conversationsListRoot;
    @NonNull
    public final RecyclerView inboxRecyclerView;
    @NonNull
    public final FrameLayout intercomInboxContent;
    @NonNull
    public final IntercomToolbar intercomToolbar;
    @NonNull
    public final ProgressBar progressBar;
    @NonNull
    private final FrameLayout rootView;

    private IntercomFragmentInboxBinding(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull RecyclerView recyclerView, @NonNull FrameLayout frameLayout3, @NonNull IntercomToolbar intercomToolbar, @NonNull ProgressBar progressBar) {
        this.rootView = frameLayout;
        this.conversationsListRoot = frameLayout2;
        this.inboxRecyclerView = recyclerView;
        this.intercomInboxContent = frameLayout3;
        this.intercomToolbar = intercomToolbar;
        this.progressBar = progressBar;
    }

    @NonNull
    public static IntercomFragmentInboxBinding bind(@NonNull View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i = R.id.inbox_recycler_view;
        RecyclerView recyclerView = (RecyclerView) fs8.a(view, i);
        if (recyclerView != null) {
            i = R.id.intercom_inbox_content;
            FrameLayout frameLayout2 = (FrameLayout) fs8.a(view, i);
            if (frameLayout2 != null) {
                i = R.id.intercom_toolbar;
                IntercomToolbar intercomToolbar = (IntercomToolbar) fs8.a(view, i);
                if (intercomToolbar != null) {
                    i = R.id.progress_bar;
                    ProgressBar progressBar = (ProgressBar) fs8.a(view, i);
                    if (progressBar != null) {
                        return new IntercomFragmentInboxBinding(frameLayout, frameLayout, recyclerView, frameLayout2, intercomToolbar, progressBar);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomFragmentInboxBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomFragmentInboxBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_fragment_inbox, viewGroup, false);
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
