package n1;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.logging.Level;
import java.util.logging.Logger;
import n1.v2;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public abstract class h3<T extends v2> {

    /* renamed from: a  reason: collision with root package name */
    public static final Logger f2850a = Logger.getLogger(s2.class.getName());

    /* renamed from: b  reason: collision with root package name */
    public static String f2851b = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";

    public static v2 a() {
        String format;
        String str;
        ClassLoader classLoader = h3.class.getClassLoader();
        if (v2.class.equals(v2.class)) {
            format = f2851b;
        } else if (v2.class.getPackage().equals(h3.class.getPackage())) {
            format = String.format("%s.BlazeGenerated%sLoader", v2.class.getPackage().getName(), v2.class.getSimpleName());
        } else {
            throw new IllegalArgumentException(v2.class.getName());
        }
        try {
            try {
                try {
                    try {
                        return (v2) v2.class.cast(((h3) Class.forName(format, true, classLoader).getConstructor(new Class[0]).newInstance(new Object[0])).b());
                    } catch (IllegalAccessException e) {
                        throw new IllegalStateException(e);
                    }
                } catch (InvocationTargetException e6) {
                    throw new IllegalStateException(e6);
                }
            } catch (InstantiationException e7) {
                throw new IllegalStateException(e7);
            } catch (NoSuchMethodException e8) {
                throw new IllegalStateException(e8);
            }
        } catch (ClassNotFoundException unused) {
            Iterator it = ServiceLoader.load(h3.class, classLoader).iterator();
            ArrayList arrayList = new ArrayList();
            while (it.hasNext()) {
                try {
                    arrayList.add(v2.class.cast(((h3) it.next()).b()));
                } catch (ServiceConfigurationError e9) {
                    Logger logger = f2850a;
                    Level level = Level.SEVERE;
                    String simpleName = v2.class.getSimpleName();
                    if (simpleName.length() != 0) {
                        str = "Unable to load ".concat(simpleName);
                    } else {
                        str = new String("Unable to load ");
                    }
                    logger.logp(level, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", str, (Throwable) e9);
                }
            }
            if (arrayList.size() == 1) {
                return (v2) arrayList.get(0);
            }
            if (arrayList.size() == 0) {
                return null;
            }
            try {
                return (v2) v2.class.getMethod("combine", Collection.class).invoke(null, arrayList);
            } catch (IllegalAccessException e10) {
                throw new IllegalStateException(e10);
            } catch (NoSuchMethodException e11) {
                throw new IllegalStateException(e11);
            } catch (InvocationTargetException e12) {
                throw new IllegalStateException(e12);
            }
        }
    }

    public abstract T b();
}
