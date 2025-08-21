package com.mbridge.msdk.f.a;

import android.os.CountDownTimer;
/* loaded from: classes3.dex */
public final class b {
    private com.mbridge.msdk.f.a.a a;
    private long b;
    private a c;
    private long d = 0;

    /* loaded from: classes3.dex */
    public static class a extends CountDownTimer {
        private com.mbridge.msdk.f.a.a a;

        public a(long j, long j2) {
            super(j, j2);
        }

        public final void a(com.mbridge.msdk.f.a.a aVar) {
            this.a = aVar;
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            com.mbridge.msdk.f.a.a aVar = this.a;
            if (aVar != null) {
                aVar.onFinish();
            }
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j) {
            com.mbridge.msdk.f.a.a aVar = this.a;
            if (aVar != null) {
                aVar.onTick(j);
            }
        }
    }

    public final void a() {
        a aVar = this.c;
        if (aVar != null) {
            aVar.cancel();
            this.c = null;
        }
    }

    public final b b(long j) {
        this.d = j;
        return this;
    }

    public final void b() {
        a aVar = this.c;
        if (aVar == null) {
            if (aVar != null) {
                aVar.cancel();
                this.c = null;
            }
            if (this.b <= 0) {
                this.b = this.d + 1000;
            }
            a aVar2 = new a(this.d, this.b);
            this.c = aVar2;
            aVar2.a(this.a);
        }
        this.c.start();
    }

    public final b a(long j) {
        if (j < 0) {
            j = 1000;
        }
        this.b = j;
        return this;
    }

    public final b a(com.mbridge.msdk.f.a.a aVar) {
        this.a = aVar;
        return this;
    }
}
