package o;

import com.google.firebase.components.DependencyException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes2.dex */
public final class mk6 extends e0 {
    public final Set a;
    public final Set b;
    public final Set c;
    public final Set d;
    public final Set e;
    public final Set f;
    public final my0 g;

    /* loaded from: classes2.dex */
    public static class a implements t96 {
        public final Set a;
        public final t96 b;

        public a(Set set, t96 t96Var) {
            this.a = set;
            this.b = t96Var;
        }
    }

    public mk6(gy0 gy0Var, my0 my0Var) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (mk1 mk1Var : gy0Var.e()) {
            if (mk1Var.e()) {
                if (mk1Var.g()) {
                    hashSet4.add(mk1Var.c());
                } else {
                    hashSet.add(mk1Var.c());
                }
            } else if (mk1Var.d()) {
                hashSet3.add(mk1Var.c());
            } else if (mk1Var.g()) {
                hashSet5.add(mk1Var.c());
            } else {
                hashSet2.add(mk1Var.c());
            }
        }
        if (!gy0Var.i().isEmpty()) {
            hashSet.add(t96.class);
        }
        this.a = Collections.unmodifiableSet(hashSet);
        this.b = Collections.unmodifiableSet(hashSet2);
        this.c = Collections.unmodifiableSet(hashSet3);
        this.d = Collections.unmodifiableSet(hashSet4);
        this.e = Collections.unmodifiableSet(hashSet5);
        this.f = gy0Var.i();
        this.g = my0Var;
    }

    @Override // o.e0, o.my0
    public Object a(Class cls) {
        if (this.a.contains(cls)) {
            Object a2 = this.g.a(cls);
            if (!cls.equals(t96.class)) {
                return a2;
            }
            return new a(this.f, (t96) a2);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", cls));
    }

    @Override // o.my0
    public b76 b(Class cls) {
        if (this.e.contains(cls)) {
            return this.g.b(cls);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", cls));
    }

    @Override // o.e0, o.my0
    public Set c(Class cls) {
        if (this.d.contains(cls)) {
            return this.g.c(cls);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Set<%s>.", cls));
    }

    @Override // o.my0
    public b76 d(Class cls) {
        if (this.b.contains(cls)) {
            return this.g.d(cls);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<%s>.", cls));
    }

    @Override // o.my0
    public pi1 e(Class cls) {
        if (this.c.contains(cls)) {
            return this.g.e(cls);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Deferred<%s>.", cls));
    }
}
