package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.intercom.android.sdk.R;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomAttributeNameBinding implements es8 {
    @NonNull
    public final TextView attributeName;
    @NonNull
    public final TextView multiAttributeLabel;
    @NonNull
    private final ConstraintLayout rootView;

    private IntercomAttributeNameBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = constraintLayout;
        this.attributeName = textView;
        this.multiAttributeLabel = textView2;
    }

    @NonNull
    public static IntercomAttributeNameBinding bind(@NonNull View view) {
        int i = R.id.attribute_name;
        TextView textView = (TextView) fs8.a(view, i);
        if (textView != null) {
            i = R.id.multi_attribute_label;
            TextView textView2 = (TextView) fs8.a(view, i);
            if (textView2 != null) {
                return new IntercomAttributeNameBinding((ConstraintLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomAttributeNameBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomAttributeNameBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_attribute_name, viewGroup, false);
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
