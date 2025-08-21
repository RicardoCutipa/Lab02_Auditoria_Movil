package com.google.android.exoplayer2.offline;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.offline.FilterableManifest;
import com.google.android.exoplayer2.upstream.h;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
/* loaded from: classes2.dex */
public final class FilteringManifestParser<T extends FilterableManifest<T>> implements h.a {
    private final h.a parser;
    @Nullable
    private final List<StreamKey> streamKeys;

    public FilteringManifestParser(h.a aVar, @Nullable List<StreamKey> list) {
        this.parser = aVar;
        this.streamKeys = list;
    }

    @Override // com.google.android.exoplayer2.upstream.h.a
    public T parse(Uri uri, InputStream inputStream) throws IOException {
        T t = (T) this.parser.parse(uri, inputStream);
        List<StreamKey> list = this.streamKeys;
        return (list == null || list.isEmpty()) ? t : (T) t.copy(this.streamKeys);
    }
}
