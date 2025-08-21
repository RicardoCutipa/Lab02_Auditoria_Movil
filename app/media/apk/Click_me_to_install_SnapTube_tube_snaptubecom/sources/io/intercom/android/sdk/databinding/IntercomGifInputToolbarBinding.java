package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import io.intercom.android.sdk.R;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomGifInputToolbarBinding implements es8 {
    @NonNull
    public final ImageButton clearSearch;
    @NonNull
    private final Toolbar rootView;
    @NonNull
    public final EditText searchBar;
    @NonNull
    public final Toolbar toolbar;

    private IntercomGifInputToolbarBinding(@NonNull Toolbar toolbar, @NonNull ImageButton imageButton, @NonNull EditText editText, @NonNull Toolbar toolbar2) {
        this.rootView = toolbar;
        this.clearSearch = imageButton;
        this.searchBar = editText;
        this.toolbar = toolbar2;
    }

    @NonNull
    public static IntercomGifInputToolbarBinding bind(@NonNull View view) {
        int i = R.id.clear_search;
        ImageButton imageButton = (ImageButton) fs8.a(view, i);
        if (imageButton != null) {
            i = R.id.search_bar;
            EditText editText = (EditText) fs8.a(view, i);
            if (editText != null) {
                Toolbar toolbar = (Toolbar) view;
                return new IntercomGifInputToolbarBinding(toolbar, imageButton, editText, toolbar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomGifInputToolbarBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomGifInputToolbarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_gif_input_toolbar, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @NonNull
    public Toolbar getRoot() {
        return this.rootView;
    }
}
