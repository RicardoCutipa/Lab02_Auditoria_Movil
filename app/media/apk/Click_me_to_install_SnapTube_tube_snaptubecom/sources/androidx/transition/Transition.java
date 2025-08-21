package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import o.dv8;
import o.gc4;
import o.h88;
import o.jn5;
import o.l88;
import o.m88;
import o.mt;
import o.p29;
import o.vj;
/* loaded from: classes.dex */
public abstract class Transition implements Cloneable {
    public static final int[] G = {2, 1, 3, 4};
    public static final jn5 H = new a();
    public static ThreadLocal I = new ThreadLocal();
    public h88 C;
    public e D;
    public mt E;
    public ArrayList t;
    public ArrayList u;
    public String a = getClass().getName();
    public long b = -1;
    public long c = -1;
    public TimeInterpolator d = null;
    public ArrayList e = new ArrayList();
    public ArrayList f = new ArrayList();
    public ArrayList g = null;
    public ArrayList h = null;
    public ArrayList i = null;
    public ArrayList j = null;
    public ArrayList k = null;
    public ArrayList l = null;
    public ArrayList m = null;
    public ArrayList n = null;

    /* renamed from: o  reason: collision with root package name */
    public ArrayList f66o = null;
    public m88 p = new m88();
    public m88 q = new m88();
    public androidx.transition.f r = null;
    public int[] s = G;
    public boolean v = false;
    public ArrayList w = new ArrayList();
    public int x = 0;
    public boolean y = false;
    public boolean z = false;
    public ArrayList A = null;
    public ArrayList B = new ArrayList();
    public jn5 F = H;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public @interface MatchOrder {
    }

    /* loaded from: classes.dex */
    public class a extends jn5 {
        @Override // o.jn5
        public Path a(float f, float f2, float f3, float f4) {
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            return path;
        }
    }

    /* loaded from: classes.dex */
    public class b extends AnimatorListenerAdapter {
        public final /* synthetic */ mt a;

        public b(mt mtVar) {
            this.a = mtVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.a.remove(animator);
            Transition.this.w.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            Transition.this.w.add(animator);
        }
    }

