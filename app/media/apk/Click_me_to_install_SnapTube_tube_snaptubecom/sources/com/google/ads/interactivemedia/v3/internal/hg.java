package com.google.ads.interactivemedia.v3.internal;

import android.util.Log;
import android.util.SparseArray;
import com.google.ads.interactivemedia.v3.internal.fa;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
/* loaded from: classes2.dex */
public final class hg implements fq {
    private static final int a = vf.h("seig");
    private static final byte[] b = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    private static final bs c = bs.a(null, MimeTypes.APPLICATION_EMSG, Long.MAX_VALUE);
    private long A;
    private hi B;
    private int C;
    private int D;
    private int E;
    private boolean F;
    private fs G;
    private gc[] H;
    private gc[] I;
    private boolean J;
    private final int d;
    private final hr e;
    private final List<bs> f;
    private final fa g;
    private final SparseArray<hi> h;
    private final ut i;
    private final ut j;
    private final ut k;
    private final ve l;
    private final ut m;
    private final byte[] n;

    /* renamed from: o  reason: collision with root package name */
    private final ArrayDeque<gv> f145o;
    private final ArrayDeque<hh> p;
    private final gc q;
    private int r;
    private int s;
    private long t;
    private int u;
    private ut v;
    private long w;
    private int x;
    private long y;
    private long z;

    public hg() {
        this(0);
    }

