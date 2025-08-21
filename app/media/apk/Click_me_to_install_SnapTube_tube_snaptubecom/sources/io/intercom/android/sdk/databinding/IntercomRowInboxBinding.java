package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.views.AuthorAvatarView;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomRowInboxBinding implements es8 {
    @NonNull
    public final AuthorAvatarView intercomAuthorAvatar;
    @NonNull
    public final FrameLayout intercomInboxRowLayout;
    @NonNull
    public final TextView intercomMessageSummary;
    @NonNull
    public final TextView intercomTimeStamp;
    @NonNull
    public final ImageView intercomUnreadDot;
    @NonNull
    public final TextView intercomUserName;
    @NonNull
    private final FrameLayout rootView;

    private IntercomRowInboxBinding(@NonNull FrameLayout frameLayout, @NonNull AuthorAvatarView authorAvatarView, @NonNull FrameLayout frameLayout2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ImageView imageView, @NonNull TextView textView3) {
        this.rootView = frameLayout;
        this.intercomAuthorAvatar = authorAvatarView;
        this.intercomInboxRowLayout = frameLayout2;
        this.intercomMessageSummary = textView;
        this.intercomTimeStamp = textView2;
        this.intercomUnreadDot = imageView;
        this.intercomUserName = textView3;
    }

    @NonNull
    public static IntercomRowInboxBinding bind(@NonNull View view) {
        int i = R.id.intercom_author_avatar;
        AuthorAvatarView authorAvatarView = (AuthorAvatarView) fs8.a(view, i);
        if (authorAvatarView != null) {
            FrameLayout frameLayout = (FrameLayout) view;
            i = R.id.intercom_message_summary;
            TextView textView = (TextView) fs8.a(view, i);
            if (textView != null) {
                i = R.id.intercom_time_stamp;
                TextView textView2 = (TextView) fs8.a(view, i);
                if (textView2 != null) {
                    i = R.id.intercom_unread_dot;
                    ImageView imageView = (ImageView) fs8.a(view, i);
                    if (imageView != null) {
                        i = R.id.intercom_user_name;
                        TextView textView3 = (TextView) fs8.a(view, i);
                        if (textView3 != null) {
                            return new IntercomRowInboxBinding(frameLayout, authorAvatarView, frameLayout, textView, textView2, imageView, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomRowInboxBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomRowInboxBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_row_inbox, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
