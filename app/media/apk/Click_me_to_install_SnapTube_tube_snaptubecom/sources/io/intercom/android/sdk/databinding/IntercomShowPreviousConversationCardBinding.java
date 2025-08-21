package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.intercom.android.sdk.R;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomShowPreviousConversationCardBinding implements es8 {
    @NonNull
    public final TextView intercomTextviewSeePrevious;
    @NonNull
    private final ConstraintLayout rootView;

    private IntercomShowPreviousConversationCardBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView) {
        this.rootView = constraintLayout;
        this.intercomTextviewSeePrevious = textView;
    }

    @NonNull
    public static IntercomShowPreviousConversationCardBinding bind(@NonNull View view) {
        int i = R.id.intercom_textview_see_previous;
        TextView textView = (TextView) fs8.a(view, i);
        if (textView != null) {
            return new IntercomShowPreviousConversationCardBinding((ConstraintLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomShowPreviousConversationCardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomShowPreviousConversationCardBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_show_previous_conversation_card, viewGroup, false);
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
