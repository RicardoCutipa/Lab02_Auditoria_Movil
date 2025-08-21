package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.views.IntercomToolbar;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomFragmentConversationBinding implements es8 {
    @NonNull
    public final IntercomComposerHolderBinding composerHolder;
    @NonNull
    public final RelativeLayout conversationFragmentRoot;
    @NonNull
    public final IntercomToolbar intercomToolbar;
    @NonNull
    private final RelativeLayout rootView;

    private IntercomFragmentConversationBinding(@NonNull RelativeLayout relativeLayout, @NonNull IntercomComposerHolderBinding intercomComposerHolderBinding, @NonNull RelativeLayout relativeLayout2, @NonNull IntercomToolbar intercomToolbar) {
        this.rootView = relativeLayout;
        this.composerHolder = intercomComposerHolderBinding;
        this.conversationFragmentRoot = relativeLayout2;
        this.intercomToolbar = intercomToolbar;
    }

    @NonNull
    public static IntercomFragmentConversationBinding bind(@NonNull View view) {
        int i = R.id.composer_holder;
        View a = fs8.a(view, i);
        if (a != null) {
            IntercomComposerHolderBinding bind = IntercomComposerHolderBinding.bind(a);
            RelativeLayout relativeLayout = (RelativeLayout) view;
            int i2 = R.id.intercom_toolbar;
            IntercomToolbar intercomToolbar = (IntercomToolbar) fs8.a(view, i2);
            if (intercomToolbar != null) {
                return new IntercomFragmentConversationBinding(relativeLayout, bind, relativeLayout, intercomToolbar);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomFragmentConversationBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomFragmentConversationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_fragment_conversation, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
