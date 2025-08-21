package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomArticleSearchResultItemBinding implements es8 {
    @NonNull
    private final FrameLayout rootView;
    @NonNull
    public final TextView summary;
    @NonNull
    public final TextView title;

    private IntercomArticleSearchResultItemBinding(@NonNull FrameLayout frameLayout, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = frameLayout;
        this.summary = textView;
        this.title = textView2;
    }

    @NonNull
    public static IntercomArticleSearchResultItemBinding bind(@NonNull View view) {
        int i = R.id.summary;
        TextView textView = (TextView) fs8.a(view, i);
        if (textView != null) {
            i = R.id.title;
            TextView textView2 = (TextView) fs8.a(view, i);
            if (textView2 != null) {
                return new IntercomArticleSearchResultItemBinding((FrameLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomArticleSearchResultItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomArticleSearchResultItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_article_search_result_item, viewGroup, false);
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
