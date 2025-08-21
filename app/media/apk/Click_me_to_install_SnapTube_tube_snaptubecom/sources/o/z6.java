package o;

import android.app.Activity;
import android.os.RemoteException;
import kotlin.Result;
/* loaded from: classes4.dex */
public final class z6 {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(Activity activity, Exception exc) {
            cr3.f(activity, "activity");
            cr3.f(exc, "e");
            if (((exc instanceof IllegalArgumentException) || (exc instanceof RemoteException)) && !vv7.X() && !vv7.T()) {
                try {
                    Result.a aVar = Result.Companion;
                    if (om7.a.a(exc, "isTopOfTask")) {
                        ne6.n(activity).s("mCalled", Boolean.TRUE);
                    }
                    Result.m508constructorimpl(dd8.a);
                } catch (Throwable th) {
                    Result.a aVar2 = Result.Companion;
                    Result.m508constructorimpl(kotlin.c.a(th));
                }
            }
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final void a(Activity activity, Exception exc) {
        a.a(activity, exc);
    }
}
