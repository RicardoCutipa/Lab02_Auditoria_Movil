package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.appbar.AppBarLayout;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.conversation.ReactionInputView;
import io.intercom.android.sdk.views.ContentAwareScrollView;
import io.intercom.android.sdk.views.IntercomToolbar;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomActivityNoteBinding implements es8 {
    @NonNull
    public final AppBarLayout appBarLayout;
    @NonNull
    public final IntercomToolbar intercomToolbar;
    @NonNull
    public final FrameLayout noteComposerContainer;
    @NonNull
    public final LinearLayout noteLayout;
    @NonNull
    public final View noteTouchTarget;
    @NonNull
    public final ContentAwareScrollView noteView;
    @NonNull
    public final ReactionInputView reactionInputView;
    @NonNull
    private final FrameLayout rootView;

    private IntercomActivityNoteBinding(@NonNull FrameLayout frameLayout, @NonNull AppBarLayout appBarLayout, @NonNull IntercomToolbar intercomToolbar, @NonNull FrameLayout frameLayout2, @NonNull LinearLayout linearLayout, @NonNull View view, @NonNull ContentAwareScrollView contentAwareScrollView, @NonNull ReactionInputView reactionInputView) {
        this.rootView = frameLayout;
        this.appBarLayout = appBarLayout;
        this.intercomToolbar = intercomToolbar;
        this.noteComposerContainer = frameLayout2;
        this.noteLayout = linearLayout;
        this.noteTouchTarget = view;
        this.noteView = contentAwareScrollView;
        this.reactionInputView = reactionInputView;
    }

    @NonNull
    public static IntercomActivityNoteBinding bind(@NonNull View view) {
        View a;
        int i = R.id.app_bar_layout;
        AppBarLayout appBarLayout = (AppBarLayout) fs8.a(view, i);
        if (appBarLayout != null) {
            i = R.id.intercom_toolbar;
            IntercomToolbar intercomToolbar = (IntercomToolbar) fs8.a(view, i);
            if (intercomToolbar != null) {
                i = R.id.note_composer_container;
                FrameLayout frameLayout = (FrameLayout) fs8.a(view, i);
                if (frameLayout != null) {
                    i = R.id.note_layout;
                    LinearLayout linearLayout = (LinearLayout) fs8.a(view, i);
                    if (linearLayout != null && (a = fs8.a(view, (i = R.id.note_touch_target))) != null) {
                        i = R.id.note_view;
                        ContentAwareScrollView contentAwareScrollView = (ContentAwareScrollView) fs8.a(view, i);
                        if (contentAwareScrollView != null) {
                            i = R.id.reaction_input_view;
                            ReactionInputView reactionInputView = (ReactionInputView) fs8.a(view, i);
                            if (reactionInputView != null) {
                                return new IntercomActivityNoteBinding((FrameLayout) view, appBarLayout, intercomToolbar, frameLayout, linearLayout, a, contentAwareScrollView, reactionInputView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomActivityNoteBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomActivityNoteBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_activity_note, viewGroup, false);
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
