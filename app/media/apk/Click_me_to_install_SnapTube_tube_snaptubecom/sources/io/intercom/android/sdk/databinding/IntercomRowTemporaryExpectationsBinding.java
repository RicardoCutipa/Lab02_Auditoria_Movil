package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.intercom.android.sdk.R;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomRowTemporaryExpectationsBinding implements es8 {
    @NonNull
    public final TextView intercomTemporaryMessage;
    @NonNull
    public final ImageView intercomTemporaryMessageImage;
    @NonNull
    private final ConstraintLayout rootView;

    private IntercomRowTemporaryExpectationsBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ImageView imageView) {
        this.rootView = constraintLayout;
        this.intercomTemporaryMessage = textView;
        this.intercomTemporaryMessageImage = imageView;
    }

    @NonNull
    public static IntercomRowTemporaryExpectationsBinding bind(@NonNull View view) {
        int i = R.id.intercom_temporary_message;
        TextView textView = (TextView) fs8.a(view, i);
        if (textView != null) {
            i = R.id.intercom_temporary_message_image;
            ImageView imageView = (ImageView) fs8.a(view, i);
            if (imageView != null) {
                return new IntercomRowTemporaryExpectationsBinding((ConstraintLayout) view, textView, imageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomRowTemporaryExpectationsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomRowTemporaryExpectationsBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_row_temporary_expectations, viewGroup, false);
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
