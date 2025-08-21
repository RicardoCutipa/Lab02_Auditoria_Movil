package com.google.ads.interactivemedia.v3.impl.data;

import android.view.View;
import androidx.core.view.ViewCompat;
/* loaded from: classes2.dex */
public abstract class ae {
    public abstract ae attached(boolean z);

    public abstract ae bounds(v vVar);

    public abstract ad build();

    public abstract ae hidden(boolean z);

    public abstract ae type(String str);

    public ae view(View view) {
        return attached(ViewCompat.isAttachedToWindow(view)).bounds(v.builder().locationOnScreenOfView(view).build()).hidden(!view.isShown()).type(view.getClass().getCanonicalName());
    }
}
