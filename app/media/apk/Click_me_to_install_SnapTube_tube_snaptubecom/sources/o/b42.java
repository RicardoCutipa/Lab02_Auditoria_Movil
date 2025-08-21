package o;

import androidx.room.RoomDatabase;
/* loaded from: classes.dex */
public abstract class b42 extends n87 {
    public b42(RoomDatabase roomDatabase) {
        super(roomDatabase);
    }

    public abstract void g(mt7 mt7Var, Object obj);

    public final void h(Iterable iterable) {
        mt7 a = a();
        try {
            for (Object obj : iterable) {
                g(a, obj);
                a.T();
            }
        } finally {
            f(a);
        }
    }

    public final void i(Object obj) {
        mt7 a = a();
        try {
            g(a, obj);
            a.T();
        } finally {
            f(a);
        }
    }

    public final void j(Object[] objArr) {
        mt7 a = a();
        try {
            for (Object obj : objArr) {
                g(a, obj);
                a.T();
            }
        } finally {
            f(a);
        }
    }

    public final long k(Object obj) {
        mt7 a = a();
        try {
            g(a, obj);
            return a.T();
        } finally {
            f(a);
        }
    }
}
