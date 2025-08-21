package com.snaptube.premium.dialog.coordinator;

import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.snaptube.premium.dialog.coordinator.PopCoordinator;
import com.snaptube.premium.dialog.coordinator.a;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import o.f60;
import o.gn6;
import o.i24;
import o.o18;
import o.pu2;
import o.pu6;
import o.qr7;
import o.te3;
import o.vv7;
import o.w3;
import o.yh;
import o.zr7;
import rx.c;
/* loaded from: classes4.dex */
public class PopCoordinator implements com.snaptube.premium.dialog.coordinator.a, i24 {
    public static HashMap m = new HashMap();
    public FragmentActivity a;
    public List b;
    public List d;
    public IPopElement i;
    public Long j;
    public qr7 l;
    public volatile List c = new LinkedList();
    public int e = 0;
    public int f = 2;
    public boolean g = false;
    public Handler h = new Handler(Looper.getMainLooper());
    public final Long k = 500L;

    /* loaded from: classes4.dex */
    public static final class a implements a.InterfaceC0404a {
        public PopCoordinator a;
        public List b = new LinkedList();

        public a(PopCoordinator popCoordinator) {
            this.a = popCoordinator;
        }

        @Override // com.snaptube.premium.dialog.coordinator.a.InterfaceC0404a
        public a.InterfaceC0404a a(int i) {
            this.a.f = i;
            return this;
        }

        @Override // com.snaptube.premium.dialog.coordinator.a.InterfaceC0404a
        public a.InterfaceC0404a b(f60 f60Var) {
            if (f60Var != null && f60Var.o()) {
                this.b.add(f60Var);
                f60Var.W(this.a);
            }
            return this;
        }

        @Override // com.snaptube.premium.dialog.coordinator.a.InterfaceC0404a
        public com.snaptube.premium.dialog.coordinator.a complete() {
            this.a.b = this.b;
            return this.a;
        }
    }

    public PopCoordinator(FragmentActivity fragmentActivity) {
        this.a = fragmentActivity;
        fragmentActivity.getLifecycle().a(this);
    }

    public static /* synthetic */ Boolean X(List list) {
        return Boolean.valueOf(!list.isEmpty());
    }

