package o;

import androidx.room.RoomDatabase;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public abstract class n87 {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final RoomDatabase b;
    public volatile mt7 c;

    public n87(RoomDatabase roomDatabase) {
        this.b = roomDatabase;
    }

    public mt7 a() {
        b();
        return e(this.a.compareAndSet(false, true));
    }

    public void b() {
        this.b.assertNotMainThread();
    }

    public final mt7 c() {
        return this.b.compileStatement(d());
    }

    public abstract String d();

    public final mt7 e(boolean z) {
        if (z) {
            if (this.c == null) {
                this.c = c();
            }
            return this.c;
        }
        return c();
    }

    public void f(mt7 mt7Var) {
        if (mt7Var == this.c) {
            this.a.set(false);
        }
    }
}
