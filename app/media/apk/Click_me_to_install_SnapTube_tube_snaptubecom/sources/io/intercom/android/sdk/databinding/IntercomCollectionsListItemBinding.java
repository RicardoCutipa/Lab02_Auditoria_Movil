package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.intercom.android.sdk.R;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomCollectionsListItemBinding implements es8 {
    @NonNull
    public final TextView collectionDescription;
    @NonNull
    public final TextView collectionTitle;
    @NonNull
    private final ConstraintLayout rootView;

    private IntercomCollectionsListItemBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = constraintLayout;
        this.collectionDescription = textView;
        this.collectionTitle = textView2;
    }

    @NonNull
    public static IntercomCollectionsListItemBinding bind(@NonNull View view) {
        int i = R.id.collection_description;
        TextView textView = (TextView) fs8.a(view, i);
        if (textView != null) {
            i = R.id.collection_title;
            TextView textView2 = (TextView) fs8.a(view, i);
            if (textView2 != null) {
                return new IntercomCollectionsListItemBinding((ConstraintLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomCollectionsListItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomCollectionsListItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_collections_list_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
