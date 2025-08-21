package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.random.Random;
import o.j24;
import o.k6;
import o.n6;
import o.p6;
import o.t6;
/* loaded from: classes.dex */
public abstract class ActivityResultRegistry {
    public final Map a = new HashMap();
    public final Map b = new HashMap();
    public final Map c = new HashMap();
    public ArrayList d = new ArrayList();
    public final transient Map e = new HashMap();
    public final Map f = new HashMap();
    public final Bundle g = new Bundle();

    /* loaded from: classes.dex */
    public class a extends t6 {
        public final /* synthetic */ String a;
        public final /* synthetic */ p6 b;

        public a(String str, p6 p6Var) {
            this.a = str;
            this.b = p6Var;
        }

        @Override // o.t6
        public void launch(Object obj, k6 k6Var) {
            Integer num = (Integer) ActivityResultRegistry.this.b.get(this.a);
            if (num != null) {
                ActivityResultRegistry.this.d.add(this.a);
                try {
                    ActivityResultRegistry.this.f(num.intValue(), this.b, obj, k6Var);
                    return;
                } catch (Exception e) {
                    ActivityResultRegistry.this.d.remove(this.a);
                    throw e;
                }
            }
            throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.b + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }

        @Override // o.t6
        public void unregister() {
            ActivityResultRegistry.this.l(this.a);
        }
    }

    /* loaded from: classes.dex */
    public class b extends t6 {
        public final /* synthetic */ String a;
        public final /* synthetic */ p6 b;

        public b(String str, p6 p6Var) {
            this.a = str;
            this.b = p6Var;
        }

        @Override // o.t6
        public void launch(Object obj, k6 k6Var) {
            Integer num = (Integer) ActivityResultRegistry.this.b.get(this.a);
            if (num != null) {
                ActivityResultRegistry.this.d.add(this.a);
                try {
                    ActivityResultRegistry.this.f(num.intValue(), this.b, obj, k6Var);
                    return;
                } catch (Exception e) {
                    ActivityResultRegistry.this.d.remove(this.a);
                    throw e;
                }
            }
            throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.b + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }

        @Override // o.t6
        public void unregister() {
            ActivityResultRegistry.this.l(this.a);
        }
    }

    /* loaded from: classes.dex */
    public static class c {
        public final n6 a;
        public final p6 b;

        public c(n6 n6Var, p6 p6Var) {
            this.a = n6Var;
            this.b = p6Var;
        }
    }

    /* loaded from: classes.dex */
    public static class d {
        public final Lifecycle a;
        public final ArrayList b = new ArrayList();

        public d(Lifecycle lifecycle) {
            this.a = lifecycle;
        }

        public void a(g gVar) {
            this.a.a(gVar);
            this.b.add(gVar);
        }

        public void b() {
            Iterator it2 = this.b.iterator();
            while (it2.hasNext()) {
                this.a.d((g) it2.next());
            }
            this.b.clear();
        }
    }

    public final void a(int i, String str) {
        this.a.put(Integer.valueOf(i), str);
        this.b.put(str, Integer.valueOf(i));
    }

    public final boolean b(int i, int i2, Intent intent) {
        String str = (String) this.a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        d(str, i2, intent, (c) this.e.get(str));
        return true;
    }

    public final boolean c(int i, Object obj) {
        n6 n6Var;
        String str = (String) this.a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        c cVar = (c) this.e.get(str);
        if (cVar != null && (n6Var = cVar.a) != null) {
            if (this.d.remove(str)) {
                n6Var.onActivityResult(obj);
                return true;
            }
            return true;
        }
        this.g.remove(str);
        this.f.put(str, obj);
        return true;
    }

    public final void d(String str, int i, Intent intent, c cVar) {
        if (cVar != null && cVar.a != null && this.d.contains(str)) {
            cVar.a.onActivityResult(cVar.b.parseResult(i, intent));
            this.d.remove(str);
            return;
        }
        this.f.remove(str);
        this.g.putParcelable(str, new ActivityResult(i, intent));
    }

