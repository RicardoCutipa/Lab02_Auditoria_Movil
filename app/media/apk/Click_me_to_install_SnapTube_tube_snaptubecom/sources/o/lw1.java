package o;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import o.d88;
/* loaded from: classes.dex */
public class lw1 implements d88 {
    public final int a;
    public final boolean b;

    public lw1(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override // o.d88
    /* renamed from: b */
    public boolean a(Drawable drawable, d88.a aVar) {
        Drawable m = aVar.m();
        if (m == null) {
            m = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{m, drawable});
        transitionDrawable.setCrossFadeEnabled(this.b);
        transitionDrawable.startTransition(this.a);
        aVar.j(transitionDrawable);
        return true;
    }
}
