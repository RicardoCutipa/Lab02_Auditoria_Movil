package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomViewTextAttributeBinding implements es8 {
    @NonNull
    public final EditText attributeInput;
    @NonNull
    public final ImageView attributeSubmit;
    @NonNull
    public final ImageView attributeVerifiedTick;
    @NonNull
    public final TextView flagView;
    @NonNull
    public final ProgressBar loadingView;
    @NonNull
    private final LinearLayout rootView;

    private IntercomViewTextAttributeBinding(@NonNull LinearLayout linearLayout, @NonNull EditText editText, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TextView textView, @NonNull ProgressBar progressBar) {
        this.rootView = linearLayout;
        this.attributeInput = editText;
        this.attributeSubmit = imageView;
        this.attributeVerifiedTick = imageView2;
        this.flagView = textView;
        this.loadingView = progressBar;
    }

    @NonNull
    public static IntercomViewTextAttributeBinding bind(@NonNull View view) {
        int i = R.id.attribute_input;
        EditText editText = (EditText) fs8.a(view, i);
        if (editText != null) {
            i = R.id.attribute_submit;
            ImageView imageView = (ImageView) fs8.a(view, i);
            if (imageView != null) {
                i = R.id.attribute_verified_tick;
                ImageView imageView2 = (ImageView) fs8.a(view, i);
                if (imageView2 != null) {
                    i = R.id.flag_view;
                    TextView textView = (TextView) fs8.a(view, i);
                    if (textView != null) {
                        i = R.id.loading_view;
                        ProgressBar progressBar = (ProgressBar) fs8.a(view, i);
                        if (progressBar != null) {
                            return new IntercomViewTextAttributeBinding((LinearLayout) view, editText, imageView, imageView2, textView, progressBar);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomViewTextAttributeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomViewTextAttributeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_view_text_attribute, viewGroup, false);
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
