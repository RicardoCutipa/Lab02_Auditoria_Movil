package o;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public class w38 extends fk6 {
    public final WeakReference b;

    public w38(Context context, Resources resources) {
        super(resources);
        this.b = new WeakReference(context);
    }

    @Override // o.fk6, android.content.res.Resources
    public Drawable getDrawable(int i) {
        Drawable a = a(i);
        Context context = (Context) this.b.get();
        if (a != null && context != null) {
            wj6.h().x(context, i, a);
        }
        return a;
    }
}
