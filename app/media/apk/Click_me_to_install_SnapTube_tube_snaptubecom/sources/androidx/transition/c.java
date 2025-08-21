package androidx.transition;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransitionImpl;
import androidx.transition.Transition;
import java.util.ArrayList;
import java.util.List;
import o.ph0;
/* loaded from: classes.dex */
public class c extends FragmentTransitionImpl {

    /* loaded from: classes.dex */
    public class a extends Transition.e {
        public final /* synthetic */ Rect a;

        public a(Rect rect) {
            this.a = rect;
        }
    }

    /* loaded from: classes.dex */
    public class b implements Transition.f {
        public final /* synthetic */ View a;
        public final /* synthetic */ ArrayList b;

        public b(View view, ArrayList arrayList) {
            this.a = view;
            this.b = arrayList;
        }

        @Override // androidx.transition.Transition.f
        public void a(Transition transition) {
        }

        @Override // androidx.transition.Transition.f
        public void b(Transition transition) {
            transition.P(this);
            transition.a(this);
        }

        @Override // androidx.transition.Transition.f
        public void c(Transition transition) {
        }

        @Override // androidx.transition.Transition.f
        public void d(Transition transition) {
            transition.P(this);
            this.a.setVisibility(8);
            int size = this.b.size();
            for (int i = 0; i < size; i++) {
                ((View) this.b.get(i)).setVisibility(0);
            }
        }

        @Override // androidx.transition.Transition.f
        public void e(Transition transition) {
        }
    }

    /* renamed from: androidx.transition.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0052c extends androidx.transition.d {
        public final /* synthetic */ Object a;
        public final /* synthetic */ ArrayList b;
        public final /* synthetic */ Object c;
        public final /* synthetic */ ArrayList d;
        public final /* synthetic */ Object e;
        public final /* synthetic */ ArrayList f;

