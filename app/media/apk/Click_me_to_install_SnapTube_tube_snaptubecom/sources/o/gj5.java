package o;

import java.util.NoSuchElementException;
/* loaded from: classes2.dex */
public final class gj5 {
    public final Object a;

    public gj5() {
        this.a = null;
    }

    public static gj5 a() {
        return new gj5();
    }

    public static gj5 b(Object obj) {
        if (obj == null) {
            return a();
        }
        return e(obj);
    }

    public static gj5 e(Object obj) {
        return new gj5(obj);
    }

    public Object c() {
        Object obj = this.a;
        if (obj != null) {
            return obj;
        }
        throw new NoSuchElementException("No value present");
    }

    public boolean d() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public gj5(Object obj) {
        if (obj != null) {
            this.a = obj;
            return;
        }
        throw new NullPointerException("value for optional is empty.");
    }
}
