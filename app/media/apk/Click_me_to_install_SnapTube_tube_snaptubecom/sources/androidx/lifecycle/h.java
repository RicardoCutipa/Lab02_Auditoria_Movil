package androidx.lifecycle;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import net.pubnative.mediation.broadcast.MediationEventBus;
import o.at;
import o.cr3;
import o.i24;
import o.j24;
import o.nf1;
import o.ud2;
import o.vq6;
/* loaded from: classes.dex */
public class h extends Lifecycle {
    public static final a j = new a(null);
    public final boolean b;
    public ud2 c;
    public Lifecycle.State d;
    public final WeakReference e;
    public int f;
    public boolean g;
    public boolean h;
    public ArrayList i;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public final Lifecycle.State a(Lifecycle.State state, Lifecycle.State state2) {
            cr3.f(state, "state1");
            if (state2 != null && state2.compareTo(state) < 0) {
                return state2;
            }
            return state;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        public Lifecycle.State a;
        public g b;

        public b(i24 i24Var, Lifecycle.State state) {
            cr3.f(state, "initialState");
            cr3.c(i24Var);
            this.b = i.f(i24Var);
            this.a = state;
        }

        public final void a(j24 j24Var, Lifecycle.Event event) {
            cr3.f(event, NotificationCompat.CATEGORY_EVENT);
            Lifecycle.State targetState = event.getTargetState();
            this.a = h.j.a(this.a, targetState);
            g gVar = this.b;
            cr3.c(j24Var);
            gVar.onStateChanged(j24Var, event);
            this.a = targetState;
        }

        public final Lifecycle.State b() {
            return this.a;
        }
    }

    public h(j24 j24Var, boolean z) {
        this.b = z;
        this.c = new ud2();
        this.d = Lifecycle.State.INITIALIZED;
        this.i = new ArrayList();
        this.e = new WeakReference(j24Var);
    }

    @Override // androidx.lifecycle.Lifecycle
    public void a(i24 i24Var) {
        j24 j24Var;
        boolean z;
        cr3.f(i24Var, "observer");
        g("addObserver");
        Lifecycle.State state = this.d;
        Lifecycle.State state2 = Lifecycle.State.DESTROYED;
        if (state != state2) {
            state2 = Lifecycle.State.INITIALIZED;
        }
        b bVar = new b(i24Var, state2);
        if (((b) this.c.f(i24Var, bVar)) != null || (j24Var = (j24) this.e.get()) == null) {
            return;
        }
        if (this.f == 0 && !this.g) {
            z = false;
        } else {
            z = true;
        }
        Lifecycle.State f = f(i24Var);
        this.f++;
        while (bVar.b().compareTo(f) < 0 && this.c.contains(i24Var)) {
            n(bVar.b());
            Lifecycle.Event c = Lifecycle.Event.Companion.c(bVar.b());
            if (c != null) {
                bVar.a(j24Var, c);
                m();
                f = f(i24Var);
            } else {
                throw new IllegalStateException("no event up from " + bVar.b());
            }
        }
        if (!z) {
            p();
        }
        this.f--;
    }

    @Override // androidx.lifecycle.Lifecycle
    public Lifecycle.State b() {
        return this.d;
    }

    @Override // androidx.lifecycle.Lifecycle
    public void d(i24 i24Var) {
        cr3.f(i24Var, "observer");
        g("removeObserver");
        this.c.g(i24Var);
    }

