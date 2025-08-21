package com.snaptube.premium.fragment;

import androidx.fragment.app.Fragment;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.android.FragmentEvent;
import com.trello.rxlifecycle.components.RxFragment;
import o.pu2;
import o.qr7;
import o.w3;
/* loaded from: classes4.dex */
public class b {
    public final e a;
    public final RxFragment b;
    public qr7 c;

    /* loaded from: classes4.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(FragmentEvent fragmentEvent) {
            int i = d.a[fragmentEvent.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    b.this.a.p0();
                    return;
                }
                throw new IllegalStateException("Lifecycle event no handled");
            }
            b.this.a.N1();
        }
    }

    /* renamed from: com.snaptube.premium.fragment.b$b  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public class C0409b implements w3 {
        public C0409b() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
        }
    }

    /* loaded from: classes4.dex */
    public class c implements pu2 {
        public c() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public Boolean call(FragmentEvent fragmentEvent) {
            boolean z;
            if (fragmentEvent != FragmentEvent.VISIBLE_TO_USER && fragmentEvent != FragmentEvent.INVISIBLE_TO_USER) {
                z = false;
            } else {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[FragmentEvent.values().length];
            a = iArr;
            try {
                iArr[FragmentEvent.VISIBLE_TO_USER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[FragmentEvent.INVISIBLE_TO_USER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes4.dex */
    public interface e {
        void N1();

        void p0();
    }

    public b(RxFragment rxFragment, e eVar) {
        this.b = rxFragment;
        this.a = eVar;
        this.c = rxFragment.C2().C(new c()).s0(new a(), new C0409b());
    }

    public static void c(Fragment fragment) {
        ProductionEnv.d("VPagerFragmentCoord", "onRealPause " + fragment);
    }

    public static void d(Fragment fragment) {
        ProductionEnv.d("VPagerFragmentCoord", "onRealResume " + fragment);
    }

    public void b() {
        this.c.unsubscribe();
        this.c = null;
    }
}
