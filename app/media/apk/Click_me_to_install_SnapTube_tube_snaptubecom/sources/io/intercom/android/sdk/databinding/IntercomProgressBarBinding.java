package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import o.es8;
/* loaded from: classes5.dex */
public final class IntercomProgressBarBinding implements es8 {
    @NonNull
    public final ProgressBar progressBar;
    @NonNull
    private final ProgressBar rootView;

    private IntercomProgressBarBinding(@NonNull ProgressBar progressBar, @NonNull ProgressBar progressBar2) {
        this.rootView = progressBar;
        this.progressBar = progressBar2;
    }

    @NonNull
    public static IntercomProgressBarBinding bind(@NonNull View view) {
        if (view != null) {
            ProgressBar progressBar = (ProgressBar) view;
            return new IntercomProgressBarBinding(progressBar, progressBar);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static IntercomProgressBarBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomProgressBarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_progress_bar, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @NonNull
    public ProgressBar getRoot() {
        return this.rootView;
    }
}
