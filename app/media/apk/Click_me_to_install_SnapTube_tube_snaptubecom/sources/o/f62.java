package o;

import java.io.PrintWriter;
import java.io.StringWriter;
/* loaded from: classes5.dex */
public class f62 {
    public static void a(Throwable th, Throwable th2) {
        cr3.f(th, "<this>");
        cr3.f(th2, "exception");
        if (th != th2) {
            gr5.a.a(th, th2);
        }
    }

    public static String b(Throwable th) {
        cr3.f(th, "<this>");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String stringWriter2 = stringWriter.toString();
        cr3.e(stringWriter2, "toString(...)");
        return stringWriter2;
    }
}
