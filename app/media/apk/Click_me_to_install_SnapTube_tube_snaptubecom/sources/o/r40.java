package o;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes4.dex */
public abstract class r40 extends androidx.recyclerview.widget.s {
    public static final c t = new c(null);
    public final ArrayList h = new ArrayList();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();
    public final ArrayList n = new ArrayList();

    /* renamed from: o  reason: collision with root package name */
    public ArrayList f644o = new ArrayList();
    public final ArrayList p = new ArrayList();
    public ArrayList q = new ArrayList();
    public final ArrayList r = new ArrayList();
    public Interpolator s = new DecelerateInterpolator();

    /* loaded from: classes4.dex */
    public static class a implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            cr3.f(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            cr3.f(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            cr3.f(animator, "animator");
        }
    }

    /* loaded from: classes4.dex */
    public static final class c {
        public c() {
        }

        public final void a(View view) {
            cr3.f(view, "v");
            view.setAlpha(1.0f);
            view.setScaleY(1.0f);
            view.setScaleX(1.0f);
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            view.setRotation(0.0f);
            view.setRotationY(0.0f);
            view.setRotationX(0.0f);
            view.setPivotY(view.getMeasuredHeight() / 2.0f);
            view.setPivotX(view.getMeasuredWidth() / 2.0f);
            view.animate().setInterpolator(null).setStartDelay(0L);
        }

        public /* synthetic */ c(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public final class d extends a {
        public RecyclerView.a0 a;
        public final /* synthetic */ r40 b;

        public d(r40 r40Var, RecyclerView.a0 a0Var) {
            cr3.f(a0Var, "viewHolder");
            this.b = r40Var;
            this.a = a0Var;
        }

        @Override // o.r40.a, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            cr3.f(animator, "animator");
            c cVar = r40.t;
            View view = this.a.itemView;
            cr3.e(view, "viewHolder.itemView");
            cVar.a(view);
        }

        @Override // o.r40.a, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animator");
            c cVar = r40.t;
            View view = this.a.itemView;
            cr3.e(view, "viewHolder.itemView");
            cVar.a(view);
            this.b.F(this.a);
            this.b.o0().remove(this.a);
            this.b.i0();
        }

