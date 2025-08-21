package o;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.mixed_list.fragment.MixedListFragment;
import com.snaptube.premium.fragment.youtube.YouTubeHomeFragment;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.em.common.protomodel.Card;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
/* loaded from: classes3.dex */
public class iu4 extends gu4 {

    /* renamed from: o  reason: collision with root package name */
    public static final a f582o = new a(null);
    public static final List p = vu0.m(YouTubeHomeFragment.B0, "SearchYoutubeAllFragment", "YtbWaterFallCommentsFragment");
    public he6 h;
    public final List i;
    public final List j;
    public int k;
    public final boolean l;
    public b m;
    public WeakReference n;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public static final class b extends Handler {
        public WeakReference a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(iu4 iu4Var) {
            super(Looper.getMainLooper());
            cr3.f(iu4Var, "mixedAdapter");
            this.a = new WeakReference(iu4Var);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            List list;
            iu4 iu4Var;
            cr3.f(message, "msg");
            if (message.what == 257) {
                if (!cr3.a(Thread.currentThread(), Looper.getMainLooper().getThread())) {
                    ProductionEnv.throwExceptForDebugging(new RuntimeException("Don't call this method on non-main thread"));
                }
                iu4 iu4Var2 = (iu4) this.a.get();
                if (iu4Var2 != null) {
                    list = iu4Var2.V();
                } else {
                    list = null;
                }
                if (list != null) {
                    int size = list.size();
                    ProductionEnv.debugLog("reportExposureData", "handleExposureReport: " + size);
                }
                if (list != null && (iu4Var = (iu4) this.a.get()) != null) {
                    iu4Var.g0(list);
                }
            }
        }
    }

    public iu4(RxFragment rxFragment) {
        super(rxFragment);
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.l = GlobalConfig.enableFeedItemExposureTrack();
        this.m = new b(this);
        this.n = new WeakReference(rxFragment);
    }

