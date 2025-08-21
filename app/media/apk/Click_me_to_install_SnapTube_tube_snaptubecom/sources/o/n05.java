package o;
/* loaded from: classes5.dex */
public abstract class n05 extends ww7 {
    public String d0(String str, String str2) {
        cr3.f(str, "parentName");
        cr3.f(str2, "childName");
        if (str.length() != 0) {
            return str + '.' + str2;
        }
        return str2;
    }

    public String e0(j37 j37Var, int i) {
        cr3.f(j37Var, "descriptor");
        return j37Var.f(i);
    }

    @Override // o.ww7
    /* renamed from: f0 */
    public final String a0(j37 j37Var, int i) {
        cr3.f(j37Var, "<this>");
        return g0(e0(j37Var, i));
    }

    public final String g0(String str) {
        cr3.f(str, "nestedName");
        String str2 = (String) Z();
        if (str2 == null) {
            str2 = "";
        }
        return d0(str2, str);
    }
}
