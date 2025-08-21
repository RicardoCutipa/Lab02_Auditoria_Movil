package com.bytedance.sdk.component.oA.lc.EW;

import java.lang.ref.SoftReference;
import java.util.LinkedHashMap;
/* loaded from: classes.dex */
public class lc<K, V> {
    private final LinkedHashMap<K, SoftReference<V>> EW;
    private int NP;
    private int Zd;
    private int bTk;
    private int dZO;
    private int lc;
    private int oA;
    private int oIF;

    public lc(int i) {
        if (i > 0) {
            this.lc = i;
            this.EW = new LinkedHashMap<>(0, 0.75f, true);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    private int lc(K k, V v) {
        int NP = NP(k, v);
        if (NP >= 0) {
            return NP;
        }
        throw new IllegalStateException("Negative size: " + k + "=" + v);
    }

    public final V EW(K k) {
        V v;
        if (k != null) {
            synchronized (this) {
                try {
                    SoftReference<V> softReference = this.EW.get(k);
                    if (softReference != null) {
                        v = softReference.get();
                        if (v != null) {
                            this.oIF++;
                            return v;
                        }
                        this.EW.remove(k);
                    } else {
                        v = null;
                    }
                    this.dZO++;
                    V NP = NP(k);
                    if (NP == null) {
                        return null;
                    }
                    synchronized (this) {
                        try {
                            this.oA++;
                            SoftReference<V> put = this.EW.put(k, new SoftReference<>(NP));
                            if (put != null) {
                                v = put.get();
                            }
                            if (v != null) {
                                this.EW.put(k, put);
                            } else {
                                this.NP += lc(k, NP);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (v != null) {
                        return v;
                    }
                    EW(this.lc);
                    return NP;
                } finally {
                }
            }
        }
        throw new NullPointerException("key == null");
    }

    public int NP(K k, V v) {
        return 1;
    }

    public final synchronized String toString() {
        int i;
        try {
            int i2 = this.oIF;
            int i3 = this.dZO + i2;
            if (i3 != 0) {
                i = (i2 * 100) / i3;
            } else {
                i = 0;
            }
        } catch (Throwable th) {
            throw th;
        }
        return String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.lc), Integer.valueOf(this.oIF), Integer.valueOf(this.dZO), Integer.valueOf(i));
    }

    public V NP(K k) {
        return null;
    }

    public final V EW(K k, V v) {
        V v2;
        if (k != null && v != null) {
            synchronized (this) {
                try {
                    this.Zd++;
                    this.NP += lc(k, v);
                    SoftReference<V> put = this.EW.put(k, new SoftReference<>(v));
                    if (put != null) {
                        v2 = put.get();
                        if (v2 != null) {
                            this.NP -= lc(k, v2);
                        }
                    } else {
                        v2 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            EW(this.lc);
            return v2;
        }
        throw new NullPointerException("key == null || value == null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0054, code lost:
        android.util.Log.e("LruCache", "oom maybe occured, clear cache. size= " + r3.NP + ", maxSize: " + r4);
        r3.NP = 0;
        r3.EW.clear();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007a, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void EW(int r4) {
        /*
            r3 = this;
        L0:
            monitor-enter(r3)
            int r0 = r3.NP     // Catch: java.lang.Throwable -> L12
            if (r0 < 0) goto L54
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r0 = r3.EW     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            int r0 = r3.NP     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            goto L54
        L12:
            r4 = move-exception
            goto L7b
        L14:
            int r0 = r3.NP     // Catch: java.lang.Throwable -> L12
            if (r0 > r4) goto L1a
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            return
        L1a:
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r0 = r3.EW     // Catch: java.lang.Throwable -> L12
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L12
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L12
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L2e
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            return
        L2e:
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L12
            java.lang.ref.SoftReference r0 = (java.lang.ref.SoftReference) r0     // Catch: java.lang.Throwable -> L12
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r2 = r3.EW     // Catch: java.lang.Throwable -> L12
            r2.remove(r1)     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L12
            int r2 = r3.NP     // Catch: java.lang.Throwable -> L12
            int r0 = r3.lc(r1, r0)     // Catch: java.lang.Throwable -> L12
            int r2 = r2 - r0
            r3.NP = r2     // Catch: java.lang.Throwable -> L12
        L4c:
            int r0 = r3.bTk     // Catch: java.lang.Throwable -> L12
            int r0 = r0 + 1
            r3.bTk = r0     // Catch: java.lang.Throwable -> L12
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            goto L0
        L54:
            java.lang.String r0 = "LruCache"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L12
            java.lang.String r2 = "oom maybe occured, clear cache. size= "
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L12
            int r2 = r3.NP     // Catch: java.lang.Throwable -> L12
            r1.append(r2)     // Catch: java.lang.Throwable -> L12
            java.lang.String r2 = ", maxSize: "
            r1.append(r2)     // Catch: java.lang.Throwable -> L12
            r1.append(r4)     // Catch: java.lang.Throwable -> L12
            java.lang.String r4 = r1.toString()     // Catch: java.lang.Throwable -> L12
            android.util.Log.e(r0, r4)     // Catch: java.lang.Throwable -> L12
            r4 = 0
            r3.NP = r4     // Catch: java.lang.Throwable -> L12
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r4 = r3.EW     // Catch: java.lang.Throwable -> L12
            r4.clear()     // Catch: java.lang.Throwable -> L12
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            return
        L7b:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.oA.lc.EW.lc.EW(int):void");
    }
}
