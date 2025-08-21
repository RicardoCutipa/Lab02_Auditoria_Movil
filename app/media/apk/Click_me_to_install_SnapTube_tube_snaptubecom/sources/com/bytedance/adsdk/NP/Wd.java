package com.bytedance.adsdk.NP;

import java.util.LinkedHashMap;
import java.util.Locale;
/* loaded from: classes.dex */
public class Wd<K, V> {
    private final LinkedHashMap<K, V> EW;
    private int NP;
    private int Zd;
    private int bTk;
    private int dZO;
    private int lc;
    private int oA;
    private int oIF;

    public Wd(int i) {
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
        V put;
        if (k != null) {
            synchronized (this) {
                try {
                    V v = this.EW.get(k);
                    if (v != null) {
                        this.oIF++;
                        return v;
                    }
                    this.dZO++;
                    V NP = NP(k);
                    if (NP == null) {
                        return null;
                    }
                    synchronized (this) {
                        try {
                            this.oA++;
                            put = this.EW.put(k, NP);
                            if (put != null) {
                                this.EW.put(k, put);
                            } else {
                                this.NP += lc(k, NP);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (put != null) {
                        return put;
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
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.lc), Integer.valueOf(this.oIF), Integer.valueOf(this.dZO), Integer.valueOf(i));
    }

    public V NP(K k) {
        return null;
    }

    public final V EW(K k, V v) {
        V put;
        if (k != null && v != null) {
            synchronized (this) {
                try {
                    this.Zd++;
                    this.NP += lc(k, v);
                    put = this.EW.put(k, v);
                    if (put != null) {
                        this.NP -= lc(k, put);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            EW(this.lc);
            return put;
        }
        throw new NullPointerException("key == null || value == null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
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
            if (r0 < 0) goto L51
            java.util.LinkedHashMap<K, V> r0 = r3.EW     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            int r0 = r3.NP     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L51
            goto L14
        L12:
            r4 = move-exception
            goto L70
        L14:
            int r0 = r3.NP     // Catch: java.lang.Throwable -> L12
            if (r0 <= r4) goto L4f
            java.util.LinkedHashMap<K, V> r0 = r3.EW     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L21
            goto L4f
        L21:
            java.util.LinkedHashMap<K, V> r0 = r3.EW     // Catch: java.lang.Throwable -> L12
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L12
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L12
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L12
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L12
            java.util.LinkedHashMap<K, V> r2 = r3.EW     // Catch: java.lang.Throwable -> L12
            r2.remove(r1)     // Catch: java.lang.Throwable -> L12
            int r2 = r3.NP     // Catch: java.lang.Throwable -> L12
            int r0 = r3.lc(r1, r0)     // Catch: java.lang.Throwable -> L12
            int r2 = r2 - r0
            r3.NP = r2     // Catch: java.lang.Throwable -> L12
            int r0 = r3.bTk     // Catch: java.lang.Throwable -> L12
            int r0 = r0 + 1
            r3.bTk = r0     // Catch: java.lang.Throwable -> L12
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            goto L0
        L4f:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            return
        L51:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L12
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L12
            r0.<init>()     // Catch: java.lang.Throwable -> L12
            java.lang.Class r1 = r3.getClass()     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L12
            r0.append(r1)     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = ".sizeOf() is reporting inconsistent results!"
            r0.append(r1)     // Catch: java.lang.Throwable -> L12
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L12
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L12
            throw r4     // Catch: java.lang.Throwable -> L12
        L70:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.NP.Wd.EW(int):void");
    }
}
