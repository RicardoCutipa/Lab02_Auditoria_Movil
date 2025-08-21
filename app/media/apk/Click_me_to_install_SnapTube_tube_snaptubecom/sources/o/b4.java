package o;

import android.content.Context;
import androidx.appcompat.app.ActionBar;
/* loaded from: classes3.dex */
public abstract class b4 {
    public static final void a(ActionBar actionBar, Context context, int i, int i2) {
        cr3.f(actionBar, "<this>");
        cr3.f(context, "context");
        if (i2 == 0) {
            actionBar.setHomeAsUpIndicator(i);
        } else {
            actionBar.setHomeAsUpIndicator(zw1.a(context, ln.b(context, i), i2));
        }
    }
}
