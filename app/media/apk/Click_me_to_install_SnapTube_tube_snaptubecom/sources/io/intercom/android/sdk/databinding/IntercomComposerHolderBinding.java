package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.conversation.ReactionInputView;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomComposerHolderBinding implements es8 {
    @NonNull
    public final FrameLayout composerContainer;
    @NonNull
    public final View composerHolderDivider;
    @NonNull
    public final TextView conversationEndedLabel;
    @NonNull
    public final View disabledView;
    @NonNull
    public final TextView newConversationButton;
    @NonNull
    public final LinearLayout newConversationContainer;
    @NonNull
    public final ReactionInputView reactionInputView;
    @NonNull
    private final RelativeLayout rootView;

    private IntercomComposerHolderBinding(@NonNull RelativeLayout relativeLayout, @NonNull FrameLayout frameLayout, @NonNull View view, @NonNull TextView textView, @NonNull View view2, @NonNull TextView textView2, @NonNull LinearLayout linearLayout, @NonNull ReactionInputView reactionInputView) {
        this.rootView = relativeLayout;
        this.composerContainer = frameLayout;
        this.composerHolderDivider = view;
        this.conversationEndedLabel = textView;
        this.disabledView = view2;
        this.newConversationButton = textView2;
        this.newConversationContainer = linearLayout;
        this.reactionInputView = reactionInputView;
    }

    @NonNull
    public static IntercomComposerHolderBinding bind(@NonNull View view) {
        View a;
        View a2;
        int i = R.id.composer_container;
        FrameLayout frameLayout = (FrameLayout) fs8.a(view, i);
        if (frameLayout != null && (a = fs8.a(view, (i = R.id.composer_holder_divider))) != null) {
            i = R.id.conversation_ended_label;
            TextView textView = (TextView) fs8.a(view, i);
            if (textView != null && (a2 = fs8.a(view, (i = R.id.disabled_view))) != null) {
                i = R.id.new_conversation_button;
                TextView textView2 = (TextView) fs8.a(view, i);
                if (textView2 != null) {
                    i = R.id.new_conversation_container;
                    LinearLayout linearLayout = (LinearLayout) fs8.a(view, i);
                    if (linearLayout != null) {
                        i = R.id.reaction_input_view;
                        ReactionInputView reactionInputView = (ReactionInputView) fs8.a(view, i);
                        if (reactionInputView != null) {
                            return new IntercomComposerHolderBinding((RelativeLayout) view, frameLayout, a, textView, a2, textView2, linearLayout, reactionInputView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomComposerHolderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomComposerHolderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_composer_holder, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
