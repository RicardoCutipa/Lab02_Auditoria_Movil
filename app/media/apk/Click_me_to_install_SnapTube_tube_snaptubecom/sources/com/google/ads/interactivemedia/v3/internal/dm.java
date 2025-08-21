package com.google.ads.interactivemedia.v3.internal;

import android.os.Handler;
/* loaded from: classes2.dex */
public final class dm {
    private final Handler a;
    private final dl b;

    public dm(Handler handler, dl dlVar) {
        Handler handler2;
        if (dlVar != null) {
            handler2 = (Handler) qi.a(handler);
        } else {
            handler2 = null;
        }
        this.a = handler2;
        this.b = dlVar;
    }

    public final void a(final ew ewVar) {
        if (this.b != null) {
            this.a.post(new Runnable(this, ewVar) { // from class: com.google.ads.interactivemedia.v3.internal.dn
                private final dm a;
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
            this.a.post(new Runnable(this, ewVar) { // from class: com.google.ads.interactivemedia.v3.internal.dr
                private final dm a;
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
        this.b.d(ewVar);
    }

    public final /* synthetic */ void d(ew ewVar) {
        this.b.c(ewVar);
    }

    public final void a(final String str, final long j, final long j2) {
        if (this.b != null) {
            this.a.post(new Runnable(this, str, j, j2) { // from class: com.google.ads.interactivemedia.v3.internal.do
                private final dm a;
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

    public final /* synthetic */ void b(int i) {
        this.b.a(i);
    }

    public final void a(final bs bsVar) {
        if (this.b != null) {
            this.a.post(new Runnable(this, bsVar) { // from class: com.google.ads.interactivemedia.v3.internal.dp
                private final dm a;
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

    public final /* synthetic */ void b(int i, long j, long j2) {
        this.b.a(i, j, j2);
    }

    public final /* synthetic */ void b(bs bsVar) {
        this.b.b(bsVar);
    }

    public final void a(final int i, final long j, final long j2) {
        if (this.b != null) {
            this.a.post(new Runnable(this, i, j, j2) { // from class: com.google.ads.interactivemedia.v3.internal.dq
                private final dm a;
                private final int b;
                private final long c;
                private final long d;

                {
                    this.a = this;
                    this.b = i;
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

    public final /* synthetic */ void b(String str, long j, long j2) {
        this.b.b(str, j, j2);
    }

    public final void a(final int i) {
        if (this.b != null) {
            this.a.post(new Runnable(this, i) { // from class: com.google.ads.interactivemedia.v3.internal.ds
                private final dm a;
                private final int b;

                {
                    this.a = this;
                    this.b = i;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b(this.b);
                }
            });
        }
    }
}
