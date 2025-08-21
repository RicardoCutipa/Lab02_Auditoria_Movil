package androidx.room;

import java.util.concurrent.Callable;
import o.cr3;
import o.io2;
import o.mo2;
import o.nf1;
/* loaded from: classes.dex */
public abstract class CoroutinesRoom {
    public static final Companion a = new Companion(null);

    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        public final io2 a(RoomDatabase roomDatabase, boolean z, String[] strArr, Callable callable) {
            cr3.f(roomDatabase, "db");
            cr3.f(strArr, "tableNames");
            cr3.f(callable, "callable");
            return mo2.E(new CoroutinesRoom$Companion$createFlow$1(z, roomDatabase, strArr, callable, null));
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    public static final io2 a(RoomDatabase roomDatabase, boolean z, String[] strArr, Callable callable) {
        return a.a(roomDatabase, z, strArr, callable);
    }
}
