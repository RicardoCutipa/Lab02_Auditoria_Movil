package com.google.android.exoplayer2.upstream.cache;

import java.io.File;
import java.io.IOException;
import java.util.NavigableSet;
import o.g41;
import o.h41;
import o.rf0;
/* loaded from: classes2.dex */
public interface Cache {

    /* loaded from: classes2.dex */
    public static class CacheException extends IOException {
        public CacheException(String str) {
            super(str);
        }

        public CacheException(Throwable th) {
            super(th);
        }

        public CacheException(String str, Throwable th) {
            super(str, th);
        }
    }

    /* loaded from: classes2.dex */
    public interface a {
        void a(Cache cache, rf0 rf0Var, rf0 rf0Var2);

        void c(Cache cache, rf0 rf0Var);

        void e(Cache cache, rf0 rf0Var);
    }

    void a(rf0 rf0Var);

    void b(rf0 rf0Var);

    void c(String str, h41 h41Var);

    void d(File file, long j);

    long getCachedLength(String str, long j, long j2);

    NavigableSet getCachedSpans(String str);

    g41 getContentMetadata(String str);

    boolean isCached(String str, long j, long j2);

    File startFile(String str, long j, long j2);

    rf0 startReadWrite(String str, long j);

    rf0 startReadWriteNonBlocking(String str, long j);
}