    public final int e() {
        int nextInt = Random.Default.nextInt(2147418112);
        while (true) {
            int i = nextInt + 65536;
            if (this.a.containsKey(Integer.valueOf(i))) {
                nextInt = Random.Default.nextInt(2147418112);
            } else {
                return i;
            }
        }
    }

    public abstract void f(int i, p6 p6Var, Object obj, k6 k6Var);

    public final void g(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList != null && integerArrayList != null) {
            this.d = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
            this.g.putAll(bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
            for (int i = 0; i < stringArrayList.size(); i++) {
                String str = stringArrayList.get(i);
                if (this.b.containsKey(str)) {
                    Integer num = (Integer) this.b.remove(str);
                    if (!this.g.containsKey(str)) {
                        this.a.remove(num);
                    }
                }
                a(integerArrayList.get(i).intValue(), stringArrayList.get(i));
            }
        }
    }

    public final void h(Bundle bundle) {
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.b.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.b.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.d));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) this.g.clone());
    }

    public final t6 i(String str, p6 p6Var, n6 n6Var) {
        k(str);
        this.e.put(str, new c(n6Var, p6Var));
        if (this.f.containsKey(str)) {
            Object obj = this.f.get(str);
            this.f.remove(str);
            n6Var.onActivityResult(obj);
        }
        ActivityResult activityResult = (ActivityResult) this.g.getParcelable(str);
        if (activityResult != null) {
            this.g.remove(str);
            n6Var.onActivityResult(p6Var.parseResult(activityResult.b(), activityResult.a()));
        }
        return new b(str, p6Var);
    }

    public final t6 j(final String str, j24 j24Var, final p6 p6Var, final n6 n6Var) {
        Lifecycle lifecycle = j24Var.getLifecycle();
        if (!lifecycle.b().isAtLeast(Lifecycle.State.STARTED)) {
            k(str);
            d dVar = (d) this.c.get(str);
            if (dVar == null) {
                dVar = new d(lifecycle);
            }
            dVar.a(new g() { // from class: androidx.activity.result.ActivityResultRegistry.1
                @Override // androidx.lifecycle.g
                public void onStateChanged(j24 j24Var2, Lifecycle.Event event) {
                    if (Lifecycle.Event.ON_START.equals(event)) {
                        ActivityResultRegistry.this.e.put(str, new c(n6Var, p6Var));
                        if (ActivityResultRegistry.this.f.containsKey(str)) {
                            Object obj = ActivityResultRegistry.this.f.get(str);
                            ActivityResultRegistry.this.f.remove(str);
                            n6Var.onActivityResult(obj);
                        }
                        ActivityResult activityResult = (ActivityResult) ActivityResultRegistry.this.g.getParcelable(str);
                        if (activityResult != null) {
                            ActivityResultRegistry.this.g.remove(str);
                            n6Var.onActivityResult(p6Var.parseResult(activityResult.b(), activityResult.a()));
                        }
                    } else if (Lifecycle.Event.ON_STOP.equals(event)) {
                        ActivityResultRegistry.this.e.remove(str);
                    } else if (Lifecycle.Event.ON_DESTROY.equals(event)) {
                        ActivityResultRegistry.this.l(str);
                    }
                }
            });
            this.c.put(str, dVar);
            return new a(str, p6Var);
        }
        throw new IllegalStateException("LifecycleOwner " + j24Var + " is attempting to register while current state is " + lifecycle.b() + ". LifecycleOwners must call register before they are STARTED.");
    }

    public final void k(String str) {
        if (((Integer) this.b.get(str)) != null) {
            return;
        }
        a(e(), str);
    }

    public final void l(String str) {
        Integer num;
        if (!this.d.contains(str) && (num = (Integer) this.b.remove(str)) != null) {
            this.a.remove(num);
        }
        this.e.remove(str);
        if (this.f.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f.get(str));
            this.f.remove(str);
        }
        if (this.g.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.g.getParcelable(str));
            this.g.remove(str);
        }
        d dVar = (d) this.c.get(str);
        if (dVar != null) {
            dVar.b();
            this.c.remove(str);
        }
    }
}
