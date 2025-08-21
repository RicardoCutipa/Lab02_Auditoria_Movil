package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomViewBooleanAttributeBinding implements es8 {
    @NonNull
    public final TextView no;
    @NonNull
    private final LinearLayout rootView;
    @NonNull
    public final TextView yes;

    private IntercomViewBooleanAttributeBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = linearLayout;
        this.no = textView;
        this.yes = textView2;
    }

    @NonNull
    public static IntercomViewBooleanAttributeBinding bind(@NonNull View view) {
        int i = R.id.no;
        TextView textView = (TextView) fs8.a(view, i);
        if (textView != null) {
            i = R.id.yes;
            TextView textView2 = (TextView) fs8.a(view, i);
            if (textView2 != null) {
                return new IntercomViewBooleanAttributeBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomViewBooleanAttributeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomViewBooleanAttributeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_view_boolean_attribute, viewGroup, false);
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
