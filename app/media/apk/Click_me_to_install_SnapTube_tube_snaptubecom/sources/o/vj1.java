package o;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.List;
import o.tj1;
/* loaded from: classes5.dex */
public class vj1 {
    public static vj1 i;
    public Context a;
    public tj1 b;
    public b c;
    public boolean d = false;
    public boolean e = false;
    public HashMap f = new HashMap();
    public final HashMap g = new HashMap();
    public boolean h = false;

    /* loaded from: classes5.dex */
    public class a implements tj1.a {
        public a() {
        }

        @Override // o.tj1.a
        public void a(boolean z) {
            if (vj1.this.c != null) {
                vj1.this.c.a(z);
            }
            vj1.this.d = false;
        }

        @Override // o.tj1.a
        public void b(uf3 uf3Var, boolean z) {
            if (vj1.this.c != null) {
                vj1.this.c.b(uf3Var, z);
            }
            vj1.this.l(uf3Var);
        }

        @Override // o.tj1.a
        public void onStart() {
            if (vj1.this.c != null) {
                vj1.this.c.c();
            }
            vj1.this.d = true;
            vj1.this.e = true;
        }
    }

    /* loaded from: classes5.dex */
    public interface b {
        void a(boolean z);

        void b(uf3 uf3Var, boolean z);

        void c();
    }

    public vj1(Context context) {
        this.a = context.getApplicationContext();
    }

    public static vj1 h() {
        if (i == null) {
            synchronized (vt6.class) {
                try {
                    if (i == null) {
                        i = new vj1(s20.a.a());
                    }
                } finally {
                }
            }
        }
        return i;
    }

    public void e() {
        tj1 tj1Var = this.b;
        if (tj1Var != null) {
            if (!tj1Var.isCancelled()) {
                this.b.cancel(true);
            }
            this.b = null;
        }
        this.e = false;
        this.d = false;
        this.h = false;
    }

    public HashMap f() {
        return this.g;
    }

    public HashMap g() {
        return this.f;
    }

    public boolean i() {
        return this.h;
    }

    public boolean j() {
        return this.e;
    }

    public boolean k() {
        return this.d;
    }

    public final void l(uf3 uf3Var) {
        long j;
        String str;
        if (uf3Var.a() != null) {
            j = uf3Var.a().longValue();
        } else {
            j = 0;
        }
        if (uf3Var.getType() != null) {
            str = uf3Var.getType().getStringValue();
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            if (this.f.get(str) != null) {
                j += ((Long) this.f.get(str)).longValue();
            }
            int i2 = 1;
            if (this.g.get(str) != null) {
                i2 = 1 + ((Integer) this.g.get(str)).intValue();
            }
            this.f.put(str, Long.valueOf(j));
            this.g.put(str, Integer.valueOf(i2));
        }
    }

    public void m() {
        this.c = null;
    }

    public void n(boolean z) {
        this.h = z;
    }

    public void o(b bVar) {
        this.c = bVar;
    }

    public void p(List list) {
        this.f.clear();
        this.g.clear();
        tj1 tj1Var = new tj1(new a());
        this.b = tj1Var;
        tj1Var.execute(list);
    }
}
