package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.views.IntercomShimmerLayout;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomFragmentHelpCenterArticleBinding implements es8 {
    @NonNull
    public final LinearLayout articleContents;
    @NonNull
    public final TextView articleErrorTextView;
    @NonNull
    public final Group articleErrorViews;
    @NonNull
    public final IntercomShimmerLayout articleLoadingView;
    @NonNull
    public final IntercomViewHelpCenterReactionBinding articleReactions;
    @NonNull
    public final TextView articleRetryButton;
    @NonNull
    public final NestedScrollView articleScrollview;
    @NonNull
    public final IntercomViewHelpCenterTeamHelpBinding articleTeamHelp;
    @NonNull
    public final Toolbar articleToolbar;
    @NonNull
    public final WebView articleWebView;
    @NonNull
    private final ConstraintLayout rootView;

    private IntercomFragmentHelpCenterArticleBinding(@NonNull ConstraintLayout constraintLayout, @NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull Group group, @NonNull IntercomShimmerLayout intercomShimmerLayout, @NonNull IntercomViewHelpCenterReactionBinding intercomViewHelpCenterReactionBinding, @NonNull TextView textView2, @NonNull NestedScrollView nestedScrollView, @NonNull IntercomViewHelpCenterTeamHelpBinding intercomViewHelpCenterTeamHelpBinding, @NonNull Toolbar toolbar, @NonNull WebView webView) {
        this.rootView = constraintLayout;
        this.articleContents = linearLayout;
        this.articleErrorTextView = textView;
        this.articleErrorViews = group;
        this.articleLoadingView = intercomShimmerLayout;
        this.articleReactions = intercomViewHelpCenterReactionBinding;
        this.articleRetryButton = textView2;
        this.articleScrollview = nestedScrollView;
        this.articleTeamHelp = intercomViewHelpCenterTeamHelpBinding;
        this.articleToolbar = toolbar;
        this.articleWebView = webView;
    }

    @NonNull
    public static IntercomFragmentHelpCenterArticleBinding bind(@NonNull View view) {
        View a;
        View a2;
        int i = R.id.article_contents;
        LinearLayout linearLayout = (LinearLayout) fs8.a(view, i);
        if (linearLayout != null) {
            i = R.id.article_error_text_view;
            TextView textView = (TextView) fs8.a(view, i);
            if (textView != null) {
                i = R.id.article_error_views;
                Group group = (Group) fs8.a(view, i);
                if (group != null) {
                    i = R.id.article_loading_view;
                    IntercomShimmerLayout intercomShimmerLayout = (IntercomShimmerLayout) fs8.a(view, i);
                    if (intercomShimmerLayout != null && (a = fs8.a(view, (i = R.id.article_reactions))) != null) {
                        IntercomViewHelpCenterReactionBinding bind = IntercomViewHelpCenterReactionBinding.bind(a);
                        i = R.id.article_retry_button;
                        TextView textView2 = (TextView) fs8.a(view, i);
                        if (textView2 != null) {
                            i = R.id.article_scrollview;
                            NestedScrollView nestedScrollView = (NestedScrollView) fs8.a(view, i);
                            if (nestedScrollView != null && (a2 = fs8.a(view, (i = R.id.article_team_help))) != null) {
                                IntercomViewHelpCenterTeamHelpBinding bind2 = IntercomViewHelpCenterTeamHelpBinding.bind(a2);
                                i = R.id.article_toolbar;
                                Toolbar toolbar = (Toolbar) fs8.a(view, i);
                                if (toolbar != null) {
                                    i = R.id.article_web_view;
                                    WebView webView = (WebView) fs8.a(view, i);
                                    if (webView != null) {
                                        return new IntercomFragmentHelpCenterArticleBinding((ConstraintLayout) view, linearLayout, textView, group, intercomShimmerLayout, bind, textView2, nestedScrollView, bind2, toolbar, webView);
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
    public static IntercomFragmentHelpCenterArticleBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomFragmentHelpCenterArticleBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_fragment_help_center_article, viewGroup, false);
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
