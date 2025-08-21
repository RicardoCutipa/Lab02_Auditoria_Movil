package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomImageTextBlockBinding implements es8 {
    @NonNull
    public final FrameLayout imageHolder;
    @NonNull
    private final LinearLayout rootView;
    @NonNull
    public final TextView text;
    @NonNull
    public final TextView title;

    private IntercomImageTextBlockBinding(@NonNull LinearLayout linearLayout, @NonNull FrameLayout frameLayout, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = linearLayout;
        this.imageHolder = frameLayout;
        this.text = textView;
        this.title = textView2;
    }

    @NonNull
    public static IntercomImageTextBlockBinding bind(@NonNull View view) {
        int i = R.id.image_holder;
        FrameLayout frameLayout = (FrameLayout) fs8.a(view, i);
        if (frameLayout != null) {
            i = R.id.text;
            TextView textView = (TextView) fs8.a(view, i);
            if (textView != null) {
                i = R.id.title;
                TextView textView2 = (TextView) fs8.a(view, i);
                if (textView2 != null) {
                    return new IntercomImageTextBlockBinding((LinearLayout) view, frameLayout, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomImageTextBlockBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomImageTextBlockBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_image_text_block, viewGroup, false);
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
