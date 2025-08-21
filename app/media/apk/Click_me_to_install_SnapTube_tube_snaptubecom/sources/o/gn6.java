package o;

import android.text.TextUtils;
import com.snaptube.util.NoIgnoreException;
import com.snaptube.util.ProductionEnv;
import java.util.concurrent.Callable;
import rx.c;
/* loaded from: classes4.dex */
public abstract class gn6 {

    /* loaded from: classes4.dex */
    public class a implements w3 {
        public final /* synthetic */ Object[] a;

        public a(Object[] objArr) {
            this.a = objArr;
        }

        @Override // o.w3
        public void call(Object obj) {
            this.a[0] = obj;
        }
    }

    /* loaded from: classes4.dex */
    public class b implements w3 {
        public final /* synthetic */ Object[] a;

        public b(Object[] objArr) {
            this.a = objArr;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            this.a[0] = null;
        }
    }

    public static rx.c b(Callable callable) {
        return new yc5(callable);
    }

    public static /* synthetic */ rx.c c(rx.c cVar) {
        return cVar.x0(pu6.d()).W(yh.c());
    }

    public static c.InterfaceC0596c d() {
        return new c.InterfaceC0596c() { // from class: o.fn6
            @Override // o.pu2
            public final Object call(Object obj) {
                rx.c c;
                c = gn6.c((rx.c) obj);
                return c;
            }
        };
    }

    public static Object e(rx.c cVar) {
        Object[] objArr = new Object[1];
        if (cVar instanceof yc5) {
            try {
                objArr[0] = ((yc5) cVar).V0();
            } catch (NoIgnoreException e) {
                throw e;
            } catch (Throwable th) {
                ProductionEnv.errorLog("RxJavas", th);
                objArr[0] = null;
            }
            return objArr[0];
        }
        cVar.M0().d(new a(objArr), new b(objArr));
        return objArr[0];
    }

    public static void f(qr7 qr7Var) {
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            qr7Var.unsubscribe();
        }
    }

    public static void g(String str) {
        int indexOf;
        String name = Thread.currentThread().getName();
        if (!TextUtils.isEmpty(name) && (indexOf = name.indexOf("RxIoScheduler-")) != -1) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("_");
            sb.append(name.substring(indexOf));
        }
    }
}
