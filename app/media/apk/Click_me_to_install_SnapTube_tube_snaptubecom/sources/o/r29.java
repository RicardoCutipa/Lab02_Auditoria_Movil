package o;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.layout.SafeWindowLayoutComponentProvider;
import androidx.window.layout.WindowInfoTrackerImpl;
/* loaded from: classes.dex */
public interface r29 {
    public static final a a = a.a;

    /* loaded from: classes.dex */
    public static final class a {
        public static final boolean b = false;
        public static final /* synthetic */ a a = new a();
        public static final String c = ve6.b(r29.class).d();
        public static s29 d = o22.a;

        public final r29 a(Context context) {
            cr3.f(context, "context");
            return d.a(new WindowInfoTrackerImpl(a49.a, b(context)));
        }

        public final j29 b(Context context) {
            cr3.f(context, "context");
            t92 t92Var = null;
            try {
                WindowLayoutComponent m = SafeWindowLayoutComponentProvider.a.m();
                if (m != null) {
                    t92Var = new t92(m);
                }
            } catch (Throwable unused) {
                if (b) {
                    Log.d(c, "Failed to load WindowExtensions");
                }
            }
            if (t92Var == null) {
                return ca7.c.a(context);
            }
            return t92Var;
        }
    }

    io2 a(Activity activity);
}
