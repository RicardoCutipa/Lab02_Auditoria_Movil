package o;

import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes2.dex */
public final class ou3 extends av3 implements Iterable {
    public final ArrayList a = new ArrayList();

    @Override // o.av3
    public boolean a() {
        return s().a();
    }

    @Override // o.av3
    public byte b() {
        return s().b();
    }

    @Override // o.av3
    public double c() {
        return s().c();
    }

    @Override // o.av3
    public float d() {
        return s().d();
    }

    @Override // o.av3
    public int e() {
        return s().e();
    }

    public boolean equals(Object obj) {
        if (obj != this && (!(obj instanceof ou3) || !((ou3) obj).a.equals(this.a))) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // o.av3
    public long i() {
        return s().i();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.a.iterator();
    }

    @Override // o.av3
    public short j() {
        return s().j();
    }

    @Override // o.av3
    public String k() {
        return s().k();
    }

    public void p(av3 av3Var) {
        if (av3Var == null) {
            av3Var = lv3.a;
        }
        this.a.add(av3Var);
    }

    public void q(ou3 ou3Var) {
        this.a.addAll(ou3Var.a);
    }

    public av3 r(int i) {
        return (av3) this.a.get(i);
    }

    public final av3 s() {
        int size = this.a.size();
        if (size == 1) {
            return (av3) this.a.get(0);
        }
        throw new IllegalStateException("Array must have size 1, but has size " + size);
    }

    public int size() {
        return this.a.size();
    }

    public av3 t(int i) {
        return (av3) this.a.remove(i);
    }
}
