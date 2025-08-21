package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomLinkBlockBinding implements es8 {
    @NonNull
    public final TextView author;
    @NonNull
    public final ImageView avatar;
    @NonNull
    public final TextView description;
    @NonNull
    private final LinearLayout rootView;
    @NonNull
    public final TextView title;

    private IntercomLinkBlockBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.rootView = linearLayout;
        this.author = textView;
        this.avatar = imageView;
        this.description = textView2;
        this.title = textView3;
    }

    @NonNull
    public static IntercomLinkBlockBinding bind(@NonNull View view) {
        int i = R.id.author;
        TextView textView = (TextView) fs8.a(view, i);
        if (textView != null) {
            i = R.id.avatar;
            ImageView imageView = (ImageView) fs8.a(view, i);
            if (imageView != null) {
                i = R.id.description;
                TextView textView2 = (TextView) fs8.a(view, i);
                if (textView2 != null) {
                    i = R.id.title;
                    TextView textView3 = (TextView) fs8.a(view, i);
                    if (textView3 != null) {
                        return new IntercomLinkBlockBinding((LinearLayout) view, textView, imageView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomLinkBlockBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomLinkBlockBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_link_block, viewGroup, false);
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
