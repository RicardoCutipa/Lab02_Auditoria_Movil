package o;

import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes2.dex */
public class o14 implements b76 {
    public volatile Set b = null;
    public volatile Set a = Collections.newSetFromMap(new ConcurrentHashMap());

    public o14(Collection collection) {
        this.a.addAll(collection);
    }

    public static o14 b(Collection collection) {
        return new o14((Set) collection);
    }

    public synchronized void a(b76 b76Var) {
        try {
            if (this.b == null) {
                this.a.add(b76Var);
            } else {
                this.b.add(b76Var.get());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // o.b76
    /* renamed from: c */
    public Set get() {
        if (this.b == null) {
            synchronized (this) {
                try {
                    if (this.b == null) {
                        this.b = Collections.newSetFromMap(new ConcurrentHashMap());
                        d();
                    }
                } finally {
                }
            }
        }
        return Collections.unmodifiableSet(this.b);
    }

    public final synchronized void d() {
        try {
            for (b76 b76Var : this.a) {
                this.b.add(b76Var.get());
            }
            this.a = null;
        } catch (Throwable th) {
            throw th;
        }
    }
}
