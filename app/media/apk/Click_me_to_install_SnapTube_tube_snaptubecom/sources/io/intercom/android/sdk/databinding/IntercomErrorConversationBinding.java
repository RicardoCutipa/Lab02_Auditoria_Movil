package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.views.IntercomErrorView;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomErrorConversationBinding implements es8 {
    @NonNull
    public final Button actionButton;
    @NonNull
    public final TextView emptyTextSubtitle;
    @NonNull
    public final TextView emptyTextTitle;
    @NonNull
    public final IntercomErrorView errorLayoutConversation;
    @NonNull
    private final IntercomErrorView rootView;

    private IntercomErrorConversationBinding(@NonNull IntercomErrorView intercomErrorView, @NonNull Button button, @NonNull TextView textView, @NonNull TextView textView2, @NonNull IntercomErrorView intercomErrorView2) {
        this.rootView = intercomErrorView;
        this.actionButton = button;
        this.emptyTextSubtitle = textView;
        this.emptyTextTitle = textView2;
        this.errorLayoutConversation = intercomErrorView2;
    }

    @NonNull
    public static IntercomErrorConversationBinding bind(@NonNull View view) {
        int i = R.id.action_button;
        Button button = (Button) fs8.a(view, i);
        if (button != null) {
            i = R.id.empty_text_subtitle;
            TextView textView = (TextView) fs8.a(view, i);
            if (textView != null) {
                i = R.id.empty_text_title;
                TextView textView2 = (TextView) fs8.a(view, i);
                if (textView2 != null) {
                    IntercomErrorView intercomErrorView = (IntercomErrorView) view;
                    return new IntercomErrorConversationBinding(intercomErrorView, button, textView, textView2, intercomErrorView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomErrorConversationBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomErrorConversationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_error_conversation, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @NonNull
    public IntercomErrorView getRoot() {
        return this.rootView;
    }
}
