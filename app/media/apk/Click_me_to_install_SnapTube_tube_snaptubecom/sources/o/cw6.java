package o;

import android.graphics.PointF;
import android.view.View;
/* loaded from: classes3.dex */
public class cw6 implements bw6 {
    public PointF a;
    public bw6 b;
    public boolean c = true;

    @Override // o.bw6
    public boolean a(View view) {
        bw6 bw6Var = this.b;
        if (bw6Var != null) {
            return bw6Var.a(view);
        }
        return me7.b(view, this.a);
    }

    @Override // o.bw6
    public boolean b(View view) {
        bw6 bw6Var = this.b;
        if (bw6Var != null) {
            return bw6Var.b(view);
        }
        return me7.a(view, this.a, this.c);
    }
}
