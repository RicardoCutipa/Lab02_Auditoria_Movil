package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
/* loaded from: classes2.dex */
public class qe implements ll, mv<qa>, qx {
    private final pt a;
    private final qv b;
    private final ps c;
    private final tz d;
    private final ti e;
    private final lr f;
    private final sf g;
    private final lh j;
    private final boolean k;
    private lm l;
    private int m;
    private mz n;
    private mu q;
    private boolean r;
    private final IdentityHashMap<mt, Integer> h = new IdentityHashMap<>();
    private final qg i = new qg();

    /* renamed from: o  reason: collision with root package name */
    private qa[] f168o = new qa[0];
    private qa[] p = new qa[0];

    public qe(pt ptVar, qv qvVar, ps psVar, tz tzVar, ti tiVar, lr lrVar, sf sfVar, lh lhVar, boolean z) {
        this.a = ptVar;
        this.b = qvVar;
        this.c = psVar;
        this.d = tzVar;
        this.e = tiVar;
        this.f = lrVar;
        this.g = sfVar;
        this.j = lhVar;
        this.k = z;
        this.q = lhVar.a(new mu[0]);
        lrVar.a();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public long a(long j, cm cmVar) {
        return j;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public void a_() throws IOException {
        for (qa qaVar : this.f168o) {
            qaVar.c();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public mz b() {
        return this.n;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll, com.google.ads.interactivemedia.v3.internal.mu
    public boolean c(long j) {
        if (this.n == null) {
            for (qa qaVar : this.f168o) {
                qaVar.b();
            }
            return false;
        }
        return this.q.c(j);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll, com.google.ads.interactivemedia.v3.internal.mu
    public long d() {
        return this.q.d();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll, com.google.ads.interactivemedia.v3.internal.mu
    public long e() {
        return this.q.e();
    }

    public void f() {
        qa[] qaVarArr;
        int i = this.m - 1;
        this.m = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (qa qaVar : this.f168o) {
            i2 += qaVar.f().b;
        }
        mx[] mxVarArr = new mx[i2];
        int i3 = 0;
        for (qa qaVar2 : this.f168o) {
            int i4 = qaVar2.f().b;
            int i5 = 0;
            while (i5 < i4) {
                mxVarArr[i3] = qaVar2.f().a(i5);
                i5++;
                i3++;
            }
        }
        this.n = new mz(mxVarArr);
        this.l.a((ll) this);
    }

    public void g() {
        this.b.b(this);
        for (qa qaVar : this.f168o) {
            qaVar.h();
        }
        this.l = null;
        this.f.b();
    }

    public void h() {
        this.l.a((lm) this);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.qx
    public void i() {
        this.l.a((lm) this);
    }

    private void d(long j) {
        qn b = this.b.b();
        boolean z = !b.b.isEmpty();
        List<qo> list = b.c;
        List<qo> list2 = b.d;
        this.m = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (z) {
            a(b, j, arrayList, arrayList2);
        }
        a(j, list, arrayList, arrayList2);
        for (int i = 0; i < list2.size(); i++) {
            qo qoVar = list2.get(i);
            qa a = a(3, new qo[]{qoVar}, (bs) null, Collections.emptyList(), j);
            arrayList2.add(new int[]{i});
            arrayList.add(a);
            a.a(new mz(new mx(qoVar.b)), 0, mz.a);
        }
        this.f168o = (qa[]) arrayList.toArray(new qa[0]);
        arrayList2.toArray(new int[0]);
        qa[] qaVarArr = this.f168o;
        this.m = qaVarArr.length;
        qaVarArr[0].a(true);
        for (qa qaVar : this.f168o) {
            qaVar.b();
        }
        this.p = this.f168o;
    }

    public void a(qo qoVar) {
        this.b.c(qoVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public long b(long j) {
        qa[] qaVarArr = this.p;
        if (qaVarArr.length > 0) {
            boolean b = qaVarArr[0].b(j, false);
            int i = 1;
            while (true) {
                qa[] qaVarArr2 = this.p;
                if (i >= qaVarArr2.length) {
                    break;
                }
                qaVarArr2[i].b(j, b);
                i++;
            }
            if (b) {
                this.i.a();
            }
        }
        return j;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public void a(lm lmVar, long j) {
        this.l = lmVar;
        this.b.a(this);
        d(j);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public long c() {
        if (this.r) {
            return C.TIME_UNSET;
        }
        this.f.c();
        this.r = true;
        return C.TIME_UNSET;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public long a(rt[] rtVarArr, boolean[] zArr, mt[] mtVarArr, boolean[] zArr2, long j) {
        mt[] mtVarArr2 = mtVarArr;
        int[] iArr = new int[rtVarArr.length];
        int[] iArr2 = new int[rtVarArr.length];
        for (int i = 0; i < rtVarArr.length; i++) {
            mt mtVar = mtVarArr2[i];
            iArr[i] = mtVar == null ? -1 : this.h.get(mtVar).intValue();
            iArr2[i] = -1;
            rt rtVar = rtVarArr[i];
            if (rtVar != null) {
                mx f = rtVar.f();
                int i2 = 0;
                while (true) {
                    qa[] qaVarArr = this.f168o;
                    if (i2 >= qaVarArr.length) {
                        break;
                    } else if (qaVarArr[i2].f().a(f) != -1) {
                        iArr2[i] = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        this.h.clear();
        int length = rtVarArr.length;
        mt[] mtVarArr3 = new mt[length];
        mt[] mtVarArr4 = new mt[rtVarArr.length];
        rt[] rtVarArr2 = new rt[rtVarArr.length];
        qa[] qaVarArr2 = new qa[this.f168o.length];
        int i3 = 0;
        int i4 = 0;
        boolean z = false;
        while (i4 < this.f168o.length) {
            for (int i5 = 0; i5 < rtVarArr.length; i5++) {
                rt rtVar2 = null;
                mtVarArr4[i5] = iArr[i5] == i4 ? mtVarArr2[i5] : null;
                if (iArr2[i5] == i4) {
                    rtVar2 = rtVarArr[i5];
                }
                rtVarArr2[i5] = rtVar2;
            }
            qa qaVar = this.f168o[i4];
            int i6 = i3;
            int i7 = length;
            int i8 = i4;
            rt[] rtVarArr3 = rtVarArr2;
            qa[] qaVarArr3 = qaVarArr2;
            boolean a = qaVar.a(rtVarArr2, zArr, mtVarArr4, zArr2, j, z);
            int i9 = 0;
            boolean z2 = false;
            while (true) {
                if (i9 >= rtVarArr.length) {
                    break;
                }
                if (iArr2[i9] == i8) {
                    qi.c(mtVarArr4[i9] != null);
                    mtVarArr3[i9] = mtVarArr4[i9];
                    this.h.put(mtVarArr4[i9], Integer.valueOf(i8));
                    z2 = true;
                } else if (iArr[i9] == i8) {
                    qi.c(mtVarArr4[i9] == null);
                }
                i9++;
            }
            if (z2) {
                qaVarArr3[i6] = qaVar;
                i3 = i6 + 1;
                if (i6 == 0) {
                    qaVar.a(true);
                    if (!a) {
                        qa[] qaVarArr4 = this.p;
                        if (qaVarArr4.length != 0) {
                            if (qaVar == qaVarArr4[0]) {
                            }
                            this.i.a();
                            z = true;
                        }
                    }
                    this.i.a();
                    z = true;
                } else {
                    qaVar.a(false);
                }
            } else {
                i3 = i6;
            }
            i4 = i8 + 1;
            mtVarArr2 = mtVarArr;
            qaVarArr2 = qaVarArr3;
            length = i7;
            rtVarArr2 = rtVarArr3;
        }
        System.arraycopy(mtVarArr3, 0, mtVarArr2, 0, length);
        qa[] qaVarArr5 = (qa[]) Arrays.copyOf(qaVarArr2, i3);
        this.p = qaVarArr5;
        this.q = this.j.a(qaVarArr5);
        return j;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public void a(long j, boolean z) {
        for (qa qaVar : this.p) {
            qaVar.a(j, z);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll, com.google.ads.interactivemedia.v3.internal.mu
    public void a(long j) {
        this.q.a(j);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.qx
    public boolean a(qo qoVar, long j) {
        boolean z = true;
        for (qa qaVar : this.f168o) {
            z &= qaVar.a(qoVar, j);
        }
        this.l.a((lm) this);
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(com.google.ads.interactivemedia.v3.internal.qn r19, long r20, java.util.List<com.google.ads.interactivemedia.v3.internal.qa> r22, java.util.List<int[]> r23) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.qe.a(com.google.ads.interactivemedia.v3.internal.qn, long, java.util.List, java.util.List):void");
    }

    private void a(long j, List<qo> list, List<qa> list2, List<int[]> list3) {
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        HashSet hashSet = new HashSet();
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i).c;
            if (hashSet.add(str)) {
                arrayList.clear();
                arrayList2.clear();
                boolean z = true;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (vf.a((Object) str, (Object) list.get(i2).c)) {
                        qo qoVar = list.get(i2);
                        arrayList2.add(Integer.valueOf(i2));
                        arrayList.add(qoVar);
                        z &= qoVar.b.e != null;
                    }
                }
                qa a = a(1, (qo[]) arrayList.toArray(new qo[0]), (bs) null, Collections.emptyList(), j);
                list3.add(vf.a((List<Integer>) arrayList2));
                list2.add(a);
                if (this.k && z) {
                    int size = arrayList.size();
                    bs[] bsVarArr = new bs[size];
                    for (int i3 = 0; i3 < size; i3++) {
                        bsVarArr[i3] = ((qo) arrayList.get(i3)).b;
                    }
                    a.a(new mz(new mx(bsVarArr)), 0, mz.a);
                }
            }
        }
    }

    private qa a(int i, qo[] qoVarArr, bs bsVar, List<bs> list, long j) {
        return new qa(i, this, new pm(this.a, this.b, qoVarArr, this.c, this.d, this.i, list), this.g, j, bsVar, this.e, this.f);
    }

    private static bs a(bs bsVar) {
        String a = vf.a(bsVar.e, 2);
        return bs.a(bsVar.a, bsVar.b, bsVar.g, un.f(a), a, bsVar.d, bsVar.m, bsVar.n, bsVar.f133o, (List<byte[]>) null, bsVar.c, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.google.ads.interactivemedia.v3.internal.bs a(com.google.ads.interactivemedia.v3.internal.bs r19, com.google.ads.interactivemedia.v3.internal.bs r20, boolean r21) {
        /*
            r0 = r19
            r1 = r20
            r2 = -1
            if (r1 == 0) goto L19
            java.lang.String r3 = r1.e
            int r4 = r1.s
            int r5 = r1.c
            java.lang.String r6 = r1.x
            java.lang.String r1 = r1.b
        L11:
            r8 = r1
            r11 = r3
            r13 = r4
            r16 = r5
            r18 = r6
            goto L34
        L19:
            java.lang.String r1 = r0.e
            r3 = 1
            java.lang.String r3 = com.google.ads.interactivemedia.v3.internal.vf.a(r1, r3)
            if (r21 == 0) goto L2b
            int r4 = r0.s
            int r5 = r0.c
            java.lang.String r6 = r0.x
            java.lang.String r1 = r0.b
            goto L11
        L2b:
            r5 = 0
            r6 = 0
            r11 = r3
            r8 = r6
            r18 = r8
            r13 = -1
            r16 = 0
        L34:
            java.lang.String r10 = com.google.ads.interactivemedia.v3.internal.un.f(r11)
            if (r21 == 0) goto L3e
            int r2 = r0.d
            r12 = r2
            goto L3f
        L3e:
            r12 = -1
        L3f:
            java.lang.String r7 = r0.a
            java.lang.String r9 = r0.g
            r15 = 0
            r17 = 0
            r14 = -1
            com.google.ads.interactivemedia.v3.internal.bs r0 = com.google.ads.interactivemedia.v3.internal.bs.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.qe.a(com.google.ads.interactivemedia.v3.internal.bs, com.google.ads.interactivemedia.v3.internal.bs, boolean):com.google.ads.interactivemedia.v3.internal.bs");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mv
    public /* synthetic */ void a(qa qaVar) {
        h();
    }
}
