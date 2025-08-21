package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import io.intercom.android.sdk.R;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomConversationHistoryCardBinding implements es8 {
    @NonNull
    public final View divider;
    @NonNull
    public final LinearLayout inboxLayout;
    @NonNull
    public final ConstraintLayout recentConversationCardLayout;
    @NonNull
    public final TextView recentConversationHeader;
    @NonNull
    private final ConstraintLayout rootView;
    @NonNull
    public final TextView seePrevious;
    @NonNull
    public final Group seePreviousLayout;
    @NonNull
    public final Space topPadding;

    private IntercomConversationHistoryCardBinding(@NonNull ConstraintLayout constraintLayout, @NonNull View view, @NonNull LinearLayout linearLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Group group, @NonNull Space space) {
        this.rootView = constraintLayout;
        this.divider = view;
        this.inboxLayout = linearLayout;
        this.recentConversationCardLayout = constraintLayout2;
        this.recentConversationHeader = textView;
        this.seePrevious = textView2;
        this.seePreviousLayout = group;
        this.topPadding = space;
    }

    @NonNull
    public static IntercomConversationHistoryCardBinding bind(@NonNull View view) {
        int i = R.id.divider;
        View a = fs8.a(view, i);
        if (a != null) {
            i = R.id.inbox_layout;
            LinearLayout linearLayout = (LinearLayout) fs8.a(view, i);
            if (linearLayout != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i = R.id.recent_conversation_header;
                TextView textView = (TextView) fs8.a(view, i);
                if (textView != null) {
                    i = R.id.see_previous;
                    TextView textView2 = (TextView) fs8.a(view, i);
                    if (textView2 != null) {
                        i = R.id.see_previous_layout;
                        Group group = (Group) fs8.a(view, i);
                        if (group != null) {
                            i = R.id.top_padding;
                            Space space = (Space) fs8.a(view, i);
                            if (space != null) {
                                return new IntercomConversationHistoryCardBinding(constraintLayout, a, linearLayout, constraintLayout, textView, textView2, group, space);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomConversationHistoryCardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomConversationHistoryCardBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_conversation_history_card, viewGroup, false);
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
