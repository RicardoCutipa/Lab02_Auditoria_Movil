package o;

import android.text.TextUtils;
/* loaded from: classes.dex */
public class go4 implements ao4 {
    public String a;
    public int b;
    public int c;

    public go4(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof go4)) {
            return false;
        }
        go4 go4Var = (go4) obj;
        if (this.b >= 0 && go4Var.b >= 0) {
            if (TextUtils.equals(this.a, go4Var.a) && this.b == go4Var.b && this.c == go4Var.c) {
                return true;
            }
            return false;
        } else if (TextUtils.equals(this.a, go4Var.a) && this.c == go4Var.c) {
            return true;
        } else {
            return false;
        }
    }

    public int hashCode() {
        return uc5.b(this.a, Integer.valueOf(this.c));
    }
}
