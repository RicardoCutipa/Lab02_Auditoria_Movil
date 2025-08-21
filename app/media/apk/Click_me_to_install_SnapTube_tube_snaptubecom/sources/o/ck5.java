package o;

import androidx.paging.DiffingChangePayload;
/* loaded from: classes.dex */
public final class ck5 {
    public static final ck5 a = new ck5();

    /* loaded from: classes.dex */
    public static final class a implements c44 {
        public static final C0504a i = new C0504a(null);
        public final fc5 a;
        public final fc5 b;
        public final c44 c;
        public int d;
        public int e;
        public int f;
        public int g;
        public int h;

        /* renamed from: o.ck5$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0504a {
            public C0504a() {
            }

            public /* synthetic */ C0504a(nf1 nf1Var) {
                this();
            }
        }

        public a(fc5 fc5Var, fc5 fc5Var2, c44 c44Var) {
            cr3.f(fc5Var, "oldList");
            cr3.f(fc5Var2, "newList");
            cr3.f(c44Var, "callback");
            this.a = fc5Var;
            this.b = fc5Var2;
            this.c = c44Var;
            this.d = fc5Var.c();
            this.e = fc5Var.d();
            this.f = fc5Var.b();
            this.g = 1;
            this.h = 1;
        }

        public final boolean b(int i2, int i3) {
            if (i2 < this.f || this.h == 2) {
                return false;
            }
            int min = Math.min(i3, this.e);
            if (min > 0) {
                this.h = 3;
                this.c.onChanged(this.d + i2, min, DiffingChangePayload.PLACEHOLDER_TO_ITEM);
                this.e -= min;
            }
            int i4 = i3 - min;
            if (i4 > 0) {
                this.c.onInserted(i2 + min + this.d, i4);
                return true;
            }
            return true;
        }

        public final boolean c(int i2, int i3) {
            if (i2 > 0 || this.g == 2) {
                return false;
            }
            int min = Math.min(i3, this.d);
            if (min > 0) {
                this.g = 3;
                this.c.onChanged((0 - min) + this.d, min, DiffingChangePayload.PLACEHOLDER_TO_ITEM);
                this.d -= min;
            }
            int i4 = i3 - min;
            if (i4 > 0) {
                this.c.onInserted(this.d, i4);
                return true;
            }
            return true;
        }

        public final boolean d(int i2, int i3) {
            if (i2 + i3 < this.f || this.h == 3) {
                return false;
            }
            int c = tb6.c(Math.min(this.b.d() - this.e, i3), 0);
            int i4 = i3 - c;
            if (c > 0) {
                this.h = 2;
                this.c.onChanged(this.d + i2, c, DiffingChangePayload.ITEM_TO_PLACEHOLDER);
                this.e += c;
            }
            if (i4 > 0) {
                this.c.onRemoved(i2 + c + this.d, i4);
                return true;
            }
            return true;
        }

        public final boolean e(int i2, int i3) {
            if (i2 > 0 || this.g == 3) {
                return false;
            }
            int c = tb6.c(Math.min(this.b.c() - this.d, i3), 0);
            int i4 = i3 - c;
            if (i4 > 0) {
                this.c.onRemoved(this.d, i4);
            }
            if (c > 0) {
                this.g = 2;
                this.c.onChanged(this.d, c, DiffingChangePayload.ITEM_TO_PLACEHOLDER);
                this.d += c;
                return true;
            }
            return true;
        }

        public final void f() {
            int min = Math.min(this.a.c(), this.d);
            int c = this.b.c() - this.d;
            if (c > 0) {
                if (min > 0) {
                    this.c.onChanged(0, min, DiffingChangePayload.PLACEHOLDER_POSITION_CHANGE);
                }
                this.c.onInserted(0, c);
            } else if (c < 0) {
                this.c.onRemoved(0, -c);
                int i2 = min + c;
                if (i2 > 0) {
                    this.c.onChanged(0, i2, DiffingChangePayload.PLACEHOLDER_POSITION_CHANGE);
                }
            }
            this.d = this.b.c();
        }

        public final void g() {
            f();
            h();
        }

        public final void h() {
            boolean z;
            int min = Math.min(this.a.d(), this.e);
            int d = this.b.d();
            int i2 = this.e;
            int i3 = d - i2;
            int i4 = this.d + this.f + i2;
            int i5 = i4 - min;
            if (i5 != this.a.a() - min) {
                z = true;
            } else {
                z = false;
            }
            if (i3 > 0) {
                this.c.onInserted(i4, i3);
            } else if (i3 < 0) {
                this.c.onRemoved(i4 + i3, -i3);
                min += i3;
            }
            if (min > 0 && z) {
                this.c.onChanged(i5, min, DiffingChangePayload.PLACEHOLDER_POSITION_CHANGE);
            }
            this.e = this.b.d();
        }

        @Override // o.c44
        public void onChanged(int i2, int i3, Object obj) {
            this.c.onChanged(i2 + this.d, i3, obj);
        }

        @Override // o.c44
        public void onInserted(int i2, int i3) {
            if (!b(i2, i3) && !c(i2, i3)) {
                this.c.onInserted(i2 + this.d, i3);
            }
            this.f += i3;
        }

        @Override // o.c44
        public void onMoved(int i2, int i3) {
            this.c.onMoved(i2 + this.d, i3 + this.d);
        }

        @Override // o.c44
        public void onRemoved(int i2, int i3) {
            if (!d(i2, i3) && !e(i2, i3)) {
                this.c.onRemoved(i2 + this.d, i3);
            }
            this.f -= i3;
        }
    }

    public final void a(fc5 fc5Var, fc5 fc5Var2, c44 c44Var, ec5 ec5Var) {
        cr3.f(fc5Var, "oldList");
        cr3.f(fc5Var2, "newList");
        cr3.f(c44Var, "callback");
        cr3.f(ec5Var, "diffResult");
        a aVar = new a(fc5Var, fc5Var2, c44Var);
        ec5Var.a().d(aVar);
        aVar.g();
    }
}
