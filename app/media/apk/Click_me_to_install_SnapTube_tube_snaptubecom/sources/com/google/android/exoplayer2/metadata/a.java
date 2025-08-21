package com.google.android.exoplayer2.metadata;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer2.Format;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import o.gs4;
import o.hh6;
import o.hs4;
import o.is4;
import o.ju;
import o.ms4;
import o.ni8;
import o.p60;
import o.yp2;
/* loaded from: classes2.dex */
public final class a extends p60 implements Handler.Callback {
    public final hs4 l;
    public final ms4 m;
    public final Handler n;

    /* renamed from: o  reason: collision with root package name */
    public final is4 f203o;
    public final Metadata[] p;
    public final long[] q;
    public int r;
    public int s;
    public gs4 t;
    public boolean u;
    public long v;

    public a(ms4 ms4Var, Looper looper) {
        this(ms4Var, looper, hs4.a);
    }

    public final void A(Metadata metadata) {
        this.m.c(metadata);
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    public int a(Format format) {
        int i;
        if (this.l.a(format)) {
            if (p60.w(null, format.l)) {
                i = 4;
            } else {
                i = 2;
            }
            return hh6.a(i);
        }
        return hh6.a(0);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            A((Metadata) message.obj);
            return true;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isEnded() {
        return this.u;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isReady() {
        return true;
    }

    @Override // o.p60
    public void n() {
        y();
        this.t = null;
    }

    @Override // o.p60
    public void p(long j, boolean z) {
        y();
        this.u = false;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public void render(long j, long j2) {
        if (!this.u && this.s < 5) {
            this.f203o.b();
            yp2 i = i();
            int u = u(i, this.f203o, false);
            if (u == -4) {
                if (this.f203o.h()) {
                    this.u = true;
                } else if (!this.f203o.g()) {
                    is4 is4Var = this.f203o;
                    is4Var.h = this.v;
                    is4Var.m();
                    Metadata a = ((gs4) ni8.j(this.t)).a(this.f203o);
                    if (a != null) {
                        ArrayList arrayList = new ArrayList(a.d());
                        x(a, arrayList);
                        if (!arrayList.isEmpty()) {
                            Metadata metadata = new Metadata(arrayList);
                            int i2 = this.r;
                            int i3 = this.s;
                            int i4 = (i2 + i3) % 5;
                            this.p[i4] = metadata;
                            this.q[i4] = this.f203o.e;
                            this.s = i3 + 1;
                        }
                    }
                }
            } else if (u == -5) {
                this.v = ((Format) ju.e(i.c)).m;
            }
        }
        if (this.s > 0) {
            long[] jArr = this.q;
            int i5 = this.r;
            if (jArr[i5] <= j) {
                z((Metadata) ni8.j(this.p[i5]));
                Metadata[] metadataArr = this.p;
                int i6 = this.r;
                metadataArr[i6] = null;
                this.r = (i6 + 1) % 5;
                this.s--;
            }
        }
    }

    @Override // o.p60
    public void t(Format[] formatArr, long j) {
        this.t = this.l.b(formatArr[0]);
    }

    public final void x(Metadata metadata, List list) {
        for (int i = 0; i < metadata.d(); i++) {
            Format l = metadata.c(i).l();
            if (l != null && this.l.a(l)) {
                gs4 b = this.l.b(l);
                byte[] bArr = (byte[]) ju.e(metadata.c(i).x0());
                this.f203o.b();
                this.f203o.l(bArr.length);
                ((ByteBuffer) ni8.j(this.f203o.c)).put(bArr);
                this.f203o.m();
                Metadata a = b.a(this.f203o);
                if (a != null) {
                    x(a, list);
                }
            } else {
                list.add(metadata.c(i));
            }
        }
    }

    public final void y() {
        Arrays.fill(this.p, (Object) null);
        this.r = 0;
        this.s = 0;
    }

    public final void z(Metadata metadata) {
        Handler handler = this.n;
        if (handler != null) {
            handler.obtainMessage(0, metadata).sendToTarget();
        } else {
            A(metadata);
        }
    }

    public a(ms4 ms4Var, Looper looper, hs4 hs4Var) {
        super(4);
        this.m = (ms4) ju.e(ms4Var);
        this.n = looper == null ? null : ni8.x(looper, this);
        this.l = (hs4) ju.e(hs4Var);
        this.f203o = new is4();
        this.p = new Metadata[5];
        this.q = new long[5];
    }
}
