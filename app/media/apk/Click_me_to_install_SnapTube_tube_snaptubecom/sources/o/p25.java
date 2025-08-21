package o;

import androidx.navigation.Navigator;
import java.util.LinkedHashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class p25 {
    public static final a b = new a(null);
    public static final Map c = new LinkedHashMap();
    public final Map a = new LinkedHashMap();

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public final String a(Class cls) {
            cr3.f(cls, "navigatorClass");
            String str = (String) p25.c.get(cls);
            if (str == null) {
                Navigator.Name name = (Navigator.Name) cls.getAnnotation(Navigator.Name.class);
                if (name == null) {
                    str = null;
                } else {
                    str = name.value();
                }
                if (b(str)) {
                    p25.c.put(cls, str);
                } else {
                    throw new IllegalArgumentException(cr3.o("No @Navigator.Name annotation found for ", cls.getSimpleName()).toString());
                }
            }
            cr3.c(str);
            return str;
        }

        public final boolean b(String str) {
            if (str != null && str.length() > 0) {
                return true;
            }
            return false;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public final Navigator b(Navigator navigator) {
        cr3.f(navigator, "navigator");
        return c(b.a(navigator.getClass()), navigator);
    }

    public Navigator c(String str, Navigator navigator) {
        cr3.f(str, "name");
        cr3.f(navigator, "navigator");
        if (b.b(str)) {
            Navigator navigator2 = (Navigator) this.a.get(str);
            if (cr3.a(navigator2, navigator)) {
                return navigator;
            }
            boolean z = false;
            if (navigator2 != null && navigator2.c()) {
                z = true;
            }
            if (!z) {
                if (!navigator.c()) {
                    return (Navigator) this.a.put(str, navigator);
                }
                throw new IllegalStateException(("Navigator " + navigator + " is already attached to another NavController").toString());
            }
            throw new IllegalStateException(("Navigator " + navigator + " is replacing an already attached " + navigator2).toString());
        }
        throw new IllegalArgumentException("navigator name cannot be an empty string".toString());
    }

    public Navigator d(String str) {
        cr3.f(str, "name");
        if (b.b(str)) {
            Navigator navigator = (Navigator) this.a.get(str);
            if (navigator != null) {
                return navigator;
            }
            throw new IllegalStateException("Could not find Navigator with name \"" + str + "\". You must call NavController.addNavigator() for each navigation type.");
        }
        throw new IllegalArgumentException("navigator name cannot be an empty string".toString());
    }

    public final Map e() {
        return kotlin.collections.d.q(this.a);
    }
}
