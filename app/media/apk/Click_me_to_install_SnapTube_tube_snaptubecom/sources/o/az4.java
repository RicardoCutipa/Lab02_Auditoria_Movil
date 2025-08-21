package o;

import androidx.paging.LoadType;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.concurrent.CopyOnWriteArrayList;
import o.c54;
/* loaded from: classes.dex */
public final class az4 {
    public boolean a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public c54 c;
    public c54 d;
    public c54 e;
    public d54 f;
    public d54 g;
    public final hz4 h;
    public final io2 i;

    public az4() {
        c54.c.a aVar = c54.c.b;
        this.c = aVar.b();
        this.d = aVar.b();
        this.e = aVar.b();
        this.f = d54.d.a();
        hz4 a = en7.a(null);
        this.h = a;
        this.i = mo2.u(a);
    }

    public final void a(vu2 vu2Var) {
        cr3.f(vu2Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.b.add(vu2Var);
        mv0 j = j();
        if (j != null) {
            vu2Var.invoke(j);
        }
    }

    public final c54 b(c54 c54Var, c54 c54Var2, c54 c54Var3, c54 c54Var4) {
        if (c54Var4 == null) {
            return c54Var3;
        }
        if (!(c54Var instanceof c54.b) || (((c54Var2 instanceof c54.c) && (c54Var4 instanceof c54.c)) || (c54Var4 instanceof c54.a))) {
            return c54Var4;
        }
        return c54Var;
    }

    public final c54 c(LoadType loadType, boolean z) {
        d54 d54Var;
        cr3.f(loadType, "type");
        if (z) {
            d54Var = this.g;
        } else {
            d54Var = this.f;
        }
        if (d54Var == null) {
            return null;
        }
        return d54Var.d(loadType);
    }

    public final io2 d() {
        return this.i;
    }

    public final d54 e() {
        return this.g;
    }

    public final d54 f() {
        return this.f;
    }

    public final void g(vu2 vu2Var) {
        cr3.f(vu2Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.b.remove(vu2Var);
    }

    public final void h(d54 d54Var, d54 d54Var2) {
        cr3.f(d54Var, "sourceLoadStates");
        this.a = true;
        this.f = d54Var;
        this.g = d54Var2;
        k();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
        if (o.cr3.a(r4, r5) == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0026, code lost:
        if (o.cr3.a(r4, r5) == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean i(androidx.paging.LoadType r4, boolean r5, o.c54 r6) {
        /*
            r3 = this;
            java.lang.String r0 = "type"
            o.cr3.f(r4, r0)
            java.lang.String r0 = "state"
            o.cr3.f(r6, r0)
            r0 = 1
            r3.a = r0
            r1 = 0
            if (r5 == 0) goto L2b
            o.d54 r5 = r3.g
            if (r5 != 0) goto L1b
            o.d54$a r2 = o.d54.d
            o.d54 r2 = r2.a()
            goto L1c
        L1b:
            r2 = r5
        L1c:
            o.d54 r4 = r2.h(r4, r6)
            r3.g = r4
            boolean r4 = o.cr3.a(r4, r5)
            if (r4 != 0) goto L29
            goto L39
        L29:
            r0 = 0
            goto L39
        L2b:
            o.d54 r5 = r3.f
            o.d54 r4 = r5.h(r4, r6)
            r3.f = r4
            boolean r4 = o.cr3.a(r4, r5)
            if (r4 != 0) goto L29
        L39:
            r3.k()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.az4.i(androidx.paging.LoadType, boolean, o.c54):boolean");
    }

    public final mv0 j() {
        if (!this.a) {
            return null;
        }
        return new mv0(this.c, this.d, this.e, this.f, this.g);
    }

    public final void k() {
        c54 g;
        c54 f;
        c54 c54Var = this.c;
        c54 g2 = this.f.g();
        c54 g3 = this.f.g();
        d54 d54Var = this.g;
        c54 c54Var2 = null;
        if (d54Var == null) {
            g = null;
        } else {
            g = d54Var.g();
        }
        this.c = b(c54Var, g2, g3, g);
        c54 c54Var3 = this.d;
        c54 g4 = this.f.g();
        c54 f2 = this.f.f();
        d54 d54Var2 = this.g;
        if (d54Var2 == null) {
            f = null;
        } else {
            f = d54Var2.f();
        }
        this.d = b(c54Var3, g4, f2, f);
        c54 c54Var4 = this.e;
        c54 g5 = this.f.g();
        c54 e = this.f.e();
        d54 d54Var3 = this.g;
        if (d54Var3 != null) {
            c54Var2 = d54Var3.e();
        }
        this.e = b(c54Var4, g5, e, c54Var2);
        mv0 j = j();
        if (j != null) {
            this.h.setValue(j);
            for (vu2 vu2Var : this.b) {
                vu2Var.invoke(j);
            }
        }
    }
}
