package o;

import android.view.View;
import android.view.WindowId;
/* loaded from: classes.dex */
public class o29 implements p29 {
    public final WindowId a;

    public o29(View view) {
        this.a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        if ((obj instanceof o29) && ((o29) obj).a.equals(this.a)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
