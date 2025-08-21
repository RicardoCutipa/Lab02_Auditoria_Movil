package k5;

import g5.q;
/* compiled from: RequestLine.java */
/* loaded from: classes.dex */
public final class h {
    public static String a(q qVar) {
        String e = qVar.e();
        String g6 = qVar.g();
        if (g6 != null) {
            return e + '?' + g6;
        }
        return e;
    }
}
