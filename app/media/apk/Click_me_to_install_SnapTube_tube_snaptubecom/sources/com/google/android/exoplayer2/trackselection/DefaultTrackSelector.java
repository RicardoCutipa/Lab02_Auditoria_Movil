package com.google.android.exoplayer2.trackselection;

import android.content.Context;
import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.trackselection.a;
import com.google.android.exoplayer2.trackselection.b;
import com.google.android.exoplayer2.trackselection.c;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import o.hh6;
import o.ih6;
import o.ju;
import o.ni8;
/* loaded from: classes2.dex */
public class DefaultTrackSelector extends com.google.android.exoplayer2.trackselection.b {
    public static final int[] g = new int[0];
    public final c.b d;
    public final AtomicReference e;
    public boolean f;

    /* loaded from: classes2.dex */
    public static final class SelectionOverride implements Parcelable {
        public static final Parcelable.Creator<SelectionOverride> CREATOR = new a();
        public final int a;
        public final int[] b;
        public final int c;
        public final int d;
        public final int e;

        /* loaded from: classes2.dex */
        public class a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public SelectionOverride createFromParcel(Parcel parcel) {
                return new SelectionOverride(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public SelectionOverride[] newArray(int i) {
                return new SelectionOverride[i];
            }
        }

        public SelectionOverride(int i, int... iArr) {
            this(i, iArr, 2, 0);
        }

        public boolean a(int i) {
            for (int i2 : this.b) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || SelectionOverride.class != obj.getClass()) {
                return false;
            }
            SelectionOverride selectionOverride = (SelectionOverride) obj;
            if (this.a == selectionOverride.a && Arrays.equals(this.b, selectionOverride.b) && this.d == selectionOverride.d && this.e == selectionOverride.e) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (((((this.a * 31) + Arrays.hashCode(this.b)) * 31) + this.d) * 31) + this.e;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.b.length);
            parcel.writeIntArray(this.b);
            parcel.writeInt(this.d);
            parcel.writeInt(this.e);
        }

        public SelectionOverride(int i, int[] iArr, int i2, int i3) {
            this.a = i;
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            this.b = copyOf;
            this.c = iArr.length;
            this.d = i2;
            this.e = i3;
            Arrays.sort(copyOf);
        }

