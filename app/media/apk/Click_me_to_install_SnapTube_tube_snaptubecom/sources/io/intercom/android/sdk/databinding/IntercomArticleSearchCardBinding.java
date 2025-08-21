package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.intercom.android.sdk.R;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomArticleSearchCardBinding implements es8 {
    @NonNull
    public final IntercomViewHelpCenterTeamHelpAvatarsBinding articleCardAvatars;
    @NonNull
    public final ConstraintLayout articleCardAvatarsLayout;
    @NonNull
    public final TextView articleSearchButton;
    @NonNull
    public final LinearLayout articleSearchCardLayout;
    @NonNull
    public final TextView articleSearchTitle;
    @NonNull
    private final LinearLayout rootView;
    @NonNull
    public final TextView teammateTitle;

    private IntercomArticleSearchCardBinding(@NonNull LinearLayout linearLayout, @NonNull IntercomViewHelpCenterTeamHelpAvatarsBinding intercomViewHelpCenterTeamHelpAvatarsBinding, @NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull LinearLayout linearLayout2, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.rootView = linearLayout;
        this.articleCardAvatars = intercomViewHelpCenterTeamHelpAvatarsBinding;
        this.articleCardAvatarsLayout = constraintLayout;
        this.articleSearchButton = textView;
        this.articleSearchCardLayout = linearLayout2;
        this.articleSearchTitle = textView2;
        this.teammateTitle = textView3;
    }

    @NonNull
    public static IntercomArticleSearchCardBinding bind(@NonNull View view) {
        int i = R.id.article_card_avatars;
        View a = fs8.a(view, i);
        if (a != null) {
            IntercomViewHelpCenterTeamHelpAvatarsBinding bind = IntercomViewHelpCenterTeamHelpAvatarsBinding.bind(a);
            i = R.id.article_card_avatars_layout;
            ConstraintLayout constraintLayout = (ConstraintLayout) fs8.a(view, i);
            if (constraintLayout != null) {
                i = R.id.article_search_button;
                TextView textView = (TextView) fs8.a(view, i);
                if (textView != null) {
                    LinearLayout linearLayout = (LinearLayout) view;
                    i = R.id.article_search_title;
                    TextView textView2 = (TextView) fs8.a(view, i);
                    if (textView2 != null) {
                        i = R.id.teammate_title;
                        TextView textView3 = (TextView) fs8.a(view, i);
                        if (textView3 != null) {
                            return new IntercomArticleSearchCardBinding(linearLayout, bind, constraintLayout, textView, linearLayout, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomArticleSearchCardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomArticleSearchCardBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_article_search_card, viewGroup, false);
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
