package androidx.transition;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Transition;
import java.util.ArrayList;
import java.util.Iterator;
import o.h88;
import o.jn5;
import o.l88;
import o.m88;
/* loaded from: classes.dex */
public class f extends Transition {
    public int L;
    public ArrayList J = new ArrayList();
    public boolean K = true;
    public boolean M = false;
    public int N = 0;

    /* loaded from: classes.dex */
    public class a extends d {
        public final /* synthetic */ Transition a;

        public a(Transition transition) {
            this.a = transition;
        }

        @Override // androidx.transition.d, androidx.transition.Transition.f
        public void d(Transition transition) {
            this.a.T();
            transition.P(this);
        }
    }

    /* loaded from: classes.dex */
    public static class b extends d {
        public f a;

        public b(f fVar) {
            this.a = fVar;
        }

        @Override // androidx.transition.d, androidx.transition.Transition.f
        public void b(Transition transition) {
            f fVar = this.a;
            if (!fVar.M) {
                fVar.a0();
                this.a.M = true;
            }
        }

        @Override // androidx.transition.d, androidx.transition.Transition.f
        public void d(Transition transition) {
            f fVar = this.a;
            int i = fVar.L - 1;
            fVar.L = i;
            if (i == 0) {
                fVar.M = false;
                fVar.p();
            }
            transition.P(this);
        }
    }

    @Override // androidx.transition.Transition
    public void N(View view) {
        super.N(view);
        int size = this.J.size();
        for (int i = 0; i < size; i++) {
            ((Transition) this.J.get(i)).N(view);
        }
    }

    @Override // androidx.transition.Transition
    public void R(View view) {
        super.R(view);
        int size = this.J.size();
        for (int i = 0; i < size; i++) {
            ((Transition) this.J.get(i)).R(view);
        }
    }

    @Override // androidx.transition.Transition
    public void T() {
        if (this.J.isEmpty()) {
            a0();
            p();
            return;
        }
        o0();
        if (!this.K) {
            for (int i = 1; i < this.J.size(); i++) {
                ((Transition) this.J.get(i - 1)).a(new a((Transition) this.J.get(i)));
            }
            Transition transition = (Transition) this.J.get(0);
            if (transition != null) {
                transition.T();
                return;
            }
            return;
        }
        Iterator it2 = this.J.iterator();
        while (it2.hasNext()) {
            ((Transition) it2.next()).T();
        }
    }

    @Override // androidx.transition.Transition
    public void V(Transition.e eVar) {
        super.V(eVar);
        this.N |= 8;
        int size = this.J.size();
        for (int i = 0; i < size; i++) {
            ((Transition) this.J.get(i)).V(eVar);
        }
    }

    @Override // androidx.transition.Transition
    public void X(jn5 jn5Var) {
        super.X(jn5Var);
        this.N |= 4;
        if (this.J != null) {
            for (int i = 0; i < this.J.size(); i++) {
                ((Transition) this.J.get(i)).X(jn5Var);
            }
        }
    }

    @Override // androidx.transition.Transition
    public void Y(h88 h88Var) {
        super.Y(h88Var);
        this.N |= 2;
        int size = this.J.size();
        for (int i = 0; i < size; i++) {
            ((Transition) this.J.get(i)).Y(h88Var);
        }
    }

    @Override // androidx.transition.Transition
    public String b0(String str) {
        String b0 = super.b0(str);
        for (int i = 0; i < this.J.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(b0);
            sb.append("\n");
            sb.append(((Transition) this.J.get(i)).b0(str + "  "));
            b0 = sb.toString();
        }
        return b0;
    }

    @Override // androidx.transition.Transition
    /* renamed from: c0 */
    public f a(Transition.f fVar) {
        return (f) super.a(fVar);
    }

