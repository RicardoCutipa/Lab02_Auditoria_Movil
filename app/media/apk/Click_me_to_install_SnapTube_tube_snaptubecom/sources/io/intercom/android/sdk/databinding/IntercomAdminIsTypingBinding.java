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
public final class IntercomAdminIsTypingBinding implements es8 {
    @NonNull
    public final ImageView dot1;
    @NonNull
    public final ImageView dot2;
    @NonNull
    public final ImageView dot3;
    @NonNull
    private final LinearLayout rootView;

    private IntercomAdminIsTypingBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3) {
        this.rootView = linearLayout;
        this.dot1 = imageView;
        this.dot2 = imageView2;
        this.dot3 = imageView3;
    }

    @NonNull
    public static IntercomAdminIsTypingBinding bind(@NonNull View view) {
        int i = R.id.dot1;
        ImageView imageView = (ImageView) fs8.a(view, i);
        if (imageView != null) {
            i = R.id.dot2;
            ImageView imageView2 = (ImageView) fs8.a(view, i);
            if (imageView2 != null) {
                i = R.id.dot3;
                ImageView imageView3 = (ImageView) fs8.a(view, i);
                if (imageView3 != null) {
                    return new IntercomAdminIsTypingBinding((LinearLayout) view, imageView, imageView2, imageView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomAdminIsTypingBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomAdminIsTypingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_admin_is_typing, viewGroup, false);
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
