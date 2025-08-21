package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomPreviewChatSnippetOverlayBinding implements es8 {
    @NonNull
    public final FrameLayout chatAvatarContainer;
    @NonNull
    public final FrameLayout chatFullBody;
    @NonNull
    public final View chatOverlayOverflowFade;
    @NonNull
    public final ImageView chatheadAvatar;
    @NonNull
    public final FrameLayout chatheadRoot;
    @NonNull
    public final LinearLayout chatheadTextContainer;
    @NonNull
    public final TextView chatheadTextHeader;
    @NonNull
    private final FrameLayout rootView;

    private IntercomPreviewChatSnippetOverlayBinding(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull FrameLayout frameLayout3, @NonNull View view, @NonNull ImageView imageView, @NonNull FrameLayout frameLayout4, @NonNull LinearLayout linearLayout, @NonNull TextView textView) {
        this.rootView = frameLayout;
        this.chatAvatarContainer = frameLayout2;
        this.chatFullBody = frameLayout3;
        this.chatOverlayOverflowFade = view;
        this.chatheadAvatar = imageView;
        this.chatheadRoot = frameLayout4;
        this.chatheadTextContainer = linearLayout;
        this.chatheadTextHeader = textView;
    }

    @NonNull
    public static IntercomPreviewChatSnippetOverlayBinding bind(@NonNull View view) {
        View a;
        int i = R.id.chat_avatar_container;
        FrameLayout frameLayout = (FrameLayout) fs8.a(view, i);
        if (frameLayout != null) {
            i = R.id.chat_full_body;
            FrameLayout frameLayout2 = (FrameLayout) fs8.a(view, i);
            if (frameLayout2 != null && (a = fs8.a(view, (i = R.id.chat_overlay_overflow_fade))) != null) {
                i = R.id.chathead_avatar;
                ImageView imageView = (ImageView) fs8.a(view, i);
                if (imageView != null) {
                    FrameLayout frameLayout3 = (FrameLayout) view;
                    i = R.id.chathead_text_container;
                    LinearLayout linearLayout = (LinearLayout) fs8.a(view, i);
                    if (linearLayout != null) {
                        i = R.id.chathead_text_header;
                        TextView textView = (TextView) fs8.a(view, i);
                        if (textView != null) {
                            return new IntercomPreviewChatSnippetOverlayBinding(frameLayout3, frameLayout, frameLayout2, a, imageView, frameLayout3, linearLayout, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomPreviewChatSnippetOverlayBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomPreviewChatSnippetOverlayBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_preview_chat_snippet_overlay, viewGroup, false);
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
