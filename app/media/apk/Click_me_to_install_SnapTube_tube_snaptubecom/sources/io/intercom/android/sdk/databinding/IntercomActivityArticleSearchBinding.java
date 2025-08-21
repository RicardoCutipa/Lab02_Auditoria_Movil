package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import io.intercom.android.sdk.R;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomActivityArticleSearchBinding implements es8 {
    @NonNull
    public final ImageButton clearSearch;
    @NonNull
    private final ConstraintLayout rootView;
    @NonNull
    public final EditText searchBar;
    @NonNull
    public final TextView searchError;
    @NonNull
    public final IntercomViewHelpCenterTeamHelpBinding searchErrorTeamHelp;
    @NonNull
    public final Group searchErrors;
    @NonNull
    public final RecyclerView searchResultRecyclerView;
    @NonNull
    public final Toolbar toolbar;
    @NonNull
    public final View toolbarDivider;

    private IntercomActivityArticleSearchBinding(@NonNull ConstraintLayout constraintLayout, @NonNull ImageButton imageButton, @NonNull EditText editText, @NonNull TextView textView, @NonNull IntercomViewHelpCenterTeamHelpBinding intercomViewHelpCenterTeamHelpBinding, @NonNull Group group, @NonNull RecyclerView recyclerView, @NonNull Toolbar toolbar, @NonNull View view) {
        this.rootView = constraintLayout;
        this.clearSearch = imageButton;
        this.searchBar = editText;
        this.searchError = textView;
        this.searchErrorTeamHelp = intercomViewHelpCenterTeamHelpBinding;
        this.searchErrors = group;
        this.searchResultRecyclerView = recyclerView;
        this.toolbar = toolbar;
        this.toolbarDivider = view;
    }

    @NonNull
    public static IntercomActivityArticleSearchBinding bind(@NonNull View view) {
        View a;
        View a2;
        int i = R.id.clear_search;
        ImageButton imageButton = (ImageButton) fs8.a(view, i);
        if (imageButton != null) {
            i = R.id.search_bar;
            EditText editText = (EditText) fs8.a(view, i);
            if (editText != null) {
                i = R.id.search_error;
                TextView textView = (TextView) fs8.a(view, i);
                if (textView != null && (a = fs8.a(view, (i = R.id.search_error_team_help))) != null) {
                    IntercomViewHelpCenterTeamHelpBinding bind = IntercomViewHelpCenterTeamHelpBinding.bind(a);
                    i = R.id.search_errors;
                    Group group = (Group) fs8.a(view, i);
                    if (group != null) {
                        i = R.id.search_result_recycler_view;
                        RecyclerView recyclerView = (RecyclerView) fs8.a(view, i);
                        if (recyclerView != null) {
                            i = R.id.toolbar;
                            Toolbar toolbar = (Toolbar) fs8.a(view, i);
                            if (toolbar != null && (a2 = fs8.a(view, (i = R.id.toolbar_divider))) != null) {
                                return new IntercomActivityArticleSearchBinding((ConstraintLayout) view, imageButton, editText, textView, bind, group, recyclerView, toolbar, a2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomActivityArticleSearchBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomActivityArticleSearchBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_activity_article_search, viewGroup, false);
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
