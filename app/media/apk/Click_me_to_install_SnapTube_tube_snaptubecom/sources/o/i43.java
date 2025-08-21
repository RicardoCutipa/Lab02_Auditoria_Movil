package o;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.f;
import com.google.android.exoplayer2.source.h;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.source.hls.playlist.b;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import o.p43;
/* loaded from: classes2.dex */
public final class i43 implements com.google.android.exoplayer2.source.f, p43.a, HlsPlaylistTracker.b {
    public final f43 a;
    public final HlsPlaylistTracker b;
    public final e43 c;
    public final r78 d;
    public final com.google.android.exoplayer2.drm.a e;
    public final t44 f;
    public final h.a g;
    public final dg h;
    public final vz0 k;
    public final boolean l;
    public final int m;
    public final boolean n;

    /* renamed from: o  reason: collision with root package name */
    public f.a f580o;
    public int p;
    public TrackGroupArray q;
    public com.google.android.exoplayer2.source.n u;
    public boolean v;
    public final IdentityHashMap i = new IdentityHashMap();
    public final p38 j = new p38();
    public p43[] r = new p43[0];
    public p43[] s = new p43[0];
    public int[][] t = new int[0];

    public i43(f43 f43Var, HlsPlaylistTracker hlsPlaylistTracker, e43 e43Var, r78 r78Var, com.google.android.exoplayer2.drm.a aVar, t44 t44Var, h.a aVar2, dg dgVar, vz0 vz0Var, boolean z, int i, boolean z2) {
        this.a = f43Var;
        this.b = hlsPlaylistTracker;
        this.c = e43Var;
        this.d = r78Var;
        this.e = aVar;
        this.f = t44Var;
        this.g = aVar2;
        this.h = dgVar;
        this.k = vz0Var;
        this.l = z;
        this.m = i;
        this.n = z2;
        this.u = vz0Var.a(new com.google.android.exoplayer2.source.n[0]);
        aVar2.I();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.exoplayer2.Format n(com.google.android.exoplayer2.Format r22, com.google.android.exoplayer2.Format r23, boolean r24) {
        /*
            r0 = r22
            r1 = r23
            r2 = -1
            if (r1 == 0) goto L21
            java.lang.String r3 = r1.f
            com.google.android.exoplayer2.metadata.Metadata r4 = r1.g
            int r5 = r1.v
            int r6 = r1.c
            int r7 = r1.d
            java.lang.String r8 = r1.A
            java.lang.String r1 = r1.b
        L15:
            r10 = r1
            r13 = r3
            r14 = r4
            r16 = r5
            r19 = r6
            r20 = r7
            r21 = r8
            goto L44
        L21:
            java.lang.String r1 = r0.f
            r3 = 1
            java.lang.String r3 = o.ni8.F(r1, r3)
            com.google.android.exoplayer2.metadata.Metadata r4 = r0.g
            if (r24 == 0) goto L37
            int r5 = r0.v
            int r6 = r0.c
            int r7 = r0.d
            java.lang.String r8 = r0.A
            java.lang.String r1 = r0.b
            goto L15
        L37:
            r6 = 0
            r8 = 0
            r13 = r3
            r14 = r4
            r10 = r8
            r21 = r10
            r16 = -1
            r19 = 0
            r20 = 0
        L44:
            java.lang.String r12 = o.ys4.e(r13)
            if (r24 == 0) goto L4e
            int r2 = r0.e
            r15 = r2
            goto L4f
        L4e:
            r15 = -1
        L4f:
            java.lang.String r9 = r0.a
            java.lang.String r11 = r0.h
            r17 = -1
            r18 = 0
            com.google.android.exoplayer2.Format r0 = com.google.android.exoplayer2.Format.s(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.i43.n(com.google.android.exoplayer2.Format, com.google.android.exoplayer2.Format, boolean):com.google.android.exoplayer2.Format");
    }

    public static Map o(List list) {
        ArrayList arrayList = new ArrayList(list);
        HashMap hashMap = new HashMap();
        int i = 0;
        while (i < arrayList.size()) {
            DrmInitData drmInitData = (DrmInitData) list.get(i);
            String str = drmInitData.c;
            i++;
            int i2 = i;
            while (i2 < arrayList.size()) {
                DrmInitData drmInitData2 = (DrmInitData) arrayList.get(i2);
                if (TextUtils.equals(drmInitData2.c, str)) {
                    drmInitData = drmInitData.e(drmInitData2);
                    arrayList.remove(i2);
                } else {
                    i2++;
                }
            }
            hashMap.put(str, drmInitData);
        }
        return hashMap;
    }

    public static Format p(Format format) {
        String F = ni8.F(format.f, 2);
        return Format.M(format.a, format.b, format.h, ys4.e(F), F, format.g, format.e, format.n, format.f178o, format.p, null, format.c, format.d);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.b
    public void b() {
        this.f580o.e(this);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.b
    public boolean c(Uri uri, long j) {
        boolean z = true;
        for (p43 p43Var : this.r) {
            z &= p43Var.L(uri, j);
        }
        this.f580o.e(this);
        return z;
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public boolean continueLoading(long j) {
        if (this.q == null) {
            for (p43 p43Var : this.r) {
                p43Var.o();
            }
            return false;
        }
        return this.u.continueLoading(j);
    }

    @Override // com.google.android.exoplayer2.source.f
    public List d(List list) {
        int[] iArr;
        TrackGroupArray trackGroupArray;
        int i;
        int i2;
        i43 i43Var = this;
        com.google.android.exoplayer2.source.hls.playlist.b bVar = (com.google.android.exoplayer2.source.hls.playlist.b) ju.e(i43Var.b.f());
        int i3 = !bVar.e.isEmpty();
        int length = i43Var.r.length - bVar.h.size();
        int i4 = 0;
        if (i3 != 0) {
            p43 p43Var = i43Var.r[0];
            iArr = i43Var.t[0];
            trackGroupArray = p43Var.getTrackGroups();
            i = p43Var.x();
        } else {
            iArr = new int[0];
            trackGroupArray = TrackGroupArray.d;
            i = 0;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        boolean z = false;
        boolean z2 = false;
        while (it2.hasNext()) {
            com.google.android.exoplayer2.trackselection.c cVar = (com.google.android.exoplayer2.trackselection.c) it2.next();
            TrackGroup trackGroup = cVar.getTrackGroup();
            int b = trackGroupArray.b(trackGroup);
            if (b != -1) {
                if (b == i) {
                    for (int i5 = 0; i5 < cVar.length(); i5++) {
                        arrayList.add(new StreamKey(i4, iArr[cVar.getIndexInTrackGroup(i5)]));
                    }
                    z2 = true;
                } else {
                    z = true;
                }
            } else {
                int i6 = i3;
                while (true) {
                    p43[] p43VarArr = i43Var.r;
                    if (i6 >= p43VarArr.length) {
                        break;
                    } else if (p43VarArr[i6].getTrackGroups().b(trackGroup) != -1) {
                        if (i6 < length) {
                            i2 = 1;
                        } else {
                            i2 = 2;
                        }
                        int[] iArr2 = i43Var.t[i6];
                        for (int i7 = 0; i7 < cVar.length(); i7++) {
                            arrayList.add(new StreamKey(i2, iArr2[cVar.getIndexInTrackGroup(i7)]));
                        }
                    } else {
                        i6++;
                        i43Var = this;
                    }
                }
            }
            i43Var = this;
            i4 = 0;
        }
        if (z && !z2) {
            int i8 = iArr[0];
            int i9 = ((b.C0221b) bVar.e.get(i8)).b.e;
            for (int i10 = 1; i10 < iArr.length; i10++) {
                int i11 = ((b.C0221b) bVar.e.get(iArr[i10])).b.e;
                if (i11 < i9) {
                    i8 = iArr[i10];
                    i9 = i11;
                }
            }
            arrayList.add(new StreamKey(0, i8));
        }
        return arrayList;
    }

    @Override // com.google.android.exoplayer2.source.f
    public void discardBuffer(long j, boolean z) {
        for (p43 p43Var : this.s) {
            p43Var.discardBuffer(j, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.f
    public void f(f.a aVar, long j) {
        this.f580o = aVar;
        this.b.h(this);
        l(j);
    }

    @Override // com.google.android.exoplayer2.source.f
    public long g(com.google.android.exoplayer2.trackselection.c[] cVarArr, boolean[] zArr, ar6[] ar6VarArr, boolean[] zArr2, long j) {
        ar6 ar6Var;
        int intValue;
        ar6[] ar6VarArr2 = ar6VarArr;
        int[] iArr = new int[cVarArr.length];
        int[] iArr2 = new int[cVarArr.length];
        for (int i = 0; i < cVarArr.length; i++) {
            ar6 ar6Var2 = ar6VarArr2[i];
            if (ar6Var2 == null) {
                intValue = -1;
            } else {
                intValue = ((Integer) this.i.get(ar6Var2)).intValue();
            }
            iArr[i] = intValue;
            iArr2[i] = -1;
            com.google.android.exoplayer2.trackselection.c cVar = cVarArr[i];
            if (cVar != null) {
                TrackGroup trackGroup = cVar.getTrackGroup();
                int i2 = 0;
                while (true) {
                    p43[] p43VarArr = this.r;
                    if (i2 >= p43VarArr.length) {
                        break;
                    } else if (p43VarArr[i2].getTrackGroups().b(trackGroup) != -1) {
                        iArr2[i] = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        this.i.clear();
        int length = cVarArr.length;
        ar6[] ar6VarArr3 = new ar6[length];
        ar6[] ar6VarArr4 = new ar6[cVarArr.length];
        com.google.android.exoplayer2.trackselection.c[] cVarArr2 = new com.google.android.exoplayer2.trackselection.c[cVarArr.length];
        p43[] p43VarArr2 = new p43[this.r.length];
        int i3 = 0;
        int i4 = 0;
        boolean z = false;
        while (i4 < this.r.length) {
            for (int i5 = 0; i5 < cVarArr.length; i5++) {
                com.google.android.exoplayer2.trackselection.c cVar2 = null;
                if (iArr[i5] == i4) {
                    ar6Var = ar6VarArr2[i5];
                } else {
                    ar6Var = null;
                }
                ar6VarArr4[i5] = ar6Var;
                if (iArr2[i5] == i4) {
                    cVar2 = cVarArr[i5];
                }
                cVarArr2[i5] = cVar2;
            }
            p43 p43Var = this.r[i4];
            int i6 = i3;
            int i7 = length;
            int i8 = i4;
            com.google.android.exoplayer2.trackselection.c[] cVarArr3 = cVarArr2;
            p43[] p43VarArr3 = p43VarArr2;
            boolean T = p43Var.T(cVarArr2, zArr, ar6VarArr4, zArr2, j, z);
            int i9 = 0;
            boolean z2 = false;
            while (true) {
                boolean z3 = true;
                if (i9 >= cVarArr.length) {
                    break;
                }
                ar6 ar6Var3 = ar6VarArr4[i9];
                if (iArr2[i9] == i8) {
                    ju.e(ar6Var3);
                    ar6VarArr3[i9] = ar6Var3;
                    this.i.put(ar6Var3, Integer.valueOf(i8));
                    z2 = true;
                } else if (iArr[i9] == i8) {
                    if (ar6Var3 != null) {
                        z3 = false;
                    }
                    ju.g(z3);
                }
                i9++;
            }
            if (z2) {
                p43VarArr3[i6] = p43Var;
                i3 = i6 + 1;
                if (i6 == 0) {
                    p43Var.W(true);
                    if (!T) {
                        p43[] p43VarArr4 = this.s;
                        if (p43VarArr4.length != 0) {
                            if (p43Var == p43VarArr4[0]) {
                            }
                            this.j.b();
                            z = true;
                        }
                    }
                    this.j.b();
                    z = true;
                } else {
                    p43Var.W(false);
                }
            } else {
                i3 = i6;
            }
            i4 = i8 + 1;
            ar6VarArr2 = ar6VarArr;
            p43VarArr2 = p43VarArr3;
            length = i7;
            cVarArr2 = cVarArr3;
        }
        System.arraycopy(ar6VarArr3, 0, ar6VarArr2, 0, length);
        p43[] p43VarArr5 = (p43[]) ni8.x0(p43VarArr2, i3);
        this.s = p43VarArr5;
        this.u = this.k.a(p43VarArr5);
        return j;
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public long getBufferedPositionUs() {
        return this.u.getBufferedPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public long getNextLoadPositionUs() {
        return this.u.getNextLoadPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.f
    public TrackGroupArray getTrackGroups() {
        return (TrackGroupArray) ju.e(this.q);
    }

    @Override // o.p43.a
    public void h(Uri uri) {
        this.b.g(uri);
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public boolean isLoading() {
        return this.u.isLoading();
    }

    public final void j(long j, List list, List list2, List list3, Map map) {
        boolean z;
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        ArrayList arrayList3 = new ArrayList(list.size());
        HashSet hashSet = new HashSet();
        for (int i = 0; i < list.size(); i++) {
            String str = ((b.a) list.get(i)).d;
            if (hashSet.add(str)) {
                arrayList.clear();
                arrayList2.clear();
                arrayList3.clear();
                boolean z2 = true;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (ni8.e(str, ((b.a) list.get(i2)).d)) {
                        b.a aVar = (b.a) list.get(i2);
                        arrayList3.add(Integer.valueOf(i2));
                        arrayList.add(aVar.a);
                        arrayList2.add(aVar.b);
                        if (aVar.b.f != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        z2 &= z;
                    }
                }
                p43 m = m(1, (Uri[]) arrayList.toArray((Uri[]) ni8.k(new Uri[0])), (Format[]) arrayList2.toArray(new Format[0]), null, Collections.emptyList(), map, j);
                list3.add(ni8.O0(arrayList3));
                list2.add(m);
                if (this.l && z2) {
                    m.N(new TrackGroup[]{new TrackGroup((Format[]) arrayList2.toArray(new Format[0]))}, 0, new int[0]);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k(com.google.android.exoplayer2.source.hls.playlist.b r21, long r22, java.util.List r24, java.util.List r25, java.util.Map r26) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.i43.k(com.google.android.exoplayer2.source.hls.playlist.b, long, java.util.List, java.util.List, java.util.Map):void");
    }

    public final void l(long j) {
        Map emptyMap;
        char c = 0;
        com.google.android.exoplayer2.source.hls.playlist.b bVar = (com.google.android.exoplayer2.source.hls.playlist.b) ju.e(this.b.f());
        if (this.n) {
            emptyMap = o(bVar.m);
        } else {
            emptyMap = Collections.emptyMap();
        }
        Map map = emptyMap;
        boolean z = !bVar.e.isEmpty();
        List list = bVar.g;
        List list2 = bVar.h;
        this.p = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (z) {
            k(bVar, j, arrayList, arrayList2, map);
        }
        j(j, list, arrayList, arrayList2, map);
        int i = 0;
        while (i < list2.size()) {
            b.a aVar = (b.a) list2.get(i);
            Uri[] uriArr = new Uri[1];
            uriArr[c] = aVar.a;
            Format[] formatArr = new Format[1];
            formatArr[c] = aVar.b;
            int i2 = i;
            p43 m = m(3, uriArr, formatArr, null, Collections.emptyList(), map, j);
            arrayList2.add(new int[]{i2});
            arrayList.add(m);
            m.N(new TrackGroup[]{new TrackGroup(aVar.b)}, 0, new int[0]);
            i = i2 + 1;
            c = 0;
        }
        this.r = (p43[]) arrayList.toArray(new p43[0]);
        this.t = (int[][]) arrayList2.toArray(new int[0]);
        p43[] p43VarArr = this.r;
        this.p = p43VarArr.length;
        p43VarArr[0].W(true);
        for (p43 p43Var : this.r) {
            p43Var.o();
        }
        this.s = this.r;
    }

    public final p43 m(int i, Uri[] uriArr, Format[] formatArr, Format format, List list, Map map, long j) {
        return new p43(i, this, new d43(this.a, this.b, uriArr, formatArr, this.c, this.d, this.j, list), map, this.h, j, format, this.e, this.f, this.g, this.m);
    }

    @Override // com.google.android.exoplayer2.source.f
    public void maybeThrowPrepareError() {
        for (p43 p43Var : this.r) {
            p43Var.maybeThrowPrepareError();
        }
    }

    @Override // o.p43.a
    public void onPrepared() {
        p43[] p43VarArr;
        int i = this.p - 1;
        this.p = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (p43 p43Var : this.r) {
            i2 += p43Var.getTrackGroups().a;
        }
        TrackGroup[] trackGroupArr = new TrackGroup[i2];
        int i3 = 0;
        for (p43 p43Var2 : this.r) {
            int i4 = p43Var2.getTrackGroups().a;
            int i5 = 0;
            while (i5 < i4) {
                trackGroupArr[i3] = p43Var2.getTrackGroups().a(i5);
                i5++;
                i3++;
            }
        }
        this.q = new TrackGroupArray(trackGroupArr);
        this.f580o.i(this);
    }

    @Override // com.google.android.exoplayer2.source.n.a
    /* renamed from: q */
    public void e(p43 p43Var) {
        this.f580o.e(this);
    }

    public void r() {
        this.b.a(this);
        for (p43 p43Var : this.r) {
            p43Var.P();
        }
        this.f580o = null;
        this.g.J();
    }

    @Override // com.google.android.exoplayer2.source.f
    public long readDiscontinuity() {
        if (!this.v) {
            this.g.L();
            this.v = true;
            return C.TIME_UNSET;
        }
        return C.TIME_UNSET;
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public void reevaluateBuffer(long j) {
        this.u.reevaluateBuffer(j);
    }

    @Override // com.google.android.exoplayer2.source.f
    public long seekToUs(long j) {
        p43[] p43VarArr = this.s;
        if (p43VarArr.length > 0) {
            boolean S = p43VarArr[0].S(j, false);
            int i = 1;
            while (true) {
                p43[] p43VarArr2 = this.s;
                if (i >= p43VarArr2.length) {
                    break;
                }
                p43VarArr2[i].S(j, S);
                i++;
            }
            if (S) {
                this.j.b();
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.f
    public long a(long j, i17 i17Var) {
        return j;
    }
}
