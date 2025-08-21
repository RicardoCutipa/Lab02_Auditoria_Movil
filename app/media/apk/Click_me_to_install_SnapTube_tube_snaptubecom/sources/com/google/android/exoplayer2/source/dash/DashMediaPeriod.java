package com.google.android.exoplayer2.source.dash;

import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.dash.a;
import com.google.android.exoplayer2.source.dash.d;
import com.google.android.exoplayer2.source.f;
import com.google.android.exoplayer2.source.h;
import com.google.android.exoplayer2.source.n;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.ar6;
import o.bi6;
import o.dg;
import o.do5;
import o.h54;
import o.i17;
import o.k52;
import o.ko0;
import o.mb1;
import o.ni8;
import o.r78;
import o.t44;
import o.tk1;
import o.u22;
import o.u52;
import o.vz0;
import o.zc;
/* loaded from: classes2.dex */
public final class DashMediaPeriod implements f, n.a, ko0.b {
    public static final Pattern w = Pattern.compile("CC([1-4])=(.+)");
    public final int a;
    public final a.InterfaceC0216a b;
    public final r78 c;
    public final com.google.android.exoplayer2.drm.a d;
    public final t44 e;
    public final long f;
    public final h54 g;
    public final dg h;
    public final TrackGroupArray i;
    public final TrackGroupInfo[] j;
    public final vz0 k;
    public final d l;
    public final h.a n;

    /* renamed from: o  reason: collision with root package name */
    public f.a f205o;
    public n r;
    public mb1 s;
    public int t;
    public List u;
    public boolean v;
    public ko0[] p = x(0);
    public k52[] q = new k52[0];
    public final IdentityHashMap m = new IdentityHashMap();

    /* loaded from: classes2.dex */
    public static final class TrackGroupInfo {
        public final int[] a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;

        @Documented
        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes2.dex */
        public @interface TrackGroupCategory {
        }

        public TrackGroupInfo(int i, int i2, int[] iArr, int i3, int i4, int i5, int i6) {
            this.b = i;
            this.a = iArr;
            this.c = i2;
            this.e = i3;
            this.f = i4;
            this.g = i5;
            this.d = i6;
        }

        public static TrackGroupInfo a(int[] iArr, int i) {
            return new TrackGroupInfo(3, 1, iArr, i, -1, -1, -1);
        }

        public static TrackGroupInfo b(int[] iArr, int i) {
            return new TrackGroupInfo(4, 1, iArr, i, -1, -1, -1);
        }

        public static TrackGroupInfo c(int i) {
            return new TrackGroupInfo(4, 2, new int[0], -1, -1, -1, i);
        }

        public static TrackGroupInfo d(int i, int[] iArr, int i2, int i3, int i4) {
            return new TrackGroupInfo(i, 0, iArr, i2, i3, i4, -1);
        }
    }

    public DashMediaPeriod(int i, mb1 mb1Var, int i2, a.InterfaceC0216a interfaceC0216a, r78 r78Var, com.google.android.exoplayer2.drm.a aVar, t44 t44Var, h.a aVar2, long j, h54 h54Var, dg dgVar, vz0 vz0Var, d.b bVar) {
        this.a = i;
        this.s = mb1Var;
        this.t = i2;
        this.b = interfaceC0216a;
        this.c = r78Var;
        this.d = aVar;
        this.e = t44Var;
        this.n = aVar2;
        this.f = j;
        this.g = h54Var;
        this.h = dgVar;
        this.k = vz0Var;
        this.l = new d(mb1Var, bVar, dgVar);
        this.r = vz0Var.a(this.p);
        do5 c = mb1Var.c(i2);
        List list = c.d;
        this.u = list;
        Pair n = n(aVar, c.c, list);
        this.i = (TrackGroupArray) n.first;
        this.j = (TrackGroupInfo[]) n.second;
        aVar2.I();
    }

    public static Format c(int i) {
        return j(i, null, -1);
    }

    public static Format j(int i, String str, int i2) {
        String str2;
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(":cea608");
        if (i2 != -1) {
            str2 = ":" + i2;
        } else {
            str2 = "";
        }
        sb.append(str2);
        return Format.K(sb.toString(), MimeTypes.APPLICATION_CEA608, null, -1, 0, str, i2, null, Long.MAX_VALUE, null);
    }