        public SelectionOverride(Parcel parcel) {
            this.a = parcel.readInt();
            int readByte = parcel.readByte();
            this.c = readByte;
            int[] iArr = new int[readByte];
            this.b = iArr;
            parcel.readIntArray(iArr);
            this.d = parcel.readInt();
            this.e = parcel.readInt();
        }
    }

    /* loaded from: classes2.dex */
    public static final class b {
        public final int a;
        public final int b;
        public final String c;

        public b(int i, int i2, String str) {
            this.a = i;
            this.b = i2;
            this.c = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            if (this.a == bVar.a && this.b == bVar.b && TextUtils.equals(this.c, bVar.c)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int i2 = ((this.a * 31) + this.b) * 31;
            String str = this.c;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            return i2 + i;
        }
    }

    /* loaded from: classes2.dex */
    public static final class c implements Comparable {
        public final boolean a;
        public final String b;
        public final Parameters c;
        public final boolean d;
        public final int e;
        public final int f;
        public final int g;
        public final boolean h;
        public final int i;
        public final int j;
        public final int k;

        public c(Format format, Parameters parameters, int i) {
            boolean z;
            this.c = parameters;
            this.b = DefaultTrackSelector.C(format.A);
            int i2 = 0;
            this.d = DefaultTrackSelector.y(i, false);
            this.e = DefaultTrackSelector.u(format, parameters.a, false);
            boolean z2 = true;
            if ((format.c & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            this.h = z;
            int i3 = format.v;
            this.i = i3;
            this.j = format.w;
            int i4 = format.e;
            this.k = i4;
            if ((i4 != -1 && i4 > parameters.s) || (i3 != -1 && i3 > parameters.r)) {
                z2 = false;
            }
            this.a = z2;
            String[] Z = ni8.Z();
            int i5 = 0;
            while (true) {
                if (i5 < Z.length) {
                    int u = DefaultTrackSelector.u(format, Z[i5], false);
                    if (u > 0) {
                        i2 = u;
                        break;
                    }
                    i5++;
                } else {
                    i5 = Integer.MAX_VALUE;
                    break;
                }
            }
            this.f = i5;
            this.g = i2;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(c cVar) {
            int o2;
            int n;
            boolean z = this.d;
            int i = -1;
            if (z != cVar.d) {
                if (!z) {
                    return -1;
                }
                return 1;
            }
            int i2 = this.e;
            int i3 = cVar.e;
            if (i2 != i3) {
                return DefaultTrackSelector.o(i2, i3);
            }
            boolean z2 = this.a;
            if (z2 != cVar.a) {
                if (!z2) {
                    return -1;
                }
                return 1;
            } else if (this.c.x && (n = DefaultTrackSelector.n(this.k, cVar.k)) != 0) {
                if (n > 0) {
                    return -1;
                }
                return 1;
            } else {
                boolean z3 = this.h;
                if (z3 != cVar.h) {
                    if (!z3) {
                        return -1;
                    }
                    return 1;
                }
                int i4 = this.f;
                int i5 = cVar.f;
                if (i4 != i5) {
                    return -DefaultTrackSelector.o(i4, i5);
                }
                int i6 = this.g;
                int i7 = cVar.g;
                if (i6 != i7) {
                    return DefaultTrackSelector.o(i6, i7);
                }
                if (this.a && this.d) {
                    i = 1;
                }
                int i8 = this.i;
                int i9 = cVar.i;
                if (i8 != i9) {
                    o2 = DefaultTrackSelector.o(i8, i9);
                } else {
                    int i10 = this.j;
                    int i11 = cVar.j;
                    if (i10 != i11) {
                        o2 = DefaultTrackSelector.o(i10, i11);
                    } else if (ni8.e(this.b, cVar.b)) {
                        o2 = DefaultTrackSelector.o(this.k, cVar.k);
                    } else {
                        return 0;
                    }
                }
                return i * o2;
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class d extends TrackSelectionParameters.b {
        public final SparseBooleanArray A;
        public int f;
        public int g;
        public int h;
        public int i;
        public boolean j;
        public boolean k;
        public boolean l;
        public int m;
        public int n;

        /* renamed from: o  reason: collision with root package name */
        public boolean f223o;
        public int p;
        public int q;
        public boolean r;
        public boolean s;
        public boolean t;
        public boolean u;
        public boolean v;
        public boolean w;
        public boolean x;
        public int y;
        public final SparseArray z;

        public static SparseArray h(SparseArray sparseArray) {
            SparseArray sparseArray2 = new SparseArray();
            for (int i = 0; i < sparseArray.size(); i++) {
                sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
            }
            return sparseArray2;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.b
        /* renamed from: g */
        public Parameters a() {
            return new Parameters(this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.f223o, this.a, this.p, this.q, this.r, this.s, this.t, this.u, this.b, this.c, this.d, this.e, this.v, this.w, this.x, this.y, this.z, this.A);
        }

        public d i(boolean z) {
            this.w = z;
            return this;
        }

        public final void j() {
            this.f = Integer.MAX_VALUE;
            this.g = Integer.MAX_VALUE;
            this.h = Integer.MAX_VALUE;
            this.i = Integer.MAX_VALUE;
            this.j = true;
            this.k = false;
            this.l = true;
            this.m = Integer.MAX_VALUE;
            this.n = Integer.MAX_VALUE;
            this.f223o = true;
            this.p = Integer.MAX_VALUE;
            this.q = Integer.MAX_VALUE;
            this.r = true;
            this.s = false;
            this.t = false;
            this.u = false;
            this.v = false;
            this.w = false;
            this.x = true;
            this.y = 0;
        }

        public d k(String str) {
            super.b(str);
            return this;
        }

        public d l(String str) {
            super.c(str);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.b
        /* renamed from: m */
        public d d(Context context) {
            super.d(context);
            return this;
        }

        public final d n(int i, boolean z) {
            if (this.A.get(i) == z) {
                return this;
            }
            if (z) {
                this.A.put(i, true);
            } else {
                this.A.delete(i);
            }
            return this;
        }

        public d o(boolean z) {
            super.f(z);
            return this;
        }

        public final d p(int i, TrackGroupArray trackGroupArray, SelectionOverride selectionOverride) {
            Map map = (Map) this.z.get(i);
            if (map == null) {
                map = new HashMap();
                this.z.put(i, map);
            }
            if (map.containsKey(trackGroupArray) && ni8.e(map.get(trackGroupArray), selectionOverride)) {
                return this;
            }
            map.put(trackGroupArray, selectionOverride);
            return this;
        }

        public d q(int i, int i2, boolean z) {
            this.m = i;
            this.n = i2;
            this.f223o = z;
            return this;
        }

        public d r(Context context, boolean z) {
            Point I = ni8.I(context);
            return q(I.x, I.y, z);
        }

        @Deprecated
        public d() {
            j();
            this.z = new SparseArray();
            this.A = new SparseBooleanArray();
        }

        public d(Context context) {
            super(context);
            j();
            this.z = new SparseArray();
            this.A = new SparseBooleanArray();
            r(context, true);
        }

        public d(Parameters parameters) {
            super(parameters);
            this.f = parameters.h;
            this.g = parameters.i;
            this.h = parameters.j;
            this.i = parameters.k;
            this.j = parameters.l;
            this.k = parameters.m;
            this.l = parameters.n;
            this.m = parameters.f222o;
            this.n = parameters.p;
            this.f223o = parameters.q;
            this.p = parameters.r;
            this.q = parameters.s;
            this.r = parameters.t;
            this.s = parameters.u;
            this.t = parameters.v;
            this.u = parameters.w;
            this.v = parameters.x;
            this.w = parameters.y;
            this.x = parameters.B;
            this.y = parameters.C;
            this.z = h(parameters.D);
            this.A = parameters.E.clone();
        }
    }

    /* loaded from: classes2.dex */
    public static final class e implements Comparable {
        public final boolean a;
        public final boolean b;
        public final boolean c;
        public final boolean d;
        public final int e;
        public final int f;
        public final int g;
        public final boolean h;

        public e(Format format, Parameters parameters, int i, String str) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6 = false;
            this.b = DefaultTrackSelector.y(i, false);
            int i2 = format.c & (~parameters.e);
            if ((i2 & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            this.c = z;
            if ((i2 & 2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int u = DefaultTrackSelector.u(format, parameters.b, parameters.d);
            this.e = u;
            int bitCount = Integer.bitCount(format.d & parameters.c);
            this.f = bitCount;
            if ((format.d & 1088) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.h = z3;
            if ((u > 0 && !z2) || (u == 0 && z2)) {
                z4 = true;
            } else {
                z4 = false;
            }
            this.d = z4;
            if (DefaultTrackSelector.C(str) == null) {
                z5 = true;
            } else {
                z5 = false;
            }
            int u2 = DefaultTrackSelector.u(format, str, z5);
            this.g = u2;
            if (u > 0 || ((parameters.b == null && bitCount > 0) || z || (z2 && u2 > 0))) {
                z6 = true;
            }
            this.a = z6;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(e eVar) {
            boolean z;
            boolean z2 = this.b;
            if (z2 != eVar.b) {
                if (!z2) {
                    return -1;
                }
                return 1;
            }
            int i = this.e;
            int i2 = eVar.e;
            if (i != i2) {
                return DefaultTrackSelector.o(i, i2);
            }
            int i3 = this.f;
            int i4 = eVar.f;
            if (i3 != i4) {
                return DefaultTrackSelector.o(i3, i4);
            }
            boolean z3 = this.c;
            if (z3 != eVar.c) {
                if (!z3) {
                    return -1;
                }
                return 1;
            }
            boolean z4 = this.d;
            if (z4 != eVar.d) {
                if (!z4) {
                    return -1;
                }
                return 1;
            }
            int i5 = this.g;
            int i6 = eVar.g;
            if (i5 != i6) {
                return DefaultTrackSelector.o(i5, i6);
            }
            if (i3 == 0 && (z = this.h) != eVar.h) {
                if (z) {
                    return -1;
                }
                return 1;
            }
            return 0;
        }
    }

    @Deprecated
    public DefaultTrackSelector() {
        this(new a.d());
    }

    public static boolean A(Format format, String str, int i, int i2, int i3, int i4, int i5, int i6) {
        if ((format.d & 16384) != 0 || !y(i, false) || (i & i2) == 0) {
            return false;
        }
        if (str != null && !ni8.e(format.i, str)) {
            return false;
        }
        int i7 = format.n;
        if (i7 != -1 && i7 > i3) {
            return false;
        }
        int i8 = format.f178o;
        if (i8 != -1 && i8 > i4) {
            return false;
        }
        float f = format.p;
        if (f != -1.0f && f > i5) {
            return false;
        }
        int i9 = format.e;
        if (i9 != -1 && i9 > i6) {
            return false;
        }
        return true;
    }

    public static void B(b.a aVar, int[][][] iArr, ih6[] ih6VarArr, com.google.android.exoplayer2.trackselection.c[] cVarArr, int i) {
        boolean z;
        if (i == 0) {
            return;
        }
        boolean z2 = false;
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < aVar.c(); i4++) {
            int d2 = aVar.d(i4);
            com.google.android.exoplayer2.trackselection.c cVar = cVarArr[i4];
            if ((d2 == 1 || d2 == 2) && cVar != null && D(iArr[i4], aVar.e(i4), cVar)) {
                if (d2 == 1) {
                    if (i3 != -1) {
                        z = false;
                        break;
                    }
                    i3 = i4;
                } else if (i2 != -1) {
                    z = false;
                    break;
                } else {
                    i2 = i4;
                }
            }
        }
        z = true;
        if (i3 != -1 && i2 != -1) {
            z2 = true;
        }
        if (z & z2) {
            ih6 ih6Var = new ih6(i);
            ih6VarArr[i3] = ih6Var;
            ih6VarArr[i2] = ih6Var;
        }
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, C.LANGUAGE_UNDETERMINED)) {
            return null;
        }
        return str;
    }

    public static boolean D(int[][] iArr, TrackGroupArray trackGroupArray, com.google.android.exoplayer2.trackselection.c cVar) {
        if (cVar == null) {
            return false;
        }
        int b2 = trackGroupArray.b(cVar.getTrackGroup());
        for (int i = 0; i < cVar.length(); i++) {
            if (hh6.f(iArr[b2][cVar.getIndexInTrackGroup(i)]) != 32) {
                return false;
            }
        }
        return true;
    }

    public static c.a E(TrackGroupArray trackGroupArray, int[][] iArr, int i, Parameters parameters) {
        int i2;
        boolean z;
        TrackGroupArray trackGroupArray2 = trackGroupArray;
        if (parameters.n) {
            i2 = 24;
        } else {
            i2 = 16;
        }
        if (parameters.m && (i & i2) != 0) {
            z = true;
        } else {
            z = false;
        }
        int i3 = 0;
        while (i3 < trackGroupArray2.a) {
            TrackGroup a2 = trackGroupArray2.a(i3);
            int[] t = t(a2, iArr[i3], z, i2, parameters.h, parameters.i, parameters.j, parameters.k, parameters.f222o, parameters.p, parameters.q);
            if (t.length > 0) {
                return new c.a(a2, t);
            }
            i3++;
            trackGroupArray2 = trackGroupArray;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x009d, code lost:
        if (r0 < 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x009f, code lost:
        r3 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.exoplayer2.trackselection.c.a H(com.google.android.exoplayer2.source.TrackGroupArray r18, int[][] r19, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r20) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.trackselection.DefaultTrackSelector.H(com.google.android.exoplayer2.source.TrackGroupArray, int[][], com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters):com.google.android.exoplayer2.trackselection.c$a");
    }

    public static int n(int i, int i2) {
        if (i == -1) {
            return i2 == -1 ? 0 : -1;
        } else if (i2 == -1) {
            return 1;
        } else {
            return i - i2;
        }
    }

    public static int o(int i, int i2) {
        if (i > i2) {
            return 1;
        }
        return i2 > i ? -1 : 0;
    }

    public static void p(TrackGroup trackGroup, int[] iArr, int i, String str, int i2, int i3, int i4, int i5, List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            int intValue = ((Integer) list.get(size)).intValue();
            if (!A(trackGroup.a(intValue), str, iArr[intValue], i, i2, i3, i4, i5)) {
                list.remove(size);
            }
        }
    }

    public static int q(TrackGroup trackGroup, int[] iArr, b bVar, int i, boolean z, boolean z2, boolean z3) {
        int i2 = 0;
        for (int i3 = 0; i3 < trackGroup.a; i3++) {
            if (z(trackGroup.a(i3), iArr[i3], bVar, i, z, z2, z3)) {
                i2++;
            }
        }
        return i2;
    }

    public static int[] r(TrackGroup trackGroup, int[] iArr, int i, boolean z, boolean z2, boolean z3) {
        int q;
        HashSet hashSet = new HashSet();
        b bVar = null;
        int i2 = 0;
        for (int i3 = 0; i3 < trackGroup.a; i3++) {
            Format a2 = trackGroup.a(i3);
            b bVar2 = new b(a2.v, a2.w, a2.i);
            if (hashSet.add(bVar2) && (q = q(trackGroup, iArr, bVar2, i, z, z2, z3)) > i2) {
                i2 = q;
                bVar = bVar2;
            }
        }
        if (i2 > 1) {
            ju.e(bVar);
            int[] iArr2 = new int[i2];
            int i4 = 0;
            for (int i5 = 0; i5 < trackGroup.a; i5++) {
                if (z(trackGroup.a(i5), iArr[i5], bVar, i, z, z2, z3)) {
                    iArr2[i4] = i5;
                    i4++;
                }
            }
            return iArr2;
        }
        return g;
    }

    public static int s(TrackGroup trackGroup, int[] iArr, int i, String str, int i2, int i3, int i4, int i5, List list) {
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            int intValue = ((Integer) list.get(i7)).intValue();
            if (A(trackGroup.a(intValue), str, iArr[intValue], i, i2, i3, i4, i5)) {
                i6++;
            }
        }
        return i6;
    }

    public static int[] t(TrackGroup trackGroup, int[] iArr, boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z2) {
        String str;
        int s;
        if (trackGroup.a < 2) {
            return g;
        }
        List x = x(trackGroup, i6, i7, z2);
        if (x.size() < 2) {
            return g;
        }
        if (!z) {
            HashSet hashSet = new HashSet();
            String str2 = null;
            int i8 = 0;
            for (int i9 = 0; i9 < x.size(); i9++) {
                String str3 = trackGroup.a(((Integer) x.get(i9)).intValue()).i;
                if (hashSet.add(str3) && (s = s(trackGroup, iArr, i, str3, i2, i3, i4, i5, x)) > i8) {
                    i8 = s;
                    str2 = str3;
                }
            }
            str = str2;
        } else {
            str = null;
        }
        p(trackGroup, iArr, i, str, i2, i3, i4, i5, x);
        if (x.size() < 2) {
            return g;
        }
        return ni8.O0(x);
    }

    public static int u(Format format, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(format.A)) {
            return 4;
        }
        String C = C(str);
        String C2 = C(format.A);
        if (C2 != null && C != null) {
            if (!C2.startsWith(C) && !C.startsWith(C2)) {
                if (!ni8.K0(C2, "-")[0].equals(ni8.K0(C, "-")[0])) {
                    return 0;
                }
                return 2;
            }
            return 3;
        } else if (!z || C2 != null) {
            return 0;
        } else {
            return 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x000c, code lost:
        if (r1 != r3) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Point v(boolean r3, int r4, int r5, int r6, int r7) {
        /*
            if (r3 == 0) goto Lf
            r3 = 0
            r0 = 1
            if (r6 <= r7) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            if (r4 <= r5) goto Lc
            r3 = 1
        Lc:
            if (r1 == r3) goto Lf
            goto L12
        Lf:
            r2 = r5
            r5 = r4
            r4 = r2
        L12:
            int r3 = r6 * r4
            int r0 = r7 * r5
            if (r3 < r0) goto L22
            android.graphics.Point r3 = new android.graphics.Point
            int r4 = o.ni8.l(r0, r6)
            r3.<init>(r5, r4)
            return r3
        L22:
            android.graphics.Point r5 = new android.graphics.Point
            int r3 = o.ni8.l(r3, r7)
            r5.<init>(r3, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.trackselection.DefaultTrackSelector.v(boolean, int, int, int, int):android.graphics.Point");
    }

    public static List x(TrackGroup trackGroup, int i, int i2, boolean z) {
        int i3;
        ArrayList arrayList = new ArrayList(trackGroup.a);
        for (int i4 = 0; i4 < trackGroup.a; i4++) {
            arrayList.add(Integer.valueOf(i4));
        }
        if (i != Integer.MAX_VALUE && i2 != Integer.MAX_VALUE) {
            int i5 = Integer.MAX_VALUE;
            for (int i6 = 0; i6 < trackGroup.a; i6++) {
                Format a2 = trackGroup.a(i6);
                int i7 = a2.n;
                if (i7 > 0 && (i3 = a2.f178o) > 0) {
                    Point v = v(z, i, i2, i7, i3);
                    int i8 = a2.n;
                    int i9 = a2.f178o;
                    int i10 = i8 * i9;
                    if (i8 >= ((int) (v.x * 0.98f)) && i9 >= ((int) (v.y * 0.98f)) && i10 < i5) {
                        i5 = i10;
                    }
                }
            }
            if (i5 != Integer.MAX_VALUE) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    int P = trackGroup.a(((Integer) arrayList.get(size)).intValue()).P();
                    if (P == -1 || P > i5) {
                        arrayList.remove(size);
                    }
                }
            }
        }
        return arrayList;
    }

    public static boolean y(int i, boolean z) {
        int d2 = hh6.d(i);
        if (d2 != 4 && (!z || d2 != 3)) {
            return false;
        }
        return true;
    }

    public static boolean z(Format format, int i, b bVar, int i2, boolean z, boolean z2, boolean z3) {
        int i3;
        String str;
        int i4;
        if (!y(i, false)) {
            return false;
        }
        int i5 = format.e;
        if (i5 != -1 && i5 > i2) {
            return false;
        }
        if (!z3 && ((i4 = format.v) == -1 || i4 != bVar.a)) {
            return false;
        }
        if (!z && ((str = format.i) == null || !TextUtils.equals(str, bVar.c))) {
            return false;
        }
        if (!z2 && ((i3 = format.w) == -1 || i3 != bVar.b)) {
            return false;
        }
        return true;
    }

    public c.a[] F(b.a aVar, int[][][] iArr, int[] iArr2, Parameters parameters) {
        int i;
        String str;
        int i2;
        c cVar;
        String str2;
        int i3;
        boolean z;
        int c2 = aVar.c();
        c.a[] aVarArr = new c.a[c2];
        int i4 = 0;
        boolean z2 = false;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 1;
            if (i5 >= c2) {
                break;
            }
            if (2 == aVar.d(i5)) {
                if (!z2) {
                    c.a K = K(aVar.e(i5), iArr[i5], iArr2[i5], parameters, true);
                    aVarArr[i5] = K;
                    if (K != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                if (aVar.e(i5).a <= 0) {
                    i = 0;
                }
                i6 |= i;
            }
            i5++;
        }
        c cVar2 = null;
        String str3 = null;
        int i7 = -1;
        int i8 = 0;
        while (i8 < c2) {
            if (i == aVar.d(i8)) {
                if (!this.f && i6 != 0) {
                    z = false;
                } else {
                    z = true;
                }
                i2 = i7;
                cVar = cVar2;
                str2 = str3;
                i3 = i8;
                Pair G = G(aVar.e(i8), iArr[i8], iArr2[i8], parameters, z);
                if (G != null && (cVar == null || ((c) G.second).compareTo(cVar) > 0)) {
                    if (i2 != -1) {
                        aVarArr[i2] = null;
                    }
                    c.a aVar2 = (c.a) G.first;
                    aVarArr[i3] = aVar2;
                    str3 = aVar2.a.a(aVar2.b[0]).A;
                    cVar2 = (c) G.second;
                    i7 = i3;
                    i8 = i3 + 1;
                    i = 1;
                }
            } else {
                i2 = i7;
                cVar = cVar2;
                str2 = str3;
                i3 = i8;
            }
            i7 = i2;
            cVar2 = cVar;
            str3 = str2;
            i8 = i3 + 1;
            i = 1;
        }
        String str4 = str3;
        e eVar = null;
        int i9 = -1;
        while (i4 < c2) {
            int d2 = aVar.d(i4);
            if (d2 != 1) {
                if (d2 != 2) {
                    if (d2 != 3) {
                        aVarArr[i4] = I(d2, aVar.e(i4), iArr[i4], parameters);
                    } else {
                        str = str4;
                        Pair J = J(aVar.e(i4), iArr[i4], parameters, str);
                        if (J != null && (eVar == null || ((e) J.second).compareTo(eVar) > 0)) {
                            if (i9 != -1) {
                                aVarArr[i9] = null;
                            }
                            aVarArr[i4] = (c.a) J.first;
                            eVar = (e) J.second;
                            i9 = i4;
                        }
                    }
                }
                str = str4;
            } else {
                str = str4;
            }
            i4++;
            str4 = str;
        }
        return aVarArr;
    }

    public Pair G(TrackGroupArray trackGroupArray, int[][] iArr, int i, Parameters parameters, boolean z) {
        c.a aVar = null;
        c cVar = null;
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < trackGroupArray.a; i4++) {
            TrackGroup a2 = trackGroupArray.a(i4);
            int[] iArr2 = iArr[i4];
            for (int i5 = 0; i5 < a2.a; i5++) {
                if (y(iArr2[i5], parameters.B)) {
                    c cVar2 = new c(a2.a(i5), parameters, iArr2[i5]);
                    if ((cVar2.a || parameters.t) && (cVar == null || cVar2.compareTo(cVar) > 0)) {
                        i2 = i4;
                        i3 = i5;
                        cVar = cVar2;
                    }
                }
            }
        }
        if (i2 == -1) {
            return null;
        }
        TrackGroup a3 = trackGroupArray.a(i2);
        if (!parameters.y && !parameters.x && z) {
            int[] r = r(a3, iArr[i2], parameters.s, parameters.u, parameters.v, parameters.w);
            if (r.length > 0) {
                aVar = new c.a(a3, r);
            }
        }
        if (aVar == null) {
            aVar = new c.a(a3, i3);
        }
        return Pair.create(aVar, (c) ju.e(cVar));
    }

    public c.a I(int i, TrackGroupArray trackGroupArray, int[][] iArr, Parameters parameters) {
        TrackGroup trackGroup = null;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < trackGroupArray.a; i4++) {
            TrackGroup a2 = trackGroupArray.a(i4);
            int[] iArr2 = iArr[i4];
            for (int i5 = 0; i5 < a2.a; i5++) {
                if (y(iArr2[i5], parameters.B)) {
                    int i6 = 1;
                    if ((a2.a(i5).c & 1) != 0) {
                        i6 = 2;
                    }
                    if (y(iArr2[i5], false)) {
                        i6 += 1000;
                    }
                    if (i6 > i3) {
                        trackGroup = a2;
                        i2 = i5;
                        i3 = i6;
                    }
                }
            }
        }
        if (trackGroup == null) {
            return null;
        }
        return new c.a(trackGroup, i2);
    }

    public Pair J(TrackGroupArray trackGroupArray, int[][] iArr, Parameters parameters, String str) {
        int i = -1;
        TrackGroup trackGroup = null;
        e eVar = null;
        for (int i2 = 0; i2 < trackGroupArray.a; i2++) {
            TrackGroup a2 = trackGroupArray.a(i2);
            int[] iArr2 = iArr[i2];
            for (int i3 = 0; i3 < a2.a; i3++) {
                if (y(iArr2[i3], parameters.B)) {
                    e eVar2 = new e(a2.a(i3), parameters, iArr2[i3], str);
                    if (eVar2.a && (eVar == null || eVar2.compareTo(eVar) > 0)) {
                        trackGroup = a2;
                        i = i3;
                        eVar = eVar2;
                    }
                }
            }
        }
        if (trackGroup == null) {
            return null;
        }
        return Pair.create(new c.a(trackGroup, i), (e) ju.e(eVar));
    }

    public c.a K(TrackGroupArray trackGroupArray, int[][] iArr, int i, Parameters parameters, boolean z) {
        c.a aVar;
        if (!parameters.y && !parameters.x && z) {
            aVar = E(trackGroupArray, iArr, i, parameters);
        } else {
            aVar = null;
        }
        if (aVar == null) {
            return H(trackGroupArray, iArr, parameters);
        }
        return aVar;
    }

    public void L(Parameters parameters) {
        ju.e(parameters);
        if (!((Parameters) this.e.getAndSet(parameters)).equals(parameters)) {
            c();
        }
    }

    public void M(d dVar) {
        L(dVar.a());
    }

    public final void N(int i, boolean z) {
        M(m().n(i, z));
    }

    @Override // com.google.android.exoplayer2.trackselection.b
    public final Pair j(b.a aVar, int[][][] iArr, int[] iArr2) {
        ih6 ih6Var;
        Parameters parameters = (Parameters) this.e.get();
        int c2 = aVar.c();
        c.a[] F = F(aVar, iArr, iArr2, parameters);
        int i = 0;
        while (true) {
            c.a aVar2 = null;
            if (i >= c2) {
                break;
            }
            if (parameters.i(i)) {
                F[i] = null;
            } else {
                TrackGroupArray e2 = aVar.e(i);
                if (parameters.n(i, e2)) {
                    SelectionOverride j = parameters.j(i, e2);
                    if (j != null) {
                        aVar2 = new c.a(e2.a(j.a), j.b, j.d, Integer.valueOf(j.e));
                    }
                    F[i] = aVar2;
                }
            }
            i++;
        }
        com.google.android.exoplayer2.trackselection.c[] a2 = this.d.a(F, a());
        ih6[] ih6VarArr = new ih6[c2];
        for (int i2 = 0; i2 < c2; i2++) {
            if (!parameters.i(i2) && (aVar.d(i2) == 6 || a2[i2] != null)) {
                ih6Var = ih6.b;
            } else {
                ih6Var = null;
            }
            ih6VarArr[i2] = ih6Var;
        }
        B(aVar, iArr, ih6VarArr, a2, parameters.C);
        return Pair.create(ih6VarArr, a2);
    }

    public d m() {
        return w().f();
    }

    public Parameters w() {
        return (Parameters) this.e.get();
    }

    public DefaultTrackSelector(c.b bVar) {
        this(Parameters.F, bVar);
    }

    public DefaultTrackSelector(Context context) {
        this(context, new a.d());
    }

    public DefaultTrackSelector(Context context, c.b bVar) {
        this(Parameters.h(context), bVar);
    }

    public DefaultTrackSelector(Parameters parameters, c.b bVar) {
        this.d = bVar;
        this.e = new AtomicReference(parameters);
    }

    /* loaded from: classes2.dex */
    public static final class Parameters extends TrackSelectionParameters {
        public static final Parcelable.Creator<Parameters> CREATOR;
        public static final Parameters F;
        public static final Parameters G;
        public static final Parameters H;
        public final boolean A;
        public final boolean B;
        public final int C;
        public final SparseArray D;
        public final SparseBooleanArray E;
        public final int h;
        public final int i;
        public final int j;
        public final int k;
        public final boolean l;
        public final boolean m;
        public final boolean n;

        /* renamed from: o  reason: collision with root package name */
        public final int f222o;
        public final int p;
        public final boolean q;
        public final int r;
        public final int s;
        public final boolean t;
        public final boolean u;
        public final boolean v;
        public final boolean w;
        public final boolean x;
        public final boolean y;
        public final boolean z;

        /* loaded from: classes2.dex */
        public class a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public Parameters createFromParcel(Parcel parcel) {
                return new Parameters(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public Parameters[] newArray(int i) {
                return new Parameters[i];
            }
        }

        static {
            Parameters a2 = new d().a();
            F = a2;
            G = a2;
            H = a2;
            CREATOR = new a();
        }

        public Parameters(int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, int i5, int i6, boolean z4, String str, int i7, int i8, boolean z5, boolean z6, boolean z7, boolean z8, String str2, int i9, boolean z9, int i10, boolean z10, boolean z11, boolean z12, int i11, SparseArray sparseArray, SparseBooleanArray sparseBooleanArray) {
            super(str, str2, i9, z9, i10);
            this.h = i;
            this.i = i2;
            this.j = i3;
            this.k = i4;
            this.l = z;
            this.m = z2;
            this.n = z3;
            this.f222o = i5;
            this.p = i6;
            this.q = z4;
            this.r = i7;
            this.s = i8;
            this.t = z5;
            this.u = z6;
            this.v = z7;
            this.w = z8;
            this.x = z10;
            this.y = z11;
            this.B = z12;
            this.C = i11;
            this.z = z2;
            this.A = z3;
            this.D = sparseArray;
            this.E = sparseBooleanArray;
        }

        public static boolean c(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i)) < 0) {
                    return false;
                }
            }
            return true;
        }

        public static boolean d(SparseArray sparseArray, SparseArray sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                int indexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i));
                if (indexOfKey < 0 || !e((Map) sparseArray.valueAt(i), (Map) sparseArray2.valueAt(indexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static boolean e(java.util.Map r4, java.util.Map r5) {
            /*
                int r0 = r4.size()
                int r1 = r5.size()
                r2 = 0
                if (r1 == r0) goto Lc
                return r2
            Lc:
                java.util.Set r4 = r4.entrySet()
                java.util.Iterator r4 = r4.iterator()
            L14:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L3b
                java.lang.Object r0 = r4.next()
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                java.lang.Object r1 = r0.getKey()
                com.google.android.exoplayer2.source.TrackGroupArray r1 = (com.google.android.exoplayer2.source.TrackGroupArray) r1
                boolean r3 = r5.containsKey(r1)
                if (r3 == 0) goto L3a
                java.lang.Object r0 = r0.getValue()
                java.lang.Object r1 = r5.get(r1)
                boolean r0 = o.ni8.e(r0, r1)
                if (r0 != 0) goto L14
            L3a:
                return r2
            L3b:
                r4 = 1
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters.e(java.util.Map, java.util.Map):boolean");
        }

        public static Parameters h(Context context) {
            return new d(context).a();
        }

        public static SparseArray p(Parcel parcel) {
            int readInt = parcel.readInt();
            SparseArray sparseArray = new SparseArray(readInt);
            for (int i = 0; i < readInt; i++) {
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                HashMap hashMap = new HashMap(readInt3);
                for (int i2 = 0; i2 < readInt3; i2++) {
                    hashMap.put((TrackGroupArray) ju.e((TrackGroupArray) parcel.readParcelable(TrackGroupArray.class.getClassLoader())), (SelectionOverride) parcel.readParcelable(SelectionOverride.class.getClassLoader()));
                }
                sparseArray.put(readInt2, hashMap);
            }
            return sparseArray;
        }

        public static void q(Parcel parcel, SparseArray sparseArray) {
            int size = sparseArray.size();
            parcel.writeInt(size);
            for (int i = 0; i < size; i++) {
                int keyAt = sparseArray.keyAt(i);
                Map map = (Map) sparseArray.valueAt(i);
                int size2 = map.size();
                parcel.writeInt(keyAt);
                parcel.writeInt(size2);
                for (Map.Entry entry : map.entrySet()) {
                    parcel.writeParcelable((Parcelable) entry.getKey(), 0);
                    parcel.writeParcelable((Parcelable) entry.getValue(), 0);
                }
            }
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || Parameters.class != obj.getClass()) {
                return false;
            }
            Parameters parameters = (Parameters) obj;
            if (super.equals(obj) && this.h == parameters.h && this.i == parameters.i && this.j == parameters.j && this.k == parameters.k && this.l == parameters.l && this.m == parameters.m && this.n == parameters.n && this.q == parameters.q && this.f222o == parameters.f222o && this.p == parameters.p && this.r == parameters.r && this.s == parameters.s && this.t == parameters.t && this.u == parameters.u && this.v == parameters.v && this.w == parameters.w && this.x == parameters.x && this.y == parameters.y && this.B == parameters.B && this.C == parameters.C && c(this.E, parameters.E) && d(this.D, parameters.D)) {
                return true;
            }
            return false;
        }

        public d f() {
            return new d(this);
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters
        public int hashCode() {
            return (((((((((((((((((((((((((((((((((((((((super.hashCode() * 31) + this.h) * 31) + this.i) * 31) + this.j) * 31) + this.k) * 31) + (this.l ? 1 : 0)) * 31) + (this.m ? 1 : 0)) * 31) + (this.n ? 1 : 0)) * 31) + (this.q ? 1 : 0)) * 31) + this.f222o) * 31) + this.p) * 31) + this.r) * 31) + this.s) * 31) + (this.t ? 1 : 0)) * 31) + (this.u ? 1 : 0)) * 31) + (this.v ? 1 : 0)) * 31) + (this.w ? 1 : 0)) * 31) + (this.x ? 1 : 0)) * 31) + (this.y ? 1 : 0)) * 31) + (this.B ? 1 : 0)) * 31) + this.C;
        }

        public final boolean i(int i) {
            return this.E.get(i);
        }

        public final SelectionOverride j(int i, TrackGroupArray trackGroupArray) {
            Map map = (Map) this.D.get(i);
            if (map != null) {
                return (SelectionOverride) map.get(trackGroupArray);
            }
            return null;
        }

        public final boolean n(int i, TrackGroupArray trackGroupArray) {
            Map map = (Map) this.D.get(i);
            if (map != null && map.containsKey(trackGroupArray)) {
                return true;
            }
            return false;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.h);
            parcel.writeInt(this.i);
            parcel.writeInt(this.j);
            parcel.writeInt(this.k);
            ni8.U0(parcel, this.l);
            ni8.U0(parcel, this.m);
            ni8.U0(parcel, this.n);
            parcel.writeInt(this.f222o);
            parcel.writeInt(this.p);
            ni8.U0(parcel, this.q);
            parcel.writeInt(this.r);
            parcel.writeInt(this.s);
            ni8.U0(parcel, this.t);
            ni8.U0(parcel, this.u);
            ni8.U0(parcel, this.v);
            ni8.U0(parcel, this.w);
            ni8.U0(parcel, this.x);
            ni8.U0(parcel, this.y);
            ni8.U0(parcel, this.B);
            parcel.writeInt(this.C);
            q(parcel, this.D);
            parcel.writeSparseBooleanArray(this.E);
        }

        public Parameters(Parcel parcel) {
            super(parcel);
            this.h = parcel.readInt();
            this.i = parcel.readInt();
            this.j = parcel.readInt();
            this.k = parcel.readInt();
            this.l = ni8.B0(parcel);
            boolean B0 = ni8.B0(parcel);
            this.m = B0;
            boolean B02 = ni8.B0(parcel);
            this.n = B02;
            this.f222o = parcel.readInt();
            this.p = parcel.readInt();
            this.q = ni8.B0(parcel);
            this.r = parcel.readInt();
            this.s = parcel.readInt();
            this.t = ni8.B0(parcel);
            this.u = ni8.B0(parcel);
            this.v = ni8.B0(parcel);
            this.w = ni8.B0(parcel);
            this.x = ni8.B0(parcel);
            this.y = ni8.B0(parcel);
            this.B = ni8.B0(parcel);
            this.C = parcel.readInt();
            this.D = p(parcel);
            this.E = (SparseBooleanArray) ni8.j(parcel.readSparseBooleanArray());
            this.z = B0;
            this.A = B02;
        }
    }
}