    /* loaded from: classes.dex */
    public class c extends AnimatorListenerAdapter {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Transition.this.p();
            animator.removeListener(this);
        }
    }

    /* loaded from: classes.dex */
    public static class d {
        public View a;
        public String b;
        public l88 c;
        public p29 d;
        public Transition e;

        public d(View view, String str, Transition transition, p29 p29Var, l88 l88Var) {
            this.a = view;
            this.b = str;
            this.c = l88Var;
            this.d = p29Var;
            this.e = transition;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class e {
    }

    /* loaded from: classes.dex */
    public interface f {
        void a(Transition transition);

        void b(Transition transition);

        void c(Transition transition);

        void d(Transition transition);

        void e(Transition transition);
    }

    public static boolean H(l88 l88Var, l88 l88Var2, String str) {
        Object obj = l88Var.a.get(str);
        Object obj2 = l88Var2.a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj != null && obj2 != null) {
            return !obj.equals(obj2);
        }
        return true;
    }

    public static void e(m88 m88Var, View view, l88 l88Var) {
        m88Var.a.put(view, l88Var);
        int id = view.getId();
        if (id >= 0) {
            if (m88Var.b.indexOfKey(id) >= 0) {
                m88Var.b.put(id, null);
            } else {
                m88Var.b.put(id, view);
            }
        }
        String transitionName = ViewCompat.getTransitionName(view);
        if (transitionName != null) {
            if (m88Var.d.containsKey(transitionName)) {
                m88Var.d.put(transitionName, null);
            } else {
                m88Var.d.put(transitionName, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (m88Var.c.i(itemIdAtPosition) >= 0) {
                    View view2 = (View) m88Var.c.g(itemIdAtPosition);
                    if (view2 != null) {
                        ViewCompat.setHasTransientState(view2, false);
                        m88Var.c.l(itemIdAtPosition, null);
                        return;
                    }
                    return;
                }
                ViewCompat.setHasTransientState(view, true);
                m88Var.c.l(itemIdAtPosition, view);
            }
        }
    }

    public static mt x() {
        mt mtVar = (mt) I.get();
        if (mtVar == null) {
            mt mtVar2 = new mt();
            I.set(mtVar2);
            return mtVar2;
        }
        return mtVar;
    }

    public List A() {
        return this.g;
    }

    public List B() {
        return this.h;
    }

    public List C() {
        return this.f;
    }

    public String[] D() {
        return null;
    }

    public l88 E(View view, boolean z) {
        m88 m88Var;
        androidx.transition.f fVar = this.r;
        if (fVar != null) {
            return fVar.E(view, z);
        }
        if (z) {
            m88Var = this.p;
        } else {
            m88Var = this.q;
        }
        return (l88) m88Var.a.get(view);
    }

    public boolean F(l88 l88Var, l88 l88Var2) {
        if (l88Var == null || l88Var2 == null) {
            return false;
        }
        String[] D = D();
        if (D != null) {
            for (String str : D) {
                if (!H(l88Var, l88Var2, str)) {
                }
            }
            return false;
        }
        for (String str2 : l88Var.a.keySet()) {
            if (H(l88Var, l88Var2, str2)) {
            }
        }
        return false;
        return true;
    }

    public boolean G(View view) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int id = view.getId();
        ArrayList arrayList3 = this.i;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList arrayList4 = this.j;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList arrayList5 = this.k;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i = 0; i < size; i++) {
                if (((Class) this.k.get(i)).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.l != null && ViewCompat.getTransitionName(view) != null && this.l.contains(ViewCompat.getTransitionName(view))) {
            return false;
        }
        if ((this.e.size() == 0 && this.f.size() == 0 && (((arrayList = this.h) == null || arrayList.isEmpty()) && ((arrayList2 = this.g) == null || arrayList2.isEmpty()))) || this.e.contains(Integer.valueOf(id)) || this.f.contains(view)) {
            return true;
        }
        ArrayList arrayList6 = this.g;
        if (arrayList6 != null && arrayList6.contains(ViewCompat.getTransitionName(view))) {
            return true;
        }
        if (this.h != null) {
            for (int i2 = 0; i2 < this.h.size(); i2++) {
                if (((Class) this.h.get(i2)).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void I(mt mtVar, mt mtVar2, SparseArray sparseArray, SparseArray sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            View view2 = (View) sparseArray.valueAt(i);
            if (view2 != null && G(view2) && (view = (View) sparseArray2.get(sparseArray.keyAt(i))) != null && G(view)) {
                l88 l88Var = (l88) mtVar.get(view2);
                l88 l88Var2 = (l88) mtVar2.get(view);
                if (l88Var != null && l88Var2 != null) {
                    this.t.add(l88Var);
                    this.u.add(l88Var2);
                    mtVar.remove(view2);
                    mtVar2.remove(view);
                }
            }
        }
    }

    public final void J(mt mtVar, mt mtVar2) {
        l88 l88Var;
        for (int size = mtVar.size() - 1; size >= 0; size--) {
            View view = (View) mtVar.j(size);
            if (view != null && G(view) && (l88Var = (l88) mtVar2.remove(view)) != null && G(l88Var.b)) {
                this.t.add((l88) mtVar.l(size));
                this.u.add(l88Var);
            }
        }
    }

    public final void K(mt mtVar, mt mtVar2, gc4 gc4Var, gc4 gc4Var2) {
        View view;
        int o2 = gc4Var.o();
        for (int i = 0; i < o2; i++) {
            View view2 = (View) gc4Var.p(i);
            if (view2 != null && G(view2) && (view = (View) gc4Var2.g(gc4Var.k(i))) != null && G(view)) {
                l88 l88Var = (l88) mtVar.get(view2);
                l88 l88Var2 = (l88) mtVar2.get(view);
                if (l88Var != null && l88Var2 != null) {
                    this.t.add(l88Var);
                    this.u.add(l88Var2);
                    mtVar.remove(view2);
                    mtVar2.remove(view);
                }
            }
        }
    }

    public final void L(mt mtVar, mt mtVar2, mt mtVar3, mt mtVar4) {
        View view;
        int size = mtVar3.size();
        for (int i = 0; i < size; i++) {
            View view2 = (View) mtVar3.n(i);
            if (view2 != null && G(view2) && (view = (View) mtVar4.get(mtVar3.j(i))) != null && G(view)) {
                l88 l88Var = (l88) mtVar.get(view2);
                l88 l88Var2 = (l88) mtVar2.get(view);
                if (l88Var != null && l88Var2 != null) {
                    this.t.add(l88Var);
                    this.u.add(l88Var2);
                    mtVar.remove(view2);
                    mtVar2.remove(view);
                }
            }
        }
    }

    public final void M(m88 m88Var, m88 m88Var2) {
        mt mtVar = new mt(m88Var.a);
        mt mtVar2 = new mt(m88Var2.a);
        int i = 0;
        while (true) {
            int[] iArr = this.s;
            if (i < iArr.length) {
                int i2 = iArr[i];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 == 4) {
                                K(mtVar, mtVar2, m88Var.c, m88Var2.c);
                            }
                        } else {
                            I(mtVar, mtVar2, m88Var.b, m88Var2.b);
                        }
                    } else {
                        L(mtVar, mtVar2, m88Var.d, m88Var2.d);
                    }
                } else {
                    J(mtVar, mtVar2);
                }
                i++;
            } else {
                c(mtVar, mtVar2);
                return;
            }
        }
    }

    public void N(View view) {
        if (!this.z) {
            for (int size = this.w.size() - 1; size >= 0; size--) {
                vj.b((Animator) this.w.get(size));
            }
            ArrayList arrayList = this.A;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.A.clone();
                int size2 = arrayList2.size();
                for (int i = 0; i < size2; i++) {
                    ((f) arrayList2.get(i)).c(this);
                }
            }
            this.y = true;
        }
    }

    public void O(ViewGroup viewGroup) {
        d dVar;
        this.t = new ArrayList();
        this.u = new ArrayList();
        M(this.p, this.q);
        mt x = x();
        int size = x.size();
        p29 d2 = dv8.d(viewGroup);
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = (Animator) x.j(i);
            if (animator != null && (dVar = (d) x.get(animator)) != null && dVar.a != null && d2.equals(dVar.d)) {
                l88 l88Var = dVar.c;
                View view = dVar.a;
                l88 E = E(view, true);
                l88 t = t(view, true);
                if (E == null && t == null) {
                    t = (l88) this.q.a.get(view);
                }
                if ((E != null || t != null) && dVar.e.F(l88Var, t)) {
                    if (!animator.isRunning() && !animator.isStarted()) {
                        x.remove(animator);
                    } else {
                        animator.cancel();
                    }
                }
            }
        }
        o(viewGroup, this.p, this.q, this.t, this.u);
        T();
    }

    public Transition P(f fVar) {
        ArrayList arrayList = this.A;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(fVar);
        if (this.A.size() == 0) {
            this.A = null;
        }
        return this;
    }

    public Transition Q(View view) {
        this.f.remove(view);
        return this;
    }

    public void R(View view) {
        if (this.y) {
            if (!this.z) {
                for (int size = this.w.size() - 1; size >= 0; size--) {
                    vj.c((Animator) this.w.get(size));
                }
                ArrayList arrayList = this.A;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.A.clone();
                    int size2 = arrayList2.size();
                    for (int i = 0; i < size2; i++) {
                        ((f) arrayList2.get(i)).a(this);
                    }
                }
            }
            this.y = false;
        }
    }

    public final void S(Animator animator, mt mtVar) {
        if (animator != null) {
            animator.addListener(new b(mtVar));
            f(animator);
        }
    }

    public void T() {
        a0();
        mt x = x();
        Iterator it2 = this.B.iterator();
        while (it2.hasNext()) {
            Animator animator = (Animator) it2.next();
            if (x.containsKey(animator)) {
                a0();
                S(animator, x);
            }
        }
        this.B.clear();
        p();
    }

    public Transition U(long j) {
        this.c = j;
        return this;
    }

    public void V(e eVar) {
        this.D = eVar;
    }

    public Transition W(TimeInterpolator timeInterpolator) {
        this.d = timeInterpolator;
        return this;
    }

    public void X(jn5 jn5Var) {
        if (jn5Var == null) {
            this.F = H;
        } else {
            this.F = jn5Var;
        }
    }

    public void Y(h88 h88Var) {
        this.C = h88Var;
    }

    public Transition Z(long j) {
        this.b = j;
        return this;
    }

    public Transition a(f fVar) {
        if (this.A == null) {
            this.A = new ArrayList();
        }
        this.A.add(fVar);
        return this;
    }

    public void a0() {
        if (this.x == 0) {
            ArrayList arrayList = this.A;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.A.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((f) arrayList2.get(i)).b(this);
                }
            }
            this.z = false;
        }
        this.x++;
    }

    public Transition b(View view) {
        this.f.add(view);
        return this;
    }

    public String b0(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.c != -1) {
            str2 = str2 + "dur(" + this.c + ") ";
        }
        if (this.b != -1) {
            str2 = str2 + "dly(" + this.b + ") ";
        }
        if (this.d != null) {
            str2 = str2 + "interp(" + this.d + ") ";
        }
        if (this.e.size() > 0 || this.f.size() > 0) {
            String str3 = str2 + "tgts(";
            if (this.e.size() > 0) {
                for (int i = 0; i < this.e.size(); i++) {
                    if (i > 0) {
                        str3 = str3 + ", ";
                    }
                    str3 = str3 + this.e.get(i);
                }
            }
            if (this.f.size() > 0) {
                for (int i2 = 0; i2 < this.f.size(); i2++) {
                    if (i2 > 0) {
                        str3 = str3 + ", ";
                    }
                    str3 = str3 + this.f.get(i2);
                }
            }
            return str3 + ")";
        }
        return str2;
    }

    public final void c(mt mtVar, mt mtVar2) {
        for (int i = 0; i < mtVar.size(); i++) {
            l88 l88Var = (l88) mtVar.n(i);
            if (G(l88Var.b)) {
                this.t.add(l88Var);
                this.u.add(null);
            }
        }
        for (int i2 = 0; i2 < mtVar2.size(); i2++) {
            l88 l88Var2 = (l88) mtVar2.n(i2);
            if (G(l88Var2.b)) {
                this.u.add(l88Var2);
                this.t.add(null);
            }
        }
    }

    public void cancel() {
        for (int size = this.w.size() - 1; size >= 0; size--) {
            ((Animator) this.w.get(size)).cancel();
        }
        ArrayList arrayList = this.A;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.A.clone();
            int size2 = arrayList2.size();
            for (int i = 0; i < size2; i++) {
                ((f) arrayList2.get(i)).e(this);
            }
        }
    }

    public void f(Animator animator) {
        if (animator == null) {
            p();
            return;
        }
        if (q() >= 0) {
            animator.setDuration(q());
        }
        if (y() >= 0) {
            animator.setStartDelay(y() + animator.getStartDelay());
        }
        if (s() != null) {
            animator.setInterpolator(s());
        }
        animator.addListener(new c());
        animator.start();
    }

    public abstract void g(l88 l88Var);

    public final void h(View view, boolean z) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList arrayList = this.i;
        if (arrayList != null && arrayList.contains(Integer.valueOf(id))) {
            return;
        }
        ArrayList arrayList2 = this.j;
        if (arrayList2 != null && arrayList2.contains(view)) {
            return;
        }
        ArrayList arrayList3 = this.k;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            for (int i = 0; i < size; i++) {
                if (((Class) this.k.get(i)).isInstance(view)) {
                    return;
                }
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            l88 l88Var = new l88(view);
            if (z) {
                j(l88Var);
            } else {
                g(l88Var);
            }
            l88Var.c.add(this);
            i(l88Var);
            if (z) {
                e(this.p, view, l88Var);
            } else {
                e(this.q, view, l88Var);
            }
        }
        if (view instanceof ViewGroup) {
            ArrayList arrayList4 = this.m;
            if (arrayList4 != null && arrayList4.contains(Integer.valueOf(id))) {
                return;
            }
            ArrayList arrayList5 = this.n;
            if (arrayList5 != null && arrayList5.contains(view)) {
                return;
            }
            ArrayList arrayList6 = this.f66o;
            if (arrayList6 != null) {
                int size2 = arrayList6.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    if (((Class) this.f66o.get(i2)).isInstance(view)) {
                        return;
                    }
                }
            }
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                h(viewGroup.getChildAt(i3), z);
            }
        }
    }

    public void i(l88 l88Var) {
        String[] b2;
        if (this.C == null || l88Var.a.isEmpty() || (b2 = this.C.b()) == null) {
            return;
        }
        for (String str : b2) {
            if (!l88Var.a.containsKey(str)) {
                this.C.a(l88Var);
                return;
            }
        }
    }

    public abstract void j(l88 l88Var);

    public void k(ViewGroup viewGroup, boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        mt mtVar;
        l(z);
        if ((this.e.size() <= 0 && this.f.size() <= 0) || (((arrayList = this.g) != null && !arrayList.isEmpty()) || ((arrayList2 = this.h) != null && !arrayList2.isEmpty()))) {
            h(viewGroup, z);
        } else {
            for (int i = 0; i < this.e.size(); i++) {
                View findViewById = viewGroup.findViewById(((Integer) this.e.get(i)).intValue());
                if (findViewById != null) {
                    l88 l88Var = new l88(findViewById);
                    if (z) {
                        j(l88Var);
                    } else {
                        g(l88Var);
                    }
                    l88Var.c.add(this);
                    i(l88Var);
                    if (z) {
                        e(this.p, findViewById, l88Var);
                    } else {
                        e(this.q, findViewById, l88Var);
                    }
                }
            }
            for (int i2 = 0; i2 < this.f.size(); i2++) {
                View view = (View) this.f.get(i2);
                l88 l88Var2 = new l88(view);
                if (z) {
                    j(l88Var2);
                } else {
                    g(l88Var2);
                }
                l88Var2.c.add(this);
                i(l88Var2);
                if (z) {
                    e(this.p, view, l88Var2);
                } else {
                    e(this.q, view, l88Var2);
                }
            }
        }
        if (!z && (mtVar = this.E) != null) {
            int size = mtVar.size();
            ArrayList arrayList3 = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                arrayList3.add(this.p.d.remove((String) this.E.j(i3)));
            }
            for (int i4 = 0; i4 < size; i4++) {
                View view2 = (View) arrayList3.get(i4);
                if (view2 != null) {
                    this.p.d.put((String) this.E.n(i4), view2);
                }
            }
        }
    }

    public void l(boolean z) {
        if (z) {
            this.p.a.clear();
            this.p.b.clear();
            this.p.c.b();
            return;
        }
        this.q.a.clear();
        this.q.b.clear();
        this.q.c.b();
    }

    @Override // 
    /* renamed from: m */
    public Transition clone() {
        try {
            Transition transition = (Transition) super.clone();
            transition.B = new ArrayList();
            transition.p = new m88();
            transition.q = new m88();
            transition.t = null;
            transition.u = null;
            return transition;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator n(ViewGroup viewGroup, l88 l88Var, l88 l88Var2) {
        return null;
    }

    public void o(ViewGroup viewGroup, m88 m88Var, m88 m88Var2, ArrayList arrayList, ArrayList arrayList2) {
        Animator n;
        int i;
        View view;
        Animator animator;
        l88 l88Var;
        Animator animator2;
        l88 l88Var2;
        mt x = x();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        long j = Long.MAX_VALUE;
        int i2 = 0;
        while (i2 < size) {
            l88 l88Var3 = (l88) arrayList.get(i2);
            l88 l88Var4 = (l88) arrayList2.get(i2);
            if (l88Var3 != null && !l88Var3.c.contains(this)) {
                l88Var3 = null;
            }
            if (l88Var4 != null && !l88Var4.c.contains(this)) {
                l88Var4 = null;
            }
            if ((l88Var3 == null && l88Var4 == null) || ((l88Var3 != null && l88Var4 != null && !F(l88Var3, l88Var4)) || (n = n(viewGroup, l88Var3, l88Var4)) == null)) {
                i = size;
            } else {
                if (l88Var4 != null) {
                    view = l88Var4.b;
                    String[] D = D();
                    if (D != null && D.length > 0) {
                        l88Var2 = new l88(view);
                        i = size;
                        l88 l88Var5 = (l88) m88Var2.a.get(view);
                        if (l88Var5 != null) {
                            int i3 = 0;
                            while (i3 < D.length) {
                                Map map = l88Var2.a;
                                String str = D[i3];
                                map.put(str, l88Var5.a.get(str));
                                i3++;
                                D = D;
                            }
                        }
                        int size2 = x.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 < size2) {
                                d dVar = (d) x.get((Animator) x.j(i4));
                                if (dVar.c != null && dVar.a == view && dVar.b.equals(u()) && dVar.c.equals(l88Var2)) {
                                    animator2 = null;
                                    break;
                                }
                                i4++;
                            } else {
                                animator2 = n;
                                break;
                            }
                        }
                    } else {
                        i = size;
                        animator2 = n;
                        l88Var2 = null;
                    }
                    animator = animator2;
                    l88Var = l88Var2;
                } else {
                    i = size;
                    view = l88Var3.b;
                    animator = n;
                    l88Var = null;
                }
                if (animator != null) {
                    h88 h88Var = this.C;
                    if (h88Var != null) {
                        long c2 = h88Var.c(viewGroup, this, l88Var3, l88Var4);
                        sparseIntArray.put(this.B.size(), (int) c2);
                        j = Math.min(c2, j);
                    }
                    x.put(animator, new d(view, u(), this, dv8.d(viewGroup), l88Var));
                    this.B.add(animator);
                    j = j;
                }
            }
            i2++;
            size = i;
        }
        if (sparseIntArray.size() != 0) {
            for (int i5 = 0; i5 < sparseIntArray.size(); i5++) {
                Animator animator3 = (Animator) this.B.get(sparseIntArray.keyAt(i5));
                animator3.setStartDelay((sparseIntArray.valueAt(i5) - j) + animator3.getStartDelay());
            }
        }
    }

    public void p() {
        int i = this.x - 1;
        this.x = i;
        if (i == 0) {
            ArrayList arrayList = this.A;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.A.clone();
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((f) arrayList2.get(i2)).d(this);
                }
            }
            for (int i3 = 0; i3 < this.p.c.o(); i3++) {
                View view = (View) this.p.c.p(i3);
                if (view != null) {
                    ViewCompat.setHasTransientState(view, false);
                }
            }
            for (int i4 = 0; i4 < this.q.c.o(); i4++) {
                View view2 = (View) this.q.c.p(i4);
                if (view2 != null) {
                    ViewCompat.setHasTransientState(view2, false);
                }
            }
            this.z = true;
        }
    }

    public long q() {
        return this.c;
    }

    public e r() {
        return this.D;
    }

    public TimeInterpolator s() {
        return this.d;
    }

    public l88 t(View view, boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        androidx.transition.f fVar = this.r;
        if (fVar != null) {
            return fVar.t(view, z);
        }
        if (z) {
            arrayList = this.t;
        } else {
            arrayList = this.u;
        }
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                l88 l88Var = (l88) arrayList.get(i);
                if (l88Var == null) {
                    return null;
                }
                if (l88Var.b == view) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i < 0) {
            return null;
        }
        if (z) {
            arrayList2 = this.u;
        } else {
            arrayList2 = this.t;
        }
        return (l88) arrayList2.get(i);
    }

    public String toString() {
        return b0("");
    }

    public String u() {
        return this.a;
    }

    public jn5 v() {
        return this.F;
    }

    public h88 w() {
        return this.C;
    }

    public long y() {
        return this.b;
    }

    public List z() {
        return this.e;
    }
}
