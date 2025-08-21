package o;
/* loaded from: classes3.dex */
public abstract class yj {
    public static final String a(Object obj) {
        cr3.f(obj, "<this>");
        String simpleName = obj.getClass().getSimpleName();
        String hexString = Integer.toHexString(obj.hashCode());
        return simpleName + "@{" + hexString + "}";
    }
}
