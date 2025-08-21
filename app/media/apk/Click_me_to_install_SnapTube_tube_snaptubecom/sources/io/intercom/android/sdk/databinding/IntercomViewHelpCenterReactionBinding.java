package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.motion.widget.MotionLayout;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.helpcenter.utils.views.GrayscaleImageView;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomViewHelpCenterReactionBinding implements es8 {
    @NonNull
    public final GrayscaleImageView intercomReactionHappy;
    @NonNull
    public final GrayscaleImageView intercomReactionNeutral;
    @NonNull
    public final GrayscaleImageView intercomReactionSad;
    @NonNull
    public final TextView intercomReactionTitle;
    @NonNull
    public final MotionLayout motionLayout;
    @NonNull
    private final MotionLayout rootView;

    private IntercomViewHelpCenterReactionBinding(@NonNull MotionLayout motionLayout, @NonNull GrayscaleImageView grayscaleImageView, @NonNull GrayscaleImageView grayscaleImageView2, @NonNull GrayscaleImageView grayscaleImageView3, @NonNull TextView textView, @NonNull MotionLayout motionLayout2) {
        this.rootView = motionLayout;
        this.intercomReactionHappy = grayscaleImageView;
        this.intercomReactionNeutral = grayscaleImageView2;
        this.intercomReactionSad = grayscaleImageView3;
        this.intercomReactionTitle = textView;
        this.motionLayout = motionLayout2;
    }

    @NonNull
    public static IntercomViewHelpCenterReactionBinding bind(@NonNull View view) {
        int i = R.id.intercom_reaction_happy;
        GrayscaleImageView grayscaleImageView = (GrayscaleImageView) fs8.a(view, i);
        if (grayscaleImageView != null) {
            i = R.id.intercom_reaction_neutral;
            GrayscaleImageView grayscaleImageView2 = (GrayscaleImageView) fs8.a(view, i);
            if (grayscaleImageView2 != null) {
                i = R.id.intercom_reaction_sad;
                GrayscaleImageView grayscaleImageView3 = (GrayscaleImageView) fs8.a(view, i);
                if (grayscaleImageView3 != null) {
                    i = R.id.intercom_reaction_title;
                    TextView textView = (TextView) fs8.a(view, i);
                    if (textView != null) {
                        MotionLayout motionLayout = (MotionLayout) view;
                        return new IntercomViewHelpCenterReactionBinding(motionLayout, grayscaleImageView, grayscaleImageView2, grayscaleImageView3, textView, motionLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomViewHelpCenterReactionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomViewHelpCenterReactionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_view_help_center_reaction, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @NonNull
    public MotionLayout getRoot() {
        return this.rootView;
    }
}
