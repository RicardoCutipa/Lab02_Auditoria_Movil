package o;

import android.os.Build;
import com.snaptube.util.ProductionEnv;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
/* loaded from: classes4.dex */
public class f53 {

    /* loaded from: classes4.dex */
    public static class a implements InvocationHandler {
        public final Object a;

        public a(Object obj) {
            this.a = obj;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            if ("reportSizeConfigurations".equals(method.getName())) {
                try {
                    return method.invoke(this.a, objArr);
                } catch (Exception e) {
                    ProductionEnv.w("HookActivityManager", "reportSizeConfigurations exception: " + e.getMessage());
                    return null;
                }
            }
            return method.invoke(this.a, objArr);
        }
    }

    public static void a() {
        Class<? super Object> superclass;
        if (Build.VERSION.SDK_INT != 24) {
            ProductionEnv.i("HookActivityManager", "hook return, not match version");
            return;
        }
        try {
            Field declaredField = Class.forName("android.app.ActivityManagerNative").getDeclaredField("gDefault");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            if (obj == null || (superclass = obj.getClass().getSuperclass()) == null) {
                return;
            }
            Field declaredField2 = superclass.getDeclaredField("mInstance");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            Class<?> cls = Class.forName("android.app.IActivityManager");
            declaredField2.set(obj, Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new a(obj2)));
            ProductionEnv.i("HookActivityManager", "hook success!");
        } catch (Exception e) {
            ProductionEnv.w("HookActivityManager", "" + e);
        }
    }
}
