package com.google.ads.interactivemedia.v3.internal;

import android.os.Handler;
/* loaded from: classes2.dex */
final class uh<T> {
    private final Handler a;
    private final T b;
    private boolean c;

    public uh(Handler handler, T t) {
        this.a = handler;
        this.b = t;
    }

    public final void a() {
        this.c = true;
    }

    public final /* synthetic */ void b(ug ugVar) {
        if (!this.c) {
            ugVar.a(this.b);
        }
    }

    public final void a(final ug<T> ugVar) {
        this.a.post(new Runnable(this, ugVar) { // from class: com.google.ads.interactivemedia.v3.internal.ui
            private final uh a;
            private final ug b;

            {
                this.a = this;
                this.b = ugVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.b(this.b);
            }
        });
    }
}