        public C0052c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.a = obj;
            this.b = arrayList;
            this.c = obj2;
            this.d = arrayList2;
            this.e = obj3;
            this.f = arrayList3;
        }

        @Override // androidx.transition.d, androidx.transition.Transition.f
        public void b(Transition transition) {
            Object obj = this.a;
            if (obj != null) {
                c.this.replaceTargets(obj, this.b, null);
            }
            Object obj2 = this.c;
            if (obj2 != null) {
                c.this.replaceTargets(obj2, this.d, null);
            }
            Object obj3 = this.e;
            if (obj3 != null) {
                c.this.replaceTargets(obj3, this.f, null);
            }
        }

        @Override // androidx.transition.d, androidx.transition.Transition.f
        public void d(Transition transition) {
            transition.P(this);
        }
    }

    /* loaded from: classes.dex */
    public class d implements ph0.b {
        public final /* synthetic */ Transition a;

        public d(Transition transition) {
            this.a = transition;
        }

        @Override // o.ph0.b
        public void onCancel() {
            this.a.cancel();
        }
    }

    /* loaded from: classes.dex */
    public class e implements Transition.f {
        public final /* synthetic */ Runnable a;

        public e(Runnable runnable) {
            this.a = runnable;
        }

        @Override // androidx.transition.Transition.f
        public void a(Transition transition) {
        }

        @Override // androidx.transition.Transition.f
        public void b(Transition transition) {
        }

        @Override // androidx.transition.Transition.f
        public void c(Transition transition) {
        }

        @Override // androidx.transition.Transition.f
        public void d(Transition transition) {
            this.a.run();
        }

        @Override // androidx.transition.Transition.f
        public void e(Transition transition) {
        }
    }

    /* loaded from: classes.dex */
    public class f extends Transition.e {
        public final /* synthetic */ Rect a;

        public f(Rect rect) {
            this.a = rect;
        }
    }

    public static boolean a(Transition transition) {
        if (FragmentTransitionImpl.isNullOrEmpty(transition.z()) && FragmentTransitionImpl.isNullOrEmpty(transition.A()) && FragmentTransitionImpl.isNullOrEmpty(transition.B())) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void addTarget(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).b(view);
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void addTargets(Object obj, ArrayList arrayList) {
        Transition transition = (Transition) obj;
        if (transition == null) {
            return;
        }
        int i = 0;
        if (transition instanceof androidx.transition.f) {
            androidx.transition.f fVar = (androidx.transition.f) transition;
            int h0 = fVar.h0();
            while (i < h0) {
                addTargets(fVar.g0(i), arrayList);
                i++;
            }
        } else if (!a(transition) && FragmentTransitionImpl.isNullOrEmpty(transition.C())) {
            int size = arrayList.size();
            while (i < size) {
                transition.b((View) arrayList.get(i));
                i++;
            }
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void beginDelayedTransition(ViewGroup viewGroup, Object obj) {
        androidx.transition.e.a(viewGroup, (Transition) obj);
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public boolean canHandle(Object obj) {
        return obj instanceof Transition;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public Object cloneTransition(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public Object mergeTransitionsInSequence(Object obj, Object obj2, Object obj3) {
        Transition transition = (Transition) obj;
        Transition transition2 = (Transition) obj2;
        Transition transition3 = (Transition) obj3;
        if (transition != null && transition2 != null) {
            transition = new androidx.transition.f().e0(transition).e0(transition2).m0(1);
        } else if (transition == null) {
            if (transition2 != null) {
                transition = transition2;
            } else {
                transition = null;
            }
        }
        if (transition3 != null) {
            androidx.transition.f fVar = new androidx.transition.f();
            if (transition != null) {
                fVar.e0(transition);
            }
            fVar.e0(transition3);
            return fVar;
        }
        return transition;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public Object mergeTransitionsTogether(Object obj, Object obj2, Object obj3) {
        androidx.transition.f fVar = new androidx.transition.f();
        if (obj != null) {
            fVar.e0((Transition) obj);
        }
        if (obj2 != null) {
            fVar.e0((Transition) obj2);
        }
        if (obj3 != null) {
            fVar.e0((Transition) obj3);
        }
        return fVar;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void removeTarget(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).Q(view);
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void replaceTargets(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        int size;
        Transition transition = (Transition) obj;
        int i = 0;
        if (transition instanceof androidx.transition.f) {
            androidx.transition.f fVar = (androidx.transition.f) transition;
            int h0 = fVar.h0();
            while (i < h0) {
                replaceTargets(fVar.g0(i), arrayList, arrayList2);
                i++;
            }
        } else if (!a(transition)) {
            List C = transition.C();
            if (C.size() == arrayList.size() && C.containsAll(arrayList)) {
                if (arrayList2 == null) {
                    size = 0;
                } else {
                    size = arrayList2.size();
                }
                while (i < size) {
                    transition.b((View) arrayList2.get(i));
                    i++;
                }
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    transition.Q((View) arrayList.get(size2));
                }
            }
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void scheduleHideFragmentView(Object obj, View view, ArrayList arrayList) {
        ((Transition) obj).a(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void scheduleRemoveTargets(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3) {
        ((Transition) obj).a(new C0052c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void setEpicenter(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            getBoundsOnScreen(view, rect);
            ((Transition) obj).V(new a(rect));
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void setListenerForTransitionEnd(Fragment fragment, Object obj, ph0 ph0Var, Runnable runnable) {
        Transition transition = (Transition) obj;
        ph0Var.c(new d(transition));
        transition.a(new e(runnable));
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void setSharedElementTargets(Object obj, View view, ArrayList arrayList) {
        androidx.transition.f fVar = (androidx.transition.f) obj;
        List C = fVar.C();
        C.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            FragmentTransitionImpl.bfsAddViewChildren(C, (View) arrayList.get(i));
        }
        C.add(view);
        arrayList.add(view);
        addTargets(fVar, arrayList);
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void swapSharedElementTargets(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        androidx.transition.f fVar = (androidx.transition.f) obj;
        if (fVar != null) {
            fVar.C().clear();
            fVar.C().addAll(arrayList2);
            replaceTargets(fVar, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public Object wrapTransitionInSet(Object obj) {
        if (obj == null) {
            return null;
        }
        androidx.transition.f fVar = new androidx.transition.f();
        fVar.e0((Transition) obj);
        return fVar;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void setEpicenter(Object obj, Rect rect) {
        if (obj != null) {
            ((Transition) obj).V(new f(rect));
        }
    }
}
