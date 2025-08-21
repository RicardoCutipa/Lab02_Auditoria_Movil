package o;

import java.util.List;
import kotlin.KotlinNothingValueException;
import o.j37;
/* loaded from: classes5.dex */
public final class t36 implements j37 {
    public final String a;
    public final r36 b;

    public t36(String str, r36 r36Var) {
        cr3.f(str, "serialName");
        cr3.f(r36Var, "kind");
        this.a = str;
        this.b = r36Var;
    }

    public final Void a() {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // o.j37
    public boolean b() {
        return j37.a.c(this);
    }

    @Override // o.j37
    public int c(String str) {
        cr3.f(str, "name");
        a();
        throw new KotlinNothingValueException();
    }

    @Override // o.j37
    public int e() {
        return 0;
    }

    @Override // o.j37
    public String f(int i) {
        a();
        throw new KotlinNothingValueException();
    }

    @Override // o.j37
    public List g(int i) {
        a();
        throw new KotlinNothingValueException();
    }

    @Override // o.j37
    public List getAnnotations() {
        return j37.a.a(this);
    }

    @Override // o.j37
    public j37 h(int i) {
        a();
        throw new KotlinNothingValueException();
    }

    @Override // o.j37
    public String i() {
        return this.a;
    }

    @Override // o.j37
    public boolean isInline() {
        return j37.a.b(this);
    }

    @Override // o.j37
    public boolean j(int i) {
        a();
        throw new KotlinNothingValueException();
    }

    @Override // o.j37
    /* renamed from: k */
    public r36 d() {
        return this.b;
    }

    public String toString() {
        return "PrimitiveDescriptor(" + i() + ')';
    }
}
