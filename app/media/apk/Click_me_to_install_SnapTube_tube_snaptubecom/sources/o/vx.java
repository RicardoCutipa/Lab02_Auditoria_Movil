package o;

import o.jt7;
/* loaded from: classes.dex */
public final class vx implements jt7.c {
    public final jt7.c a;
    public final gx b;

    public vx(jt7.c cVar, gx gxVar) {
        this.a = cVar;
        this.b = gxVar;
    }

    @Override // o.jt7.c
    /* renamed from: b */
    public rx a(jt7.b bVar) {
        return new rx(this.a.a(bVar), this.b);
    }
}
