package o;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
/* loaded from: classes4.dex */
public class j52 {
    public final Object a;
    public final Method b;
    public final int c;
    public boolean d = true;

    public j52(Object obj, Method method) {
        if (obj != null) {
            if (method != null) {
                this.a = obj;
                this.b = method;
                method.setAccessible(true);
                this.c = ((method.hashCode() + 31) * 31) + obj.hashCode();
                return;
            }
            throw new NullPointerException("EventProducer method cannot be null.");
        }
        throw new NullPointerException("EventProducer target cannot be null.");
    }

    public void a() {
        this.d = false;
    }

    public boolean b() {
        return this.d;
    }

    public Object c() {
        if (this.d) {
            try {
                return this.b.invoke(this.a, null);
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e2) {
                if (e2.getCause() instanceof Error) {
                    throw ((Error) e2.getCause());
                }
                throw e2;
            }
        }
        throw new IllegalStateException(toString() + " has been invalidated and can no longer produce events.");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        j52 j52Var = (j52) obj;
        if (this.b.equals(j52Var.b) && this.a == j52Var.a) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.c;
    }

    public String toString() {
        return "[EventProducer " + this.b + "]";
    }
}
