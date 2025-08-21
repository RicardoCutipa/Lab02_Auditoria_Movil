package o;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
/* loaded from: classes5.dex */
public final class hh4 {
    public static final hh4 a;
    public static final fh4 b;

    static {
        hh4 hh4Var = new hh4();
        a = hh4Var;
        rv7.e("kotlinx.coroutines.fast.service.loader", true);
        b = hh4Var.a();
    }

    public final fh4 a() {
        Object next;
        fh4 e;
        try {
            List E = SequencesKt___SequencesKt.E(SequencesKt__SequencesKt.c(ServiceLoader.load(gh4.class, gh4.class.getClassLoader()).iterator()));
            Iterator it2 = E.iterator();
            if (!it2.hasNext()) {
                next = null;
            } else {
                next = it2.next();
                if (it2.hasNext()) {
                    int c = ((gh4) next).c();
                    do {
                        Object next2 = it2.next();
                        int c2 = ((gh4) next2).c();
                        if (c < c2) {
                            next = next2;
                            c = c2;
                        }
                    } while (it2.hasNext());
                }
            }
            gh4 gh4Var = (gh4) next;
            if (gh4Var != null && (e = ih4.e(gh4Var, E)) != null) {
                return e;
            }
            return ih4.b(null, null, 3, null);
        } catch (Throwable th) {
            return ih4.b(th, null, 2, null);
        }
    }
}