    public static com.snaptube.premium.dialog.coordinator.a i0(FragmentActivity fragmentActivity) {
        com.snaptube.premium.dialog.coordinator.a aVar = (com.snaptube.premium.dialog.coordinator.a) m.get(fragmentActivity);
        if (aVar == null) {
            PopCoordinator popCoordinator = new PopCoordinator(fragmentActivity);
            m.put(fragmentActivity, popCoordinator);
            return popCoordinator;
        }
        return aVar;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    private void onActivityCreate() {
        S();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private void onActivityDestroy() {
        zr7.a(this.l);
        List list = this.d;
        if (list != null) {
            list.clear();
        }
        m.remove(this.a);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private void onActivityResume() {
        this.a.getWindow().getDecorView().postDelayed(new Runnable() { // from class: o.q06
            @Override // java.lang.Runnable
            public final void run() {
                PopCoordinator.this.d0();
            }
        }, 500L);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private void onActivityStart() {
        S();
    }

    public final boolean C(IPopElement iPopElement, IPopElement iPopElement2) {
        if (iPopElement == null || (iPopElement instanceof te3)) {
            return true;
        }
        if (this.e < this.f && !iPopElement.equals(iPopElement2) && iPopElement.g(iPopElement2) && iPopElement2.f(iPopElement)) {
            return true;
        }
        return false;
    }

    public final void N(String str, Object obj) {
        List list = this.b;
        if (list != null && list.size() > 0) {
            for (f60 f60Var : this.b) {
                f60Var.N(str, obj);
            }
        }
    }

    public final void S() {
        T(null);
    }

    public final void T(final IPopElement iPopElement) {
        zr7.a(this.l);
        this.l = c.K(new Callable() { // from class: o.m06
            @Override // java.util.concurrent.Callable
            public final Object call() {
                List W;
                W = PopCoordinator.this.W(iPopElement);
                return W;
            }
        }).C(new pu2() { // from class: o.n06
            @Override // o.pu2
            public final Object call(Object obj) {
                Boolean X;
                X = PopCoordinator.X((List) obj);
                return X;
            }
        }).x0(pu6.d()).W(yh.c()).s0(new w3() { // from class: o.o06
            @Override // o.w3
            public final void call(Object obj) {
                PopCoordinator.this.Z(iPopElement, (List) obj);
            }
        }, new w3() { // from class: o.p06
            @Override // o.w3
            public final void call(Object obj) {
                ProductionEnv.logException("DialogException", (Throwable) obj);
            }
        });
    }

    public final IPopElement V() {
        if (this.i != null && System.currentTimeMillis() - this.j.longValue() < this.k.longValue()) {
            return this.i;
        }
        return null;
    }

    public final /* synthetic */ List W(IPopElement iPopElement) {
        List list;
        gn6.g("findElementToPop");
        ArrayList arrayList = new ArrayList();
        ProductionEnv.debugLog("PopCoordinator", "findElementToPop previous: " + iPopElement + " currFollowCount: " + this.e + " disableAllPop: " + this.g);
        if (!this.g && this.c.size() < 2 && (list = this.b) != null && list.size() > 0 && vv7.U(this.a)) {
            for (f60 f60Var : this.b) {
                if (f60Var.t()) {
                    ProductionEnv.debugLog("PopCoordinator", "findElementToPop element: " + f60Var);
                    arrayList.add(f60Var);
                }
            }
        }
        return arrayList;
    }

    public final /* synthetic */ void Z(IPopElement iPopElement, List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            f60 f60Var = (f60) it2.next();
            ProductionEnv.debugLog("PopCoordinator", "UI prepare to show pop " + f60Var);
            if (y(iPopElement, f60Var)) {
                boolean h0 = h0(f60Var);
                ProductionEnv.debugLog("PopCoordinator", "UI findElementToPop checkAndBlockPop: " + h0 + " element is " + f60Var);
                if (h0) {
                    boolean S = f60Var.S();
                    ProductionEnv.debugLog("PopCoordinator", "UI findElementToPop doPop: " + S);
                    if (S) {
                        if (iPopElement != null) {
                            if (!(f60Var instanceof te3)) {
                                this.e++;
                            }
                        } else if (f60Var instanceof te3) {
                            this.e = 0;
                        } else {
                            this.e = 1;
                        }
                        f0(f60Var);
                        return;
                    }
                    this.c.remove(f60Var);
                } else {
                    continue;
                }
            }
        }
    }

    @Override // com.snaptube.premium.dialog.coordinator.a
    public void a(boolean z) {
        this.g = z;
    }

    @Override // com.snaptube.premium.dialog.coordinator.a
    public void c(IPopElement iPopElement) {
        List list;
        ProductionEnv.debugLog("PopCoordinator", "finishPop popElement: " + iPopElement);
        if (iPopElement == null) {
            return;
        }
        boolean remove = this.c.remove(iPopElement);
        ProductionEnv.debugLog("PopCoordinator", "finishPop remove: " + remove);
        if (!remove) {
            return;
        }
        e0(iPopElement);
        if ((iPopElement instanceof f60) && !((f60) iPopElement).V() && (list = this.b) != null && list.size() > 0) {
            this.b.remove(iPopElement);
        }
        ProductionEnv.debugLog("PopCoordinator", "finishPop currPopElements.size(): " + this.c.size());
        if (this.c.size() == 0) {
            T(iPopElement);
            this.i = iPopElement;
            this.j = Long.valueOf(System.currentTimeMillis());
        }
    }

    @Override // com.snaptube.premium.dialog.coordinator.a
    public a.InterfaceC0404a d() {
        return new a(this);
    }

    public final /* synthetic */ void d0() {
        T(V());
    }

    @Override // com.snaptube.premium.dialog.coordinator.a
    public boolean e() {
        for (IPopElement iPopElement : this.c) {
            if (iPopElement.c() == 4) {
                return true;
            }
        }
        return false;
    }

    public final void e0(IPopElement iPopElement) {
        List list = this.d;
        if (list != null && list.size() > 0) {
            for (a.b bVar : this.d) {
                bVar.m(iPopElement);
            }
        }
    }

    @Override // com.snaptube.premium.dialog.coordinator.a
    public int f() {
        return this.c.size();
    }

    public final void f0(IPopElement iPopElement) {
        List list = this.d;
        if (list != null && list.size() > 0) {
            for (a.b bVar : this.d) {
                bVar.p(iPopElement);
            }
        }
    }

    @Override // com.snaptube.premium.dialog.coordinator.a
    public void g(a.b bVar) {
        if (bVar == null) {
            return;
        }
        if (this.d == null) {
            this.d = new LinkedList();
        }
        this.d.add(bVar);
    }

    public void g0(String str, Object obj) {
        ProductionEnv.debugLog("PopCoordinator", "onEvent event: " + str + " param: " + obj);
        N(str, obj);
        S();
    }

    public final boolean h0(IPopElement iPopElement) {
        ProductionEnv.debugLog("PopCoordinator", "performCheckAndBlockPop popElement: " + iPopElement);
        ProductionEnv.debugLog("PopCoordinator", "performCheckAndBlockPop currPopElements size: " + this.c.size());
        if (iPopElement == null) {
            ProductionEnv.debugLog("PopCoordinator", "performCheckAndBlockPop popElement is null");
            return false;
        } else if (!vv7.U(this.a)) {
            ProductionEnv.debugLog("PopCoordinator", "performCheckAndBlockPop activity is not valid");
            return false;
        } else if (this.g) {
            ProductionEnv.debugLog("PopCoordinator", "performCheckAndBlockPop disableAllPop");
            return false;
        } else if (!o18.c()) {
            ProductionEnv.debugLog("PopCoordinator", "performCheckAndBlockPop not in main thread: ");
            return false;
        } else if (this.c.size() >= 2) {
            ProductionEnv.debugLog("PopCoordinator", "performCheckAndBlockPop over size ");
            return false;
        } else if (iPopElement.a()) {
            return true;
        } else {
            if (this.c.contains(iPopElement)) {
                ProductionEnv.debugLog("PopCoordinator", "performCheckAndBlockPop exist element");
                return false;
            } else if (this.c.isEmpty()) {
                this.c.add(iPopElement);
                return true;
            } else {
                IPopElement iPopElement2 = (IPopElement) this.c.get(0);
                if (iPopElement2.e(iPopElement) && iPopElement.d(iPopElement2)) {
                    this.c.add(iPopElement);
                    return true;
                }
                ProductionEnv.debugLog("PopCoordinator", "performCheckAndBlockPop cannot cover element and old is" + iPopElement2);
                return false;
            }
        }
    }

    @Override // com.snaptube.premium.dialog.coordinator.a
    public void onEvent(String str) {
        g0(str, null);
    }

    public final boolean y(IPopElement iPopElement, f60 f60Var) {
        if (!C(iPopElement, f60Var)) {
            ProductionEnv.debugLog("PopCoordinator", "findElementToPop previous: " + iPopElement + " and " + f60Var);
            return false;
        }
        Lifecycle.State b = this.a.getLifecycle().b();
        if (!f60Var.i()) {
            ProductionEnv.debugLog("PopCoordinator", "findElementToPop isConditionMatch: false" + f60Var);
            return false;
        } else if (!f60Var.r(b)) {
            ProductionEnv.debugLog("PopCoordinator", "findElementToPop isLifeStateMatch: " + b + " ,element is" + f60Var);
            return false;
        } else if (!f60Var.s()) {
            ProductionEnv.debugLog("PopCoordinator", "findElementToPop check pop is not valid on main thread : ");
            return false;
        } else {
            return true;
        }
    }
}
