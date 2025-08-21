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
public final class IntercomNotificationPillBinding implements es8 {
    @NonNull
    public final TextView notificationPill;
    @NonNull
    private final TextView rootView;

    private IntercomNotificationPillBinding(@NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = textView;
        this.notificationPill = textView2;
    }

    @NonNull
    public static IntercomNotificationPillBinding bind(@NonNull View view) {
        if (view != null) {
            TextView textView = (TextView) view;
            return new IntercomNotificationPillBinding(textView, textView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static IntercomNotificationPillBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomNotificationPillBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_notification_pill, viewGroup, false);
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
