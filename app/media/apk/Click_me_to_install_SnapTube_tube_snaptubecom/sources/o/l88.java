package o;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class l88 {
    public View b;
    public final Map a = new HashMap();
    public final ArrayList c = new ArrayList();

    @Deprecated
    public l88() {
    }

    public boolean equals(Object obj) {
        if (obj instanceof l88) {
            l88 l88Var = (l88) obj;
            if (this.b == l88Var.b && this.a.equals(l88Var.a)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.b + "\n") + "    values:";
        for (String str2 : this.a.keySet()) {
            str = str + "    " + str2 + ": " + this.a.get(str2) + "\n";
        }
        return str;
    }

    public l88(View view) {
        this.b = view;
    }
}
