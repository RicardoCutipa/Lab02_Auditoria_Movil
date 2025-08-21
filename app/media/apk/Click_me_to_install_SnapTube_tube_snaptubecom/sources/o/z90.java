package o;

import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.EncodeStrategy;
import java.io.File;
/* loaded from: classes.dex */
public class z90 implements rj6 {
    public final la0 a;
    public final rj6 b;

    public z90(la0 la0Var, rj6 rj6Var) {
        this.a = la0Var;
        this.b = rj6Var;
    }

    @Override // o.rj6
    public EncodeStrategy a(pj5 pj5Var) {
        return this.b.a(pj5Var);
    }

    @Override // o.h32
    /* renamed from: c */
    public boolean b(jj6 jj6Var, File file, pj5 pj5Var) {
        return this.b.b(new qa0(((BitmapDrawable) jj6Var.get()).getBitmap(), this.a), file, pj5Var);
    }
}
