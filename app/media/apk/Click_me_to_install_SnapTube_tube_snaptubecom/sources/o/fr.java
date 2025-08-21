package o;

import com.snaptube.mixed_list.view.card.VideoDetailCardViewHolder;
/* loaded from: classes4.dex */
public final class fr implements a76 {
    public final vp a;
    public final a76 b;

    public fr(vp vpVar, a76 a76Var) {
        this.a = vpVar;
        this.b = a76Var;
    }

    public static fr a(vp vpVar, a76 a76Var) {
        return new fr(vpVar, a76Var);
    }

    public static VideoDetailCardViewHolder.j c(vp vpVar, ee5 ee5Var) {
        return (VideoDetailCardViewHolder.j) d26.d(vpVar.J(ee5Var));
    }

    @Override // o.a76
    /* renamed from: b */
    public VideoDetailCardViewHolder.j get() {
        return c(this.a, (ee5) this.b.get());
    }
}
