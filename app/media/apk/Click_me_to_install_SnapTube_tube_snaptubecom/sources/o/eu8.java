package o;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Iterator;
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class eu8 {
    private Interpolator c;
    fu8 d;
    private boolean e;
    private long b = -1;
    private final gu8 f = new a();
    final ArrayList<du8> a = new ArrayList<>();

    /* loaded from: classes.dex */
    public class a extends gu8 {
        private boolean a = false;
        private int b = 0;

        public a() {
        }

        @Override // o.gu8, o.fu8
        public void b(View view) {
            int i = this.b + 1;
            this.b = i;
            if (i == eu8.this.a.size()) {
                fu8 fu8Var = eu8.this.d;
                if (fu8Var != null) {
                    fu8Var.b(null);
                }
                d();
            }
        }

        @Override // o.gu8, o.fu8
        public void c(View view) {
            if (this.a) {
                return;
            }
            this.a = true;
            fu8 fu8Var = eu8.this.d;
            if (fu8Var != null) {
                fu8Var.c(null);
            }
        }

        public void d() {
            this.b = 0;
            this.a = false;
            eu8.this.b();
        }
    }

    public void a() {
        if (!this.e) {
            return;
        }
        Iterator<du8> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().c();
        }
        this.e = false;
    }

    public void b() {
        this.e = false;
    }

    public eu8 c(du8 du8Var) {
        if (!this.e) {
            this.a.add(du8Var);
        }
        return this;
    }

    public eu8 d(du8 du8Var, du8 du8Var2) {
        this.a.add(du8Var);
        du8Var2.j(du8Var.d());
        this.a.add(du8Var2);
        return this;
    }

    public eu8 e(long j) {
        if (!this.e) {
            this.b = j;
        }
        return this;
    }

    public eu8 f(Interpolator interpolator) {
        if (!this.e) {
            this.c = interpolator;
        }
        return this;
    }

    public eu8 g(fu8 fu8Var) {
        if (!this.e) {
            this.d = fu8Var;
        }
        return this;
    }

    public void h() {
        if (this.e) {
            return;
        }
        Iterator<du8> it2 = this.a.iterator();
        while (it2.hasNext()) {
            du8 next = it2.next();
            long j = this.b;
            if (j >= 0) {
                next.f(j);
            }
            Interpolator interpolator = this.c;
            if (interpolator != null) {
                next.g(interpolator);
            }
            if (this.d != null) {
                next.h(this.f);
            }
            next.l();
        }
        this.e = true;
    }
}
