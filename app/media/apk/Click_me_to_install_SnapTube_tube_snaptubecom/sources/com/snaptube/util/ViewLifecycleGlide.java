package com.snaptube.util;

import android.content.Context;
import android.util.ArrayMap;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.snaptube.util.ViewLifecycleGlide;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import o.c24;
import o.cr3;
import o.h24;
import o.h57;
import o.ig1;
import o.j24;
import o.jg1;
import o.nf1;
import o.oi8;
import o.ti6;
import o.wi6;
/* loaded from: classes4.dex */
public final class ViewLifecycleGlide {
    public static final a a = new a(null);
    public static final ArrayMap b = new ArrayMap();

    /* loaded from: classes4.dex */
    public static final class KLifecycle implements c24 {
        public final Lifecycle a;
        public final Set b;
        public final ViewLifecycleGlide$KLifecycle$lifecycleObserver$1 c;

        /* loaded from: classes4.dex */
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[Lifecycle.State.values().length];
                try {
                    iArr[Lifecycle.State.STARTED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Lifecycle.State.RESUMED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Lifecycle.State.DESTROYED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [com.snaptube.util.ViewLifecycleGlide$KLifecycle$lifecycleObserver$1, o.i24] */
        public KLifecycle(Lifecycle lifecycle) {
            cr3.f(lifecycle, "lifecycle");
            this.a = lifecycle;
            this.b = Collections.newSetFromMap(new WeakHashMap());
            ?? r0 = new jg1() { // from class: com.snaptube.util.ViewLifecycleGlide$KLifecycle$lifecycleObserver$1
                @Override // o.jg1
                public /* synthetic */ void F(j24 j24Var) {
                    ig1.c(this, j24Var);
                }

                @Override // o.jg1
                public /* synthetic */ void M(j24 j24Var) {
                    ig1.d(this, j24Var);
                }

                @Override // o.jg1
                public void onDestroy(j24 j24Var) {
                    Set set;
                    Set set2;
                    Lifecycle lifecycle2;
                    cr3.f(j24Var, "owner");
                    set = ViewLifecycleGlide.KLifecycle.this.b;
                    List<h24> j = oi8.j(set);
                    cr3.e(j, "getSnapshot(lifecycleListeners)");
                    for (h24 h24Var : j) {
                        h24Var.onDestroy();
                    }
                    ViewLifecycleGlide.b.remove(j24Var);
                    set2 = ViewLifecycleGlide.KLifecycle.this.b;
                    set2.clear();
                    lifecycle2 = ViewLifecycleGlide.KLifecycle.this.a;
                    lifecycle2.d(this);
                }

                @Override // o.jg1
                public void onStart(j24 j24Var) {
                    Set set;
                    cr3.f(j24Var, "owner");
                    set = ViewLifecycleGlide.KLifecycle.this.b;
                    List<h24> j = oi8.j(set);
                    cr3.e(j, "getSnapshot(lifecycleListeners)");
                    for (h24 h24Var : j) {
                        h24Var.onStart();
                    }
                }

                @Override // o.jg1
                public void onStop(j24 j24Var) {
                    Set set;
                    cr3.f(j24Var, "owner");
                    set = ViewLifecycleGlide.KLifecycle.this.b;
                    List<h24> j = oi8.j(set);
                    cr3.e(j, "getSnapshot(lifecycleListeners)");
                    for (h24 h24Var : j) {
                        h24Var.onStop();
                    }
                }

                @Override // o.jg1
                public /* synthetic */ void u(j24 j24Var) {
                    ig1.a(this, j24Var);
                }
            };
            this.c = r0;
            lifecycle.a(r0);
        }

        @Override // o.c24
        public void a(h24 h24Var) {
            cr3.f(h24Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            this.b.add(h24Var);
            int i = a.a[this.a.b().ordinal()];
            if (i != 1 && i != 2) {
                if (i != 3) {
                    h24Var.onStop();
                    return;
                } else {
                    h24Var.onDestroy();
                    return;
                }
            }
            h24Var.onStart();
        }

        @Override // o.c24
        public void c(h24 h24Var) {
            cr3.f(h24Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            this.b.remove(h24Var);
        }
    }

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final ti6 a(Fragment fragment) {
            cr3.f(fragment, "fragment");
            if (oi8.r()) {
                ti6 x = com.bumptech.glide.a.x(fragment);
                cr3.e(x, "with(fragment)");
                return x;
            }
            j24 viewLifecycleOwner = fragment.getViewLifecycleOwner();
            cr3.e(viewLifecycleOwner, "fragment.viewLifecycleOwner");
            if (viewLifecycleOwner.getLifecycle().b() == Lifecycle.State.DESTROYED) {
                ProductionEnv.throwExceptForDebugging("UnExpectedException", new IllegalStateException("View is already destroyed."));
                ti6 x2 = com.bumptech.glide.a.x(fragment);
                cr3.e(x2, "with(fragment)");
                return x2;
            }
            if (ViewLifecycleGlide.b.get(viewLifecycleOwner) == null) {
                Context applicationContext = fragment.requireContext().getApplicationContext();
                ViewLifecycleGlide.b.put(viewLifecycleOwner, new ti6(com.bumptech.glide.a.c(applicationContext), new KLifecycle(viewLifecycleOwner.getLifecycle()), new b(), applicationContext));
            }
            Object obj = ViewLifecycleGlide.b.get(viewLifecycleOwner);
            cr3.c(obj);
            return (ti6) obj;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements wi6 {
        @Override // o.wi6
        public Set a() {
            return h57.e();
        }
    }

    public static final ti6 b(Fragment fragment) {
        return a.a(fragment);
    }
}
