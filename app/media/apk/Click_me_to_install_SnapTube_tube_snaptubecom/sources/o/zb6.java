package o;

import android.content.Context;
import java.io.File;
/* loaded from: classes2.dex */
public abstract class zb6 {

    /* loaded from: classes2.dex */
    public interface a {
        void a(Context context, String[] strArr, String str, File file, ac6 ac6Var);
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(String str);

        String b(String str);

        String c(String str);

        String[] d();

        void e(String str);
    }

    /* loaded from: classes2.dex */
    public interface c {
    }

    public static void a(Context context, String str) {
        b(context, str, null, null);
    }

    public static void b(Context context, String str, String str2, c cVar) {
        new ac6().f(context, str, str2, cVar);
    }
}
