package o;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
/* loaded from: classes4.dex */
public class u42 {
    public final Object a;
    public final Method b;
    public final int c;
    public boolean d = true;

    public u42(Object obj, Method method) {
        if (obj != null) {
            if (method != null) {
                this.a = obj;
                this.b = method;
                method.setAccessible(true);
                this.c = ((method.hashCode() + 31) * 31) + obj.hashCode();
                return;
            }
            throw new NullPointerException("EventHandler method cannot be null.");
        }
        throw new NullPointerException("EventHandler target cannot be null.");
    }

    public void a(Object obj) {
        if (this.d) {
            try {
                this.b.invoke(this.a, obj);
                return;
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e2) {
                if (e2.getCause() instanceof Error) {
                    throw ((Error) e2.getCause());
                }
                throw e2;
            }
        }
        throw new IllegalStateException(toString() + " has been invalidated and can no longer handle events.");
    }

    public void b() {
        this.d = false;
    }

    public boolean c() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        u42 u42Var = (u42) obj;
        if (this.b.equals(u42Var.b) && this.a == u42Var.a) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.c;
    }

    public String toString() {
        return "[EventHandler " + this.b + "]";
    }
}
