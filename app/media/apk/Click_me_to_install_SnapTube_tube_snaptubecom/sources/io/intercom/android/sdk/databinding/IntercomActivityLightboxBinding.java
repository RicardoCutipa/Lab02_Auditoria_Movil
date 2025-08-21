package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.lightbox.LightBoxImageView;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomActivityLightboxBinding implements es8 {
    @NonNull
    public final LightBoxImageView fullImage;
    @NonNull
    public final RelativeLayout rootView;
    @NonNull
    private final RelativeLayout rootView_;

    private IntercomActivityLightboxBinding(@NonNull RelativeLayout relativeLayout, @NonNull LightBoxImageView lightBoxImageView, @NonNull RelativeLayout relativeLayout2) {
        this.rootView_ = relativeLayout;
        this.fullImage = lightBoxImageView;
        this.rootView = relativeLayout2;
    }

    @NonNull
    public static IntercomActivityLightboxBinding bind(@NonNull View view) {
        int i = R.id.full_image;
        LightBoxImageView lightBoxImageView = (LightBoxImageView) fs8.a(view, i);
        if (lightBoxImageView != null) {
            RelativeLayout relativeLayout = (RelativeLayout) view;
            return new IntercomActivityLightboxBinding(relativeLayout, lightBoxImageView, relativeLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomActivityLightboxBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomActivityLightboxBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_activity_lightbox, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView_;
    }
}
