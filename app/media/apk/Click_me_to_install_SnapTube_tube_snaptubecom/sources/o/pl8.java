package o;

import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
/* loaded from: classes.dex */
public abstract class pl8 {
    public final mt a;
    public final mt b;
    public final mt c;

    public pl8(mt mtVar, mt mtVar2, mt mtVar3) {
        this.a = mtVar;
        this.b = mtVar2;
        this.c = mtVar3;
    }

    public abstract void A(byte[] bArr);

    public void B(byte[] bArr, int i) {
        w(i);
        A(bArr);
    }

    public abstract void C(CharSequence charSequence);

    public void D(CharSequence charSequence, int i) {
        w(i);
        C(charSequence);
    }

    public abstract void E(int i);

    public void F(int i, int i2) {
        w(i2);
        E(i);
    }

    public abstract void G(Parcelable parcelable);

    public void H(Parcelable parcelable, int i) {
        w(i);
        G(parcelable);
    }

    public abstract void I(String str);

    public void J(String str, int i) {
        w(i);
        I(str);
    }

    public void K(rl8 rl8Var, pl8 pl8Var) {
        try {
            e(rl8Var.getClass()).invoke(null, rl8Var, pl8Var);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
        }
    }

    public void L(rl8 rl8Var) {
        if (rl8Var == null) {
            I(null);
            return;
        }
        N(rl8Var);
        pl8 b = b();
        K(rl8Var, b);
        b.a();
    }

    public void M(rl8 rl8Var, int i) {
        w(i);
        L(rl8Var);
    }

    public final void N(rl8 rl8Var) {
        try {
            I(c(rl8Var.getClass()).getName());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(rl8Var.getClass().getSimpleName() + " does not have a Parcelizer", e);
        }
    }

    public abstract void a();

    public abstract pl8 b();

    public final Class c(Class cls) {
        Class cls2 = (Class) this.c.get(cls.getName());
        if (cls2 == null) {
            Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
            this.c.put(cls.getName(), cls3);
            return cls3;
        }
        return cls2;
    }

    public final Method d(String str) {
        Method method = (Method) this.a.get(str);
        if (method == null) {
            Method declaredMethod = Class.forName(str, true, pl8.class.getClassLoader()).getDeclaredMethod("read", pl8.class);
            this.a.put(str, declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    public final Method e(Class cls) {
        Method method = (Method) this.b.get(cls.getName());
        if (method == null) {
            Method declaredMethod = c(cls).getDeclaredMethod("write", cls, pl8.class);
            this.b.put(cls.getName(), declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    public boolean f() {
        return false;
    }

    public abstract boolean g();

    public boolean h(boolean z, int i) {
        if (!m(i)) {
            return z;
        }
        return g();
    }

    public abstract byte[] i();

    public byte[] j(byte[] bArr, int i) {
        if (!m(i)) {
            return bArr;
        }
        return i();
    }

    public abstract CharSequence k();

    public CharSequence l(CharSequence charSequence, int i) {
        if (!m(i)) {
            return charSequence;
        }
        return k();
    }

    public abstract boolean m(int i);

    public rl8 n(String str, pl8 pl8Var) {
        try {
            return (rl8) d(str).invoke(null, pl8Var);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
        }
    }

    public abstract int o();

    public int p(int i, int i2) {
        if (!m(i2)) {
            return i;
        }
        return o();
    }

    public abstract Parcelable q();

    public Parcelable r(Parcelable parcelable, int i) {
        if (!m(i)) {
            return parcelable;
        }
        return q();
    }

    public abstract String s();

    public String t(String str, int i) {
        if (!m(i)) {
            return str;
        }
        return s();
    }

    public rl8 u() {
        String s = s();
        if (s == null) {
            return null;
        }
        return n(s, b());
    }

    public rl8 v(rl8 rl8Var, int i) {
        if (!m(i)) {
            return rl8Var;
        }
        return u();
    }

    public abstract void w(int i);

    public abstract void y(boolean z);

    public void z(boolean z, int i) {
        w(i);
        y(z);
    }

    public void x(boolean z, boolean z2) {
    }
}
