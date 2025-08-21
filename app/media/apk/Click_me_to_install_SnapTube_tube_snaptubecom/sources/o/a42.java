package o;

import androidx.room.RoomDatabase;
/* loaded from: classes.dex */
public abstract class a42 extends n87 {
    public a42(RoomDatabase roomDatabase) {
        super(roomDatabase);
    }

    public abstract void g(mt7 mt7Var, Object obj);

    public final int h(Object obj) {
        mt7 a = a();
        try {
            g(a, obj);
            return a.H();
        } finally {
            f(a);
        }
    }

    public final int i(Iterable iterable) {
        mt7 a = a();
        try {
            int i = 0;
            for (Object obj : iterable) {
                g(a, obj);
                i += a.H();
            }
            return i;
        } finally {
            f(a);
        }
    }
}
