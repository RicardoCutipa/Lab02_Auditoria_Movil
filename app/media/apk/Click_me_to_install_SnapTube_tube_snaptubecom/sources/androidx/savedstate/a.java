package androidx.savedstate;

import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.g;
import androidx.savedstate.Recreator;
import java.util.Iterator;
import java.util.Map;
import net.pubnative.mediation.broadcast.MediationEventBus;
import o.cr3;
import o.gr6;
import o.j24;
import o.nf1;
import o.vq6;
/* loaded from: classes.dex */
public final class a {
    public static final b g = new b(null);
    public boolean b;
    public Bundle c;
    public boolean d;
    public Recreator.b e;
    public final vq6 a = new vq6();
    public boolean f = true;

    /* renamed from: androidx.savedstate.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0049a {
        void a(gr6 gr6Var);
    }

    /* loaded from: classes.dex */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        Bundle a();
    }

    public static final void d(a aVar, j24 j24Var, Lifecycle.Event event) {
        cr3.f(aVar, "this$0");
        cr3.f(j24Var, "<anonymous parameter 0>");
        cr3.f(event, NotificationCompat.CATEGORY_EVENT);
        if (event == Lifecycle.Event.ON_START) {
            aVar.f = true;
        } else if (event == Lifecycle.Event.ON_STOP) {
            aVar.f = false;
        }
    }

    public final Bundle b(String str) {
        Bundle bundle;
        cr3.f(str, "key");
        if (this.d) {
            Bundle bundle2 = this.c;
            if (bundle2 == null) {
                return null;
            }
            if (bundle2 != null) {
                bundle = bundle2.getBundle(str);
            } else {
                bundle = null;
            }
            Bundle bundle3 = this.c;
            if (bundle3 != null) {
                bundle3.remove(str);
            }
            Bundle bundle4 = this.c;
            if (bundle4 == null || bundle4.isEmpty()) {
                this.c = null;
            }
            return bundle;
        }
        throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component".toString());
    }

    public final c c(String str) {
        cr3.f(str, "key");
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            cr3.e(entry, "components");
            c cVar = (c) entry.getValue();
            if (cr3.a((String) entry.getKey(), str)) {
                return cVar;
            }
        }
        return null;
    }

    public final void e(Lifecycle lifecycle) {
        cr3.f(lifecycle, "lifecycle");
        if (!this.b) {
            lifecycle.a(new g() { // from class: o.er6
                @Override // androidx.lifecycle.g
                public final void onStateChanged(j24 j24Var, Lifecycle.Event event) {
                    androidx.savedstate.a.d(androidx.savedstate.a.this, j24Var, event);
                }
            });
            this.b = true;
            return;
        }
        throw new IllegalStateException("SavedStateRegistry was already attached.".toString());
    }

    public final void f(Bundle bundle) {
        Bundle bundle2;
        if (this.b) {
            if (!this.d) {
                if (bundle != null) {
                    bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
                } else {
                    bundle2 = null;
                }
                this.c = bundle2;
                this.d = true;
                return;
            }
            throw new IllegalStateException("SavedStateRegistry was already restored.".toString());
        }
        throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).".toString());
    }

    public final void g(Bundle bundle) {
        cr3.f(bundle, "outBundle");
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = this.c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        vq6.d c2 = this.a.c();
        cr3.e(c2, "this.components.iteratorWithAdditions()");
        while (c2.hasNext()) {
            Map.Entry entry = (Map.Entry) c2.next();
            bundle2.putBundle((String) entry.getKey(), ((c) entry.getValue()).a());
        }
        if (!bundle2.isEmpty()) {
            bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
        }
    }

    public final void h(String str, c cVar) {
        cr3.f(str, "key");
        cr3.f(cVar, MediationEventBus.PARAM_PROVIDER);
        if (((c) this.a.f(str, cVar)) == null) {
            return;
        }
        throw new IllegalArgumentException("SavedStateProvider with the given key is already registered".toString());
    }

    public final void i(Class cls) {
        cr3.f(cls, "clazz");
        if (this.f) {
            Recreator.b bVar = this.e;
            if (bVar == null) {
                bVar = new Recreator.b(this);
            }
            this.e = bVar;
            try {
                cls.getDeclaredConstructor(null);
                Recreator.b bVar2 = this.e;
                if (bVar2 != null) {
                    String name = cls.getName();
                    cr3.e(name, "clazz.name");
                    bVar2.b(name);
                    return;
                }
                return;
            } catch (NoSuchMethodException e) {
                throw new IllegalArgumentException("Class " + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
            }
        }
        throw new IllegalStateException("Can not perform this action after onSaveInstanceState".toString());
    }
}
