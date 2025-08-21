package com.google.android.exoplayer2.source;

import android.os.Handler;
import o.dg;
import o.r78;
/* loaded from: classes2.dex */
public interface g {

    /* loaded from: classes2.dex */
    public static final class a {
        public final Object a;
        public final int b;
        public final int c;
        public final long d;
        public final int e;

        public a(Object obj) {
            this(obj, -1L);
        }

        public a a(Object obj) {
            if (this.a.equals(obj)) {
                return this;
            }
            return new a(obj, this.b, this.c, this.d, this.e);
        }

        public boolean b() {
            if (this.b != -1) {
                return true;
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.a.equals(aVar.a) && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d && this.e == aVar.e) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return ((((((((527 + this.a.hashCode()) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
        }

        public a(Object obj, long j) {
            this(obj, -1, -1, j, -1);
        }

        public a(Object obj, long j, int i) {
            this(obj, -1, -1, j, i);
        }

        public a(Object obj, int i, int i2, long j) {
            this(obj, i, i2, j, -1);
        }

        public a(Object obj, int i, int i2, long j, int i3) {
            this.a = obj;
            this.b = i;
            this.c = i2;
            this.d = j;
            this.e = i3;
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void b(g gVar, com.google.android.exoplayer2.k kVar);
    }

    void a(b bVar);

    void d(Handler handler, h hVar);

    void f(h hVar);

    void g(f fVar);

    void h(b bVar);

    void j(b bVar);

    f l(a aVar, dg dgVar, long j);

    void m(b bVar, r78 r78Var);

    void maybeThrowSourceInfoRefreshError();
}
