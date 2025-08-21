package o;
/* loaded from: classes5.dex */
public class pq7 {
    public static void a(Appendable appendable, Object obj, vu2 vu2Var) {
        boolean z;
        cr3.f(appendable, "<this>");
        if (vu2Var != null) {
            appendable.append((CharSequence) vu2Var.invoke(obj));
            return;
        }
        if (obj == null) {
            z = true;
        } else {
            z = obj instanceof CharSequence;
        }
        if (z) {
            appendable.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            appendable.append(((Character) obj).charValue());
        } else {
            appendable.append(String.valueOf(obj));
        }
    }
}
