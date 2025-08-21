package g5;

import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
/* compiled from: RealCall.java */
/* loaded from: classes.dex */
public final class w implements d {

    /* renamed from: a  reason: collision with root package name */
    public final u f1751a;

    /* renamed from: b  reason: collision with root package name */
    public final k5.i f1752b;

    /* renamed from: c  reason: collision with root package name */
    public final a f1753c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public m f1754d;
    public final x e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f1755f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f1756g;

    /* compiled from: RealCall.java */
    /* loaded from: classes.dex */
    public class a extends q5.c {
        public a() {
        }

        @Override // q5.c
        public final void n() {
            k5.c cVar;
            j5.c cVar2;
            k5.i iVar = w.this.f1752b;
            iVar.f2201d = true;
            j5.f fVar = iVar.f2199b;
            if (fVar != null) {
                synchronized (fVar.f2130d) {
                    fVar.f2138m = true;
                    cVar = fVar.f2139n;
                    cVar2 = fVar.f2135j;
                }
                if (cVar != null) {
                    cVar.cancel();
                } else if (cVar2 != null) {
                    h5.c.e(cVar2.f2106d);
                }
            }
        }
    }

    /* compiled from: RealCall.java */
    /* loaded from: classes.dex */
    public final class b extends h5.b {
        @Override // h5.b
        public final void a() {
            throw null;
        }
    }

    public w(u uVar, x xVar, boolean z5) {
        this.f1751a = uVar;
        this.e = xVar;
        this.f1755f = z5;
        this.f1752b = new k5.i(uVar);
        a aVar = new a();
        this.f1753c = aVar;
        aVar.g(uVar.f1714v, TimeUnit.MILLISECONDS);
    }

    public final Object clone() {
        u uVar = this.f1751a;
        w wVar = new w(uVar, this.e, this.f1755f);
        wVar.f1754d = ((n) uVar.f1699g).f1654a;
        return wVar;
    }
}
