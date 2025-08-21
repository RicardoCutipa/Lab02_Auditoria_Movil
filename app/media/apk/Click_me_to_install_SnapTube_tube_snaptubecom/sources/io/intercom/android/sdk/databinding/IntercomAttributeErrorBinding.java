package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import o.es8;
/* loaded from: classes5.dex */
public final class IntercomAttributeErrorBinding implements es8 {
    @NonNull
    public final TextView errorText;
    @NonNull
    private final TextView rootView;

    private IntercomAttributeErrorBinding(@NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = textView;
        this.errorText = textView2;
    }

    @NonNull
    public static IntercomAttributeErrorBinding bind(@NonNull View view) {
        if (view != null) {
            TextView textView = (TextView) view;
            return new IntercomAttributeErrorBinding(textView, textView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static IntercomAttributeErrorBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomAttributeErrorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_attribute_error, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @NonNull
    public TextView getRoot() {
        return this.rootView;
    }
}
