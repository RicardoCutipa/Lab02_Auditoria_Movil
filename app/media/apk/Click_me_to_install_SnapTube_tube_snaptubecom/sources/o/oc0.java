package o;

import android.os.Build;
/* loaded from: classes4.dex */
public class oc0 {
    public static final oc0 c = new oc0(Build.BRAND, Build.MODEL);
    public final String a;
    public final String b;

    public oc0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        oc0 oc0Var = (oc0) obj;
        String str = this.a;
        if (str == null ? oc0Var.a != null : !str.equals(oc0Var.a)) {
            return false;
        }
        String str2 = this.b;
        String str3 = oc0Var.b;
        if (str2 != null) {
            return str2.equals(str3);
        }
        if (str3 == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        String str = this.a;
        int i2 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i3 = i * 31;
        String str2 = this.b;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return i3 + i2;
    }

    public String toString() {
        return "BrandModel{brand='" + this.a + "', model='" + this.b + "'}";
    }
}
