package com.google.ads.interactivemedia.v3.internal;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.ArrayList;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class bk implements Handler.Callback, av, ch, lm, lp, sa {
    private boolean A;
    private boolean B;
    private int C;
    private bq D;
    private long E;
    private int F;
    private final ci[] a;
    private final cj[] b;
    private final rz c;
    private final sb d;
    private final bw e;
    private final sh f;
    private final uj g;
    private final HandlerThread h;
    private final Handler i;
    private final ct j;
    private final cs k;
    private final long l;
    private final boolean m;
    private final au n;
    private final ArrayList<bo> p;
    private final ua q;
    private cb t;
    private ln u;
    private ci[] v;
    private boolean w;
    private boolean x;
    private boolean y;
    private int z;
    private final bz r = new bz();
    private cm s = cm.b;

    /* renamed from: o  reason: collision with root package name */
    private final bp f132o = new bp((byte) 0);

    public bk(ci[] ciVarArr, rz rzVar, sb sbVar, bw bwVar, sh shVar, boolean z, int i, boolean z2, Handler handler, ua uaVar) {
        this.a = ciVarArr;
        this.c = rzVar;
        this.d = sbVar;
        this.e = bwVar;
        this.f = shVar;
        this.x = z;
        this.z = i;
        this.A = z2;
        this.i = handler;
        this.q = uaVar;
        this.l = bwVar.e();
        this.m = bwVar.f();
        this.t = cb.a((long) C.TIME_UNSET, sbVar);
        this.b = new cj[ciVarArr.length];
        for (int i2 = 0; i2 < ciVarArr.length; i2++) {
            ciVarArr[i2].a(i2);
            this.b[i2] = ciVarArr[i2].b();
        }
        this.n = new au(this, uaVar);
        this.p = new ArrayList<>();
        this.v = new ci[0];
        this.j = new ct();
        this.k = new cs();
        rzVar.a(this, shVar);
        HandlerThread handlerThread = new HandlerThread("ExoPlayerImplInternal:Handler", -16);
        this.h = handlerThread;
        handlerThread.start();
        this.g = uaVar.a(handlerThread.getLooper(), this);
    }

    private final void c(boolean z) {
        cb cbVar = this.t;
        if (cbVar.g != z) {
            this.t = new cb(cbVar.a, cbVar.b, cbVar.c, cbVar.d, cbVar.e, cbVar.f, z, cbVar.h, cbVar.i, cbVar.j, cbVar.k, cbVar.l, cbVar.m);
        }
    }

    private final void d(boolean z) throws aw {
        lo loVar = this.r.c().f.a;
        long a = a(loVar, this.t.m, true);
        if (a != this.t.m) {
            cb cbVar = this.t;
            this.t = cbVar.a(loVar, a, cbVar.e, k());
            if (z) {
                this.f132o.b(4);
            }
        }
    }

    private final void e() throws aw {
        this.n.b();
        for (ci ciVar : this.v) {
            a(ciVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e3 A[LOOP:1: B:35:0x00c3->B:45:0x00e3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x013b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0130 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x008b -> B:22:0x008c). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00c2 -> B:35:0x00c3). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void f() throws com.google.ads.interactivemedia.v3.internal.aw {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.bk.f():void");
    }

    private final boolean g() {
        bx c = this.r.c();
        bx f = c.f();
        long j = c.f.e;
        if (j != C.TIME_UNSET && this.t.m >= j) {
            if (f != null) {
                if (!f.d && !f.f.a.a()) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    private final void h() throws IOException {
        bx b = this.r.b();
        bx d = this.r.d();
        if (b != null && !b.d) {
            if (d == null || d.f() == b) {
                for (ci ciVar : this.v) {
                    if (!ciVar.i()) {
                        return;
                    }
                }
                b.a.a_();
            }
        }
    }

    private final void i() {
        a(4);
        a(false, false, true, false);
    }

    private final void j() {
        long e;
        bx b = this.r.b();
        if (!b.d) {
            e = 0;
        } else {
            e = b.a.e();
        }
        if (e == Long.MIN_VALUE) {
            c(false);
            return;
        }
        boolean a = this.e.a(b(e), this.n.e().b);
        c(a);
        if (a) {
            b.d(this.E);
        }
    }

    private final long k() {
        return b(this.t.k);
    }

    public final void a(ln lnVar, boolean z, boolean z2) {
        this.g.a(0, z ? 1 : 0, z2 ? 1 : 0, lnVar).sendToTarget();
    }

    public final void b(boolean z) {
        this.g.a(6, z ? 1 : 0, 0).sendToTarget();
    }

    /* JADX WARN: Code restructure failed: missing block: B:440:0x08d1, code lost:
        if (r34.e.a(k(), r34.n.e().b, r34.y) != false) goto L524;
     */
    /* JADX WARN: Code restructure failed: missing block: B:454:0x08f6, code lost:
        if (r13 == false) goto L535;
     */
    /* JADX WARN: Removed duplicated region for block: B:284:0x060c A[Catch: OutOfMemoryError -> 0x0045, RuntimeException -> 0x0049, IOException -> 0x004b, aw -> 0x004f, TryCatch #2 {aw -> 0x004f, blocks: (B:7:0x0014, B:9:0x002b, B:11:0x002f, B:13:0x003d, B:15:0x0041, B:24:0x0055, B:25:0x0058, B:26:0x005d, B:28:0x0063, B:30:0x0067, B:31:0x006c, B:500:0x09af, B:32:0x006f, B:33:0x0081, B:35:0x008d, B:36:0x0092, B:38:0x0096, B:41:0x009b, B:43:0x00a6, B:44:0x00b2, B:45:0x00b7, B:46:0x00c3, B:50:0x00ca, B:52:0x00d2, B:54:0x00d6, B:56:0x00dc, B:58:0x00e4, B:59:0x00e7, B:61:0x00ec, B:68:0x00f9, B:69:0x00fa, B:73:0x0101, B:75:0x010b, B:76:0x010e, B:77:0x0113, B:79:0x011f, B:80:0x0122, B:81:0x0127, B:83:0x012f, B:85:0x0146, B:88:0x014c, B:92:0x0159, B:94:0x0160, B:96:0x0182, B:98:0x0188, B:99:0x01a8, B:100:0x01af, B:102:0x01b4, B:106:0x01bf, B:108:0x01c7, B:110:0x01cb, B:112:0x01d1, B:113:0x01d5, B:115:0x01d9, B:116:0x01de, B:117:0x01e1, B:121:0x0210, B:123:0x0219, B:118:0x01f5, B:120:0x01fe, B:124:0x0226, B:126:0x0232, B:127:0x023e, B:129:0x024a, B:131:0x0272, B:132:0x0282, B:133:0x0287, B:135:0x0291, B:137:0x02e8, B:139:0x02f6, B:140:0x0309, B:141:0x030c, B:143:0x0315, B:145:0x0321, B:147:0x032b, B:148:0x0330, B:152:0x034c, B:153:0x0354, B:155:0x0361, B:157:0x0367, B:158:0x036c, B:162:0x0395, B:163:0x039d, B:165:0x03a3, B:167:0x03a9, B:171:0x03d2, B:172:0x03da, B:174:0x03e6, B:176:0x03ed, B:178:0x03f4, B:180:0x03fc, B:181:0x0401, B:183:0x0424, B:185:0x042a, B:187:0x0438, B:188:0x0443, B:192:0x044d, B:193:0x045f, B:195:0x0469, B:197:0x0475, B:201:0x047f, B:202:0x0491, B:217:0x04d6, B:219:0x04dc, B:220:0x04e0, B:205:0x049e, B:206:0x04a4, B:208:0x04a9, B:210:0x04b1, B:212:0x04bf, B:215:0x04cf, B:216:0x04d3, B:175:0x03eb, B:221:0x04e6, B:222:0x04f7, B:229:0x0502, B:230:0x0503, B:235:0x050d, B:236:0x0512, B:237:0x051a, B:238:0x0525, B:240:0x0535, B:282:0x05fe, B:284:0x060c, B:271:0x05d7, B:273:0x05e5, B:285:0x0614, B:287:0x0622, B:288:0x0628, B:241:0x054c, B:244:0x0568, B:289:0x0629, B:291:0x0633, B:293:0x0637, B:294:0x063c, B:296:0x064b, B:298:0x0657, B:300:0x065f, B:302:0x0665, B:304:0x066d, B:305:0x0670, B:306:0x0676, B:307:0x0696, B:309:0x069e, B:312:0x06a6, B:314:0x06ac, B:316:0x06b3, B:318:0x06bb, B:319:0x06c8, B:322:0x06ce, B:325:0x06de, B:326:0x06e1, B:330:0x06ea, B:331:0x0712, B:334:0x0719, B:336:0x071e, B:338:0x0726, B:340:0x072c, B:342:0x0732, B:343:0x0735, B:344:0x0738, B:347:0x073f, B:349:0x0744, B:352:0x0752, B:355:0x075a, B:356:0x075d, B:358:0x0765, B:359:0x076a, B:364:0x078b, B:366:0x0790, B:369:0x079a, B:371:0x07a0, B:375:0x07b8, B:377:0x07c2, B:380:0x07ca, B:381:0x07da, B:382:0x07dd, B:315:0x06b0, B:383:0x07e0, B:385:0x07ea, B:386:0x07f2, B:388:0x081e, B:390:0x0827, B:394:0x0830, B:396:0x0836, B:398:0x083c, B:400:0x0848, B:402:0x084c, B:408:0x0858, B:413:0x0862, B:415:0x0869, B:416:0x086c, B:420:0x087b, B:422:0x0883, B:424:0x0889, B:456:0x0903, B:458:0x090a, B:460:0x0910, B:461:0x0918, B:463:0x091c, B:470:0x092f, B:476:0x0946, B:467:0x0927, B:471:0x0933, B:474:0x093a, B:475:0x0940, B:425:0x0891, B:427:0x0898, B:429:0x089d, B:444:0x08d7, B:446:0x08df, B:431:0x08a4, B:434:0x08aa, B:436:0x08b6, B:439:0x08bd, B:447:0x08e3, B:449:0x08ea, B:451:0x08ef, B:455:0x08f8, B:477:0x094a, B:482:0x0953, B:484:0x0959, B:485:0x0960, B:487:0x0967, B:490:0x0974, B:491:0x097a, B:495:0x0985, B:499:0x098c), top: B:514:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0858 A[Catch: OutOfMemoryError -> 0x0045, RuntimeException -> 0x0049, IOException -> 0x004b, aw -> 0x004f, TryCatch #2 {aw -> 0x004f, blocks: (B:7:0x0014, B:9:0x002b, B:11:0x002f, B:13:0x003d, B:15:0x0041, B:24:0x0055, B:25:0x0058, B:26:0x005d, B:28:0x0063, B:30:0x0067, B:31:0x006c, B:500:0x09af, B:32:0x006f, B:33:0x0081, B:35:0x008d, B:36:0x0092, B:38:0x0096, B:41:0x009b, B:43:0x00a6, B:44:0x00b2, B:45:0x00b7, B:46:0x00c3, B:50:0x00ca, B:52:0x00d2, B:54:0x00d6, B:56:0x00dc, B:58:0x00e4, B:59:0x00e7, B:61:0x00ec, B:68:0x00f9, B:69:0x00fa, B:73:0x0101, B:75:0x010b, B:76:0x010e, B:77:0x0113, B:79:0x011f, B:80:0x0122, B:81:0x0127, B:83:0x012f, B:85:0x0146, B:88:0x014c, B:92:0x0159, B:94:0x0160, B:96:0x0182, B:98:0x0188, B:99:0x01a8, B:100:0x01af, B:102:0x01b4, B:106:0x01bf, B:108:0x01c7, B:110:0x01cb, B:112:0x01d1, B:113:0x01d5, B:115:0x01d9, B:116:0x01de, B:117:0x01e1, B:121:0x0210, B:123:0x0219, B:118:0x01f5, B:120:0x01fe, B:124:0x0226, B:126:0x0232, B:127:0x023e, B:129:0x024a, B:131:0x0272, B:132:0x0282, B:133:0x0287, B:135:0x0291, B:137:0x02e8, B:139:0x02f6, B:140:0x0309, B:141:0x030c, B:143:0x0315, B:145:0x0321, B:147:0x032b, B:148:0x0330, B:152:0x034c, B:153:0x0354, B:155:0x0361, B:157:0x0367, B:158:0x036c, B:162:0x0395, B:163:0x039d, B:165:0x03a3, B:167:0x03a9, B:171:0x03d2, B:172:0x03da, B:174:0x03e6, B:176:0x03ed, B:178:0x03f4, B:180:0x03fc, B:181:0x0401, B:183:0x0424, B:185:0x042a, B:187:0x0438, B:188:0x0443, B:192:0x044d, B:193:0x045f, B:195:0x0469, B:197:0x0475, B:201:0x047f, B:202:0x0491, B:217:0x04d6, B:219:0x04dc, B:220:0x04e0, B:205:0x049e, B:206:0x04a4, B:208:0x04a9, B:210:0x04b1, B:212:0x04bf, B:215:0x04cf, B:216:0x04d3, B:175:0x03eb, B:221:0x04e6, B:222:0x04f7, B:229:0x0502, B:230:0x0503, B:235:0x050d, B:236:0x0512, B:237:0x051a, B:238:0x0525, B:240:0x0535, B:282:0x05fe, B:284:0x060c, B:271:0x05d7, B:273:0x05e5, B:285:0x0614, B:287:0x0622, B:288:0x0628, B:241:0x054c, B:244:0x0568, B:289:0x0629, B:291:0x0633, B:293:0x0637, B:294:0x063c, B:296:0x064b, B:298:0x0657, B:300:0x065f, B:302:0x0665, B:304:0x066d, B:305:0x0670, B:306:0x0676, B:307:0x0696, B:309:0x069e, B:312:0x06a6, B:314:0x06ac, B:316:0x06b3, B:318:0x06bb, B:319:0x06c8, B:322:0x06ce, B:325:0x06de, B:326:0x06e1, B:330:0x06ea, B:331:0x0712, B:334:0x0719, B:336:0x071e, B:338:0x0726, B:340:0x072c, B:342:0x0732, B:343:0x0735, B:344:0x0738, B:347:0x073f, B:349:0x0744, B:352:0x0752, B:355:0x075a, B:356:0x075d, B:358:0x0765, B:359:0x076a, B:364:0x078b, B:366:0x0790, B:369:0x079a, B:371:0x07a0, B:375:0x07b8, B:377:0x07c2, B:380:0x07ca, B:381:0x07da, B:382:0x07dd, B:315:0x06b0, B:383:0x07e0, B:385:0x07ea, B:386:0x07f2, B:388:0x081e, B:390:0x0827, B:394:0x0830, B:396:0x0836, B:398:0x083c, B:400:0x0848, B:402:0x084c, B:408:0x0858, B:413:0x0862, B:415:0x0869, B:416:0x086c, B:420:0x087b, B:422:0x0883, B:424:0x0889, B:456:0x0903, B:458:0x090a, B:460:0x0910, B:461:0x0918, B:463:0x091c, B:470:0x092f, B:476:0x0946, B:467:0x0927, B:471:0x0933, B:474:0x093a, B:475:0x0940, B:425:0x0891, B:427:0x0898, B:429:0x089d, B:444:0x08d7, B:446:0x08df, B:431:0x08a4, B:434:0x08aa, B:436:0x08b6, B:439:0x08bd, B:447:0x08e3, B:449:0x08ea, B:451:0x08ef, B:455:0x08f8, B:477:0x094a, B:482:0x0953, B:484:0x0959, B:485:0x0960, B:487:0x0967, B:490:0x0974, B:491:0x097a, B:495:0x0985, B:499:0x098c), top: B:514:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:504:0x09bf  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x09c6  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean handleMessage(android.os.Message r35) {
        /*
            Method dump skipped, instructions count: 2624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.bk.handleMessage(android.os.Message):boolean");
    }

    public final Looper b() {
        return this.h.getLooper();
    }

    private final void b(ci ciVar) throws aw {
        this.n.b(ciVar);
        a(ciVar);
        ciVar.q();
    }

    private final void c() {
        int i;
        boolean z;
        if (this.f132o.a(this.t)) {
            Handler handler = this.i;
            i = this.f132o.b;
            z = this.f132o.c;
            handler.obtainMessage(0, i, z ? this.f132o.d : -1, this.t).sendToTarget();
            this.f132o.b(this.t);
        }
    }

    private final void e(boolean z) {
        bx bxVar;
        boolean z2;
        long d;
        bk bkVar = this;
        bx b = bkVar.r.b();
        lo loVar = b == null ? bkVar.t.c : b.f.a;
        boolean z3 = !bkVar.t.j.equals(loVar);
        if (z3) {
            cb cbVar = bkVar.t;
            z2 = z3;
            bxVar = b;
            bkVar = this;
            bkVar.t = new cb(cbVar.a, cbVar.b, cbVar.c, cbVar.d, cbVar.e, cbVar.f, cbVar.g, cbVar.h, cbVar.i, loVar, cbVar.k, cbVar.l, cbVar.m);
        } else {
            bxVar = b;
            z2 = z3;
        }
        cb cbVar2 = bkVar.t;
        if (bxVar == null) {
            d = cbVar2.m;
        } else {
            d = bxVar.d();
        }
        cbVar2.k = d;
        bkVar.t.l = k();
        if ((z2 || z) && bxVar != null) {
            bx bxVar2 = bxVar;
            if (bxVar2.d) {
                bkVar.a(bxVar2.g(), bxVar2.h());
            }
        }
    }

    public final void a(boolean z) {
        this.g.a(1, z ? 1 : 0, 0).sendToTarget();
    }

    public final void a(cq cqVar, int i, long j) {
        this.g.a(3, new bq(cqVar, i, j)).sendToTarget();
    }

    private final Pair<Object, Long> b(cq cqVar, int i, long j) {
        return cqVar.a(this.j, this.k, i, C.TIME_UNSET);
    }

    private final long b(long j) {
        bx b = this.r.b();
        if (b == null) {
            return 0L;
        }
        return j - (this.E - b.a());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ch
    public final synchronized void a(cg cgVar) {
        if (this.w) {
            Log.w("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            cgVar.a(false);
            return;
        }
        this.g.a(15, cgVar).sendToTarget();
    }

    private final void d() throws aw {
        this.y = false;
        this.n.a();
        for (ci ciVar : this.v) {
            ciVar.g();
        }
    }

    public final /* synthetic */ void b(cg cgVar) {
        try {
            d(cgVar);
        } catch (aw e) {
            uk.b("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
            throw new RuntimeException(e);
        }
    }

    private final void c(cg cgVar) throws aw {
        if (cgVar.e().getLooper() == this.g.a()) {
            d(cgVar);
            int i = this.t.f;
            if (i == 3 || i == 2) {
                this.g.a(2);
                return;
            }
            return;
        }
        this.g.a(16, cgVar).sendToTarget();
    }

    private static void d(cg cgVar) throws aw {
        if (cgVar.j()) {
            return;
        }
        try {
            cgVar.b().a(cgVar.c(), cgVar.d());
        } finally {
            cgVar.a(true);
        }
    }

    public final synchronized void a() {
        if (this.w) {
            return;
        }
        this.g.a(7);
        boolean z = false;
        while (!this.w) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z = true;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.lp
    public final void a(ln lnVar, cq cqVar, Object obj) {
        this.g.a(8, new bn(lnVar, cqVar, obj)).sendToTarget();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.ads.interactivemedia.v3.internal.lm
    public final void a(ll llVar) {
        this.g.a(9, llVar).sendToTarget();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.av
    public final void a(cc ccVar) {
        this.g.a(17, ccVar).sendToTarget();
    }

    private final void a(int i) {
        cb cbVar = this.t;
        if (cbVar.f != i) {
            this.t = new cb(cbVar.a, cbVar.b, cbVar.c, cbVar.d, cbVar.e, i, cbVar.g, cbVar.h, cbVar.i, cbVar.j, cbVar.k, cbVar.l, cbVar.m);
        }
    }

    private final void a(long j, long j2) {
        this.g.b(2);
        this.g.a(2, j + j2);
    }

    private final long a(lo loVar, long j) throws aw {
        return a(loVar, j, this.r.c() != this.r.d());
    }

    private final long a(lo loVar, long j, boolean z) throws aw {
        e();
        this.y = false;
        a(2);
        bx c = this.r.c();
        bx bxVar = c;
        while (true) {
            if (bxVar == null) {
                break;
            }
            if (loVar.equals(bxVar.f.a) && bxVar.d) {
                this.r.a(bxVar);
                break;
            }
            bxVar = this.r.h();
        }
        if (c != bxVar || z) {
            for (ci ciVar : this.v) {
                b(ciVar);
            }
            this.v = new ci[0];
            c = null;
        }
        if (bxVar != null) {
            a(c);
            if (bxVar.e) {
                j = bxVar.a.b(j);
                bxVar.a.a(j - this.l, this.m);
            }
            a(j);
            j();
        } else {
            this.r.b(true);
            this.t = this.t.a(mz.a, this.d);
            a(j);
        }
        e(false);
        this.g.a(2);
        return j;
    }

    private final void a(long j) throws aw {
        rt[] a;
        if (this.r.f()) {
            j += this.r.c().a();
        }
        this.E = j;
        this.n.a(j);
        for (ci ciVar : this.v) {
            ciVar.a(this.E);
        }
        for (bx e = this.r.e(); e != null; e = e.f()) {
            sb h = e.h();
            if (h != null) {
                for (rt rtVar : h.c.a()) {
                    if (rtVar != null) {
                        rtVar.j();
                    }
                }
            }
        }
    }

    private final void a(boolean z, boolean z2, boolean z3) {
        a(z || !this.B, true, z2, z2);
        this.f132o.a(this.C + (z3 ? 1 : 0));
        this.C = 0;
        this.e.b();
        a(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a(boolean r24, boolean r25, boolean r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.bk.a(boolean, boolean, boolean, boolean):void");
    }

    private final boolean a(bo boVar) {
        Object obj = boVar.d;
        if (obj == null) {
            Pair<Object, Long> a = a(new bq(boVar.a.a(), boVar.a.g(), at.b(boVar.a.f())), false);
            if (a == null) {
                return false;
            }
            int a2 = this.t.a.a(a.first);
            long longValue = ((Long) a.second).longValue();
            Object obj2 = a.first;
            boVar.b = a2;
            boVar.c = longValue;
            boVar.d = obj2;
            return true;
        }
        int a3 = this.t.a.a(obj);
        if (a3 == -1) {
            return false;
        }
        boVar.b = a3;
        return true;
    }

    private static void a(ci ciVar) throws aw {
        if (ciVar.f() == 2) {
            ciVar.p();
        }
    }

    private final Object a(Object obj, cq cqVar, cq cqVar2) {
        int a = cqVar.a(obj);
        int d = cqVar.d();
        int i = a;
        int i2 = -1;
        for (int i3 = 0; i3 < d && i2 == -1; i3++) {
            i = cqVar.a(i, this.k, this.j, this.z, this.A);
            if (i == -1) {
                break;
            }
            i2 = cqVar2.a(cqVar.a(i));
        }
        if (i2 == -1) {
            return null;
        }
        return cqVar2.a(i2);
    }

    private final Pair<Object, Long> a(bq bqVar, boolean z) {
        Pair<Object, Long> a;
        int a2;
        cq cqVar = this.t.a;
        cq cqVar2 = bqVar.a;
        if (cqVar.a()) {
            return null;
        }
        if (cqVar2.a()) {
            cqVar2 = cqVar;
        }
        try {
            a = cqVar2.a(this.j, this.k, bqVar.b, bqVar.c);
        } catch (IndexOutOfBoundsException unused) {
        }
        if (cqVar != cqVar2 && (a2 = cqVar.a(a.first)) == -1) {
            if (z && a(a.first, cqVar2, cqVar) != null) {
                return b(cqVar, cqVar.a(a2, this.k, false).b, C.TIME_UNSET);
            }
            return null;
        }
        return a;
    }

    private final void a(bx bxVar) throws aw {
        bx c = this.r.c();
        if (c == null || bxVar == c) {
            return;
        }
        boolean[] zArr = new boolean[this.a.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            ci[] ciVarArr = this.a;
            if (i < ciVarArr.length) {
                ci ciVar = ciVarArr[i];
                zArr[i] = ciVar.f() != 0;
                if (c.h().a(i)) {
                    i2++;
                }
                if (zArr[i] && (!c.h().a(i) || (ciVar.l() && ciVar.h() == bxVar.c[i]))) {
                    b(ciVar);
                }
                i++;
            } else {
                this.t = this.t.a(c.g(), c.h());
                a(zArr, i2);
                return;
            }
        }
    }

    private final void a(boolean[] zArr, int i) throws aw {
        this.v = new ci[i];
        sb h = this.r.c().h();
        for (int i2 = 0; i2 < this.a.length; i2++) {
            if (!h.a(i2)) {
                this.a[i2].r();
            }
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.a.length; i4++) {
            if (h.a(i4)) {
                boolean z = zArr[i4];
                int i5 = i3 + 1;
                bx c = this.r.c();
                ci ciVar = this.a[i4];
                this.v[i3] = ciVar;
                if (ciVar.f() == 0) {
                    sb h2 = c.h();
                    ck ckVar = h2.b[i4];
                    bs[] a = a(h2.c.a(i4));
                    boolean z2 = this.x && this.t.f == 3;
                    ciVar.a(ckVar, a, c.c[i4], this.E, !z && z2, c.a());
                    this.n.a(ciVar);
                    if (z2) {
                        ciVar.g();
                    }
                }
                i3 = i5;
            }
        }
    }

    private final void a(mz mzVar, sb sbVar) {
        this.e.a(this.a, sbVar.c);
    }

    private static bs[] a(rt rtVar) {
        int g = rtVar != null ? rtVar.g() : 0;
        bs[] bsVarArr = new bs[g];
        for (int i = 0; i < g; i++) {
            bsVarArr[i] = rtVar.a(i);
        }
        return bsVarArr;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mv
    public final /* synthetic */ void a(ll llVar) {
        this.g.a(10, llVar).sendToTarget();
    }
}
