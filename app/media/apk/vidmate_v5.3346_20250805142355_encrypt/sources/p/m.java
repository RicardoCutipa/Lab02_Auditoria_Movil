package p;

import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: SharedSQLiteStatement.java */
/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicBoolean f3399a = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    public final h f3400b;

    /* renamed from: c  reason: collision with root package name */
    public volatile t.e f3401c;

    public m(h hVar) {
        this.f3400b = hVar;
    }

    public final t.e a() {
        this.f3400b.a();
        if (this.f3399a.compareAndSet(false, true)) {
            if (this.f3401c == null) {
                String b6 = b();
                h hVar = this.f3400b;
                hVar.a();
                hVar.b();
                this.f3401c = new t.e(((t.a) hVar.f3365c.B()).f4423a.compileStatement(b6));
            }
            return this.f3401c;
        }
        String b7 = b();
        h hVar2 = this.f3400b;
        hVar2.a();
        hVar2.b();
        return new t.e(((t.a) hVar2.f3365c.B()).f4423a.compileStatement(b7));
    }

    public abstract String b();

    public final void c(t.e eVar) {
        if (eVar == this.f3401c) {
            this.f3399a.set(false);
        }
    }
}