    public static /* synthetic */ void Y(iu4 iu4Var, long j, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                j = 100;
            }
            iu4Var.X(j);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleExposureReport");
    }

    public static final void e0(iu4 iu4Var) {
        cr3.f(iu4Var, "this$0");
        iu4Var.U();
    }

    public final void Q(RecyclerView.a0 a0Var) {
        String str;
        RxFragment rxFragment;
        List list = p;
        WeakReference weakReference = this.n;
        Integer num = null;
        if (weakReference != null && (rxFragment = (RxFragment) weakReference.get()) != null) {
            str = rxFragment.getClass().getSimpleName();
        } else {
            str = null;
        }
        if (!CollectionsKt___CollectionsKt.P(list, str)) {
            return;
        }
        o92 o92Var = new o92();
        o92Var.p(a0Var.getPosition());
        o92Var.o(a0Var.itemView);
        o92Var.q(System.currentTimeMillis());
        o92Var.l(s(o92Var.f()));
        o92Var.r(a0Var);
        if (o92Var.k()) {
            this.i.add(o92Var);
            int position = a0Var.getPosition();
            Card card = (Card) o92Var.a();
            if (card != null) {
                num = card.cardId;
            }
            ProductionEnv.debugLog("reportExposureData", "attach add position : " + position + " cardId:" + num);
        }
    }

    public final Boolean R() {
        RxFragment rxFragment;
        RxFragment rxFragment2;
        WeakReference weakReference = this.n;
        if (weakReference != null) {
            rxFragment = (RxFragment) weakReference.get();
        } else {
            rxFragment = null;
        }
        if (rxFragment instanceof MixedListFragment) {
            WeakReference weakReference2 = this.n;
            if (weakReference2 == null || (rxFragment2 = (RxFragment) weakReference2.get()) == null) {
                return null;
            }
            if (!(rxFragment2 instanceof MixedListFragment)) {
                rxFragment2 = null;
            }
            MixedListFragment mixedListFragment = (MixedListFragment) rxFragment2;
            if (mixedListFragment == null) {
                return null;
            }
            return Boolean.valueOf(mixedListFragment.c3());
        }
        return Boolean.TRUE;
    }

    public final void S() {
        T();
        Y(this, 0L, 1, null);
    }

    public final void T() {
        Iterator it2 = this.i.iterator();
        while (it2.hasNext()) {
            o92 o92Var = (o92) it2.next();
            o92Var.n(d14.e(o92Var.e()));
            he6 he6Var = this.h;
            if (he6Var != null) {
                he6Var.b(o92Var.h(), o92Var.c());
            }
            Integer num = null;
            if (o92Var.j()) {
                this.j.add(o92Var);
                if (ProductionEnv.isLoggable()) {
                    int f = o92Var.f();
                    Card card = (Card) o92Var.a();
                    if (card != null) {
                        num = card.cardId;
                    }
                    float c = o92Var.c();
                    ProductionEnv.debugLog("reportExposureData", "add visible success! position : " + f + " cardId:" + num + " view percentage:" + c);
                }
                if (o92Var.g() == 0) {
                    o92Var.q(System.currentTimeMillis());
                }
                it2.remove();
            } else if (ProductionEnv.isLoggable()) {
                int f2 = o92Var.f();
                Card card2 = (Card) o92Var.a();
                if (card2 != null) {
                    num = card2.cardId;
                }
                float c2 = o92Var.c();
                ProductionEnv.debugLog("reportExposureData", "add visible fail! position : " + f2 + " cardId:" + num + " view percentage:" + c2);
            }
        }
    }

    public final void U() {
        if (this.k == 0) {
            T();
            X(1000L);
        }
    }

    public final List V() {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = this.j.iterator();
        while (it2.hasNext()) {
            o92 o92Var = (o92) it2.next();
            if (o92Var.b() != 0) {
                if (o92Var.i()) {
                    arrayList.add(o92Var);
                }
                it2.remove();
            } else if (System.currentTimeMillis() - o92Var.g() >= o92Var.d()) {
                o92Var.m(System.currentTimeMillis());
                arrayList.add(o92Var);
                it2.remove();
            }
        }
        return arrayList;
    }

    public final void W() {
        Y(this, 0L, 1, null);
    }

    public final void X(long j) {
        if (this.l) {
            b bVar = this.m;
            if (bVar != null) {
                bVar.removeMessages(257);
            }
            b bVar2 = this.m;
            if (bVar2 != null) {
                bVar2.sendEmptyMessageDelayed(257, j);
            }
        }
    }

    public final void Z() {
        S();
    }

    public final void a0(boolean z) {
        S();
    }

    public final void b0() {
        U();
    }

    public final void c0() {
        U();
    }

    public final void d0() {
        S();
    }

    public final void f0(RecyclerView.a0 a0Var) {
        Integer num;
        Iterator it2 = this.i.iterator();
        while (it2.hasNext()) {
            o92 o92Var = (o92) it2.next();
            if (a0Var.getPosition() == o92Var.f()) {
                it2.remove();
                int position = a0Var.getPosition();
                Card card = (Card) o92Var.a();
                if (card != null) {
                    num = card.cardId;
                } else {
                    num = null;
                }
                ProductionEnv.debugLog("reportExposureData", "detach remove position : " + position + " cardId:" + num);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g0(java.util.List r8) {
        /*
            r7 = this;
            boolean r0 = r8.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto La9
            java.util.Iterator r8 = r8.iterator()
        Lc:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto La9
            java.lang.Object r0 = r8.next()
            o.o92 r0 = (o.o92) r0
            androidx.recyclerview.widget.RecyclerView$a0 r1 = r0.h()
            boolean r2 = r1 instanceof o.la3
            if (r2 == 0) goto Lc
            java.lang.Boolean r2 = r7.R()
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r2 = o.cr3.a(r2, r3)
            if (r2 == 0) goto Lc
            java.lang.ref.WeakReference r2 = r7.n
            r3 = 0
            if (r2 == 0) goto L38
            java.lang.Object r2 = r2.get()
            com.trello.rxlifecycle.components.RxFragment r2 = (com.trello.rxlifecycle.components.RxFragment) r2
            goto L39
        L38:
            r2 = r3
        L39:
            boolean r2 = r2 instanceof o.gi0
            r4 = 0
            if (r2 == 0) goto L71
            java.lang.Object r2 = r0.a()
            com.wandoujia.em.common.protomodel.Card r2 = (com.wandoujia.em.common.protomodel.Card) r2
            if (r2 == 0) goto L71
            java.lang.ref.WeakReference r5 = r7.n
            if (r5 == 0) goto L6a
            java.lang.Object r5 = r5.get()
            com.trello.rxlifecycle.components.RxFragment r5 = (com.trello.rxlifecycle.components.RxFragment) r5
            if (r5 == 0) goto L6a
            java.lang.String r6 = "get()"
            o.cr3.e(r5, r6)
            boolean r6 = r5 instanceof o.gi0
            if (r6 == 0) goto L5c
            goto L5d
        L5c:
            r5 = r3
        L5d:
            o.gi0 r5 = (o.gi0) r5
            if (r5 == 0) goto L6a
            boolean r2 = r5.o1(r2)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            goto L6b
        L6a:
            r2 = r3
        L6b:
            if (r2 == 0) goto L71
            boolean r4 = r2.booleanValue()
        L71:
            if (r4 != 0) goto L78
            o.la3 r1 = (o.la3) r1
            r1.D()
        L78:
            r8.remove()
            int r1 = r0.f()
            java.lang.Object r0 = r0.a()
            com.wandoujia.em.common.protomodel.Card r0 = (com.wandoujia.em.common.protomodel.Card) r0
            if (r0 == 0) goto L89
            java.lang.Integer r3 = r0.cardId
        L89:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "exposure position : "
            r0.append(r2)
            r0.append(r1)
            java.lang.String r1 = " cardId:"
            r0.append(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "reportExposureData"
            com.snaptube.util.ProductionEnv.debugLog(r1, r0)
            goto Lc
        La9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.iu4.g0(java.util.List):void");
    }

    public final void h0(he6 he6Var) {
        cr3.f(he6Var, "viewHoldManager");
        this.h = he6Var;
    }

    public final void i0(RecyclerView.a0 a0Var) {
        for (o92 o92Var : this.i) {
            if (a0Var.getPosition() == o92Var.f() && cr3.a(o92Var.e(), a0Var.itemView)) {
                o92Var.m(System.currentTimeMillis());
            }
        }
    }

    public final void j0(int i) {
        this.k = i;
        U();
    }

    @Override // o.gu4, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.a0 a0Var) {
        cr3.f(a0Var, "holder");
        Q(a0Var);
        q18.a.post(new Runnable() { // from class: o.hu4
            @Override // java.lang.Runnable
            public final void run() {
                iu4.e0(iu4.this);
            }
        });
        super.onViewAttachedToWindow(a0Var);
    }

    @Override // o.gu4, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(RecyclerView.a0 a0Var) {
        cr3.f(a0Var, "holder");
        f0(a0Var);
        if (this.l) {
            i0(a0Var);
            Y(this, 0L, 1, null);
        }
        super.onViewDetachedFromWindow(a0Var);
    }
}
