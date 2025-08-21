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
public final class IntercomPreviewNotificationBinding implements es8 {
    @NonNull
    public final LinearLayout notificationRoot;
    @NonNull
    public final ImageView previewAvatar;
    @NonNull
    public final TextView previewName;
    @NonNull
    public final TextView previewSummary;
    @NonNull
    private final LinearLayout rootView;

    private IntercomPreviewNotificationBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = linearLayout;
        this.notificationRoot = linearLayout2;
        this.previewAvatar = imageView;
        this.previewName = textView;
        this.previewSummary = textView2;
    }

    @NonNull
    public static IntercomPreviewNotificationBinding bind(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.preview_avatar;
        ImageView imageView = (ImageView) fs8.a(view, i);
        if (imageView != null) {
            i = R.id.preview_name;
            TextView textView = (TextView) fs8.a(view, i);
            if (textView != null) {
                i = R.id.preview_summary;
                TextView textView2 = (TextView) fs8.a(view, i);
                if (textView2 != null) {
                    return new IntercomPreviewNotificationBinding(linearLayout, linearLayout, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomPreviewNotificationBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomPreviewNotificationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_preview_notification, viewGroup, false);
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
