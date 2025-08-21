package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.views.IntercomToolbar;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomActivitySheetBinding implements es8 {
    @NonNull
    public final IntercomToolbar intercomToolbar;
    @NonNull
    private final LinearLayout rootView;
    @NonNull
    public final LinearLayout sheetRoot;
    @NonNull
    public final FrameLayout sheetView;

    private IntercomActivitySheetBinding(@NonNull LinearLayout linearLayout, @NonNull IntercomToolbar intercomToolbar, @NonNull LinearLayout linearLayout2, @NonNull FrameLayout frameLayout) {
        this.rootView = linearLayout;
        this.intercomToolbar = intercomToolbar;
        this.sheetRoot = linearLayout2;
        this.sheetView = frameLayout;
    }

    @NonNull
    public static IntercomActivitySheetBinding bind(@NonNull View view) {
        int i = R.id.intercom_toolbar;
        IntercomToolbar intercomToolbar = (IntercomToolbar) fs8.a(view, i);
        if (intercomToolbar != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            int i2 = R.id.sheet_view;
            FrameLayout frameLayout = (FrameLayout) fs8.a(view, i2);
            if (frameLayout != null) {
                return new IntercomActivitySheetBinding(linearLayout, intercomToolbar, linearLayout, frameLayout);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomActivitySheetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomActivitySheetBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_activity_sheet, viewGroup, false);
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
