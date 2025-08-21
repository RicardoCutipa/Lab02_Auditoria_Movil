package o;

import android.content.Context;
import com.snaptube.plugin.PluginException;
/* loaded from: classes3.dex */
public class ox5 {
    public static Object a(af6 af6Var, Context context, String str) {
        try {
            Object c = af6Var.c("onCreateModule#Landroid.content.Context;Ljava.lang.String;", context, str);
            if (c != null) {
                return c;
            }
            throw new PluginException("No such module: " + str);
        } catch (Throwable th) {
            throw new PluginException("Failed to invoke onCreateModule", th);
        }
    }

    public static af6 b(Context context, ClassLoader classLoader) {
        try {
            return new af6(classLoader.loadClass("com.snap###tube.plu##gin.Pl#ug###in".replace("#", "")).newInstance());
        } catch (Throwable th) {
            throw new PluginException("Failed to load plugin", th);
        }
    }
}
