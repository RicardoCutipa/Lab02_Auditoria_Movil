package p1;

import android.os.Looper;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class n6 extends o4 {

    /* renamed from: d  reason: collision with root package name */
    public n1.o6 f3826d;
    public final r6 e;

    /* renamed from: f  reason: collision with root package name */
    public final q6 f3827f;

    /* renamed from: g  reason: collision with root package name */
    public final p.f f3828g;

    public n6(m4 m4Var) {
        super(m4Var);
        this.e = new r6(this);
        this.f3827f = new q6(this);
        this.f3828g = new p.f(this);
    }

    @Override // p1.o4
    public final boolean A() {
        return false;
    }

    public final void B() {
        n();
        if (this.f3826d == null) {
            this.f3826d = new n1.o6(Looper.getMainLooper());
        }
    }
}
