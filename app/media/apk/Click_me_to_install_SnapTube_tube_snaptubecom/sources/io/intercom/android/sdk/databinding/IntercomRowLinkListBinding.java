package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomRowLinkListBinding implements es8 {
    @NonNull
    public final ImageView avatarView;
    @NonNull
    public final FrameLayout cellLayout;
    @NonNull
    private final LinearLayout rootView;

    private IntercomRowLinkListBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull FrameLayout frameLayout) {
        this.rootView = linearLayout;
        this.avatarView = imageView;
        this.cellLayout = frameLayout;
    }

    @NonNull
    public static IntercomRowLinkListBinding bind(@NonNull View view) {
        int i = R.id.avatarView;
        ImageView imageView = (ImageView) fs8.a(view, i);
        if (imageView != null) {
            i = R.id.cellLayout;
            FrameLayout frameLayout = (FrameLayout) fs8.a(view, i);
            if (frameLayout != null) {
                return new IntercomRowLinkListBinding((LinearLayout) view, imageView, frameLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomRowLinkListBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomRowLinkListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_row_link_list, viewGroup, false);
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