    public final void e(j24 j24Var) {
        Iterator descendingIterator = this.c.descendingIterator();
        cr3.e(descendingIterator, "observerMap.descendingIterator()");
        while (descendingIterator.hasNext() && !this.h) {
            Map.Entry entry = (Map.Entry) descendingIterator.next();
            cr3.e(entry, "next()");
            i24 i24Var = (i24) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.d) > 0 && !this.h && this.c.contains(i24Var)) {
                Lifecycle.Event a2 = Lifecycle.Event.Companion.a(bVar.b());
                if (a2 != null) {
                    n(a2.getTargetState());
                    bVar.a(j24Var, a2);
                    m();
                } else {
                    throw new IllegalStateException("no event down from " + bVar.b());
                }
            }
        }
    }

    public final Lifecycle.State f(i24 i24Var) {
        Lifecycle.State state;
        ArrayList arrayList;
        b bVar;
        Map.Entry h = this.c.h(i24Var);
        Lifecycle.State state2 = null;
        if (h != null && (bVar = (b) h.getValue()) != null) {
            state = bVar.b();
        } else {
            state = null;
        }
        if (!this.i.isEmpty()) {
            state2 = (Lifecycle.State) this.i.get(arrayList.size() - 1);
        }
        a aVar = j;
        return aVar.a(aVar.a(this.d, state), state2);
    }

    public final void g(String str) {
        if (this.b && !at.h().c()) {
            throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
        }
    }

    public final void h(j24 j24Var) {
        vq6.d c = this.c.c();
        cr3.e(c, "observerMap.iteratorWithAdditions()");
        while (c.hasNext() && !this.h) {
            Map.Entry entry = (Map.Entry) c.next();
            i24 i24Var = (i24) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.d) < 0 && !this.h && this.c.contains(i24Var)) {
                n(bVar.b());
                Lifecycle.Event c2 = Lifecycle.Event.Companion.c(bVar.b());
                if (c2 != null) {
                    bVar.a(j24Var, c2);
                    m();
                } else {
                    throw new IllegalStateException("no event up from " + bVar.b());
                }
            }
        }
    }

    public void i(Lifecycle.Event event) {
        cr3.f(event, NotificationCompat.CATEGORY_EVENT);
        g("handleLifecycleEvent");
        l(event.getTargetState());
    }

    public final boolean j() {
        if (this.c.size() == 0) {
            return true;
        }
        Map.Entry a2 = this.c.a();
        cr3.c(a2);
        Lifecycle.State b2 = ((b) a2.getValue()).b();
        Map.Entry d = this.c.d();
        cr3.c(d);
        Lifecycle.State b3 = ((b) d.getValue()).b();
        if (b2 == b3 && this.d == b3) {
            return true;
        }
        return false;
    }

    public void k(Lifecycle.State state) {
        cr3.f(state, RemoteConfigConstants$ResponseFieldKey.STATE);
        g("markState");
        o(state);
    }

    public final void l(Lifecycle.State state) {
        Lifecycle.State state2 = this.d;
        if (state2 == state) {
            return;
        }
        if (state2 == Lifecycle.State.INITIALIZED && state == Lifecycle.State.DESTROYED) {
            throw new IllegalStateException(("no event down from " + this.d + " in component " + this.e.get()).toString());
        }
        this.d = state;
        if (!this.g && this.f == 0) {
            this.g = true;
            p();
            this.g = false;
            if (this.d == Lifecycle.State.DESTROYED) {
                this.c = new ud2();
                return;
            }
            return;
        }
        this.h = true;
    }

    public final void m() {
        ArrayList arrayList = this.i;
        arrayList.remove(arrayList.size() - 1);
    }

    public final void n(Lifecycle.State state) {
        this.i.add(state);
    }

    public void o(Lifecycle.State state) {
        cr3.f(state, RemoteConfigConstants$ResponseFieldKey.STATE);
        g("setCurrentState");
        l(state);
    }

    public final void p() {
        j24 j24Var = (j24) this.e.get();
        if (j24Var != null) {
            while (!j()) {
                this.h = false;
                Lifecycle.State state = this.d;
                Map.Entry a2 = this.c.a();
                cr3.c(a2);
                if (state.compareTo(((b) a2.getValue()).b()) < 0) {
                    e(j24Var);
                }
                Map.Entry d = this.c.d();
                if (!this.h && d != null && this.d.compareTo(((b) d.getValue()).b()) > 0) {
                    h(j24Var);
                }
            }
            this.h = false;
            return;
        }
        throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(j24 j24Var) {
        this(j24Var, true);
        cr3.f(j24Var, MediationEventBus.PARAM_PROVIDER);
    }
}
