package o;

import android.os.Bundle;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavDestination;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.collections.CollectionsKt___CollectionsKt;
/* loaded from: classes.dex */
public abstract class q25 {
    public final ReentrantLock a = new ReentrantLock(true);
    public final hz4 b;
    public final hz4 c;
    public boolean d;
    public final dn7 e;
    public final dn7 f;

    public q25() {
        hz4 a = en7.a(vu0.j());
        this.b = a;
        hz4 a2 = en7.a(h57.e());
        this.c = a2;
        this.e = mo2.b(a);
        this.f = mo2.b(a2);
    }

    public abstract NavBackStackEntry a(NavDestination navDestination, Bundle bundle);

    public final dn7 b() {
        return this.e;
    }

    public final dn7 c() {
        return this.f;
    }

    public final boolean d() {
        return this.d;
    }

    public void e(NavBackStackEntry navBackStackEntry) {
        cr3.f(navBackStackEntry, "entry");
        hz4 hz4Var = this.c;
        hz4Var.setValue(i57.k((Set) hz4Var.getValue(), navBackStackEntry));
    }

    public void f(NavBackStackEntry navBackStackEntry) {
        cr3.f(navBackStackEntry, "backStackEntry");
        hz4 hz4Var = this.b;
        hz4Var.setValue(CollectionsKt___CollectionsKt.s0(CollectionsKt___CollectionsKt.q0((Iterable) hz4Var.getValue(), CollectionsKt___CollectionsKt.k0((List) this.b.getValue())), navBackStackEntry));
    }

    public void g(NavBackStackEntry navBackStackEntry, boolean z) {
        cr3.f(navBackStackEntry, "popUpTo");
        ReentrantLock reentrantLock = this.a;
        reentrantLock.lock();
        try {
            hz4 hz4Var = this.b;
            ArrayList arrayList = new ArrayList();
            for (Object obj : (Iterable) hz4Var.getValue()) {
                if (!(!cr3.a((NavBackStackEntry) obj, navBackStackEntry))) {
                    break;
                }
                arrayList.add(obj);
            }
            hz4Var.setValue(arrayList);
            dd8 dd8Var = dd8.a;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public void h(NavBackStackEntry navBackStackEntry) {
        cr3.f(navBackStackEntry, "backStackEntry");
        ReentrantLock reentrantLock = this.a;
        reentrantLock.lock();
        try {
            hz4 hz4Var = this.b;
            hz4Var.setValue(CollectionsKt___CollectionsKt.s0((Collection) hz4Var.getValue(), navBackStackEntry));
            dd8 dd8Var = dd8.a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void i(boolean z) {
        this.d = z;
    }
}
