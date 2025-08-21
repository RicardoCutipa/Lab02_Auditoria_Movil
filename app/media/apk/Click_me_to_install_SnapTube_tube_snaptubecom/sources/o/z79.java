package o;

import android.text.TextUtils;
import android.util.Log;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
/* loaded from: classes3.dex */
public abstract class z79 implements InvocationHandler, se3, sc3 {
    public static String c;
    public static ww5 d;
    public Object a;
    public Object b;

    public z79(Object obj) {
        this.a = obj;
    }

    public static Class h(String str, Class cls) {
        ww5 ww5Var = d;
        if (ww5Var == null || !TextUtils.equals(ww5Var.a(), str)) {
            File file = new File(str);
            File parentFile = file.getParentFile();
            File file2 = new File(parentFile, "dex");
            File file3 = new File(parentFile, "lib");
            file2.mkdirs();
            file3.mkdirs();
            ww5 ww5Var2 = new ww5(file.getAbsolutePath(), file2.getAbsolutePath(), file3.getAbsolutePath(), ClassLoader.getSystemClassLoader(), GlobalConfig.getAppContext().getClass().getClassLoader());
            d = ww5Var2;
            vw5.a(ww5Var2);
        }
        try {
            return d.loadClass(cls.getName());
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public final Object[] e(Class[] clsArr, Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        Object[] objArr2 = new Object[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (obj == null) {
                objArr2[i] = null;
            } else if (!k(clsArr[i], obj)) {
                objArr2[i] = d03.b(d03.h(objArr[i]), this.b.getClass().getClassLoader().loadClass(objArr[i].getClass().getName()));
            } else {
                objArr2[i] = objArr[i];
            }
        }
        return objArr2;
    }

    public final Class[] f(Class[] clsArr) {
        Class[] clsArr2 = new Class[clsArr.length];
        for (int i = 0; i < clsArr.length; i++) {
            clsArr2[i] = this.b.getClass().getClassLoader().loadClass(clsArr[i].getName());
        }
        return clsArr2;
    }

    public String g(Throwable th) {
        return Log.getStackTraceString(th);
    }

    public final Object i(Method method, Object[] objArr, ps4 ps4Var) {
        boolean z;
        ps4Var.b();
        b(method.getName(), "PLUGIN");
        Class<?>[] f = f(method.getParameterTypes());
        Class<?> returnType = method.getReturnType();
        Object invoke = this.b.getClass().getMethod(method.getName(), f).invoke(this.b, e(f, objArr));
        if (invoke == null) {
            invoke = null;
        } else if (!k(returnType, invoke)) {
            invoke = d03.c(d03.h(invoke), method.getGenericReturnType());
        }
        String name = method.getName();
        long a = ps4Var.a();
        if (invoke == null) {
            z = true;
        } else {
            z = false;
        }
        c(name, "PLUGIN", a, z);
        return invoke;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        ps4 ps4Var = new ps4();
        if (this.b == null) {
            return j(method, objArr, ps4Var);
        }
        try {
            return i(method, objArr, ps4Var);
        } catch (Throwable th) {
            a(method.getName(), g(th), th, "PLUGIN", ps4Var.a());
            th.printStackTrace();
            if (ee1.a()) {
                return null;
            }
            return j(method, objArr, ps4Var);
        }
    }

    public final Object j(Method method, Object[] objArr, ps4 ps4Var) {
        boolean z;
        if (this.a != null) {
            Object obj = null;
            try {
                ps4Var.b();
                b(method.getName(), "APK");
                obj = method.invoke(this.a, objArr);
                String name = method.getName();
                long a = ps4Var.a();
                if (obj == null) {
                    z = true;
                } else {
                    z = false;
                }
                c(name, "APK", a, z);
            } catch (UnsupportedOperationException e) {
                a(method.getName(), g(e), e, "APK", ps4Var.a());
            } catch (Throwable th) {
                a(method.getName(), g(th), th, "APK", ps4Var.a());
                throw th;
            }
            return obj;
        }
        throw new NullPointerException("object has been clean");
    }

    public final boolean k(Class cls, Object obj) {
        ClassLoader classLoader = obj.getClass().getClassLoader();
        for (ClassLoader classLoader2 = cls.getClassLoader(); classLoader2 != null; classLoader2 = classLoader2.getParent()) {
            if (classLoader2 == classLoader) {
                return true;
            }
        }
        return cls.isInstance(obj);
    }

    public boolean load(String str) {
        c = str;
        return false;
    }

    public void d() {
    }
}
