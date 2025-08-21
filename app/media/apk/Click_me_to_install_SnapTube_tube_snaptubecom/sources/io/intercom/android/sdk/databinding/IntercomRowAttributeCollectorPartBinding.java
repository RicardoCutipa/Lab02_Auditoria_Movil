package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.views.AttributeCollectorCardView;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomRowAttributeCollectorPartBinding implements es8 {
    @NonNull
    public final ImageView avatarView;
    @NonNull
    public final AttributeCollectorCardView cellLayout;
    @NonNull
    private final FrameLayout rootView;

    private IntercomRowAttributeCollectorPartBinding(@NonNull FrameLayout frameLayout, @NonNull ImageView imageView, @NonNull AttributeCollectorCardView attributeCollectorCardView) {
        this.rootView = frameLayout;
        this.avatarView = imageView;
        this.cellLayout = attributeCollectorCardView;
    }

    @NonNull
    public static IntercomRowAttributeCollectorPartBinding bind(@NonNull View view) {
        int i = R.id.avatarView;
        ImageView imageView = (ImageView) fs8.a(view, i);
        if (imageView != null) {
            i = R.id.cellLayout;
            AttributeCollectorCardView attributeCollectorCardView = (AttributeCollectorCardView) fs8.a(view, i);
            if (attributeCollectorCardView != null) {
                return new IntercomRowAttributeCollectorPartBinding((FrameLayout) view, imageView, attributeCollectorCardView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomRowAttributeCollectorPartBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomRowAttributeCollectorPartBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_row_attribute_collector_part, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