    @Override // androidx.transition.Transition
    public void cancel() {
        super.cancel();
        int size = this.J.size();
        for (int i = 0; i < size; i++) {
            ((Transition) this.J.get(i)).cancel();
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: d0 */
    public f b(View view) {
        for (int i = 0; i < this.J.size(); i++) {
            ((Transition) this.J.get(i)).b(view);
        }
        return (f) super.b(view);
    }

    public f e0(Transition transition) {
        f0(transition);
        long j = this.c;
        if (j >= 0) {
            transition.U(j);
        }
        if ((this.N & 1) != 0) {
            transition.W(s());
        }
        if ((this.N & 2) != 0) {
            transition.Y(w());
        }
        if ((this.N & 4) != 0) {
            transition.X(v());
        }
        if ((this.N & 8) != 0) {
            transition.V(r());
        }
        return this;
    }

    public final void f0(Transition transition) {
        this.J.add(transition);
        transition.r = this;
    }

    @Override // androidx.transition.Transition
    public void g(l88 l88Var) {
        if (G(l88Var.b)) {
            Iterator it2 = this.J.iterator();
            while (it2.hasNext()) {
                Transition transition = (Transition) it2.next();
                if (transition.G(l88Var.b)) {
                    transition.g(l88Var);
                    l88Var.c.add(transition);
                }
            }
        }
    }

    public Transition g0(int i) {
        if (i >= 0 && i < this.J.size()) {
            return (Transition) this.J.get(i);
        }
        return null;
    }

    public int h0() {
        return this.J.size();
    }

    @Override // androidx.transition.Transition
    public void i(l88 l88Var) {
        super.i(l88Var);
        int size = this.J.size();
        for (int i = 0; i < size; i++) {
            ((Transition) this.J.get(i)).i(l88Var);
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: i0 */
    public f P(Transition.f fVar) {
        return (f) super.P(fVar);
    }

    @Override // androidx.transition.Transition
    public void j(l88 l88Var) {
        if (G(l88Var.b)) {
            Iterator it2 = this.J.iterator();
            while (it2.hasNext()) {
                Transition transition = (Transition) it2.next();
                if (transition.G(l88Var.b)) {
                    transition.j(l88Var);
                    l88Var.c.add(transition);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: j0 */
    public f Q(View view) {
        for (int i = 0; i < this.J.size(); i++) {
            ((Transition) this.J.get(i)).Q(view);
        }
        return (f) super.Q(view);
    }

    @Override // androidx.transition.Transition
    /* renamed from: k0 */
    public f U(long j) {
        ArrayList arrayList;
        super.U(j);
        if (this.c >= 0 && (arrayList = this.J) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((Transition) this.J.get(i)).U(j);
            }
        }
        return this;
    }

    @Override // androidx.transition.Transition
    /* renamed from: l0 */
    public f W(TimeInterpolator timeInterpolator) {
        this.N |= 1;
        ArrayList arrayList = this.J;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((Transition) this.J.get(i)).W(timeInterpolator);
            }
        }
        return (f) super.W(timeInterpolator);
    }

    @Override // androidx.transition.Transition
    /* renamed from: m */
    public Transition clone() {
        f fVar = (f) super.clone();
        fVar.J = new ArrayList();
        int size = this.J.size();
        for (int i = 0; i < size; i++) {
            fVar.f0(((Transition) this.J.get(i)).clone());
        }
        return fVar;
    }

    public f m0(int i) {
        if (i != 0) {
            if (i == 1) {
                this.K = false;
            } else {
                throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i);
            }
        } else {
            this.K = true;
        }
        return this;
    }

    @Override // androidx.transition.Transition
    /* renamed from: n0 */
    public f Z(long j) {
        return (f) super.Z(j);
    }

    @Override // androidx.transition.Transition
    public void o(ViewGroup viewGroup, m88 m88Var, m88 m88Var2, ArrayList arrayList, ArrayList arrayList2) {
        long y = y();
        int size = this.J.size();
        for (int i = 0; i < size; i++) {
            Transition transition = (Transition) this.J.get(i);
            if (y > 0 && (this.K || i == 0)) {
                long y2 = transition.y();
                if (y2 > 0) {
                    transition.Z(y2 + y);
                } else {
                    transition.Z(y);
                }
            }
            transition.o(viewGroup, m88Var, m88Var2, arrayList, arrayList2);
        }
    }

    public final void o0() {
        b bVar = new b(this);
        Iterator it2 = this.J.iterator();
        while (it2.hasNext()) {
            ((Transition) it2.next()).a(bVar);
        }
        this.L = this.J.size();
    }
}
