package com.bumptech.glide.manager;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.bumptech.glide.manager.b;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import o.h24;
import o.oi8;
import o.ti6;
import o.wi6;
/* loaded from: classes.dex */
public final class a {
    public final Map a = new HashMap();
    public final b.InterfaceC0072b b;

    /* renamed from: com.bumptech.glide.manager.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0071a implements h24 {
        public final /* synthetic */ Lifecycle a;

        public C0071a(Lifecycle lifecycle) {
            this.a = lifecycle;
        }

        @Override // o.h24
        public void onDestroy() {
            a.this.a.remove(this.a);
        }

        @Override // o.h24
        public void onStart() {
        }

        @Override // o.h24
        public void onStop() {
        }
    }

    /* loaded from: classes.dex */
    public final class b implements wi6 {
        public final FragmentManager a;

        public b(FragmentManager fragmentManager) {
            this.a = fragmentManager;
        }

        @Override // o.wi6
        public Set a() {
            HashSet hashSet = new HashSet();
            b(this.a, hashSet);
            return hashSet;
        }

        public final void b(FragmentManager fragmentManager, Set set) {
            List<Fragment> fragments = fragmentManager.getFragments();
            int size = fragments.size();
            for (int i = 0; i < size; i++) {
                Fragment fragment = fragments.get(i);
                b(fragment.getChildFragmentManager(), set);
                ti6 a = a.this.a(fragment.getLifecycle());
                if (a != null) {
                    set.add(a);
                }
            }
        }
    }

    public a(b.InterfaceC0072b interfaceC0072b) {
        this.b = interfaceC0072b;
    }

    public ti6 a(Lifecycle lifecycle) {
        oi8.b();
        return (ti6) this.a.get(lifecycle);
    }

    public ti6 b(Context context, com.bumptech.glide.a aVar, Lifecycle lifecycle, FragmentManager fragmentManager, boolean z) {
        oi8.b();
        ti6 a = a(lifecycle);
        if (a == null) {
            LifecycleLifecycle lifecycleLifecycle = new LifecycleLifecycle(lifecycle);
            ti6 a2 = this.b.a(aVar, lifecycleLifecycle, new b(fragmentManager), context);
            this.a.put(lifecycle, a2);
            lifecycleLifecycle.a(new C0071a(lifecycle));
            if (z) {
                a2.onStart();
            }
            return a2;
        }
        return a;
    }
}
