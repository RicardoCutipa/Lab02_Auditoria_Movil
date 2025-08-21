package o;

import java.math.BigDecimal;
import snap.clean.boost.fast.security.master.data.GarbageType;
/* loaded from: classes2.dex */
public class j50 implements uf3 {
    public String a;
    public String b;
    public long c;
    public long d;
    public long e;
    public int f;
    public String g;
    public String h;

    @Override // o.uf3
    public BigDecimal a() {
        return null;
    }

    public String b() {
        return this.h;
    }

    public long c() {
        return this.e;
    }

    public long d() {
        return this.d;
    }

    public long e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if ((obj instanceof j50) && ((j50) obj).z().equals(z())) {
            return true;
        }
        return false;
    }

    public int f() {
        return this.f;
    }

    public String g() {
        return this.g;
    }

    @Override // o.uf3
    public GarbageType getType() {
        return null;
    }

    public String h() {
        return this.b;
    }

    public void i(String str) {
        this.h = str;
    }

    public void j(long j) {
        this.e = j;
    }

    public void k(long j) {
        this.d = j;
    }

    public void l(long j) {
        this.c = j;
    }

    public void m(String str) {
        this.a = str;
    }

    public void n(String str) {
        this.g = str;
    }

    public void o(String str) {
        this.b = str;
    }

    public void p(int i) {
        this.f = i;
    }

    @Override // o.uf3
    public String z() {
        return this.a;
    }
}
