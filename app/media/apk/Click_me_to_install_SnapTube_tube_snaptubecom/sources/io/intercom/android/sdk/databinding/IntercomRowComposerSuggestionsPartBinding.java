package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomRowComposerSuggestionsPartBinding implements es8 {
    @NonNull
    public final LinearLayout cellLayout;
    @NonNull
    public final TextView promptText;
    @NonNull
    private final LinearLayout rootView;

    private IntercomRowComposerSuggestionsPartBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull TextView textView) {
        this.rootView = linearLayout;
        this.cellLayout = linearLayout2;
        this.promptText = textView;
    }

    @NonNull
    public static IntercomRowComposerSuggestionsPartBinding bind(@NonNull View view) {
        int i = R.id.cellLayout;
        LinearLayout linearLayout = (LinearLayout) fs8.a(view, i);
        if (linearLayout != null) {
            i = R.id.prompt_text;
            TextView textView = (TextView) fs8.a(view, i);
            if (textView != null) {
                return new IntercomRowComposerSuggestionsPartBinding((LinearLayout) view, linearLayout, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomRowComposerSuggestionsPartBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomRowComposerSuggestionsPartBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_row_composer_suggestions_part, viewGroup, false);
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
