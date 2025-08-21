package com.google.firebase.remoteconfig.internal;

import o.am2;
import o.bm2;
/* loaded from: classes2.dex */
public class c implements am2 {
    public final long a;
    public final int b;
    public final bm2 c;

    /* loaded from: classes2.dex */
    public static class b {
        public long a;
        public int b;
        public bm2 c;

        public b() {
        }

        public c a() {
            return new c(this.a, this.b, this.c);
        }

        public b b(bm2 bm2Var) {
            this.c = bm2Var;
            return this;
        }

        public b c(int i) {
            this.b = i;
            return this;
        }

        public b d(long j) {
            this.a = j;
            return this;
        }
    }

    public static b b() {
        return new b();
    }

    @Override // o.am2
    public int a() {
        return this.b;
    }

    public c(long j, int i, bm2 bm2Var) {
        this.a = j;
        this.b = i;
        this.c = bm2Var;
    }
}
