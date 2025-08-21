package com.google.ads.interactivemedia.v3.internal;

import android.util.Pair;
import android.util.SparseIntArray;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class nx implements ll, mv<nl<no>>, nn<no> {
    final int a;
    private final nw b;
    private final tz c;
    private final ti d;
    private final long e;
    private final ts f;
    private final sf g;
    private final mz h;
    private final ny[] i;
    private final lh j;
    private final op k;
    private final lr m;
    private lm n;
    private mu q;
    private tc r;
    private int s;
    private List<yu> t;
    private boolean u;

    /* renamed from: o  reason: collision with root package name */
    private nl<no>[] f163o = new nl[0];
    private oo[] p = new oo[0];
    private final IdentityHashMap<nl<no>, os> l = new IdentityHashMap<>();

    public nx(int i, tc tcVar, int i2, nw nwVar, tz tzVar, ti tiVar, lr lrVar, long j, ts tsVar, sf sfVar, lh lhVar, or orVar) {
        int i3;
        int i4;
        List<rr> list;
        int i5;
        int i6;
        int i7;
        ou ouVar;
        int i8;
        boolean z = true;
        this.a = i;
        this.r = tcVar;
        this.s = i2;
        this.b = nwVar;
        this.c = tzVar;
        this.d = tiVar;
        this.m = lrVar;
        this.e = j;
        this.f = tsVar;
        this.g = sfVar;
        this.j = lhVar;
        this.k = new op(tcVar, orVar, sfVar);
        this.q = lhVar.a(this.f163o);
        ov a = tcVar.a(i2);
        List<yu> list2 = a.d;
        this.t = list2;
        List<rr> list3 = a.c;
        int size = list3.size();
        SparseIntArray sparseIntArray = new SparseIntArray(size);
        for (int i9 = 0; i9 < size; i9++) {
            sparseIntArray.put(list3.get(i9).a, i9);
        }
        int[][] iArr = new int[size];
        boolean[] zArr = new boolean[size];
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            if (!zArr[i10]) {
                zArr[i10] = z;
                List<ou> list4 = list3.get(i10).e;
                int i12 = 0;
                while (true) {
                    if (i12 < list4.size()) {
                        ouVar = list4.get(i12);
                        if ("urn:mpeg:dash:adaptation-set-switching:2016".equals(ouVar.a)) {
                            break;
                        }
                        i12 += z ? 1 : 0;
                    } else {
                        ouVar = null;
                        break;
                    }
                }
                if (ouVar == null) {
                    iArr[i11] = new int[]{i10};
                    i11++;
                } else {
                    String[] a2 = vf.a(ouVar.b, RequestTimeModel.DELIMITER);
                    int length = a2.length + (z ? 1 : 0);
                    int[] iArr2 = new int[length];
                    iArr2[0] = i10;
                    int i13 = 0;
                    int i14 = 1;
                    while (i13 < a2.length) {
                        String[] strArr = a2;
                        int i15 = sparseIntArray.get(Integer.parseInt(a2[i13]), -1);
                        if (i15 != -1) {
                            i8 = 1;
                            zArr[i15] = true;
                            iArr2[i14] = i15;
                            i14++;
                        } else {
                            i8 = 1;
                        }
                        i13 += i8;
                        a2 = strArr;
                    }
                    i7 = 1;
                    iArr[i11] = i14 < length ? Arrays.copyOf(iArr2, i14) : iArr2;
                    i11++;
                    i10 += i7;
                    z = true;
                }
            }
            i7 = 1;
            i10 += i7;
            z = true;
        }
        iArr = i11 < size ? (int[][]) Arrays.copyOf(iArr, i11) : iArr;
        int length2 = iArr.length;
        boolean[] zArr2 = new boolean[length2];
        boolean[] zArr3 = new boolean[length2];
        int i16 = 0;
        int i17 = 0;
        while (i16 < length2) {
            int[] iArr3 = iArr[i16];
            int length3 = iArr3.length;
            int i18 = 0;
            while (true) {
                if (i18 >= length3) {
                    break;
                }
                List<oy> list5 = list3.get(iArr3[i18]).c;
                for (int i19 = 0; i19 < list5.size(); i19++) {
                    if (!list5.get(i19).d.isEmpty()) {
                        zArr2[i16] = true;
                        i17++;
                        break;
                    }
                }
                i18++;
            }
            int[] iArr4 = iArr[i16];
            int length4 = iArr4.length;
            int i20 = 0;
            while (true) {
                if (i20 < length4) {
                    List<ou> list6 = list3.get(iArr4[i20]).d;
                    for (int i21 = 0; i21 < list6.size(); i21++) {
                        if ("urn:scte:dash:cc:cea-608:2015".equals(list6.get(i21).a)) {
                            i6 = 1;
                            zArr3[i16] = true;
                            i17++;
                            break;
                        }
                    }
                    i20++;
                } else {
                    i6 = 1;
                    break;
                }
            }
            i16 += i6;
        }
        int size2 = i17 + length2 + list2.size();
        mx[] mxVarArr = new mx[size2];
        ny[] nyVarArr = new ny[size2];
        int i22 = 0;
        int i23 = 0;
        while (i23 < length2) {
            int[] iArr5 = iArr[i23];
            ArrayList arrayList = new ArrayList();
            int length5 = iArr5.length;
            int i24 = 0;
            while (i24 < length5) {
                arrayList.addAll(list3.get(iArr5[i24]).c);
                i24++;
                length2 = length2;
            }
            int i25 = length2;
            int size3 = arrayList.size();
            bs[] bsVarArr = new bs[size3];
            int i26 = 0;
            while (i26 < size3) {
                bsVarArr[i26] = ((oy) arrayList.get(i26)).a;
                i26++;
                iArr = iArr;
            }
            int[][] iArr6 = iArr;
            rr rrVar = list3.get(iArr5[0]);
            int i27 = i22 + 1;
            if (zArr2[i23]) {
                i3 = i22 + 2;
            } else {
                i3 = i27;
                i27 = -1;
            }
            if (zArr3[i23]) {
                i4 = i3 + 1;
            } else {
                i4 = i3;
                i3 = -1;
            }
            mxVarArr[i22] = new mx(bsVarArr);
            nyVarArr[i22] = ny.a(rrVar.b, iArr5, i22, i27, i3);
            if (i27 != -1) {
                int i28 = rrVar.a;
                list = list3;
                StringBuilder sb = new StringBuilder(16);
                sb.append(i28);
                sb.append(":emsg");
                mxVarArr[i27] = new mx(bs.a(sb.toString(), MimeTypes.APPLICATION_EMSG, (String) null, -1, (fa) null));
                nyVarArr[i27] = ny.a(iArr5, i22);
            } else {
                list = list3;
            }
            if (i3 != -1) {
                int i29 = rrVar.a;
                StringBuilder sb2 = new StringBuilder(18);
                sb2.append(i29);
                sb2.append(":cea608");
                i5 = 1;
                mxVarArr[i3] = new mx(bs.a(sb2.toString(), MimeTypes.APPLICATION_CEA608, 0, null));
                nyVarArr[i3] = ny.b(iArr5, i22);
            } else {
                i5 = 1;
            }
            i23 += i5;
            length2 = i25;
            iArr = iArr6;
            list3 = list;
            i22 = i4;
        }
        int i30 = 0;
        while (i30 < list2.size()) {
            mxVarArr[i22] = new mx(bs.a(list2.get(i30).a(), MimeTypes.APPLICATION_EMSG, (String) null, -1, (fa) null));
            nyVarArr[i22] = ny.a(i30);
            i30++;
            i22++;
        }
        Pair create = Pair.create(new mz(mxVarArr), nyVarArr);
        this.h = (mz) create.first;
        this.i = (ny[]) create.second;
        lrVar.a();
    }

    public final void a(tc tcVar, int i) {
        oo[] ooVarArr;
        this.r = tcVar;
        this.s = i;
        this.k.a(tcVar);
        nl<no>[] nlVarArr = this.f163o;
        if (nlVarArr != null) {
            for (nl<no> nlVar : nlVarArr) {
                nlVar.a().a(tcVar, i);
            }
            this.n.a((lm) this);
        }
        this.t = tcVar.a(i).d;
        for (oo ooVar : this.p) {
            Iterator<yu> it2 = this.t.iterator();
            while (true) {
                if (it2.hasNext()) {
                    yu next = it2.next();
                    if (next.a().equals(ooVar.a())) {
                        boolean z = true;
                        ooVar.a(next, (tcVar.d && i == tcVar.a() - 1) ? false : false);
                    }
                }
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public final void a_() throws IOException {
        this.f.a();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public final mz b() {
        return this.h;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll, com.google.ads.interactivemedia.v3.internal.mu
    public final boolean c(long j) {
        return this.q.c(j);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll, com.google.ads.interactivemedia.v3.internal.mu
    public final long d() {
        return this.q.d();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll, com.google.ads.interactivemedia.v3.internal.mu
    public final long e() {
        return this.q.e();
    }

    public final void f() {
        this.k.b();
        for (nl<no> nlVar : this.f163o) {
            nlVar.a(this);
        }
        this.n = null;
        this.m.b();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public final long b(long j) {
        for (nl<no> nlVar : this.f163o) {
            nlVar.b(j);
        }
        for (oo ooVar : this.p) {
            ooVar.b(j);
        }
        return j;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public final long c() {
        if (this.u) {
            return C.TIME_UNSET;
        }
        this.m.c();
        this.u = true;
        return C.TIME_UNSET;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.nn
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final synchronized void a2(nl<no> nlVar) {
        os remove = this.l.remove(nlVar);
        if (remove != null) {
            remove.a();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public final void a(lm lmVar, long j) {
        this.n = lmVar;
        lmVar.a((ll) this);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public final long a(rt[] rtVarArr, boolean[] zArr, mt[] mtVarArr, boolean[] zArr2, long j) {
        rt rtVar;
        int[] iArr = new int[rtVarArr.length];
        for (int i = 0; i < rtVarArr.length; i++) {
            rt rtVar2 = rtVarArr[i];
            if (rtVar2 != null) {
                iArr[i] = this.h.a(rtVar2.f());
            } else {
                iArr[i] = -1;
            }
        }
        for (int i2 = 0; i2 < rtVarArr.length; i2++) {
            if (rtVarArr[i2] == null || !zArr[i2]) {
                mt mtVar = mtVarArr[i2];
                if (mtVar instanceof nl) {
                    ((nl) mtVar).a(this);
                } else if (mtVar instanceof nm) {
                    ((nm) mtVar).a();
                }
                mtVarArr[i2] = null;
            }
        }
        int i3 = 0;
        while (true) {
            boolean z = true;
            if (i3 >= rtVarArr.length) {
                break;
            }
            mt mtVar2 = mtVarArr[i3];
            if ((mtVar2 instanceof li) || (mtVar2 instanceof nm)) {
                int a = a(i3, iArr);
                if (a == -1) {
                    z = mtVarArr[i3] instanceof li;
                } else {
                    mt mtVar3 = mtVarArr[i3];
                    if (!(mtVar3 instanceof nm) || ((nm) mtVar3).a != mtVarArr[a]) {
                        z = false;
                    }
                }
                if (!z) {
                    mt mtVar4 = mtVarArr[i3];
                    if (mtVar4 instanceof nm) {
                        ((nm) mtVar4).a();
                    }
                    mtVarArr[i3] = null;
                }
            }
            i3++;
        }
        for (int i4 = 0; i4 < rtVarArr.length; i4++) {
            if (mtVarArr[i4] == null && (rtVar = rtVarArr[i4]) != null) {
                zArr2[i4] = true;
                ny nyVar = this.i[iArr[i4]];
                int i5 = nyVar.c;
                if (i5 == 0) {
                    mtVarArr[i4] = a(nyVar, rtVar, j);
                } else if (i5 == 2) {
                    mtVarArr[i4] = new oo(this.t.get(nyVar.d), rtVarArr[i4].f().a(0), this.r.d);
                }
            }
        }
        for (int i6 = 0; i6 < rtVarArr.length; i6++) {
            if (mtVarArr[i6] == null && rtVarArr[i6] != null) {
                ny nyVar2 = this.i[iArr[i6]];
                if (nyVar2.c == 1) {
                    int a2 = a(i6, iArr);
                    if (a2 == -1) {
                        mtVarArr[i6] = new li();
                    } else {
                        mtVarArr[i6] = ((nl) mtVarArr[a2]).a(j, nyVar2.b);
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (mt mtVar5 : mtVarArr) {
            if (mtVar5 instanceof nl) {
                arrayList.add((nl) mtVar5);
            } else if (mtVar5 instanceof oo) {
                arrayList2.add((oo) mtVar5);
            }
        }
        nl<no>[] nlVarArr = new nl[arrayList.size()];
        this.f163o = nlVarArr;
        arrayList.toArray(nlVarArr);
        oo[] ooVarArr = new oo[arrayList2.size()];
        this.p = ooVarArr;
        arrayList2.toArray(ooVarArr);
        this.q = this.j.a(this.f163o);
        return j;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public final void a(long j, boolean z) {
        for (nl<no> nlVar : this.f163o) {
            nlVar.a(j, z);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll, com.google.ads.interactivemedia.v3.internal.mu
    public final void a(long j) {
        this.q.a(j);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public final long a(long j, cm cmVar) {
        nl<no>[] nlVarArr;
        for (nl<no> nlVar : this.f163o) {
            if (nlVar.a == 2) {
                return nlVar.a(j, cmVar);
            }
        }
        return j;
    }

    private final int a(int i, int[] iArr) {
        int i2 = iArr[i];
        if (i2 == -1) {
            return -1;
        }
        int i3 = this.i[i2].e;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            int i5 = iArr[i4];
            if (i5 == i3 && this.i[i5].c == 0) {
                return i4;
            }
        }
        return -1;
    }

    private final nl<no> a(ny nyVar, rt rtVar, long j) {
        int i;
        bs[] bsVarArr;
        int[] iArr = new int[2];
        bs[] bsVarArr2 = new bs[2];
        int i2 = nyVar.f;
        boolean z = i2 != -1;
        if (z) {
            bsVarArr2[0] = this.h.a(i2).a(0);
            iArr[0] = 4;
            i = 1;
        } else {
            i = 0;
        }
        int i3 = nyVar.g;
        boolean z2 = i3 != -1;
        if (z2) {
            bsVarArr2[i] = this.h.a(i3).a(0);
            iArr[i] = 3;
            i++;
        }
        if (i < 2) {
            iArr = Arrays.copyOf(iArr, i);
            bsVarArr = (bs[]) Arrays.copyOf(bsVarArr2, i);
        } else {
            bsVarArr = bsVarArr2;
        }
        int[] iArr2 = iArr;
        os a = (this.r.d && z) ? this.k.a() : null;
        nl<no> nlVar = new nl<>(nyVar.b, iArr2, bsVarArr, this.b.a(this.f, this.r, this.s, nyVar.a, rtVar, nyVar.b, this.e, z, z2, a, this.c), this, this.g, j, this.d, this.m);
        synchronized (this) {
            this.l.put(nlVar, a);
        }
        return nlVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mv
    public final /* synthetic */ void a(nl<no> nlVar) {
        this.n.a((lm) this);
    }
}
