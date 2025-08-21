package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import android.util.Pair;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import java.io.EOFException;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import o.f41;
import o.ju;
import o.nf0;
import o.ni8;
import o.rf0;
/* loaded from: classes2.dex */
public abstract class c {
    public static final nf0 a = new nf0() { // from class: o.tf0
        @Override // o.nf0
        public final String a(DataSpec dataSpec) {
            String i;
            i = com.google.android.exoplayer2.upstream.cache.c.i(dataSpec);
            return i;
        }
    };

    /* loaded from: classes2.dex */
    public interface a {
        void a(long j, long j2, long j3);
    }

    /* loaded from: classes2.dex */
    public static final class b {
        public final a a;
        public long b;
        public long c;

        public b(a aVar) {
            this.a = aVar;
        }

        public void a(long j, long j2) {
            this.b = j;
            this.c = j2;
            this.a.a(j, j2, 0L);
        }

        public void b(long j) {
            long j2 = this.c + j;
            this.c = j2;
            this.a.a(this.b, j2, j);
        }

        public void c(long j) {
            if (this.b == -1 && j != -1) {
                this.b = j;
                this.a.a(j, this.c, 0L);
            }
        }
    }

    public static String b(DataSpec dataSpec, nf0 nf0Var) {
        if (nf0Var == null) {
            nf0Var = a;
        }
        return nf0Var.a(dataSpec);
    }

    public static void c(DataSpec dataSpec, Cache cache, com.google.android.exoplayer2.upstream.a aVar, a aVar2, AtomicBoolean atomicBoolean) {
        d(dataSpec, cache, null, new CacheDataSource(cache, aVar), new byte[131072], null, 0, aVar2, atomicBoolean, false);
    }

