package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.flexbox.FlexboxLayout;
import io.intercom.android.sdk.R;
import o.es8;
/* loaded from: classes5.dex */
public final class IntercomQuickReplyLayoutBinding implements es8 {
    @NonNull
    public final FlexboxLayout quickReplyLayout;
    @NonNull
    private final FlexboxLayout rootView;

    private IntercomQuickReplyLayoutBinding(@NonNull FlexboxLayout flexboxLayout, @NonNull FlexboxLayout flexboxLayout2) {
        this.rootView = flexboxLayout;
        this.quickReplyLayout = flexboxLayout2;
    }

    @NonNull
    public static IntercomQuickReplyLayoutBinding bind(@NonNull View view) {
        if (view != null) {
            FlexboxLayout flexboxLayout = (FlexboxLayout) view;
            return new IntercomQuickReplyLayoutBinding(flexboxLayout, flexboxLayout);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static IntercomQuickReplyLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomQuickReplyLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_quick_reply_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @NonNull
    public FlexboxLayout getRoot() {
        return this.rootView;
    }
}
