package com.google.ads.interactivemedia.v3.internal;

import android.net.Uri;
import com.google.ads.interactivemedia.v3.internal.la;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
/* loaded from: classes2.dex */
public final class lb<T extends la<T>> implements tv<T> {
    private final tv<? extends T> a;
    private final List<lc> b;

    public lb(tv<? extends T> tvVar, List<lc> list) {
        this.a = tvVar;
        this.b = list;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.tv
    public final /* synthetic */ Object a(Uri uri, InputStream inputStream) throws IOException {
        T a = this.a.a(uri, inputStream);
        List<lc> list = this.b;
        if (list != null && !list.isEmpty()) {
            return (la) a.a(this.b);
        }
        return a;
    }
}