    private final void b() {
        int i;
        if (this.H == null) {
            gc[] gcVarArr = new gc[2];
            this.H = gcVarArr;
            gc gcVar = this.q;
            if (gcVar != null) {
                gcVarArr[0] = gcVar;
                i = 1;
            } else {
                i = 0;
            }
            if ((this.d & 4) != 0) {
                gcVarArr[i] = this.G.a(this.h.size(), 4);
                i++;
            }
            gc[] gcVarArr2 = (gc[]) Arrays.copyOf(this.H, i);
            this.H = gcVarArr2;
            for (gc gcVar2 : gcVarArr2) {
                gcVar2.a(c);
            }
        }
        if (this.I == null) {
            this.I = new gc[this.f.size()];
            for (int i2 = 0; i2 < this.I.length; i2++) {
                gc a2 = this.G.a(this.h.size() + 1 + i2, 3);
                a2.a(this.f.get(i2));
                this.I[i2] = a2;
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final boolean a(fr frVar) throws IOException, InterruptedException {
        return hq.a(frVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void c() {
    }

    private hg(int i) {
        this(0, null);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void a(fs fsVar) {
        this.G = fsVar;
        hr hrVar = this.e;
        if (hrVar != null) {
            hi hiVar = new hi(fsVar.a(0, hrVar.b));
            hiVar.a(this.e, new hd(0, 0, 0, 0));
            this.h.put(0, hiVar);
            b();
            this.G.a();
        }
    }

    private hg(int i, ve veVar) {
        this(i, null, null, null);
    }

    private hg(int i, ve veVar, hr hrVar, fa faVar) {
        this(i, veVar, null, null, Collections.emptyList());
    }

    public hg(int i, ve veVar, hr hrVar, fa faVar, List<bs> list) {
        this(i, veVar, hrVar, faVar, list, null);
    }

    public hg(int i, ve veVar, hr hrVar, fa faVar, List<bs> list, gc gcVar) {
        this.d = i | (hrVar != null ? 8 : 0);
        this.l = veVar;
        this.e = hrVar;
        this.g = faVar;
        this.f = Collections.unmodifiableList(list);
        this.q = gcVar;
        this.m = new ut(16);
        this.i = new ut(up.a);
        this.j = new ut(5);
        this.k = new ut();
        this.n = new byte[16];
        this.f145o = new ArrayDeque<>();
        this.p = new ArrayDeque<>();
        this.h = new SparseArray<>();
        this.z = C.TIME_UNSET;
        this.y = C.TIME_UNSET;
        this.A = C.TIME_UNSET;
        a();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void a(long j, long j2) {
        int size = this.h.size();
        for (int i = 0; i < size; i++) {
            this.h.valueAt(i).a();
        }
        this.p.clear();
        this.x = 0;
        this.y = j2;
        this.f145o.clear();
        a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x007c, code lost:
        r2 = r25.B;
        r3 = r2.b.h;
        r7 = r2.e;
        r3 = r3[r7];
        r25.C = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008a, code lost:
        if (r7 >= r2.h) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008c, code lost:
        r1.b(r3);
        com.google.ads.interactivemedia.v3.internal.hi.a(r25.B);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009a, code lost:
        if (r25.B.b() != false) goto L274;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009c, code lost:
        r25.B = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:?, code lost:
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009e, code lost:
        r25.r = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a0, code lost:
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a7, code lost:
        if (r2.c.g != 1) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a9, code lost:
        r25.C = r3 - 8;
        r1.b(8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00af, code lost:
        r2 = r25.B.c();
        r25.D = r2;
        r25.C += r2;
        r25.r = 4;
        r25.E = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c2, code lost:
        r2 = r25.B;
        r3 = r2.b;
        r5 = r2.c;
        r7 = r2.a;
        r2 = r2.e;
        r8 = r3.b(r2) * 1000;
        r10 = r25.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d6, code lost:
        if (r10 == null) goto L283;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d8, code lost:
        r8 = r10.c(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00dc, code lost:
        r10 = r5.j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00de, code lost:
        if (r10 == 0) goto L335;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e0, code lost:
        r12 = r25.j.a;
        r12[0] = 0;
        r12[1] = 0;
        r12[2] = 0;
        r13 = r10 + 1;
        r10 = 4 - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f5, code lost:
        if (r25.D >= r25.C) goto L312;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f7, code lost:
        r14 = r25.E;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00f9, code lost:
        if (r14 != 0) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00fb, code lost:
        r1.b(r12, r10, r13);
        r25.j.c(0);
        r14 = r25.j.l();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x010a, code lost:
        if (r14 <= 0) goto L309;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x010c, code lost:
        r25.E = r14 - 1;
        r25.i.c(0);
        r7.a(r25.i, 4);
        r7.a(r25.j, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0123, code lost:
        if (r25.I.length <= 0) goto L308;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x012f, code lost:
        if (com.google.ads.interactivemedia.v3.internal.up.a(r5.f.h, r12[4]) == false) goto L308;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0131, code lost:
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0133, code lost:
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0134, code lost:
        r25.F = r6;
        r25.D += 5;
        r25.C += r10;
        r6 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x014a, code lost:
        throw new com.google.ads.interactivemedia.v3.internal.ca("Invalid NAL length");
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x014d, code lost:
        if (r25.F == false) goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x014f, code lost:
        r25.k.a(r14);
        r1.b(r25.k.a, 0, r25.E);
        r7.a(r25.k, r25.E);
        r6 = r25.E;
        r14 = r25.k;
        r14 = com.google.ads.interactivemedia.v3.internal.up.a(r14.a, r14.c());
        r25.k.c(com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.VIDEO_H265.equals(r5.f.h) ? 1 : 0);
        r25.k.b(r14);
        com.google.ads.interactivemedia.v3.internal.rb.a(r8, r25.k, r25.I);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x018f, code lost:
        r6 = r7.a(r1, r14, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0194, code lost:
        r25.D += r6;
        r25.E -= r6;
        r6 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01a3, code lost:
        r4 = r25.D;
        r5 = r25.C;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01a7, code lost:
        if (r4 >= r5) goto L338;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01a9, code lost:
        r25.D += r7.a(r1, r5 - r4, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01b5, code lost:
        r1 = r3.k[r2];
        r2 = com.google.ads.interactivemedia.v3.internal.hi.b(r25.B);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01bf, code lost:
        if (r2 == null) goto L334;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01c1, code lost:
        r21 = r1 | true;
        r24 = r2.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01cb, code lost:
        r21 = r1;
        r24 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01cf, code lost:
        r7.a(r8, r21, r25.C, 0, r24);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01e2, code lost:
        if (r25.p.isEmpty() != false) goto L328;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01e4, code lost:
        r1 = r25.p.removeFirst();
        r25.x -= r1.b;
        r2 = r1.a + r8;
        r4 = r25.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01f8, code lost:
        if (r4 == null) goto L322;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01fa, code lost:
        r2 = r4.c(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01fe, code lost:
        r4 = r25.H;
        r5 = r4.length;
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0202, code lost:
        if (r6 >= r5) goto L327;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0204, code lost:
        r4[r6].a(r2, 1, r1.b, r25.x, null);
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0220, code lost:
        if (r25.B.b() != false) goto L332;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0222, code lost:
        r25.B = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0225, code lost:
        r25.r = 3;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1, types: [int] */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.google.ads.interactivemedia.v3.internal.gc] */
    @Override // com.google.ads.interactivemedia.v3.internal.fq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(com.google.ads.interactivemedia.v3.internal.fr r26, com.google.ads.interactivemedia.v3.internal.fx r27) throws java.io.IOException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 1498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.hg.a(com.google.ads.interactivemedia.v3.internal.fr, com.google.ads.interactivemedia.v3.internal.fx):int");
    }

    private final void a() {
        this.r = 0;
        this.u = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0622  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a(long r52) throws com.google.ads.interactivemedia.v3.internal.ca {
        /*
            Method dump skipped, instructions count: 1846
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.hg.a(long):void");
    }

    private static hd a(SparseArray<hd> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return (hd) qi.a(sparseArray.get(i));
    }

    private static void a(ut utVar, int i, ht htVar) throws ca {
        utVar.c(i + 8);
        int b2 = gu.b(utVar.l());
        if ((b2 & 1) == 0) {
            boolean z = (b2 & 2) != 0;
            int p = utVar.p();
            if (p == htVar.e) {
                Arrays.fill(htVar.m, 0, p, z);
                htVar.a(utVar.b());
                utVar.a(htVar.p.a, 0, htVar.f148o);
                htVar.p.c(0);
                htVar.q = false;
                return;
            }
            int i2 = htVar.e;
            StringBuilder sb = new StringBuilder(41);
            sb.append("Length mismatch: ");
            sb.append(p);
            sb.append(", ");
            sb.append(i2);
            throw new ca(sb.toString());
        }
        throw new ca("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    private static fa a(List<gw> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            gw gwVar = list.get(i);
            if (gwVar.bd == gu.af) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = gwVar.be.a;
                UUID a2 = ho.a(bArr);
                if (a2 == null) {
                    Log.w("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new fa.a(a2, MimeTypes.VIDEO_MP4, bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new fa(arrayList);
    }
}
