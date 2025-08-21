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
import io.intercom.android.sdk.views.ExpandableLayout;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomRowAdminPartBinding implements es8 {
    @NonNull
    public final TextView attribution;
    @NonNull
    public final ImageView avatarView;
    @NonNull
    public final LinearLayout cellLayout;
    @NonNull
    public final ExpandableLayout intercomBubble;
    @NonNull
    public final TextView metadata;
    @NonNull
    private final LinearLayout rootView;

    private IntercomRowAdminPartBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout2, @NonNull ExpandableLayout expandableLayout, @NonNull TextView textView2) {
        this.rootView = linearLayout;
        this.attribution = textView;
        this.avatarView = imageView;
        this.cellLayout = linearLayout2;
        this.intercomBubble = expandableLayout;
        this.metadata = textView2;
    }

    @NonNull
    public static IntercomRowAdminPartBinding bind(@NonNull View view) {
        int i = R.id.attribution;
        TextView textView = (TextView) fs8.a(view, i);
        if (textView != null) {
            i = R.id.avatarView;
            ImageView imageView = (ImageView) fs8.a(view, i);
            if (imageView != null) {
                i = R.id.cellLayout;
                LinearLayout linearLayout = (LinearLayout) fs8.a(view, i);
                if (linearLayout != null) {
                    i = R.id.intercom_bubble;
                    ExpandableLayout expandableLayout = (ExpandableLayout) fs8.a(view, i);
                    if (expandableLayout != null) {
                        i = R.id.metadata;
                        TextView textView2 = (TextView) fs8.a(view, i);
                        if (textView2 != null) {
                            return new IntercomRowAdminPartBinding((LinearLayout) view, textView, imageView, linearLayout, expandableLayout, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomRowAdminPartBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomRowAdminPartBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_row_admin_part, viewGroup, false);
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
