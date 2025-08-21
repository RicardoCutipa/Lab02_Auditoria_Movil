package o;

import com.snaptube.extractor.pluginlib.common.QuickDownloadConfigProvider;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.lang.reflect.Method;
/* loaded from: classes5.dex */
public final class yt0 {
    public static final a d = new a(null);
    public final Method a;
    public final Method b;
    public final Method c;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public final yt0 a() {
            Method method;
            Method method2;
            Method method3 = null;
            try {
                Class<?> cls = Class.forName("dalvik.system.CloseGuard");
                Method method4 = cls.getMethod(QuickDownloadConfigProvider.METHOD_GET, null);
                method2 = cls.getMethod(MRAIDPresenter.OPEN, String.class);
                method = cls.getMethod("warnIfOpen", null);
                method3 = method4;
            } catch (Exception unused) {
                method = null;
                method2 = null;
            }
            return new yt0(method3, method2, method);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public yt0(Method method, Method method2, Method method3) {
        this.a = method;
        this.b = method2;
        this.c = method3;
    }

    public final Object a(String str) {
        cr3.f(str, "closer");
        Method method = this.a;
        if (method != null) {
            try {
                Object invoke = method.invoke(null, null);
                Method method2 = this.b;
                cr3.c(method2);
                method2.invoke(invoke, str);
                return invoke;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final boolean b(Object obj) {
        if (obj != null) {
            try {
                Method method = this.c;
                cr3.c(method);
                method.invoke(obj, null);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
