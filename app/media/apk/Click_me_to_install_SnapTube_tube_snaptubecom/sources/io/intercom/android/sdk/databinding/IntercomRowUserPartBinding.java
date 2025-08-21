package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.views.ExpandableLayout;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomRowUserPartBinding implements es8 {
    @NonNull
    public final TextView attribution;
    @NonNull
    public final LinearLayout cellLayout;
    @NonNull
    public final ExpandableLayout intercomBubble;
    @NonNull
    public final TextView metadata;
    @NonNull
    private final LinearLayout rootView;

    private IntercomRowUserPartBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull LinearLayout linearLayout2, @NonNull ExpandableLayout expandableLayout, @NonNull TextView textView2) {
        this.rootView = linearLayout;
        this.attribution = textView;
        this.cellLayout = linearLayout2;
        this.intercomBubble = expandableLayout;
        this.metadata = textView2;
    }

    @NonNull
    public static IntercomRowUserPartBinding bind(@NonNull View view) {
        int i = R.id.attribution;
        TextView textView = (TextView) fs8.a(view, i);
        if (textView != null) {
            i = R.id.cellLayout;
            LinearLayout linearLayout = (LinearLayout) fs8.a(view, i);
            if (linearLayout != null) {
                i = R.id.intercom_bubble;
                ExpandableLayout expandableLayout = (ExpandableLayout) fs8.a(view, i);
                if (expandableLayout != null) {
                    i = R.id.metadata;
                    TextView textView2 = (TextView) fs8.a(view, i);
                    if (textView2 != null) {
                        return new IntercomRowUserPartBinding((LinearLayout) view, textView, linearLayout, expandableLayout, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomRowUserPartBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomRowUserPartBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_row_user_part, viewGroup, false);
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
