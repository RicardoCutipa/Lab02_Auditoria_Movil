package p1;

import java.util.HashSet;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class f7 extends w6 {
    public String e;

    /* renamed from: f  reason: collision with root package name */
    public HashSet f3559f;

    /* renamed from: g  reason: collision with root package name */
    public d.b f3560g;

    /* renamed from: h  reason: collision with root package name */
    public Long f3561h;

    /* renamed from: i  reason: collision with root package name */
    public Long f3562i;

    public f7(v6 v6Var) {
        super(v6Var);
    }

    @Override // p1.w6
    public final boolean u() {
        return false;
    }

    public final h7 x(int i6) {
        if (this.f3560g.containsKey(Integer.valueOf(i6))) {
            return (h7) this.f3560g.get(Integer.valueOf(i6));
        }
        h7 h7Var = new h7(this, this.e);
        this.f3560g.put(Integer.valueOf(i6), h7Var);
        return h7Var;
    }

    public final boolean y(int i6, int i7) {
        if (this.f3560g.get(Integer.valueOf(i6)) == 0) {
            return false;
        }
        return ((h7) this.f3560g.get(Integer.valueOf(i6))).f3615d.get(i7);
    }
}
