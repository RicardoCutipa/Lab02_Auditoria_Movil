package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.motion.widget.c;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import o.ov4;
/* loaded from: classes.dex */
public class d {
    public final MotionLayout a;
    public HashSet c;
    public ArrayList e;
    public ArrayList b = new ArrayList();
    public String d = "ViewTransitionController";
    public ArrayList f = new ArrayList();

    /* loaded from: classes.dex */
    public class a implements b.a {
        public final /* synthetic */ c a;
        public final /* synthetic */ int b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ int d;

        public a(c cVar, int i, boolean z, int i2) {
            this.a = cVar;
            this.b = i;
            this.c = z;
            this.d = i2;
        }
    }

    public d(MotionLayout motionLayout) {
        this.a = motionLayout;
    }

    public void a(c cVar) {
        this.b.add(cVar);
        this.c = null;
        if (cVar.i() == 4) {
            f(cVar, true);
        } else if (cVar.i() == 5) {
            f(cVar, false);
        }
    }

    public void b(c.b bVar) {
        if (this.e == null) {
            this.e = new ArrayList();
        }
        this.e.add(bVar);
    }

    public void c() {
        ArrayList arrayList = this.e;
        if (arrayList == null) {
            return;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((c.b) it2.next()).a();
        }
        this.e.removeAll(this.f);
        this.f.clear();
        if (this.e.isEmpty()) {
            this.e = null;
        }
    }

    public boolean d(int i, ov4 ov4Var) {
        Iterator it2 = this.b.iterator();
        while (it2.hasNext()) {
            c cVar = (c) it2.next();
            if (cVar.e() == i) {
                cVar.f.a(ov4Var);
                return true;
            }
        }
        return false;
    }

    public void e() {
        this.a.invalidate();
    }

    public final void f(c cVar, boolean z) {
        ConstraintLayout.getSharedValues().a(cVar.h(), new a(cVar, cVar.h(), z, cVar.g()));
    }

    public void g(c.b bVar) {
        this.f.add(bVar);
    }

    public void h(MotionEvent motionEvent) {
        c cVar;
        int currentState = this.a.getCurrentState();
        if (currentState == -1) {
            return;
        }
        if (this.c == null) {
            this.c = new HashSet();
            Iterator it2 = this.b.iterator();
            while (it2.hasNext()) {
                c cVar2 = (c) it2.next();
                int childCount = this.a.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.a.getChildAt(i);
                    if (cVar2.k(childAt)) {
                        childAt.getId();
                        this.c.add(childAt);
                    }
                }
            }
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        Rect rect = new Rect();
        int action = motionEvent.getAction();
        ArrayList arrayList = this.e;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it3 = this.e.iterator();
            while (it3.hasNext()) {
                ((c.b) it3.next()).d(action, x, y);
            }
        }
        if (action == 0 || action == 1) {
            androidx.constraintlayout.widget.a X0 = this.a.X0(currentState);
            Iterator it4 = this.b.iterator();
            while (it4.hasNext()) {
                c cVar3 = (c) it4.next();
                if (cVar3.m(action)) {
                    Iterator it5 = this.c.iterator();
                    while (it5.hasNext()) {
                        View view = (View) it5.next();
                        if (cVar3.k(view)) {
                            view.getHitRect(rect);
                            if (rect.contains((int) x, (int) y)) {
                                cVar = cVar3;
                                cVar3.c(this, this.a, currentState, X0, view);
                            } else {
                                cVar = cVar3;
                            }
                            cVar3 = cVar;
                        }
                    }
                }
            }
        }
    }

    public void i(int i, View... viewArr) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = this.b.iterator();
        c cVar = null;
        while (it2.hasNext()) {
            c cVar2 = (c) it2.next();
            if (cVar2.e() == i) {
                for (View view : viewArr) {
                    if (cVar2.d(view)) {
                        arrayList.add(view);
                    }
                }
                if (!arrayList.isEmpty()) {
                    j(cVar2, (View[]) arrayList.toArray(new View[0]));
                    arrayList.clear();
                }
                cVar = cVar2;
            }
        }
        if (cVar == null) {
            Log.e(this.d, " Could not find ViewTransition");
        }
    }

    public final void j(c cVar, View... viewArr) {
        int currentState = this.a.getCurrentState();
        if (cVar.e != 2) {
            if (currentState == -1) {
                String str = this.d;
                Log.w(str, "No support for ViewTransition within transition yet. Currently: " + this.a.toString());
                return;
            }
            androidx.constraintlayout.widget.a X0 = this.a.X0(currentState);
            if (X0 == null) {
                return;
            }
            cVar.c(this, this.a, currentState, X0, viewArr);
            return;
        }
        cVar.c(this, this.a, currentState, null, viewArr);
    }
}