    public static void k(List list, TrackGroup[] trackGroupArr, TrackGroupInfo[] trackGroupInfoArr, int i) {
        int i2 = 0;
        while (i2 < list.size()) {
            trackGroupArr[i] = new TrackGroup(Format.F(((u52) list.get(i2)).a(), MimeTypes.APPLICATION_EMSG, null, -1, null));
            trackGroupInfoArr[i] = TrackGroupInfo.c(i2);
            i2++;
            i++;
        }
    }

    public static int l(com.google.android.exoplayer2.drm.a aVar, List list, int[][] iArr, int i, boolean[] zArr, Format[][] formatArr, TrackGroup[] trackGroupArr, TrackGroupInfo[] trackGroupInfoArr) {
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i) {
            int[] iArr2 = iArr[i4];
            ArrayList arrayList = new ArrayList();
            for (int i6 : iArr2) {
                arrayList.addAll(((zc) list.get(i6)).c);
            }
            int size = arrayList.size();
            Format[] formatArr2 = new Format[size];
            for (int i7 = 0; i7 < size; i7++) {
                Format format = ((bi6) arrayList.get(i7)).b;
                DrmInitData drmInitData = format.l;
                if (drmInitData != null) {
                    format = format.e(aVar.b(drmInitData));
                }
                formatArr2[i7] = format;
            }
            zc zcVar = (zc) list.get(iArr2[0]);
            int i8 = i5 + 1;
            if (zArr[i4]) {
                i2 = i5 + 2;
            } else {
                i2 = i8;
                i8 = -1;
            }
            if (formatArr[i4].length != 0) {
                i3 = i2 + 1;
            } else {
                i3 = i2;
                i2 = -1;
            }
            trackGroupArr[i5] = new TrackGroup(formatArr2);
            trackGroupInfoArr[i5] = TrackGroupInfo.d(zcVar.b, iArr2, i5, i8, i2);
            if (i8 != -1) {
                trackGroupArr[i8] = new TrackGroup(Format.F(zcVar.a + ":emsg", MimeTypes.APPLICATION_EMSG, null, -1, null));
                trackGroupInfoArr[i8] = TrackGroupInfo.b(iArr2, i5);
            }
            if (i2 != -1) {
                trackGroupArr[i2] = new TrackGroup(formatArr[i4]);
                trackGroupInfoArr[i2] = TrackGroupInfo.a(iArr2, i5);
            }
            i4++;
            i5 = i3;
        }
        return i5;
    }

    public static Pair n(com.google.android.exoplayer2.drm.a aVar, List list, List list2) {
        int[][] s = s(list);
        int length = s.length;
        boolean[] zArr = new boolean[length];
        Format[][] formatArr = new Format[length];
        int w2 = w(length, list, s, zArr, formatArr) + length + list2.size();
        TrackGroup[] trackGroupArr = new TrackGroup[w2];
        TrackGroupInfo[] trackGroupInfoArr = new TrackGroupInfo[w2];
        k(list2, trackGroupArr, trackGroupInfoArr, l(aVar, list, s, length, zArr, formatArr, trackGroupArr, trackGroupInfoArr));
        return Pair.create(new TrackGroupArray(trackGroupArr), trackGroupInfoArr);
    }

    public static tk1 o(List list) {
        return p(list, "urn:mpeg:dash:adaptation-set-switching:2016");
    }

    public static tk1 p(List list, String str) {
        for (int i = 0; i < list.size(); i++) {
            tk1 tk1Var = (tk1) list.get(i);
            if (str.equals(tk1Var.a)) {
                return tk1Var;
            }
        }
        return null;
    }

    public static tk1 q(List list) {
        return p(list, "http://dashif.org/guidelines/trickmode");
    }

    public static Format[] r(List list, int[] iArr) {
        for (int i : iArr) {
            zc zcVar = (zc) list.get(i);
            List list2 = ((zc) list.get(i)).d;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                tk1 tk1Var = (tk1) list2.get(i2);
                if ("urn:scte:dash:cc:cea-608:2015".equals(tk1Var.a)) {
                    String str = tk1Var.b;
                    if (str == null) {
                        return new Format[]{c(zcVar.a)};
                    }
                    String[] J0 = ni8.J0(str, ";");
                    Format[] formatArr = new Format[J0.length];
                    for (int i3 = 0; i3 < J0.length; i3++) {
                        Matcher matcher = w.matcher(J0[i3]);
                        if (!matcher.matches()) {
                            return new Format[]{c(zcVar.a)};
                        }
                        formatArr[i3] = j(zcVar.a, matcher.group(2), Integer.parseInt(matcher.group(1)));
                    }
                    return formatArr;
                }
            }
        }
        return new Format[0];
    }

    public static int[][] s(List list) {
        int i;
        tk1 o2;
        int size = list.size();
        SparseIntArray sparseIntArray = new SparseIntArray(size);
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i2 = 0; i2 < size; i2++) {
            sparseIntArray.put(((zc) list.get(i2)).a, i2);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i2));
            arrayList.add(arrayList2);
            sparseArray.put(i2, arrayList2);
        }
        for (int i3 = 0; i3 < size; i3++) {
            zc zcVar = (zc) list.get(i3);
            tk1 q = q(zcVar.e);
            if (q == null) {
                q = q(zcVar.f);
            }
            if (q == null || (i = sparseIntArray.get(Integer.parseInt(q.b), -1)) == -1) {
                i = i3;
            }
            if (i == i3 && (o2 = o(zcVar.f)) != null) {
                for (String str : ni8.J0(o2.b, RequestTimeModel.DELIMITER)) {
                    int i4 = sparseIntArray.get(Integer.parseInt(str), -1);
                    if (i4 != -1) {
                        i = Math.min(i, i4);
                    }
                }
            }
            if (i != i3) {
                List list2 = (List) sparseArray.get(i3);
                List list3 = (List) sparseArray.get(i);
                list3.addAll(list2);
                sparseArray.put(i3, list3);
                arrayList.remove(list2);
            }
        }
        int size2 = arrayList.size();
        int[][] iArr = new int[size2];
        for (int i5 = 0; i5 < size2; i5++) {
            int[] O0 = ni8.O0((List) arrayList.get(i5));
            iArr[i5] = O0;
            Arrays.sort(O0);
        }
        return iArr;
    }

    public static boolean v(List list, int[] iArr) {
        for (int i : iArr) {
            List list2 = ((zc) list.get(i)).c;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (!((bi6) list2.get(i2)).e.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int w(int i, List list, int[][] iArr, boolean[] zArr, Format[][] formatArr) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (v(list, iArr[i3])) {
                zArr[i3] = true;
                i2++;
            }
            Format[] r = r(list, iArr[i3]);
            formatArr[i3] = r;
            if (r.length != 0) {
                i2++;
            }
        }
        return i2;
    }

    public static ko0[] x(int i) {
        return new ko0[i];
    }

    public final void A(com.google.android.exoplayer2.trackselection.c[] cVarArr, boolean[] zArr, ar6[] ar6VarArr) {
        for (int i = 0; i < cVarArr.length; i++) {
            if (cVarArr[i] == null || !zArr[i]) {
                ar6 ar6Var = ar6VarArr[i];
                if (ar6Var instanceof ko0) {
                    ((ko0) ar6Var).B(this);
                } else if (ar6Var instanceof ko0.a) {
                    ((ko0.a) ar6Var).b();
                }
                ar6VarArr[i] = null;
            }
        }
    }

    public final void B(com.google.android.exoplayer2.trackselection.c[] cVarArr, ar6[] ar6VarArr, int[] iArr) {
        boolean z;
        for (int i = 0; i < cVarArr.length; i++) {
            ar6 ar6Var = ar6VarArr[i];
            if ((ar6Var instanceof u22) || (ar6Var instanceof ko0.a)) {
                int t = t(i, iArr);
                if (t == -1) {
                    z = ar6VarArr[i] instanceof u22;
                } else {
                    ar6 ar6Var2 = ar6VarArr[i];
                    if ((ar6Var2 instanceof ko0.a) && ((ko0.a) ar6Var2).a == ar6VarArr[t]) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (!z) {
                    ar6 ar6Var3 = ar6VarArr[i];
                    if (ar6Var3 instanceof ko0.a) {
                        ((ko0.a) ar6Var3).b();
                    }
                    ar6VarArr[i] = null;
                }
            }
        }
    }

    public final void C(com.google.android.exoplayer2.trackselection.c[] cVarArr, ar6[] ar6VarArr, boolean[] zArr, long j, int[] iArr) {
        for (int i = 0; i < cVarArr.length; i++) {
            com.google.android.exoplayer2.trackselection.c cVar = cVarArr[i];
            if (cVar != null) {
                ar6 ar6Var = ar6VarArr[i];
                if (ar6Var == null) {
                    zArr[i] = true;
                    TrackGroupInfo trackGroupInfo = this.j[iArr[i]];
                    int i2 = trackGroupInfo.c;
                    if (i2 == 0) {
                        ar6VarArr[i] = m(trackGroupInfo, cVar, j);
                    } else if (i2 == 2) {
                        ar6VarArr[i] = new k52((u52) this.u.get(trackGroupInfo.d), cVar.getTrackGroup().a(0), this.s.d);
                    }
                } else if (ar6Var instanceof ko0) {
                    ((a) ((ko0) ar6Var).p()).b(cVar);
                }
            }
        }
        for (int i3 = 0; i3 < cVarArr.length; i3++) {
            if (ar6VarArr[i3] == null && cVarArr[i3] != null) {
                TrackGroupInfo trackGroupInfo2 = this.j[iArr[i3]];
                if (trackGroupInfo2.c == 1) {
                    int t = t(i3, iArr);
                    if (t == -1) {
                        ar6VarArr[i3] = new u22();
                    } else {
                        ar6VarArr[i3] = ((ko0) ar6VarArr[t]).D(j, trackGroupInfo2.b);
                    }
                }
            }
        }
    }

    public void D(mb1 mb1Var, int i) {
        k52[] k52VarArr;
        this.s = mb1Var;
        this.t = i;
        this.l.p(mb1Var);
        ko0[] ko0VarArr = this.p;
        if (ko0VarArr != null) {
            for (ko0 ko0Var : ko0VarArr) {
                ((a) ko0Var.p()).f(mb1Var, i);
            }
            this.f205o.e(this);
        }
        this.u = mb1Var.c(i).d;
        for (k52 k52Var : this.q) {
            Iterator it2 = this.u.iterator();
            while (true) {
                if (it2.hasNext()) {
                    u52 u52Var = (u52) it2.next();
                    if (u52Var.a().equals(k52Var.a())) {
                        boolean z = true;
                        k52Var.d(u52Var, (mb1Var.d && i == mb1Var.d() - 1) ? false : false);
                    }
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.f
    public long a(long j, i17 i17Var) {
        ko0[] ko0VarArr;
        for (ko0 ko0Var : this.p) {
            if (ko0Var.a == 2) {
                return ko0Var.a(j, i17Var);
            }
        }
        return j;
    }

    @Override // o.ko0.b
    public synchronized void b(ko0 ko0Var) {
        d.c cVar = (d.c) this.m.remove(ko0Var);
        if (cVar != null) {
            cVar.l();
        }
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public boolean continueLoading(long j) {
        return this.r.continueLoading(j);
    }

    @Override // com.google.android.exoplayer2.source.f
    public List d(List list) {
        List list2 = this.s.c(this.t).c;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            com.google.android.exoplayer2.trackselection.c cVar = (com.google.android.exoplayer2.trackselection.c) it2.next();
            TrackGroupInfo trackGroupInfo = this.j[this.i.b(cVar.getTrackGroup())];
            if (trackGroupInfo.c == 0) {
                int[] iArr = trackGroupInfo.a;
                int length = cVar.length();
                int[] iArr2 = new int[length];
                for (int i = 0; i < cVar.length(); i++) {
                    iArr2[i] = cVar.getIndexInTrackGroup(i);
                }
                Arrays.sort(iArr2);
                int size = ((zc) list2.get(iArr[0])).c.size();
                int i2 = 0;
                int i3 = 0;
                for (int i4 = 0; i4 < length; i4++) {
                    int i5 = iArr2[i4];
                    while (true) {
                        int i6 = i3 + size;
                        if (i5 >= i6) {
                            i2++;
                            size = ((zc) list2.get(iArr[i2])).c.size();
                            i3 = i6;
                        }
                    }
                    arrayList.add(new StreamKey(this.t, iArr[i2], i5 - i3));
                }
            }
        }
        return arrayList;
    }

    @Override // com.google.android.exoplayer2.source.f
    public void discardBuffer(long j, boolean z) {
        for (ko0 ko0Var : this.p) {
            ko0Var.discardBuffer(j, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.f
    public void f(f.a aVar, long j) {
        this.f205o = aVar;
        aVar.i(this);
    }

    @Override // com.google.android.exoplayer2.source.f
    public long g(com.google.android.exoplayer2.trackselection.c[] cVarArr, boolean[] zArr, ar6[] ar6VarArr, boolean[] zArr2, long j) {
        int[] u = u(cVarArr);
        A(cVarArr, zArr, ar6VarArr);
        B(cVarArr, ar6VarArr, u);
        C(cVarArr, ar6VarArr, zArr2, j, u);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (ar6 ar6Var : ar6VarArr) {
            if (ar6Var instanceof ko0) {
                arrayList.add((ko0) ar6Var);
            } else if (ar6Var instanceof k52) {
                arrayList2.add((k52) ar6Var);
            }
        }
        ko0[] x = x(arrayList.size());
        this.p = x;
        arrayList.toArray(x);
        k52[] k52VarArr = new k52[arrayList2.size()];
        this.q = k52VarArr;
        arrayList2.toArray(k52VarArr);
        this.r = this.k.a(this.p);
        return j;
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public long getBufferedPositionUs() {
        return this.r.getBufferedPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public long getNextLoadPositionUs() {
        return this.r.getNextLoadPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.f
    public TrackGroupArray getTrackGroups() {
        return this.i;
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public boolean isLoading() {
        return this.r.isLoading();
    }

    public final ko0 m(TrackGroupInfo trackGroupInfo, com.google.android.exoplayer2.trackselection.c cVar, long j) {
        boolean z;
        TrackGroup trackGroup;
        int i;
        boolean z2;
        TrackGroup trackGroup2;
        int i2;
        int i3 = trackGroupInfo.f;
        if (i3 != -1) {
            z = true;
        } else {
            z = false;
        }
        d.c cVar2 = null;
        if (z) {
            trackGroup = this.i.a(i3);
            i = 1;
        } else {
            trackGroup = null;
            i = 0;
        }
        int i4 = trackGroupInfo.g;
        if (i4 != -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            trackGroup2 = this.i.a(i4);
            i += trackGroup2.a;
        } else {
            trackGroup2 = null;
        }
        Format[] formatArr = new Format[i];
        int[] iArr = new int[i];
        if (z) {
            formatArr[0] = trackGroup.a(0);
            iArr[0] = 4;
            i2 = 1;
        } else {
            i2 = 0;
        }
        ArrayList arrayList = new ArrayList();
        if (z2) {
            for (int i5 = 0; i5 < trackGroup2.a; i5++) {
                Format a = trackGroup2.a(i5);
                formatArr[i2] = a;
                iArr[i2] = 3;
                arrayList.add(a);
                i2++;
            }
        }
        if (this.s.d && z) {
            cVar2 = this.l.k();
        }
        d.c cVar3 = cVar2;
        ko0 ko0Var = new ko0(trackGroupInfo.b, iArr, formatArr, this.b.a(this.g, this.s, this.t, trackGroupInfo.a, cVar, trackGroupInfo.b, this.f, z, arrayList, cVar3, this.c), this, this.h, j, this.d, this.e, this.n);
        synchronized (this) {
            this.m.put(ko0Var, cVar3);
        }
        return ko0Var;
    }

    @Override // com.google.android.exoplayer2.source.f
    public void maybeThrowPrepareError() {
        this.g.maybeThrowError();
    }

    @Override // com.google.android.exoplayer2.source.f
    public long readDiscontinuity() {
        if (!this.v) {
            this.n.L();
            this.v = true;
            return C.TIME_UNSET;
        }
        return C.TIME_UNSET;
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public void reevaluateBuffer(long j) {
        this.r.reevaluateBuffer(j);
    }

    @Override // com.google.android.exoplayer2.source.f
    public long seekToUs(long j) {
        for (ko0 ko0Var : this.p) {
            ko0Var.C(j);
        }
        for (k52 k52Var : this.q) {
            k52Var.b(j);
        }
        return j;
    }

    public final int t(int i, int[] iArr) {
        int i2 = iArr[i];
        if (i2 == -1) {
            return -1;
        }
        int i3 = this.j[i2].e;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            int i5 = iArr[i4];
            if (i5 == i3 && this.j[i5].c == 0) {
                return i4;
            }
        }
        return -1;
    }

    public final int[] u(com.google.android.exoplayer2.trackselection.c[] cVarArr) {
        int[] iArr = new int[cVarArr.length];
        for (int i = 0; i < cVarArr.length; i++) {
            com.google.android.exoplayer2.trackselection.c cVar = cVarArr[i];
            if (cVar != null) {
                iArr[i] = this.i.b(cVar.getTrackGroup());
            } else {
                iArr[i] = -1;
            }
        }
        return iArr;
    }

    @Override // com.google.android.exoplayer2.source.n.a
    /* renamed from: y */
    public void e(ko0 ko0Var) {
        this.f205o.e(this);
    }

    public void z() {
        this.l.n();
        for (ko0 ko0Var : this.p) {
            ko0Var.B(this);
        }
        this.f205o = null;
        this.n.J();
    }
}
