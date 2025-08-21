package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import o.es8;
/* loaded from: classes5.dex */
public final class IntercomComposerEditTextBinding implements es8 {
    @NonNull
    public final EditText inputText;
    @NonNull
    private final EditText rootView;

    private IntercomComposerEditTextBinding(@NonNull EditText editText, @NonNull EditText editText2) {
        this.rootView = editText;
        this.inputText = editText2;
    }

    @NonNull
    public static IntercomComposerEditTextBinding bind(@NonNull View view) {
        if (view != null) {
            EditText editText = (EditText) view;
            return new IntercomComposerEditTextBinding(editText, editText);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static IntercomComposerEditTextBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomComposerEditTextBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_composer_edit_text, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @NonNull
    public EditText getRoot() {
        return this.rootView;
    }
}
