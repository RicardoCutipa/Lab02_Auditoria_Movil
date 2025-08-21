package o;

import java.util.List;
import java.util.Set;
/* loaded from: classes5.dex */
public final class k37 implements j37, zf0 {
    public final j37 a;
    public final String b;
    public final Set c;

    public k37(j37 j37Var) {
        cr3.f(j37Var, "original");
        this.a = j37Var;
        this.b = j37Var.i() + '?';
        this.c = kr5.a(j37Var);
    }

    @Override // o.zf0
    public Set a() {
        return this.c;
    }

    @Override // o.j37
    public boolean b() {
        return true;
    }

    @Override // o.j37
    public int c(String str) {
        cr3.f(str, "name");
        return this.a.c(str);
    }

    @Override // o.j37
    public o37 d() {
        return this.a.d();
    }

    @Override // o.j37
    public int e() {
        return this.a.e();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof k37) && cr3.a(this.a, ((k37) obj).a)) {
            return true;
        }
        return false;
    }

    @Override // o.j37
    public String f(int i) {
        return this.a.f(i);
    }

    @Override // o.j37
    public List g(int i) {
        return this.a.g(i);
    }

    @Override // o.j37
    public List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // o.j37
    public j37 h(int i) {
        return this.a.h(i);
    }

    public int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // o.j37
    public String i() {
        return this.b;
    }

    @Override // o.j37
    public boolean isInline() {
        return this.a.isInline();
    }

    @Override // o.j37
    public boolean j(int i) {
        return this.a.j(i);
    }

    public final j37 k() {
        return this.a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('?');
        return sb.toString();
    }
}
