package com.google.ads.interactivemedia.v3.internal;

import android.os.Handler;
import android.view.Surface;
/* loaded from: classes2.dex */
public final class vv {
    private final Handler a;
    private final vu b;

    public vv(Handler handler, vu vuVar) {
        Handler handler2;
        if (vuVar != null) {
            handler2 = (Handler) qi.a(handler);
        } else {
            handler2 = null;
        }
        this.a = handler2;
        this.b = vuVar;
    }

    public final void a(final ew ewVar) {
        if (this.b != null) {
            this.a.post(new Runnable(this, ewVar) { // from class: com.google.ads.interactivemedia.v3.internal.vw
                private final vv a;
                private final ew b;

                {
                    this.a = this;
                    this.b = ewVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d(this.b);
                }
            });
        }
    }

    public final void b(final ew ewVar) {
        ewVar.a();
        if (this.b != null) {
            this.a.post(new Runnable(this, ewVar) { // from class: com.google.ads.interactivemedia.v3.internal.wc
                private final vv a;
                private final ew b;

                {
                    this.a = this;
                    this.b = ewVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c(this.b);
                }
            });
        }
    }

    public final /* synthetic */ void c(ew ewVar) {
        ewVar.a();
        this.b.b(ewVar);
    }

    public final /* synthetic */ void d(ew ewVar) {
        this.b.a(ewVar);
    }

    public final void a(final String str, final long j, final long j2) {
        if (this.b != null) {
            this.a.post(new Runnable(this, str, j, j2) { // from class: com.google.ads.interactivemedia.v3.internal.vx
                private final vv a;
                private final String b;
                private final long c;
                private final long d;

                {
                    this.a = this;
                    this.b = str;
                    this.c = j;
                    this.d = j2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b(this.b, this.c, this.d);
                }
            });
        }
    }

    public final /* synthetic */ void b(Surface surface) {
        this.b.a(surface);
    }

    public final void a(final bs bsVar) {
        if (this.b != null) {
            this.a.post(new Runnable(this, bsVar) { // from class: com.google.ads.interactivemedia.v3.internal.vy
                private final vv a;
                private final bs b;

                {
                    this.a = this;
                    this.b = bsVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b(this.b);
                }
            });
        }
    }

    public final /* synthetic */ void b(int i, int i2, int i3, float f) {
        this.b.a(i, i2, i3, f);
    }

    public final /* synthetic */ void b(int i, long j) {
        this.b.a(i, j);
    }

    public final void a(final int i, final long j) {
        if (this.b != null) {
            this.a.post(new Runnable(this, i, j) { // from class: com.google.ads.interactivemedia.v3.internal.vz
                private final vv a;
                private final int b;
                private final long c;

                {
                    this.a = this;
                    this.b = i;
                    this.c = j;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b(this.b, this.c);
                }
            });
        }
    }

    public final /* synthetic */ void b(bs bsVar) {
        this.b.a(bsVar);
    }

    public final /* synthetic */ void b(String str, long j, long j2) {
        this.b.a(str, j, j2);
    }

    public final void a(final int i, final int i2, final int i3, final float f) {
        if (this.b != null) {
            this.a.post(new Runnable(this, i, i2, i3, f) { // from class: com.google.ads.interactivemedia.v3.internal.wa
                private final vv a;
                private final int b;
                private final int c;
                private final int d;
                private final float e;

                {
                    this.a = this;
                    this.b = i;
                    this.c = i2;
                    this.d = i3;
                    this.e = f;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b(this.b, this.c, this.d, this.e);
                }
            });
        }
    }

    public final void a(final Surface surface) {
        if (this.b != null) {
            this.a.post(new Runnable(this, surface) { // from class: com.google.ads.interactivemedia.v3.internal.wb
                private final vv a;
                private final Surface b;

                {
                    this.a = this;
                    this.b = surface;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b(this.b);
                }
            });
        }
    }
}
