package o;

import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes3.dex */
public final class vw5 {
    public static final vw5 a = new vw5();
    public static final List b = new ArrayList();

    public static final void a(ClassLoader classLoader) {
        cr3.f(classLoader, "classLoader");
        if (!GlobalConfig.isPluginClassLoaderGcEnabled()) {
            b.add(classLoader);
        }
    }
}
