package o;

import android.app.Application;
import com.snaptube.ads.mraid.SnapAdConstants;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
/* loaded from: classes.dex */
public abstract class hr6 {
    public static final List a = vu0.m(Application.class, androidx.lifecycle.k.class);
    public static final List b = uu0.d(androidx.lifecycle.k.class);

    public static final /* synthetic */ List a() {
        return a;
    }

    public static final /* synthetic */ List b() {
        return b;
    }

    public static final Constructor c(Class cls, List list) {
        cr3.f(cls, "modelClass");
        cr3.f(list, "signature");
        Constructor<?>[] constructors = cls.getConstructors();
        cr3.e(constructors, "modelClass.constructors");
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            cr3.e(parameterTypes, "constructor.parameterTypes");
            List T = ArraysKt___ArraysKt.T(parameterTypes);
            if (cr3.a(list, T)) {
                cr3.d(constructor, "null cannot be cast to non-null type java.lang.reflect.Constructor<T of androidx.lifecycle.SavedStateViewModelFactoryKt.findMatchingConstructor>");
                return constructor;
            } else if (list.size() == T.size() && T.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final gt8 d(Class cls, Constructor constructor, Object... objArr) {
        cr3.f(cls, "modelClass");
        cr3.f(constructor, "constructor");
        cr3.f(objArr, SnapAdConstants.KEY_PARAMS);
        try {
            return (gt8) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Failed to access " + cls, e);
        } catch (InstantiationException e2) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e3.getCause());
        }
    }
}
