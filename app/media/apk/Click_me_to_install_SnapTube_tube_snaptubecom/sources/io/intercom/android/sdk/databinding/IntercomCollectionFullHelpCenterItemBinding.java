package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import o.es8;
/* loaded from: classes5.dex */
public final class IntercomCollectionFullHelpCenterItemBinding implements es8 {
    @NonNull
    private final TextView rootView;

    private IntercomCollectionFullHelpCenterItemBinding(@NonNull TextView textView) {
        this.rootView = textView;
    }

    @NonNull
    public static IntercomCollectionFullHelpCenterItemBinding bind(@NonNull View view) {
        if (view != null) {
            return new IntercomCollectionFullHelpCenterItemBinding((TextView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static IntercomCollectionFullHelpCenterItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomCollectionFullHelpCenterItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_collection_full_help_center_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @NonNull
    public TextView getRoot() {
        return this.rootView;
    }
}
