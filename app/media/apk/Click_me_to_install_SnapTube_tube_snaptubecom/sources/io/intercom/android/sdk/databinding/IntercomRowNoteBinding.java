package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.views.LockableScrollView;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomRowNoteBinding implements es8 {
    @NonNull
    public final ImageView avatarView;
    @NonNull
    public final LockableScrollView cellContent;
    @NonNull
    public final LinearLayout cellLayout;
    @NonNull
    public final ImageView expandArrow;
    @NonNull
    public final TextView intercomContainerCardTitle;
    @NonNull
    public final View intercomContainerFadeView;
    @NonNull
    private final RelativeLayout rootView;

    private IntercomRowNoteBinding(@NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView, @NonNull LockableScrollView lockableScrollView, @NonNull LinearLayout linearLayout, @NonNull ImageView imageView2, @NonNull TextView textView, @NonNull View view) {
        this.rootView = relativeLayout;
        this.avatarView = imageView;
        this.cellContent = lockableScrollView;
        this.cellLayout = linearLayout;
        this.expandArrow = imageView2;
        this.intercomContainerCardTitle = textView;
        this.intercomContainerFadeView = view;
    }

    @NonNull
    public static IntercomRowNoteBinding bind(@NonNull View view) {
        View a;
        int i = R.id.avatarView;
        ImageView imageView = (ImageView) fs8.a(view, i);
        if (imageView != null) {
            i = R.id.cell_content;
            LockableScrollView lockableScrollView = (LockableScrollView) fs8.a(view, i);
            if (lockableScrollView != null) {
                i = R.id.cellLayout;
                LinearLayout linearLayout = (LinearLayout) fs8.a(view, i);
                if (linearLayout != null) {
                    i = R.id.expand_arrow;
                    ImageView imageView2 = (ImageView) fs8.a(view, i);
                    if (imageView2 != null) {
                        i = R.id.intercom_container_card_title;
                        TextView textView = (TextView) fs8.a(view, i);
                        if (textView != null && (a = fs8.a(view, (i = R.id.intercom_container_fade_view))) != null) {
                            return new IntercomRowNoteBinding((RelativeLayout) view, imageView, lockableScrollView, linearLayout, imageView2, textView, a);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomRowNoteBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomRowNoteBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_row_note, viewGroup, false);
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