        @Override // o.r40.a, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            cr3.f(animator, "animator");
            this.b.G(this.a);
        }
    }

    /* loaded from: classes4.dex */
    public final class e extends a {
        public RecyclerView.a0 a;
        public final /* synthetic */ r40 b;

        public e(r40 r40Var, RecyclerView.a0 a0Var) {
            cr3.f(a0Var, "viewHolder");
            this.b = r40Var;
            this.a = a0Var;
        }

        @Override // o.r40.a, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            cr3.f(animator, "animator");
            c cVar = r40.t;
            View view = this.a.itemView;
            cr3.e(view, "viewHolder.itemView");
            cVar.a(view);
        }

        @Override // o.r40.a, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animator");
            c cVar = r40.t;
            View view = this.a.itemView;
            cr3.e(view, "viewHolder.itemView");
            cVar.a(view);
            this.b.L(this.a);
            this.b.r0().remove(this.a);
            this.b.i0();
        }

        @Override // o.r40.a, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            cr3.f(animator, "animator");
            this.b.M(this.a);
        }
    }

    /* loaded from: classes4.dex */
    public static final class f {
        public RecyclerView.a0 a;
        public int b;
        public int c;
        public int d;
        public int e;

        public f(RecyclerView.a0 a0Var, int i, int i2, int i3, int i4) {
            cr3.f(a0Var, "holder");
            this.a = a0Var;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
        }

        public final int a() {
            return this.b;
        }

        public final int b() {
            return this.c;
        }

        public final RecyclerView.a0 c() {
            return this.a;
        }

        public final int d() {
            return this.d;
        }

        public final int e() {
            return this.e;
        }
    }

    /* loaded from: classes4.dex */
    public static final class g extends a {
        public final /* synthetic */ b b;
        public final /* synthetic */ ViewPropertyAnimator c;
        public final /* synthetic */ View d;

        public g(b bVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.b = bVar;
            this.c = viewPropertyAnimator;
            this.d = view;
        }

        @Override // o.r40.a, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animator");
            this.c.setListener(null);
            this.d.setAlpha(1.0f);
            this.d.setTranslationX(0.0f);
            this.d.setTranslationY(0.0f);
            r40.this.H(this.b.d(), true);
            if (this.b.d() != null) {
                ArrayList arrayList = r40.this.r;
                RecyclerView.a0 d = this.b.d();
                cr3.c(d);
                arrayList.remove(d);
            }
            r40.this.i0();
        }

        @Override // o.r40.a, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            cr3.f(animator, "animator");
            r40.this.I(this.b.d(), true);
        }
    }

    /* loaded from: classes4.dex */
    public static final class h extends a {
        public final /* synthetic */ b b;
        public final /* synthetic */ ViewPropertyAnimator c;
        public final /* synthetic */ View d;

        public h(b bVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.b = bVar;
            this.c = viewPropertyAnimator;
            this.d = view;
        }

        @Override // o.r40.a, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animator");
            this.c.setListener(null);
            this.d.setAlpha(1.0f);
            this.d.setTranslationX(0.0f);
            this.d.setTranslationY(0.0f);
            r40.this.H(this.b.c(), false);
            if (this.b.c() != null) {
                ArrayList arrayList = r40.this.r;
                RecyclerView.a0 c = this.b.c();
                cr3.c(c);
                arrayList.remove(c);
            }
            r40.this.i0();
        }

        @Override // o.r40.a, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            cr3.f(animator, "animator");
            r40.this.I(this.b.c(), false);
        }
    }

    /* loaded from: classes4.dex */
    public static final class i extends a {
        public final /* synthetic */ RecyclerView.a0 b;
        public final /* synthetic */ int c;
        public final /* synthetic */ View d;
        public final /* synthetic */ int e;
        public final /* synthetic */ ViewPropertyAnimator f;

        public i(RecyclerView.a0 a0Var, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator) {
            this.b = a0Var;
            this.c = i;
            this.d = view;
            this.e = i2;
            this.f = viewPropertyAnimator;
        }

        @Override // o.r40.a, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            cr3.f(animator, "animator");
            if (this.c != 0) {
                this.d.setTranslationX(0.0f);
            }
            if (this.e != 0) {
                this.d.setTranslationY(0.0f);
            }
        }

        @Override // o.r40.a, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animator");
            this.f.setListener(null);
            r40.this.J(this.b);
            r40.this.p.remove(this.b);
            r40.this.i0();
        }

        @Override // o.r40.a, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            cr3.f(animator, "animator");
            r40.this.K(this.b);
        }
    }

    public r40() {
        W(false);
    }

    private final void f0(RecyclerView.a0 a0Var, int i2, int i3, int i4, int i5) {
        View view = a0Var.itemView;
        cr3.e(view, "holder.itemView");
        int i6 = i4 - i2;
        int i7 = i5 - i3;
        if (i6 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i7 != 0) {
            view.animate().translationY(0.0f);
        }
        this.p.add(a0Var);
        ViewPropertyAnimator animate = view.animate();
        animate.setDuration(n()).setListener(new i(a0Var, i6, view, i7, animate)).start();
    }

    private final void h0(List list) {
        int size = list.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i2 = size - 1;
            ((RecyclerView.a0) list.get(size)).itemView.animate().cancel();
            if (i2 >= 0) {
                size = i2;
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i0() {
        if (!p()) {
            i();
        }
    }

    private final void l0(List list, RecyclerView.a0 a0Var) {
        int size = list.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i2 = size - 1;
            b bVar = (b) list.get(size);
            if (n0(bVar, a0Var) && bVar.d() == null && bVar.c() == null) {
                list.remove(bVar);
            }
            if (i2 >= 0) {
                size = i2;
            } else {
                return;
            }
        }
    }

    public static final void x0(r40 r40Var, ArrayList arrayList) {
        cr3.f(r40Var, "this$0");
        cr3.f(arrayList, "$moves");
        if (!r40Var.m.remove(arrayList)) {
            return;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            f fVar = (f) it2.next();
            r40Var.f0(fVar.c(), fVar.a(), fVar.b(), fVar.d(), fVar.e());
        }
        arrayList.clear();
    }

    public static final void y0(r40 r40Var, ArrayList arrayList) {
        cr3.f(r40Var, "this$0");
        cr3.f(arrayList, "$changes");
        if (!r40Var.n.remove(arrayList)) {
            return;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            b bVar = (b) it2.next();
            cr3.e(bVar, "change");
            r40Var.e0(bVar);
        }
        arrayList.clear();
    }

    public static final void z0(r40 r40Var, ArrayList arrayList) {
        cr3.f(r40Var, "this$0");
        cr3.f(arrayList, "$additions");
        if (!r40Var.l.remove(arrayList)) {
            return;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            RecyclerView.a0 a0Var = (RecyclerView.a0) it2.next();
            cr3.e(a0Var, "holder");
            r40Var.j0(a0Var);
        }
        arrayList.clear();
    }

    public final void A0(Interpolator interpolator) {
        cr3.f(interpolator, "<set-?>");
        this.s = interpolator;
    }

    @Override // androidx.recyclerview.widget.s
    public boolean B(RecyclerView.a0 a0Var) {
        cr3.f(a0Var, "holder");
        j(a0Var);
        t0(a0Var);
        this.i.add(a0Var);
        return true;
    }

    @Override // androidx.recyclerview.widget.s
    public boolean C(RecyclerView.a0 a0Var, RecyclerView.a0 a0Var2, int i2, int i3, int i4, int i5) {
        cr3.f(a0Var, "oldHolder");
        cr3.f(a0Var2, "newHolder");
        if (a0Var == a0Var2) {
            return D(a0Var, i2, i3, i4, i5);
        }
        float translationX = a0Var.itemView.getTranslationX();
        float translationY = a0Var.itemView.getTranslationY();
        float alpha = a0Var.itemView.getAlpha();
        j(a0Var);
        a0Var.itemView.setTranslationX(translationX);
        a0Var.itemView.setTranslationY(translationY);
        a0Var.itemView.setAlpha(alpha);
        j(a0Var2);
        a0Var2.itemView.setTranslationX(-((int) ((i4 - i2) - translationX)));
        a0Var2.itemView.setTranslationY(-((int) ((i5 - i3) - translationY)));
        a0Var2.itemView.setAlpha(0.0f);
        this.k.add(new b(a0Var, a0Var2, i2, i3, i4, i5));
        return true;
    }

    @Override // androidx.recyclerview.widget.s
    public boolean D(RecyclerView.a0 a0Var, int i2, int i3, int i4, int i5) {
        cr3.f(a0Var, "holder");
        View view = a0Var.itemView;
        cr3.e(view, "holder.itemView");
        int translationX = i2 + ((int) a0Var.itemView.getTranslationX());
        int translationY = i3 + ((int) a0Var.itemView.getTranslationY());
        j(a0Var);
        int i6 = i4 - translationX;
        int i7 = i5 - translationY;
        if (i6 == 0 && i7 == 0) {
            J(a0Var);
            return false;
        }
        if (i6 != 0) {
            view.setTranslationX(-i6);
        }
        if (i7 != 0) {
            view.setTranslationY(-i7);
        }
        this.j.add(new f(a0Var, translationX, translationY, i4, i5));
        return true;
    }

    @Override // androidx.recyclerview.widget.s
    public boolean E(RecyclerView.a0 a0Var) {
        cr3.f(a0Var, "holder");
        j(a0Var);
        v0(a0Var);
        this.h.add(a0Var);
        return true;
    }

    public abstract void d0(RecyclerView.a0 a0Var);

    public final void e0(b bVar) {
        View view;
        RecyclerView.a0 d2 = bVar.d();
        View view2 = null;
        if (d2 != null) {
            view = d2.itemView;
        } else {
            view = null;
        }
        RecyclerView.a0 c2 = bVar.c();
        if (c2 != null) {
            view2 = c2.itemView;
        }
        if (view != null) {
            if (bVar.d() != null) {
                ArrayList arrayList = this.r;
                RecyclerView.a0 d3 = bVar.d();
                cr3.c(d3);
                arrayList.add(d3);
            }
            ViewPropertyAnimator duration = view.animate().setDuration(m());
            cr3.e(duration, "view.animate().setDurati…   changeDuration\n      )");
            duration.translationX(bVar.e() - bVar.a());
            duration.translationY(bVar.f() - bVar.b());
            duration.alpha(0.0f).setListener(new g(bVar, duration, view)).start();
        }
        if (view2 != null) {
            if (bVar.c() != null) {
                ArrayList arrayList2 = this.r;
                RecyclerView.a0 c3 = bVar.c();
                cr3.c(c3);
                arrayList2.add(c3);
            }
            ViewPropertyAnimator animate = view2.animate();
            animate.translationX(0.0f).translationY(0.0f).setDuration(m()).alpha(1.0f).setListener(new h(bVar, animate, view2)).start();
        }
    }

    public abstract void g0(RecyclerView.a0 a0Var);

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void j(RecyclerView.a0 a0Var) {
        cr3.f(a0Var, "item");
        View view = a0Var.itemView;
        cr3.e(view, "item.itemView");
        view.animate().cancel();
        int size = this.j.size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = size - 1;
                Object obj = this.j.get(size);
                cr3.e(obj, "pendingMoves[i]");
                if (((f) obj).c() == a0Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    J(a0Var);
                    this.j.remove(size);
                }
                if (i2 < 0) {
                    break;
                }
                size = i2;
            }
        }
        l0(this.k, a0Var);
        if (this.h.remove(a0Var)) {
            c cVar = t;
            View view2 = a0Var.itemView;
            cr3.e(view2, "item.itemView");
            cVar.a(view2);
            L(a0Var);
        }
        if (this.i.remove(a0Var)) {
            c cVar2 = t;
            View view3 = a0Var.itemView;
            cr3.e(view3, "item.itemView");
            cVar2.a(view3);
            F(a0Var);
        }
        int size2 = this.n.size() - 1;
        if (size2 >= 0) {
            while (true) {
                int i3 = size2 - 1;
                Object obj2 = this.n.get(size2);
                cr3.e(obj2, "changesList[i]");
                ArrayList arrayList = (ArrayList) obj2;
                l0(arrayList, a0Var);
                if (arrayList.isEmpty()) {
                    this.n.remove(size2);
                }
                if (i3 < 0) {
                    break;
                }
                size2 = i3;
            }
        }
        int size3 = this.m.size() - 1;
        if (size3 >= 0) {
            while (true) {
                int i4 = size3 - 1;
                Object obj3 = this.m.get(size3);
                cr3.e(obj3, "movesList[i]");
                ArrayList arrayList2 = (ArrayList) obj3;
                int size4 = arrayList2.size() - 1;
                if (size4 >= 0) {
                    while (true) {
                        int i5 = size4 - 1;
                        Object obj4 = arrayList2.get(size4);
                        cr3.e(obj4, "moves[j]");
                        if (((f) obj4).c() == a0Var) {
                            view.setTranslationY(0.0f);
                            view.setTranslationX(0.0f);
                            J(a0Var);
                            arrayList2.remove(size4);
                            if (arrayList2.isEmpty()) {
                                this.m.remove(size3);
                            }
                        } else if (i5 < 0) {
                            break;
                        } else {
                            size4 = i5;
                        }
                    }
                }
                if (i4 < 0) {
                    break;
                }
                size3 = i4;
            }
        }
        int size5 = this.l.size() - 1;
        if (size5 >= 0) {
            while (true) {
                int i6 = size5 - 1;
                Object obj5 = this.l.get(size5);
                cr3.e(obj5, "additionsList[i]");
                ArrayList arrayList3 = (ArrayList) obj5;
                if (arrayList3.remove(a0Var)) {
                    c cVar3 = t;
                    View view4 = a0Var.itemView;
                    cr3.e(view4, "item.itemView");
                    cVar3.a(view4);
                    F(a0Var);
                    if (arrayList3.isEmpty()) {
                        this.l.remove(size5);
                    }
                }
                if (i6 < 0) {
                    break;
                }
                size5 = i6;
            }
        }
        this.q.remove(a0Var);
        this.f644o.remove(a0Var);
        this.r.remove(a0Var);
        this.p.remove(a0Var);
        i0();
    }

    public final void j0(RecyclerView.a0 a0Var) {
        d0(a0Var);
        this.f644o.add(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void k() {
        int size = this.j.size();
        while (true) {
            size--;
            if (-1 >= size) {
                break;
            }
            Object obj = this.j.get(size);
            cr3.e(obj, "pendingMoves[i]");
            f fVar = (f) obj;
            View view = fVar.c().itemView;
            cr3.e(view, "item.holder.itemView");
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            J(fVar.c());
            this.j.remove(size);
        }
        for (int size2 = this.h.size() - 1; -1 < size2; size2--) {
            Object obj2 = this.h.get(size2);
            cr3.e(obj2, "pendingRemovals[i]");
            L((RecyclerView.a0) obj2);
            this.h.remove(size2);
        }
        int size3 = this.i.size();
        while (true) {
            size3--;
            if (-1 >= size3) {
                break;
            }
            Object obj3 = this.i.get(size3);
            cr3.e(obj3, "pendingAdditions[i]");
            RecyclerView.a0 a0Var = (RecyclerView.a0) obj3;
            c cVar = t;
            View view2 = a0Var.itemView;
            cr3.e(view2, "item.itemView");
            cVar.a(view2);
            F(a0Var);
            this.i.remove(size3);
        }
        for (int size4 = this.k.size() - 1; -1 < size4; size4--) {
            Object obj4 = this.k.get(size4);
            cr3.e(obj4, "pendingChanges[i]");
            m0((b) obj4);
        }
        this.k.clear();
        if (!p()) {
            return;
        }
        for (int size5 = this.m.size() - 1; -1 < size5; size5--) {
            Object obj5 = this.m.get(size5);
            cr3.e(obj5, "movesList[i]");
            ArrayList arrayList = (ArrayList) obj5;
            for (int size6 = arrayList.size() - 1; -1 < size6; size6--) {
                Object obj6 = arrayList.get(size6);
                cr3.e(obj6, "moves[j]");
                f fVar2 = (f) obj6;
                View view3 = fVar2.c().itemView;
                cr3.e(view3, "item.itemView");
                view3.setTranslationY(0.0f);
                view3.setTranslationX(0.0f);
                J(fVar2.c());
                arrayList.remove(size6);
                if (arrayList.isEmpty()) {
                    this.m.remove(arrayList);
                }
            }
        }
        for (int size7 = this.l.size() - 1; -1 < size7; size7--) {
            Object obj7 = this.l.get(size7);
            cr3.e(obj7, "additionsList[i]");
            ArrayList arrayList2 = (ArrayList) obj7;
            for (int size8 = arrayList2.size() - 1; -1 < size8; size8--) {
                Object obj8 = arrayList2.get(size8);
                cr3.e(obj8, "additions[j]");
                RecyclerView.a0 a0Var2 = (RecyclerView.a0) obj8;
                View view4 = a0Var2.itemView;
                cr3.e(view4, "item.itemView");
                view4.setAlpha(1.0f);
                F(a0Var2);
                if (size8 < arrayList2.size()) {
                    arrayList2.remove(size8);
                }
                if (arrayList2.isEmpty()) {
                    this.l.remove(arrayList2);
                }
            }
        }
        for (int size9 = this.n.size() - 1; -1 < size9; size9--) {
            Object obj9 = this.n.get(size9);
            cr3.e(obj9, "changesList[i]");
            ArrayList arrayList3 = (ArrayList) obj9;
            for (int size10 = arrayList3.size() - 1; -1 < size10; size10--) {
                Object obj10 = arrayList3.get(size10);
                cr3.e(obj10, "changes[j]");
                m0((b) obj10);
                if (arrayList3.isEmpty()) {
                    this.n.remove(arrayList3);
                }
            }
        }
        h0(this.q);
        h0(this.p);
        h0(this.f644o);
        h0(this.r);
        i();
    }

    public final void k0(RecyclerView.a0 a0Var) {
        g0(a0Var);
        this.q.add(a0Var);
    }

    public final void m0(b bVar) {
        if (bVar.d() != null) {
            n0(bVar, bVar.d());
        }
        if (bVar.c() != null) {
            n0(bVar, bVar.c());
        }
    }

    public final boolean n0(b bVar, RecyclerView.a0 a0Var) {
        boolean z = false;
        if (bVar.c() == a0Var) {
            bVar.g(null);
        } else if (bVar.d() != a0Var) {
            return false;
        } else {
            bVar.h(null);
            z = true;
        }
        cr3.c(a0Var);
        a0Var.itemView.setAlpha(1.0f);
        a0Var.itemView.setTranslationX(0.0f);
        a0Var.itemView.setTranslationY(0.0f);
        H(a0Var, z);
        return true;
    }

    public final ArrayList o0() {
        return this.f644o;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean p() {
        if ((!this.i.isEmpty()) || (!this.k.isEmpty()) || (!this.j.isEmpty()) || (!this.h.isEmpty()) || (!this.p.isEmpty()) || (!this.q.isEmpty()) || (!this.f644o.isEmpty()) || (!this.r.isEmpty()) || (!this.m.isEmpty()) || (!this.l.isEmpty()) || (!this.n.isEmpty())) {
            return true;
        }
        return false;
    }

    public final long p0(RecyclerView.a0 a0Var) {
        cr3.f(a0Var, "holder");
        return Math.abs((a0Var.getAdapterPosition() * l()) / 4);
    }

    public final Interpolator q0() {
        return this.s;
    }

    public final ArrayList r0() {
        return this.q;
    }

    public final long s0(RecyclerView.a0 a0Var) {
        cr3.f(a0Var, "holder");
        return Math.abs((a0Var.getOldPosition() * o()) / 4);
    }

    public final void t0(RecyclerView.a0 a0Var) {
        c cVar = t;
        View view = a0Var.itemView;
        cr3.e(view, "holder.itemView");
        cVar.a(view);
        u0(a0Var);
    }

    public void u0(RecyclerView.a0 a0Var) {
        cr3.f(a0Var, "holder");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void v() {
        long j;
        long j2;
        boolean z = !this.h.isEmpty();
        boolean z2 = !this.j.isEmpty();
        boolean z3 = !this.k.isEmpty();
        boolean z4 = !this.i.isEmpty();
        if (!z && !z2 && !z4 && !z3) {
            return;
        }
        Iterator it2 = this.h.iterator();
        while (it2.hasNext()) {
            RecyclerView.a0 a0Var = (RecyclerView.a0) it2.next();
            cr3.e(a0Var, "holder");
            k0(a0Var);
        }
        this.h.clear();
        if (z2) {
            final ArrayList arrayList = new ArrayList(this.j);
            this.m.add(arrayList);
            this.j.clear();
            Runnable runnable = new Runnable() { // from class: o.o40
                @Override // java.lang.Runnable
                public final void run() {
                    r40.x0(r40.this, arrayList);
                }
            };
            if (z) {
                View view = ((f) arrayList.get(0)).c().itemView;
                cr3.e(view, "moves[0].holder.itemView");
                view.postOnAnimationDelayed(runnable, o());
            } else {
                runnable.run();
            }
        }
        if (z3) {
            final ArrayList arrayList2 = new ArrayList(this.k);
            this.n.add(arrayList2);
            this.k.clear();
            Runnable runnable2 = new Runnable() { // from class: o.p40
                @Override // java.lang.Runnable
                public final void run() {
                    r40.y0(r40.this, arrayList2);
                }
            };
            if (z) {
                RecyclerView.a0 d2 = ((b) arrayList2.get(0)).d();
                cr3.c(d2);
                d2.itemView.postOnAnimationDelayed(runnable2, o());
            } else {
                runnable2.run();
            }
        }
        if (z4) {
            final ArrayList arrayList3 = new ArrayList(this.i);
            this.l.add(arrayList3);
            this.i.clear();
            Runnable runnable3 = new Runnable() { // from class: o.q40
                @Override // java.lang.Runnable
                public final void run() {
                    r40.z0(r40.this, arrayList3);
                }
            };
            if (!z && !z2 && !z3) {
                runnable3.run();
                return;
            }
            long j3 = 0;
            if (z) {
                j = o();
            } else {
                j = 0;
            }
            if (z2) {
                j2 = n();
            } else {
                j2 = 0;
            }
            if (z3) {
                j3 = m();
            }
            long d3 = j + tb6.d(j2, j3);
            View view2 = ((RecyclerView.a0) arrayList3.get(0)).itemView;
            cr3.e(view2, "additions[0].itemView");
            view2.postOnAnimationDelayed(runnable3, d3);
        }
    }

    public final void v0(RecyclerView.a0 a0Var) {
        c cVar = t;
        View view = a0Var.itemView;
        cr3.e(view, "holder.itemView");
        cVar.a(view);
        w0(a0Var);
    }

    public void w0(RecyclerView.a0 a0Var) {
        cr3.f(a0Var, "holder");
    }

    /* loaded from: classes4.dex */
    public static final class b {
        public RecyclerView.a0 a;
        public RecyclerView.a0 b;
        public int c;
        public int d;
        public int e;
        public int f;

        public b(RecyclerView.a0 a0Var, RecyclerView.a0 a0Var2) {
            this.a = a0Var;
            this.b = a0Var2;
        }

        public final int a() {
            return this.c;
        }

        public final int b() {
            return this.d;
        }

        public final RecyclerView.a0 c() {
            return this.b;
        }

        public final RecyclerView.a0 d() {
            return this.a;
        }

        public final int e() {
            return this.e;
        }

        public final int f() {
            return this.f;
        }

        public final void g(RecyclerView.a0 a0Var) {
            this.b = a0Var;
        }

        public final void h(RecyclerView.a0 a0Var) {
            this.a = a0Var;
        }

        public String toString() {
            RecyclerView.a0 a0Var = this.a;
            RecyclerView.a0 a0Var2 = this.b;
            int i = this.c;
            int i2 = this.d;
            int i3 = this.e;
            int i4 = this.f;
            return "ChangeInfo{oldHolder=" + a0Var + ", newHolder=" + a0Var2 + ", fromX=" + i + ", fromY=" + i2 + ", toX=" + i3 + ", toY=" + i4 + "}";
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public b(RecyclerView.a0 a0Var, RecyclerView.a0 a0Var2, int i, int i2, int i3, int i4) {
            this(a0Var, a0Var2);
            cr3.f(a0Var, "oldHolder");
            cr3.f(a0Var2, "newHolder");
            this.c = i;
            this.d = i2;
            this.e = i3;
            this.f = i4;
        }
    }
}