    public static void d(DataSpec dataSpec, Cache cache, nf0 nf0Var, CacheDataSource cacheDataSource, byte[] bArr, PriorityTaskManager priorityTaskManager, int i, a aVar, AtomicBoolean atomicBoolean, boolean z) {
        long g;
        b bVar;
        boolean z2;
        long j;
        long j2;
        boolean z3;
        ju.e(cacheDataSource);
        ju.e(bArr);
        String b2 = b(dataSpec, nf0Var);
        if (aVar != null) {
            bVar = new b(aVar);
            Pair f = f(dataSpec, cache, nf0Var);
            bVar.a(((Long) f.first).longValue(), ((Long) f.second).longValue());
            g = ((Long) f.first).longValue();
        } else {
            g = g(dataSpec, cache, b2);
            bVar = null;
        }
        b bVar2 = bVar;
        long j3 = dataSpec.e;
        if (g == -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        long j4 = g;
        long j5 = j3;
        while (j4 != 0) {
            m(atomicBoolean);
            if (z2) {
                j = Long.MAX_VALUE;
            } else {
                j = j4;
            }
            long cachedLength = cache.getCachedLength(b2, j5, j);
            if (cachedLength <= 0) {
                long j6 = -cachedLength;
                if (j6 == Long.MAX_VALUE) {
                    j2 = -1;
                } else {
                    j2 = j6;
                }
                if (j2 == j4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (j(dataSpec, j5, j2, cacheDataSource, bArr, priorityTaskManager, i, bVar2, z3, atomicBoolean) < j6) {
                    if (z && !z2) {
                        throw new EOFException();
                    }
                    return;
                }
                cachedLength = j6;
            }
            j5 += cachedLength;
            if (!z2) {
                j4 -= cachedLength;
            }
        }
    }

    public static String e(Uri uri) {
        return uri.toString();
    }

    public static Pair f(DataSpec dataSpec, Cache cache, nf0 nf0Var) {
        long j;
        String b2 = b(dataSpec, nf0Var);
        long j2 = dataSpec.e;
        long g = g(dataSpec, cache, b2);
        long j3 = j2;
        long j4 = g;
        long j5 = 0;
        while (j4 != 0) {
            int i = (j4 > (-1L) ? 1 : (j4 == (-1L) ? 0 : -1));
            if (i != 0) {
                j = j4;
            } else {
                j = Long.MAX_VALUE;
            }
            long cachedLength = cache.getCachedLength(b2, j3, j);
            if (cachedLength > 0) {
                j5 += cachedLength;
            } else {
                cachedLength = -cachedLength;
                if (cachedLength == Long.MAX_VALUE) {
                    break;
                }
            }
            j3 += cachedLength;
            if (i == 0) {
                cachedLength = 0;
            }
            j4 -= cachedLength;
        }
        return Pair.create(Long.valueOf(g), Long.valueOf(j5));
    }

    public static long g(DataSpec dataSpec, Cache cache, String str) {
        long j = dataSpec.g;
        if (j != -1) {
            return j;
        }
        long a2 = f41.a(cache.getContentMetadata(str));
        if (a2 == -1) {
            return -1L;
        }
        return a2 - dataSpec.e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r1 = r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean h(java.io.IOException r1) {
        /*
        L0:
            if (r1 == 0) goto L14
            boolean r0 = r1 instanceof com.google.android.exoplayer2.upstream.DataSourceException
            if (r0 == 0) goto Lf
            r0 = r1
            com.google.android.exoplayer2.upstream.DataSourceException r0 = (com.google.android.exoplayer2.upstream.DataSourceException) r0
            int r0 = r0.reason
            if (r0 != 0) goto Lf
            r1 = 1
            return r1
        Lf:
            java.lang.Throwable r1 = r1.getCause()
            goto L0
        L14:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.cache.c.h(java.io.IOException):boolean");
    }

    public static /* synthetic */ String i(DataSpec dataSpec) {
        String str = dataSpec.h;
        if (str == null) {
            return e(dataSpec.a);
        }
        return str;
    }

    public static long j(DataSpec dataSpec, long j, long j2, com.google.android.exoplayer2.upstream.a aVar, byte[] bArr, PriorityTaskManager priorityTaskManager, int i, b bVar, boolean z, AtomicBoolean atomicBoolean) {
        long j3;
        int i2;
        long j4;
        boolean z2;
        int length;
        long j5 = j - dataSpec.e;
        long j6 = -1;
        if (j2 != -1) {
            j3 = j5 + j2;
        } else {
            j3 = -1;
        }
        long j7 = j5;
        while (true) {
            if (priorityTaskManager != null) {
                priorityTaskManager.b(i);
            }
            m(atomicBoolean);
            int i3 = (j3 > j6 ? 1 : (j3 == j6 ? 0 : -1));
            try {
                if (i3 != 0) {
                    i2 = i3;
                    try {
                        j4 = aVar.a(dataSpec.f(j7, j3 - j7));
                        z2 = true;
                        break;
                    } catch (IOException e) {
                        if (!z) {
                            break;
                        }
                        try {
                            if (h(e)) {
                                ni8.n(aVar);
                                j4 = j6;
                                z2 = false;
                                if (!z2) {
                                    j4 = aVar.a(dataSpec.f(j7, j6));
                                }
                                if (z && bVar != null && j4 != j6) {
                                    bVar.c(j4 + j7);
                                }
                                while (true) {
                                    if (j7 == j3) {
                                        break;
                                    }
                                    m(atomicBoolean);
                                    if (i2 != 0) {
                                        length = (int) Math.min(bArr.length, j3 - j7);
                                    } else {
                                        length = bArr.length;
                                    }
                                    int read = aVar.read(bArr, 0, length);
                                    if (read == -1) {
                                        if (bVar != null) {
                                            bVar.c(j7);
                                        }
                                    } else {
                                        long j8 = read;
                                        j7 += j8;
                                        if (bVar != null) {
                                            bVar.b(j8);
                                        }
                                    }
                                }
                                return j7 - j5;
                            }
                        } catch (PriorityTaskManager.PriorityTooLowException unused) {
                            ni8.n(aVar);
                            j6 = -1;
                        }
                        throw e;
                    }
                }
                i2 = i3;
                break;
            } finally {
                ni8.n(aVar);
            }
        }
        throw e;
    }

    public static void k(DataSpec dataSpec, Cache cache, nf0 nf0Var) {
        l(cache, b(dataSpec, nf0Var));
    }

    public static void l(Cache cache, String str) {
        for (rf0 rf0Var : cache.getCachedSpans(str)) {
            try {
                cache.a(rf0Var);
            } catch (Cache.CacheException unused) {
            }
        }
    }

    public static void m(AtomicBoolean atomicBoolean) {
        if (!Thread.interrupted() && (atomicBoolean == null || !atomicBoolean.get())) {
            return;
        }
        throw new InterruptedException();
    }
}
