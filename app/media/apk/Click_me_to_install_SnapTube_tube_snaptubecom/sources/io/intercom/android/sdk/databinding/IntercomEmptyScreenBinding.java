package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.views.IntercomErrorView;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomEmptyScreenBinding implements es8 {
    @NonNull
    public final TextView closeButton;
    @NonNull
    public final TextView emptyTextSubtitle;
    @NonNull
    public final TextView emptyTextTitle;
    @NonNull
    public final IntercomErrorView errorLayoutEmptyScreen;
    @NonNull
    private final IntercomErrorView rootView;

    private IntercomEmptyScreenBinding(@NonNull IntercomErrorView intercomErrorView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull IntercomErrorView intercomErrorView2) {
        this.rootView = intercomErrorView;
        this.closeButton = textView;
        this.emptyTextSubtitle = textView2;
        this.emptyTextTitle = textView3;
        this.errorLayoutEmptyScreen = intercomErrorView2;
    }

    @NonNull
    public static IntercomEmptyScreenBinding bind(@NonNull View view) {
        int i = R.id.close_button;
        TextView textView = (TextView) fs8.a(view, i);
        if (textView != null) {
            i = R.id.empty_text_subtitle;
            TextView textView2 = (TextView) fs8.a(view, i);
            if (textView2 != null) {
                i = R.id.empty_text_title;
                TextView textView3 = (TextView) fs8.a(view, i);
                if (textView3 != null) {
                    IntercomErrorView intercomErrorView = (IntercomErrorView) view;
                    return new IntercomEmptyScreenBinding(intercomErrorView, textView, textView2, textView3, intercomErrorView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomEmptyScreenBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomEmptyScreenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_empty_screen, viewGroup, false);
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
