package kotlin;

import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
import o.cr3;
import o.i14;
import o.tu2;
/* loaded from: classes5.dex */
public class b {

    /* loaded from: classes5.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LazyThreadSafetyMode.values().length];
            try {
                iArr[LazyThreadSafetyMode.SYNCHRONIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LazyThreadSafetyMode.PUBLICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LazyThreadSafetyMode.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static i14 a(LazyThreadSafetyMode lazyThreadSafetyMode, tu2 tu2Var) {
        cr3.f(lazyThreadSafetyMode, SnaptubeNetworkAdapter.MODE);
        cr3.f(tu2Var, "initializer");
        int i = a.a[lazyThreadSafetyMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return new UnsafeLazyImpl(tu2Var);
                }
                throw new NoWhenBranchMatchedException();
            }
            return new SafePublicationLazyImpl(tu2Var);
        }
        return new SynchronizedLazyImpl(tu2Var, null, 2, null);
    }

    public static i14 b(tu2 tu2Var) {
        cr3.f(tu2Var, "initializer");
        return new SynchronizedLazyImpl(tu2Var, null, 2, null);
    }
}
