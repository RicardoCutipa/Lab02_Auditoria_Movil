package n1;

import java.util.Iterator;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class j4 implements k4 {
    @Override // n1.k4
    public final i4 a(Object obj, Object obj2) {
        i4 i4Var = (i4) obj;
        i4 i4Var2 = (i4) obj2;
        if (!i4Var2.isEmpty()) {
            if (!i4Var.f2878a) {
                i4Var = i4Var.isEmpty() ? new i4() : new i4(i4Var);
            }
            i4Var.c();
            if (!i4Var2.isEmpty()) {
                i4Var.putAll(i4Var2);
            }
        }
        return i4Var;
    }

    @Override // n1.k4
    public final i4 f() {
        i4 i4Var = i4.f2877b;
        if (i4Var.isEmpty()) {
            return new i4();
        }
        return new i4(i4Var);
    }

    @Override // n1.k4
    public final i4 g(Object obj) {
        return (i4) obj;
    }

    @Override // n1.k4
    public final boolean h(Object obj) {
        if (!((i4) obj).f2878a) {
            return true;
        }
        return false;
    }

    @Override // n1.k4
    public final i4 i(Object obj) {
        return (i4) obj;
    }

    @Override // n1.k4
    public final void j(Object obj) {
        g4 g4Var = (g4) obj;
        throw new NoSuchMethodError();
    }

    @Override // n1.k4
    public final Object k(Object obj) {
        ((i4) obj).f2878a = false;
        return obj;
    }

    @Override // n1.k4
    /* renamed from: a  reason: collision with other method in class */
    public final void mo2a(Object obj, Object obj2) {
        i4 i4Var = (i4) obj;
        g4 g4Var = (g4) obj2;
        if (i4Var.isEmpty()) {
            return;
        }
        Iterator it = i4Var.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }
}
