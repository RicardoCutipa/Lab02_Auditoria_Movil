package o;

import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import o.cv4;
/* loaded from: classes.dex */
public class b73 implements cv4 {
    public static final ej5 b = ej5.f("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", Integer.valueOf((int) DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS));
    public final bv4 a;

    public b73() {
        this(null);
    }

    @Override // o.cv4
    /* renamed from: c */
    public cv4.a b(ey2 ey2Var, int i, int i2, pj5 pj5Var) {
        bv4 bv4Var = this.a;
        if (bv4Var != null) {
            ey2 ey2Var2 = (ey2) bv4Var.a(ey2Var, 0, 0);
            if (ey2Var2 == null) {
                this.a.b(ey2Var, 0, 0, ey2Var);
            } else {
                ey2Var = ey2Var2;
            }
        }
        return new cv4.a(ey2Var, new n73(ey2Var, ((Integer) pj5Var.a(b)).intValue()));
    }

    @Override // o.cv4
    /* renamed from: d */
    public boolean a(ey2 ey2Var) {
        return true;
    }

    public b73(bv4 bv4Var) {
        this.a = bv4Var;
    }

    /* loaded from: classes.dex */
    public static class a implements dv4 {
        public final bv4 a = new bv4(500);

        @Override // o.dv4
        public cv4 c(fx4 fx4Var) {
            return new b73(this.a);
        }

        @Override // o.dv4
        public void a() {
        }
    }
}
