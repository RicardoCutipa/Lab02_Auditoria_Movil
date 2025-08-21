package o;
/* loaded from: classes4.dex */
public class re6 {
    public static Object a(Object obj, String str) {
        try {
            return obj.getClass().getMethod(str, null).invoke(obj, null);
        } catch (Throwable unused) {
            return null;
        }
    }
}
