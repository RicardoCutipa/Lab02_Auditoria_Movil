package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import io.intercom.android.sdk.R;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomNewConversationCardBinding implements es8 {
    @NonNull
    public final TextView botExpectationTitle;
    @NonNull
    public final LinearLayout expectationLayout;
    @NonNull
    public final TextView newConversationButton;
    @NonNull
    public final IntercomNewConversationCardAvatarsBinding newConversationCardAvatars;
    @NonNull
    public final Barrier newConversationCardBottomBarrier;
    @NonNull
    public final TextView newConversationCardExpectationHours;
    @NonNull
    public final TextView newConversationCardExpectationTitle;
    @NonNull
    public final ConstraintLayout newConversationCardLayout;
    @NonNull
    public final TextView newConversationCardTitle;
    @NonNull
    public final View newConversationDivider;
    @NonNull
    public final TextView newConversationSeePrevious;
    @NonNull
    public final Group newConversationTeammateElements;
    @NonNull
    private final ConstraintLayout rootView;
    @NonNull
    public final Group seeAllLayout;

    private IntercomNewConversationCardBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull LinearLayout linearLayout, @NonNull TextView textView2, @NonNull IntercomNewConversationCardAvatarsBinding intercomNewConversationCardAvatarsBinding, @NonNull Barrier barrier, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView5, @NonNull View view, @NonNull TextView textView6, @NonNull Group group, @NonNull Group group2) {
        this.rootView = constraintLayout;
        this.botExpectationTitle = textView;
        this.expectationLayout = linearLayout;
        this.newConversationButton = textView2;
        this.newConversationCardAvatars = intercomNewConversationCardAvatarsBinding;
        this.newConversationCardBottomBarrier = barrier;
        this.newConversationCardExpectationHours = textView3;
        this.newConversationCardExpectationTitle = textView4;
        this.newConversationCardLayout = constraintLayout2;
        this.newConversationCardTitle = textView5;
        this.newConversationDivider = view;
        this.newConversationSeePrevious = textView6;
        this.newConversationTeammateElements = group;
        this.seeAllLayout = group2;
    }

    @NonNull
    public static IntercomNewConversationCardBinding bind(@NonNull View view) {
        View a;
        View a2;
        int i = R.id.bot_expectation_title;
        TextView textView = (TextView) fs8.a(view, i);
        if (textView != null) {
            i = R.id.expectation_layout;
            LinearLayout linearLayout = (LinearLayout) fs8.a(view, i);
            if (linearLayout != null) {
                i = R.id.new_conversation_button;
                TextView textView2 = (TextView) fs8.a(view, i);
                if (textView2 != null && (a = fs8.a(view, (i = R.id.new_conversation_card_avatars))) != null) {
                    IntercomNewConversationCardAvatarsBinding bind = IntercomNewConversationCardAvatarsBinding.bind(a);
                    i = R.id.new_conversation_card_bottom_barrier;
                    Barrier barrier = (Barrier) fs8.a(view, i);
                    if (barrier != null) {
                        i = R.id.new_conversation_card_expectation_hours;
                        TextView textView3 = (TextView) fs8.a(view, i);
                        if (textView3 != null) {
                            i = R.id.new_conversation_card_expectation_title;
                            TextView textView4 = (TextView) fs8.a(view, i);
                            if (textView4 != null) {
                                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                i = R.id.new_conversation_card_title;
                                TextView textView5 = (TextView) fs8.a(view, i);
                                if (textView5 != null && (a2 = fs8.a(view, (i = R.id.new_conversation_divider))) != null) {
                                    i = R.id.new_conversation_see_previous;
                                    TextView textView6 = (TextView) fs8.a(view, i);
                                    if (textView6 != null) {
                                        i = R.id.new_conversation_teammate_elements;
                                        Group group = (Group) fs8.a(view, i);
                                        if (group != null) {
                                            i = R.id.see_all_layout;
                                            Group group2 = (Group) fs8.a(view, i);
                                            if (group2 != null) {
                                                return new IntercomNewConversationCardBinding(constraintLayout, textView, linearLayout, textView2, bind, barrier, textView3, textView4, constraintLayout, textView5, a2, textView6, group, group2);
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
    public static IntercomNewConversationCardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomNewConversationCardBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_new_conversation_card, viewGroup, false);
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
