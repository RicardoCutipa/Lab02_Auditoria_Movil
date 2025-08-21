package o;

import android.graphics.drawable.Drawable;
/* loaded from: classes.dex */
public final class m55 extends uw1 {
    public m55(Drawable drawable) {
        super(drawable);
    }

    public static jj6 f(Drawable drawable) {
        if (drawable != null) {
            return new m55(drawable);
        }
        return null;
    }

    @Override // o.jj6
    public int a() {
        return Math.max(1, this.a.getIntrinsicWidth() * this.a.getIntrinsicHeight() * 4);
    }

    @Override // o.jj6
    public Class e() {
        return this.a.getClass();
    }

    @Override // o.jj6
    public void c() {
    }
}
