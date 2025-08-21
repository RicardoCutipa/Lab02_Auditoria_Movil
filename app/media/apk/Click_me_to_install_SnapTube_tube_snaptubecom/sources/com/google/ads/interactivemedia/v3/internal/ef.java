package com.google.ads.interactivemedia.v3.internal;

import android.media.AudioTrack;
import android.os.ConditionVariable;
import android.util.Log;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
/* loaded from: classes2.dex */
public final class ef implements dt {
    public static boolean a = false;
    private static boolean b = false;
    private long A;
    private long B;
    private int C;
    private int D;
    private long E;
    private float F;
    private dj[] G;
    private ByteBuffer[] H;
    private ByteBuffer I;
    private ByteBuffer J;
    private byte[] K;
    private int L;
    private int M;
    private boolean N;
    private boolean O;
    private int P;
    private ec Q;
    private boolean R;
    private long S;
    private final de c;
    private final ei d;
    private final boolean e;
    private final ee f;
    private final es g;
    private final dj[] h;
    private final dj[] i;
    private final ConditionVariable j;
    private final ea k;
    private final ArrayDeque<ek> l;
    private dw m;
    private AudioTrack n;

    /* renamed from: o */
    private ej f136o;
    private ej p;
    private AudioTrack q;
    private dc r;
    private cc s;
    private cc t;
    private long u;
    private long v;
    private ByteBuffer w;
    private int x;
    private long y;
    private long z;

    public ef(de deVar, dj[] djVarArr) {
        this(deVar, djVarArr, false);
    }

    private final void k() {
        dj[] djVarArr = this.p.k;
        ArrayList arrayList = new ArrayList();
        for (dj djVar : djVarArr) {
            if (djVar.a()) {
                arrayList.add(djVar);
            } else {
                djVar.h();
            }
        }
        int size = arrayList.size();
        this.G = (dj[]) arrayList.toArray(new dj[size]);
        this.H = new ByteBuffer[size];
        l();
    }

