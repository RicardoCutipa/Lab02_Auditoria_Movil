package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import o.es8;
/* loaded from: classes5.dex */
public final class IntercomExpanderButtonBinding implements es8 {
    @NonNull
    public final ImageButton galleryExpandButton;
    @NonNull
    private final ImageButton rootView;

    private IntercomExpanderButtonBinding(@NonNull ImageButton imageButton, @NonNull ImageButton imageButton2) {
        this.rootView = imageButton;
        this.galleryExpandButton = imageButton2;
    }

    @NonNull
    public static IntercomExpanderButtonBinding bind(@NonNull View view) {
        if (view != null) {
            ImageButton imageButton = (ImageButton) view;
            return new IntercomExpanderButtonBinding(imageButton, imageButton);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static IntercomExpanderButtonBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomExpanderButtonBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_expander_button, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @NonNull
    public ImageButton getRoot() {
        return this.rootView;
    }
}
