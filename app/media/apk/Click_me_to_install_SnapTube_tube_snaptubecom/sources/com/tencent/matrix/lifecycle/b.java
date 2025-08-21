package com.tencent.matrix.lifecycle;

import o.ag3;
import o.cr3;
import o.j24;
import o.ng3;
import o.pg3;
import o.td5;
/* loaded from: classes4.dex */
public abstract class b {

    /* loaded from: classes4.dex */
    public static final class a implements pg3 {
        public final /* synthetic */ pg3 a;

        /* renamed from: com.tencent.matrix.lifecycle.b$a$a */
        /* loaded from: classes4.dex */
        public final class C0471a implements ng3, ag3 {
            public final ng3 a;
            public final /* synthetic */ a b;

            public C0471a(a aVar, ng3 ng3Var) {
                cr3.f(ng3Var, "origin");
                this.b = aVar;
                this.a = ng3Var;
            }

            @Override // o.ag3
            public boolean c() {
                ng3 ng3Var = this.a;
                if (ng3Var instanceof ag3) {
                    return ((ag3) ng3Var).c();
                }
                return false;
            }

            @Override // o.ng3
            public void d() {
                this.a.e();
            }

            @Override // o.ng3
            public void e() {
                this.a.d();
            }

            public boolean equals(Object obj) {
                if (obj instanceof C0471a) {
                    return cr3.a(this.a, ((C0471a) obj).a);
                }
                return false;
            }

            public int hashCode() {
                return this.a.hashCode();
            }

            public String toString() {
                return this.a.toString();
            }
        }

        public a(pg3 pg3Var) {
            this.a = pg3Var;
        }

        @Override // o.mg3
        public void a(ng3 ng3Var) {
            cr3.f(ng3Var, "observer");
            this.a.a(b(ng3Var));
        }

        public final C0471a b(ng3 ng3Var) {
            return new C0471a(this, ng3Var);
        }

        @Override // o.og3
        public boolean f() {
            return !this.a.f();
        }
    }

    /* renamed from: com.tencent.matrix.lifecycle.b$b */
    /* loaded from: classes4.dex */
    public static final class C0472b extends com.tencent.matrix.lifecycle.a {
        public final /* synthetic */ pg3 d;
        public final /* synthetic */ boolean e;

        /* renamed from: com.tencent.matrix.lifecycle.b$b$a */
        /* loaded from: classes4.dex */
        public static final class a implements ng3, ag3 {
            public a() {
                C0472b.this = r1;
            }

            @Override // o.ag3
            public boolean c() {
                return C0472b.this.e;
            }

            @Override // o.ng3
            public void d() {
                C0472b.this.n();
            }

            @Override // o.ng3
            public void e() {
                C0472b.this.o();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0472b(pg3 pg3Var, boolean z, boolean z2) {
            super(z2);
            this.d = pg3Var;
            this.e = z;
            pg3Var.a(new a());
        }
    }

    public static final boolean b(td5 td5Var, j24 j24Var) {
        boolean z;
        if (j24Var != null) {
            z = td5Var.d(j24Var);
        } else {
            z = td5Var instanceof AutoReleaseObserverWrapper;
        }
        if (!z) {
            return false;
        }
        throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
    }

    public static final pg3 c(pg3 pg3Var) {
        cr3.f(pg3Var, "$this$reverse");
        return new a(pg3Var);
    }

    public static final pg3 d(pg3 pg3Var, boolean z) {
        cr3.f(pg3Var, "$this$shadow");
        return new C0472b(pg3Var, z, z);
    }
}
