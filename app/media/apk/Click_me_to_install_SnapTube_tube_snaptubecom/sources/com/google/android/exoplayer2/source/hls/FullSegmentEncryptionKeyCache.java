package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import java.util.LinkedHashMap;
import java.util.Map;
import o.ju;
/* loaded from: classes2.dex */
public final class FullSegmentEncryptionKeyCache {
    public final LinkedHashMap a;

    public FullSegmentEncryptionKeyCache(final int i) {
        this.a = new LinkedHashMap<Uri, byte[]>(i + 1, 1.0f, false) { // from class: com.google.android.exoplayer2.source.hls.FullSegmentEncryptionKeyCache.1
            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<Uri, byte[]> entry) {
                if (size() > i) {
                    return true;
                }
                return false;
            }
        };
    }

    public byte[] a(Uri uri) {
        if (uri == null) {
            return null;
        }
        return (byte[]) this.a.get(uri);
    }

    public byte[] b(Uri uri, byte[] bArr) {
        return (byte[]) this.a.put((Uri) ju.e(uri), (byte[]) ju.e(bArr));
    }

    public byte[] c(Uri uri) {
        return (byte[]) this.a.remove(ju.e(uri));
    }
}
