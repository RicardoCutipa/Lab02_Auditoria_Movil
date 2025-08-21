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
public final class IntercomQuickReplyButtonBinding implements es8 {
    @NonNull
    private final TextView rootView;

    private IntercomQuickReplyButtonBinding(@NonNull TextView textView) {
        this.rootView = textView;
    }

    @NonNull
    public static IntercomQuickReplyButtonBinding bind(@NonNull View view) {
        if (view != null) {
            return new IntercomQuickReplyButtonBinding((TextView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static IntercomQuickReplyButtonBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomQuickReplyButtonBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_quick_reply_button, viewGroup, false);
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
