package o;

import java.io.PrintWriter;
import java.io.StringWriter;
/* loaded from: classes3.dex */
public class c62 {
    public static String a(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString().replace("\n", "#").replace("\t", "#").replace("##", "#");
    }
}
