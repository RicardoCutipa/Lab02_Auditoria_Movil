package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.core.view.ViewCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import o.bu6;
import o.ly;
import o.mt;
/* loaded from: classes.dex */
public class e {
    public static Transition c = new ly();
    public static ThreadLocal d = new ThreadLocal();
    public static ArrayList e = new ArrayList();
    public mt a = new mt();
    public mt b = new mt();

    /* loaded from: classes.dex */
    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
        public Transition a;
        public ViewGroup b;

        /* renamed from: androidx.transition.e$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0053a extends d {
            public final /* synthetic */ mt a;

            public C0053a(mt mtVar) {
                this.a = mtVar;
            }

            @Override // androidx.transition.d, androidx.transition.Transition.f
            public void d(Transition transition) {
                ((ArrayList) this.a.get(a.this.b)).remove(transition);
                transition.P(this);
            }
        }

        public a(Transition transition, ViewGroup viewGroup) {
            this.a = transition;
            this.b = viewGroup;
        }

        public final void a() {
            this.b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a();
            if (!e.e.remove(this.b)) {
                return true;
            }
            mt b = e.b();
            ArrayList arrayList = (ArrayList) b.get(this.b);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList();
                b.put(this.b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.a);
            this.a.a(new C0053a(b));
            this.a.k(this.b, false);
            if (arrayList2 != null) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ((Transition) it2.next()).R(this.b);
                }
            }
            this.a.O(this.b);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            a();
            e.e.remove(this.b);
            ArrayList arrayList = (ArrayList) e.b().get(this.b);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((Transition) it2.next()).R(this.b);
                }
            }
            this.a.l(true);
        }
    }

    public static void a(ViewGroup viewGroup, Transition transition) {
        if (!e.contains(viewGroup) && ViewCompat.isLaidOut(viewGroup)) {
            e.add(viewGroup);
            if (transition == null) {
                transition = c;
            }
            Transition clone = transition.clone();
            d(viewGroup, clone);
            bu6.b(viewGroup, null);
            c(viewGroup, clone);
        }
    }

    public static mt b() {
        mt mtVar;
        WeakReference weakReference = (WeakReference) d.get();
        if (weakReference != null && (mtVar = (mt) weakReference.get()) != null) {
            return mtVar;
        }
        mt mtVar2 = new mt();
        d.set(new WeakReference(mtVar2));
        return mtVar2;
    }

    public static void c(ViewGroup viewGroup, Transition transition) {
        if (transition != null && viewGroup != null) {
            a aVar = new a(transition, viewGroup);
            viewGroup.addOnAttachStateChangeListener(aVar);
            viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
        }
    }

    public static void d(ViewGroup viewGroup, Transition transition) {
        ArrayList arrayList = (ArrayList) b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((Transition) it2.next()).N(viewGroup);
            }
        }
        if (transition != null) {
            transition.k(viewGroup, true);
        }
        bu6.a(viewGroup);
    }
}