    private final void l() {
        int i = 0;
        while (true) {
            dj[] djVarArr = this.G;
            if (i < djVarArr.length) {
                dj djVar = djVarArr[i];
                djVar.h();
                this.H[i] = djVar.f();
                i++;
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x003a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0034 -> B:36:0x0014). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean m() throws com.google.ads.interactivemedia.v3.internal.dx {
        /*
            r9 = this;
            int r0 = r9.M
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 != r3) goto L16
            com.google.ads.interactivemedia.v3.internal.ej r0 = r9.p
            boolean r0 = r0.i
            if (r0 == 0) goto Lf
            r0 = 0
            goto L12
        Lf:
            com.google.ads.interactivemedia.v3.internal.dj[] r0 = r9.G
            int r0 = r0.length
        L12:
            r9.M = r0
        L14:
            r0 = 1
            goto L17
        L16:
            r0 = 0
        L17:
            int r4 = r9.M
            com.google.ads.interactivemedia.v3.internal.dj[] r5 = r9.G
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L3a
            r4 = r5[r4]
            if (r0 == 0) goto L2a
            r4.e()
        L2a:
            r9.a(r7)
            boolean r0 = r4.g()
            if (r0 != 0) goto L34
            return r2
        L34:
            int r0 = r9.M
            int r0 = r0 + r1
            r9.M = r0
            goto L14
        L3a:
            java.nio.ByteBuffer r0 = r9.J
            if (r0 == 0) goto L46
            r9.b(r0, r7)
            java.nio.ByteBuffer r0 = r9.J
            if (r0 == 0) goto L46
            return r2
        L46:
            r9.M = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.ef.m():boolean");
    }

    private final void n() {
        if (o()) {
            if (vf.a >= 21) {
                this.q.setVolume(this.F);
                return;
            }
            AudioTrack audioTrack = this.q;
            float f = this.F;
            audioTrack.setStereoVolume(f, f);
        }
    }

    private final boolean o() {
        if (this.q != null) {
            return true;
        }
        return false;
    }

    public final long p() {
        ej ejVar = this.p;
        if (ejVar.a) {
            return this.y / ejVar.b;
        }
        return this.z;
    }

    public final long q() {
        ej ejVar = this.p;
        if (ejVar.a) {
            return this.A / ejVar.d;
        }
        return this.B;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dt
    public final void a(dw dwVar) {
        this.m = dwVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dt
    public final void b() {
        if (this.D == 1) {
            this.D = 2;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dt
    public final void c() throws dx {
        if (!this.N && o() && m()) {
            this.k.d(q());
            this.q.stop();
            this.x = 0;
            this.N = true;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dt
    public final boolean d() {
        if (o()) {
            return this.N && !e();
        }
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dt
    public final boolean e() {
        return o() && this.k.e(q());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dt
    public final cc f() {
        return this.t;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dt
    public final void g() {
        if (this.R) {
            this.R = false;
            this.P = 0;
            i();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dt
    public final void h() {
        this.O = false;
        if (o() && this.k.c()) {
            this.q.pause();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dt
    public final void i() {
        cc ccVar;
        if (o()) {
            this.y = 0L;
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0;
            cc ccVar2 = this.s;
            if (ccVar2 != null) {
                this.t = ccVar2;
                this.s = null;
            } else if (!this.l.isEmpty()) {
                ccVar = this.l.getLast().a;
                this.t = ccVar;
            }
            this.l.clear();
            this.u = 0L;
            this.v = 0L;
            this.g.n();
            l();
            this.I = null;
            this.J = null;
            this.N = false;
            this.M = -1;
            this.w = null;
            this.x = 0;
            this.D = 0;
            if (this.k.b()) {
                this.q.pause();
            }
            AudioTrack audioTrack = this.q;
            this.q = null;
            ej ejVar = this.f136o;
            if (ejVar != null) {
                this.p = ejVar;
                this.f136o = null;
            }
            this.k.d();
            this.j.close();
            new eg(this, audioTrack).start();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dt
    public final void j() {
        i();
        AudioTrack audioTrack = this.n;
        if (audioTrack != null) {
            this.n = null;
            new eh(audioTrack).start();
        }
        for (dj djVar : this.h) {
            djVar.i();
        }
        for (dj djVar2 : this.i) {
            djVar2.i();
        }
        this.P = 0;
        this.O = false;
    }

    private ef(de deVar, dj[] djVarArr, boolean z) {
        this(deVar, new ei(djVarArr), false);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dt
    public final boolean a(int i, int i2) {
        if (vf.c(i2)) {
            return i2 != 4 || vf.a >= 21;
        }
        de deVar = this.c;
        return deVar != null && deVar.a(i2) && (i == -1 || i <= this.c.a());
    }

    private ef(de deVar, ei eiVar, boolean z) {
        this.c = deVar;
        this.d = (ei) qi.a(eiVar);
        this.e = z;
        this.j = new ConditionVariable(true);
        this.k = new ea(new eb(this, (byte) 0));
        ee eeVar = new ee();
        this.f = eeVar;
        es esVar = new es();
        this.g = esVar;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new eo(), eeVar, esVar);
        Collections.addAll(arrayList, eiVar.a());
        this.h = (dj[]) arrayList.toArray(new dj[0]);
        this.i = new dj[]{new em()};
        this.F = 1.0f;
        this.D = 0;
        this.r = dc.a;
        this.P = 0;
        this.Q = new ec(0, 0.0f);
        this.t = cc.a;
        this.M = -1;
        this.G = new dj[0];
        this.H = new ByteBuffer[0];
        this.l = new ArrayDeque<>();
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x00ca, code lost:
        if (r10 < r9) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void b(java.nio.ByteBuffer r8, long r9) throws com.google.ads.interactivemedia.v3.internal.dx {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.ef.b(java.nio.ByteBuffer, long):void");
    }

    public static int c(int i) {
        if (i != 5) {
            if (i != 6) {
                if (i != 7) {
                    if (i != 8) {
                        if (i == 14) {
                            return 3062500;
                        }
                        throw new IllegalArgumentException();
                    }
                    return 2250000;
                }
                return 192000;
            }
            return 768000;
        }
        return 80000;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dt
    public final long a(boolean z) {
        long j;
        long a2;
        long j2;
        cc ccVar;
        long j3;
        long j4;
        long j5;
        if (!o() || this.D == 0) {
            return Long.MIN_VALUE;
        }
        long min = Math.min(this.k.a(z), this.p.a(q()));
        long j6 = this.E;
        ek ekVar = null;
        while (!this.l.isEmpty()) {
            j5 = this.l.getFirst().c;
            if (min < j5) {
                break;
            }
            ekVar = this.l.remove();
        }
        if (ekVar != null) {
            ccVar = ekVar.a;
            this.t = ccVar;
            j3 = ekVar.c;
            this.v = j3;
            j4 = ekVar.b;
            this.u = j4 - this.E;
        }
        if (this.t.b == 1.0f) {
            j2 = (min + this.u) - this.v;
        } else {
            if (this.l.isEmpty()) {
                j = this.u;
                a2 = this.d.a(min - this.v);
            } else {
                j = this.u;
                a2 = vf.a(min - this.v, this.t.b);
            }
            j2 = a2 + j;
        }
        return j6 + j2 + this.p.a(this.d.b());
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0113  */
    @Override // com.google.ads.interactivemedia.v3.internal.dt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(int r20, int r21, int r22, int r23, int[] r24, int r25, int r26) throws com.google.ads.interactivemedia.v3.internal.du {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.ef.a(int, int, int, int, int[], int, int):void");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dt
    public final void a() {
        this.O = true;
        if (o()) {
            this.k.a();
            this.q.play();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dt
    public final boolean a(ByteBuffer byteBuffer, long j) throws dv, dx {
        String str;
        String str2;
        int a2;
        cc ccVar;
        cc ccVar2;
        ByteBuffer byteBuffer2 = this.I;
        qi.b(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.f136o != null) {
            if (!m()) {
                return false;
            }
            ej ejVar = this.f136o;
            this.p = ejVar;
            this.f136o = null;
            if (ejVar.j) {
                ccVar2 = this.d.a(this.t);
            } else {
                ccVar2 = cc.a;
            }
            this.t = ccVar2;
            k();
        }
        if (!o()) {
            this.j.block();
            AudioTrack a3 = ((ej) qi.a(this.p)).a(this.R, this.r, this.P);
            this.q = a3;
            int audioSessionId = a3.getAudioSessionId();
            if (this.P != audioSessionId) {
                this.P = audioSessionId;
                dw dwVar = this.m;
                if (dwVar != null) {
                    dwVar.a(audioSessionId);
                }
            }
            if (this.p.j) {
                ccVar = this.d.a(this.t);
            } else {
                ccVar = cc.a;
            }
            this.t = ccVar;
            k();
            ea eaVar = this.k;
            AudioTrack audioTrack = this.q;
            ej ejVar2 = this.p;
            eaVar.a(audioTrack, ejVar2.g, ejVar2.d, ejVar2.h);
            n();
            int i = this.Q.a;
            if (i != 0) {
                this.q.attachAuxEffect(i);
                this.q.setAuxEffectSendLevel(this.Q.b);
            }
            if (this.O) {
                a();
            }
        }
        if (this.k.a(q())) {
            if (this.I != null) {
                str = "AudioTrack";
            } else if (!byteBuffer.hasRemaining()) {
                return true;
            } else {
                ej ejVar3 = this.p;
                if (!ejVar3.a && this.C == 0) {
                    int i2 = ejVar3.g;
                    if (i2 == 7 || i2 == 8) {
                        a2 = el.a(byteBuffer);
                    } else if (i2 == 5) {
                        a2 = da.a();
                    } else if (i2 == 6) {
                        a2 = da.a(byteBuffer);
                    } else if (i2 == 14) {
                        int b2 = da.b(byteBuffer);
                        a2 = b2 == -1 ? 0 : da.a(byteBuffer, b2) << 4;
                    } else {
                        StringBuilder sb = new StringBuilder(38);
                        sb.append("Unexpected audio encoding: ");
                        sb.append(i2);
                        throw new IllegalStateException(sb.toString());
                    }
                    this.C = a2;
                    if (a2 == 0) {
                        return true;
                    }
                }
                if (this.s == null) {
                    str2 = "AudioTrack";
                } else if (!m()) {
                    return false;
                } else {
                    cc ccVar3 = this.s;
                    this.s = null;
                    str2 = "AudioTrack";
                    this.l.add(new ek(this.d.a(ccVar3), Math.max(0L, j), this.p.a(q()), (byte) 0));
                    k();
                }
                if (this.D == 0) {
                    this.E = Math.max(0L, j);
                    this.D = 1;
                    str = str2;
                } else {
                    long p = this.E + (((p() - this.g.o()) * 1000000) / this.p.c);
                    if (this.D != 1 || Math.abs(p - j) <= 200000) {
                        str = str2;
                    } else {
                        StringBuilder sb2 = new StringBuilder(80);
                        sb2.append("Discontinuity detected [expected ");
                        sb2.append(p);
                        sb2.append(", got ");
                        sb2.append(j);
                        sb2.append("]");
                        str = str2;
                        Log.e(str, sb2.toString());
                        this.D = 2;
                    }
                    if (this.D == 2) {
                        long j2 = j - p;
                        this.E += j2;
                        this.D = 1;
                        dw dwVar2 = this.m;
                        if (dwVar2 != null && j2 != 0) {
                            dwVar2.a();
                        }
                    }
                }
                if (this.p.a) {
                    this.y += byteBuffer.remaining();
                } else {
                    this.z += this.C;
                }
                this.I = byteBuffer;
            }
            if (this.p.i) {
                a(j);
            } else {
                b(this.I, j);
            }
            if (!this.I.hasRemaining()) {
                this.I = null;
                return true;
            } else if (this.k.c(q())) {
                Log.w(str, "Resetting stalled audio track");
                i();
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    private final void a(long j) throws dx {
        ByteBuffer byteBuffer;
        int length = this.G.length;
        int i = length;
        while (i >= 0) {
            if (i > 0) {
                byteBuffer = this.H[i - 1];
            } else {
                byteBuffer = this.I;
                if (byteBuffer == null) {
                    byteBuffer = dj.a;
                }
            }
            if (i == length) {
                b(byteBuffer, j);
            } else {
                dj djVar = this.G[i];
                djVar.a(byteBuffer);
                ByteBuffer f = djVar.f();
                this.H[i] = f;
                if (f.hasRemaining()) {
                    i++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            }
            i--;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dt
    public final cc a(cc ccVar) {
        ej ejVar = this.p;
        if (ejVar != null && !ejVar.j) {
            cc ccVar2 = cc.a;
            this.t = ccVar2;
            return ccVar2;
        }
        cc ccVar3 = this.s;
        if (ccVar3 == null) {
            if (!this.l.isEmpty()) {
                ccVar3 = this.l.getLast().a;
            } else {
                ccVar3 = this.t;
            }
        }
        if (!ccVar.equals(ccVar3)) {
            if (o()) {
                this.s = ccVar;
            } else {
                this.t = this.d.a(ccVar);
            }
        }
        return this.t;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dt
    public final void a(dc dcVar) {
        if (this.r.equals(dcVar)) {
            return;
        }
        this.r = dcVar;
        if (this.R) {
            return;
        }
        i();
        this.P = 0;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dt
    public final void a(ec ecVar) {
        if (this.Q.equals(ecVar)) {
            return;
        }
        int i = ecVar.a;
        float f = ecVar.b;
        AudioTrack audioTrack = this.q;
        if (audioTrack != null) {
            if (this.Q.a != i) {
                audioTrack.attachAuxEffect(i);
            }
            if (i != 0) {
                this.q.setAuxEffectSendLevel(f);
            }
        }
        this.Q = ecVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dt
    public final void a(int i) {
        qi.c(vf.a >= 21);
        if (this.R && this.P == i) {
            return;
        }
        this.R = true;
        this.P = i;
        i();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dt
    public final void a(float f) {
        if (this.F != f) {
            this.F = f;
            n();
        }
    }
}
