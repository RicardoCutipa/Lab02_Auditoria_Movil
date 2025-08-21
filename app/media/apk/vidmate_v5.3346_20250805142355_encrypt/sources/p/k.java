package p;

import java.io.Closeable;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
/* compiled from: RoomSQLiteQuery.java */
/* loaded from: classes.dex */
public final class k implements s.d, Closeable {

    /* renamed from: i  reason: collision with root package name */
    public static final TreeMap<Integer, k> f3389i = new TreeMap<>();

    /* renamed from: a  reason: collision with root package name */
    public volatile String f3390a;

    /* renamed from: b  reason: collision with root package name */
    public final long[] f3391b;

    /* renamed from: c  reason: collision with root package name */
    public final double[] f3392c;

    /* renamed from: d  reason: collision with root package name */
    public final String[] f3393d;
    public final byte[][] e;

    /* renamed from: f  reason: collision with root package name */
    public final int[] f3394f;

    /* renamed from: g  reason: collision with root package name */
    public final int f3395g;

    /* renamed from: h  reason: collision with root package name */
    public int f3396h;

    public k(int i6) {
        this.f3395g = i6;
        int i7 = i6 + 1;
        this.f3394f = new int[i7];
        this.f3391b = new long[i7];
        this.f3392c = new double[i7];
        this.f3393d = new String[i7];
        this.e = new byte[i7];
    }

    public static k a(int i6, String str) {
        TreeMap<Integer, k> treeMap = f3389i;
        synchronized (treeMap) {
            Map.Entry<Integer, k> ceilingEntry = treeMap.ceilingEntry(Integer.valueOf(i6));
            if (ceilingEntry != null) {
                treeMap.remove(ceilingEntry.getKey());
                k value = ceilingEntry.getValue();
                value.f3390a = str;
                value.f3396h = i6;
                return value;
            }
            k kVar = new k(i6);
            kVar.f3390a = str;
            kVar.f3396h = i6;
            return kVar;
        }
    }

    public final void F(int i6, long j6) {
        this.f3394f[i6] = 2;
        this.f3391b[i6] = j6;
    }

    public final void G(int i6) {
        this.f3394f[i6] = 1;
    }

    public final void H(int i6, String str) {
        this.f3394f[i6] = 4;
        this.f3393d[i6] = str;
    }

    public final void I() {
        TreeMap<Integer, k> treeMap = f3389i;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f3395g), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator<Integer> it = treeMap.descendingKeySet().iterator();
                while (true) {
                    int i6 = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i6;
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // s.d
    public final String m() {
        return this.f3390a;
    }

    @Override // s.d
    public final void u(t.d dVar) {
        for (int i6 = 1; i6 <= this.f3396h; i6++) {
            int i7 = this.f3394f[i6];
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 != 3) {
                        if (i7 != 4) {
                            if (i7 == 5) {
                                dVar.a(this.e[i6], i6);
                            }
                        } else {
                            dVar.G(i6, this.f3393d[i6]);
                        }
                    } else {
                        dVar.m(i6, this.f3392c[i6]);
                    }
                } else {
                    dVar.u(i6, this.f3391b[i6]);
                }
            } else {
                dVar.F(i6);
            }
        }
    }
}
