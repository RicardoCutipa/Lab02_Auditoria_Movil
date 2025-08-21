package o;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
/* loaded from: classes2.dex */
public class jb6 extends ib6 {
    public hb6 c;
    public Object d;

    public jb6(hb6 hb6Var, Object obj) {
        if (hb6Var != null) {
            this.c = hb6Var;
            this.d = obj;
            return;
        }
        throw new IllegalArgumentException("reflectClass can't be null");
    }

    @Override // o.ib6
    public /* bridge */ /* synthetic */ Object a(String str, Object[] objArr) {
        return super.a(str, objArr);
    }

    @Override // o.ib6
    public /* bridge */ /* synthetic */ Object b(hb6 hb6Var, String str, Object[] objArr) {
        return super.b(hb6Var, str, objArr);
    }

    @Override // o.ib6
    public /* bridge */ /* synthetic */ Field c(hb6 hb6Var, String str) {
        return super.c(hb6Var, str);
    }

    @Override // o.ib6
    public Object d() {
        return this.d;
    }

    @Override // o.ib6
    public /* bridge */ /* synthetic */ Method e(hb6 hb6Var, String str, Class[] clsArr) {
        return super.e(hb6Var, str, clsArr);
    }

    @Override // o.ib6
    public hb6 f() {
        return this.c;
    }

    @Override // o.ib6
    public /* bridge */ /* synthetic */ Object g(String str) {
        return super.g(str);
    }

    @Override // o.ib6
    public /* bridge */ /* synthetic */ Object h(hb6 hb6Var, String str) {
        return super.h(hb6Var, str);
    }

    public jb6(Class cls, Object obj) {
        this(new hb6(cls), obj);
    }

    public jb6(String str, ClassLoader classLoader, Object obj) {
        this(new hb6(str, classLoader), obj);
    }

    public jb6(String str, Object obj) {
        this(str, null, obj);
    }

    public jb6(Object obj) {
        if (obj != null) {
            this.c = new hb6(obj.getClass());
            this.d = obj;
            return;
        }
        throw new IllegalArgumentException("instance can't be null");
    }
}
