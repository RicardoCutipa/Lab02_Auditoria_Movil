package androidx.window.layout;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Build;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.layout.WindowLayoutComponent;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.b;
import o.bx3;
import o.cr3;
import o.ex3;
import o.i14;
import o.tu2;
import o.ve6;
import o.zq6;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes.dex */
public final class SafeWindowLayoutComponentProvider {
    public static final SafeWindowLayoutComponentProvider a = new SafeWindowLayoutComponentProvider();
    public static final i14 b = b.b(new tu2() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$windowLayoutComponent$2
        @Override // o.tu2
        @Nullable
        public final WindowLayoutComponent invoke() {
            boolean i;
            ClassLoader classLoader = SafeWindowLayoutComponentProvider.class.getClassLoader();
            if (classLoader != null) {
                i = SafeWindowLayoutComponentProvider.a.i(classLoader);
                if (i) {
                    try {
                        return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
                    } catch (UnsupportedOperationException unused) {
                        return null;
                    }
                }
            }
            return null;
        }
    });

    public final boolean i(ClassLoader classLoader) {
        if (Build.VERSION.SDK_INT < 24 || !r(classLoader) || !p(classLoader) || !q(classLoader) || !n(classLoader)) {
            return false;
        }
        return true;
    }

    public final boolean j(Method method, Class cls) {
        return method.getReturnType().equals(cls);
    }

    public final boolean k(Method method, ex3 ex3Var) {
        return j(method, bx3.a(ex3Var));
    }

    public final Class l(ClassLoader classLoader) {
        return classLoader.loadClass("androidx.window.extensions.layout.FoldingFeature");
    }

    public final WindowLayoutComponent m() {
        return (WindowLayoutComponent) b.getValue();
    }

    public final boolean n(final ClassLoader classLoader) {
        return s(new tu2() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isFoldingFeatureValid$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                Class l;
                boolean k;
                boolean z;
                boolean o2;
                boolean k2;
                boolean o3;
                boolean k3;
                boolean o4;
                SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider = SafeWindowLayoutComponentProvider.a;
                l = safeWindowLayoutComponentProvider.l(classLoader);
                Method method = l.getMethod("getBounds", null);
                Method method2 = l.getMethod("getType", null);
                Method method3 = l.getMethod("getState", null);
                cr3.e(method, "getBoundsMethod");
                k = safeWindowLayoutComponentProvider.k(method, ve6.b(Rect.class));
                if (k) {
                    o2 = safeWindowLayoutComponentProvider.o(method);
                    if (o2) {
                        cr3.e(method2, "getTypeMethod");
                        Class cls = Integer.TYPE;
                        k2 = safeWindowLayoutComponentProvider.k(method2, ve6.b(cls));
                        if (k2) {
                            o3 = safeWindowLayoutComponentProvider.o(method2);
                            if (o3) {
                                cr3.e(method3, "getStateMethod");
                                k3 = safeWindowLayoutComponentProvider.k(method3, ve6.b(cls));
                                if (k3) {
                                    o4 = safeWindowLayoutComponentProvider.o(method3);
                                    if (o4) {
                                        z = true;
                                        return Boolean.valueOf(z);
                                    }
                                }
                            }
                        }
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            }
        });
    }

    public final boolean o(Method method) {
        return Modifier.isPublic(method.getModifiers());
    }

    public final boolean p(final ClassLoader classLoader) {
        return s(new tu2() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowExtensionsValid$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                Class t;
                Class v;
                boolean o2;
                boolean z;
                boolean j;
                SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider = SafeWindowLayoutComponentProvider.a;
                t = safeWindowLayoutComponentProvider.t(classLoader);
                Method method = t.getMethod("getWindowLayoutComponent", null);
                v = safeWindowLayoutComponentProvider.v(classLoader);
                cr3.e(method, "getWindowLayoutComponentMethod");
                o2 = safeWindowLayoutComponentProvider.o(method);
                if (o2) {
                    cr3.e(v, "windowLayoutComponentClass");
                    j = safeWindowLayoutComponentProvider.j(method, v);
                    if (j) {
                        z = true;
                        return Boolean.valueOf(z);
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            }
        });
    }

    public final boolean q(final ClassLoader classLoader) {
        return s(new tu2() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowLayoutComponentValid$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                Class v;
                boolean o2;
                boolean o3;
                SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider = SafeWindowLayoutComponentProvider.a;
                v = safeWindowLayoutComponentProvider.v(classLoader);
                boolean z = false;
                Method method = v.getMethod("addWindowLayoutInfoListener", Activity.class, zq6.a());
                Method method2 = v.getMethod("removeWindowLayoutInfoListener", zq6.a());
                cr3.e(method, "addListenerMethod");
                o2 = safeWindowLayoutComponentProvider.o(method);
                if (o2) {
                    cr3.e(method2, "removeListenerMethod");
                    o3 = safeWindowLayoutComponentProvider.o(method2);
                    if (o3) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            }
        });
    }

    public final boolean r(final ClassLoader classLoader) {
        return s(new tu2() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowLayoutProviderValid$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                Class u;
                Class t;
                boolean j;
                boolean z;
                boolean o2;
                SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider = SafeWindowLayoutComponentProvider.a;
                u = safeWindowLayoutComponentProvider.u(classLoader);
                Method declaredMethod = u.getDeclaredMethod("getWindowExtensions", null);
                t = safeWindowLayoutComponentProvider.t(classLoader);
                cr3.e(declaredMethod, "getWindowExtensionsMethod");
                cr3.e(t, "windowExtensionsClass");
                j = safeWindowLayoutComponentProvider.j(declaredMethod, t);
                if (j) {
                    o2 = safeWindowLayoutComponentProvider.o(declaredMethod);
                    if (o2) {
                        z = true;
                        return Boolean.valueOf(z);
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            }
        });
    }

    public final boolean s(tu2 tu2Var) {
        try {
            return ((Boolean) tu2Var.invoke()).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return false;
        }
    }

    public final Class t(ClassLoader classLoader) {
        return classLoader.loadClass("androidx.window.extensions.WindowExtensions");
    }

    public final Class u(ClassLoader classLoader) {
        return classLoader.loadClass("androidx.window.extensions.WindowExtensionsProvider");
    }

    public final Class v(ClassLoader classLoader) {
        return classLoader.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
    }
}
