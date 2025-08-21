package o;

import com.dywx.hybrid.InitProvider;
import java.util.Locale;
/* loaded from: classes2.dex */
public class v73 {
    public static String a = Locale.getDefault().getLanguage();
    public static String b = Locale.getDefault().getCountry();
    public static String c = ol1.a(InitProvider.a());
    public static ja3 d = null;
    public static String e = "";

    public static void a(ja3 ja3Var) {
        d = ja3Var;
    }

    public static void b(String str) {
        a = str;
    }

    public static void c(String str) {
        c = str;
    }

    public static void d(String str) {
        e = str;
    }
}
