package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomRowConversationRatingBinding implements es8 {
    @NonNull
    public final ImageView avatarView;
    @NonNull
    public final LinearLayout cellLayout;
    @NonNull
    private final LinearLayout rootView;

    private IntercomRowConversationRatingBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.avatarView = imageView;
        this.cellLayout = linearLayout2;
    }

    @NonNull
    public static IntercomRowConversationRatingBinding bind(@NonNull View view) {
        int i = R.id.avatarView;
        ImageView imageView = (ImageView) fs8.a(view, i);
        if (imageView != null) {
            i = R.id.cellLayout;
            LinearLayout linearLayout = (LinearLayout) fs8.a(view, i);
            if (linearLayout != null) {
                return new IntercomRowConversationRatingBinding((LinearLayout) view, imageView, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomRowConversationRatingBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomRowConversationRatingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_row_conversation_rating, viewGroup, false);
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
