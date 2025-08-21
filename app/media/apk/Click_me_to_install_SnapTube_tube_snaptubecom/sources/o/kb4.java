package o;

import java.io.PrintStream;
/* loaded from: classes4.dex */
public class kb4 {
    public static boolean a = false;

    public static void a(String str, Throwable th) {
        if (!a) {
            return;
        }
        PrintStream printStream = System.out;
        printStream.println("message = " + str);
        th.printStackTrace();
    }
}
