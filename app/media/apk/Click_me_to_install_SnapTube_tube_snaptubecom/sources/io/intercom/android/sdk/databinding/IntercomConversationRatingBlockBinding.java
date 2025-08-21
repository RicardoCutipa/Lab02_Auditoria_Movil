package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomConversationRatingBlockBinding implements es8 {
    @NonNull
    public final LinearLayout intercomRatingOptionsLayout;
    @NonNull
    public final Button intercomRatingTellUsMoreButton;
    @NonNull
    public final ImageView intercomYouRatedImageView;
    @NonNull
    public final LinearLayout intercomYouRatedLayout;
    @NonNull
    public final TextView rateYourConversationTextView;
    @NonNull
    private final LinearLayout rootView;

    private IntercomConversationRatingBlockBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull Button button, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout3, @NonNull TextView textView) {
        this.rootView = linearLayout;
        this.intercomRatingOptionsLayout = linearLayout2;
        this.intercomRatingTellUsMoreButton = button;
        this.intercomYouRatedImageView = imageView;
        this.intercomYouRatedLayout = linearLayout3;
        this.rateYourConversationTextView = textView;
    }

    @NonNull
    public static IntercomConversationRatingBlockBinding bind(@NonNull View view) {
        int i = R.id.intercom_rating_options_layout;
        LinearLayout linearLayout = (LinearLayout) fs8.a(view, i);
        if (linearLayout != null) {
            i = R.id.intercom_rating_tell_us_more_button;
            Button button = (Button) fs8.a(view, i);
            if (button != null) {
                i = R.id.intercom_you_rated_image_view;
                ImageView imageView = (ImageView) fs8.a(view, i);
                if (imageView != null) {
                    i = R.id.intercom_you_rated_layout;
                    LinearLayout linearLayout2 = (LinearLayout) fs8.a(view, i);
                    if (linearLayout2 != null) {
                        i = R.id.rate_your_conversation_text_view;
                        TextView textView = (TextView) fs8.a(view, i);
                        if (textView != null) {
                            return new IntercomConversationRatingBlockBinding((LinearLayout) view, linearLayout, button, imageView, linearLayout2, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomConversationRatingBlockBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomConversationRatingBlockBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_conversation_rating_block, viewGroup, false);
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
