package o;

import android.content.Context;
import android.util.DisplayMetrics;
import coil.size.PixelSize;
import kotlin.coroutines.Continuation;
/* loaded from: classes.dex */
public final class bo1 implements td7 {
    public final Context c;

    public bo1(Context context) {
        cr3.f(context, "context");
        this.c = context;
    }

    @Override // o.td7
    public Object b(Continuation continuation) {
        DisplayMetrics displayMetrics = this.c.getResources().getDisplayMetrics();
        return new PixelSize(displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    public boolean equals(Object obj) {
        if (this != obj && (!(obj instanceof bo1) || !cr3.a(this.c, ((bo1) obj).c))) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.c.hashCode();
    }

    public String toString() {
        return "DisplaySizeResolver(context=" + this.c + ')';
    }
}
