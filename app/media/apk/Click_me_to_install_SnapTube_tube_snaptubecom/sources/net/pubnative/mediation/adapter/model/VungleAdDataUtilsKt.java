package net.pubnative.mediation.adapter.model;

import com.snaptube.util.ProductionEnv;
import com.vungle.ads.BaseAd;
import com.vungle.ads.internal.AdInternal;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Metadata;
import o.cr3;
import o.i14;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a%\u0010\t\u001a\u0004\u0018\u00010\b2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\r\u001a\u00020\u00012\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/vungle/ads/BaseAd;", "Lcom/vungle/ads/internal/AdInternal;", "getAdInternal", "(Lcom/vungle/ads/BaseAd;)Lcom/vungle/ads/internal/AdInternal;", "Ljava/lang/Class;", "clazz", "", "fieldName", "Ljava/lang/reflect/Field;", "findFieldRecursively", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;", "Lo/i14;", "lazy", "getLazyValue", "(Lo/i14;)Lcom/vungle/ads/internal/AdInternal;", "ads_vungle_release"}, k = 2, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class VungleAdDataUtilsKt {
    private static final Field findFieldRecursively(Class<?> cls, String str) {
        while (cls != null) {
            try {
                return cls.getDeclaredField(str);
            } catch (NoSuchFieldException unused) {
                cls = cls.getSuperclass();
            }
        }
        return null;
    }

    @Nullable
    public static final AdInternal getAdInternal(@NotNull BaseAd baseAd) {
        i14 i14Var;
        cr3.f(baseAd, "<this>");
        try {
            Field findFieldRecursively = findFieldRecursively(baseAd.getClass(), "adInternal$delegate");
            if (findFieldRecursively != null) {
                findFieldRecursively.setAccessible(true);
                Object obj = findFieldRecursively.get(baseAd);
                if (obj instanceof i14) {
                    i14Var = (i14) obj;
                } else {
                    i14Var = null;
                }
                if (i14Var != null) {
                    return getLazyValue(i14Var);
                }
                throw new IllegalStateException("Not a Lazy<AdInternal> instance");
            }
            throw new NoSuchFieldException("adInternal$delegate not found");
        } catch (Exception e) {
            ProductionEnv.logException("ReflectionException", e);
            return null;
        }
    }

    private static final AdInternal getLazyValue(i14 i14Var) throws ClassCastException, InvocationTargetException, IllegalAccessException, NullPointerException {
        try {
            Method method = i14Var.getClass().getMethod("getValue", null);
            method.setAccessible(true);
            Object invoke = method.invoke(i14Var, null);
            cr3.d(invoke, "null cannot be cast to non-null type com.vungle.ads.internal.AdInternal");
            return (AdInternal) invoke;
        } catch (NoSuchMethodException unused) {
            Field declaredField = i14Var.getClass().getDeclaredField("_value");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(i14Var);
            cr3.d(obj, "null cannot be cast to non-null type com.vungle.ads.internal.AdInternal");
            return (AdInternal) obj;
        }
    }
}
