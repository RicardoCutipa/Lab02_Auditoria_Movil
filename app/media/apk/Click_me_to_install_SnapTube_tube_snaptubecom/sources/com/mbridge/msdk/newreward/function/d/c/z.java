package com.mbridge.msdk.newreward.function.d.c;
/* loaded from: classes3.dex */
public final class z extends q {
    private final com.mbridge.msdk.newreward.function.d.a.b a;
    private final com.mbridge.msdk.newreward.function.d.a.a b;
    private final c c;

    public z(com.mbridge.msdk.newreward.function.d.a.b bVar, com.mbridge.msdk.newreward.function.d.a.a aVar, c cVar) {
        this.a = bVar;
        this.b = aVar;
        this.c = cVar;
        cVar.b(true);
        cVar.a(false);
    }

    @Override // com.mbridge.msdk.newreward.function.d.c.p
    public final void a(int i, x xVar) {
        if (xVar != null) {
            xVar.a(this.a, this.b, this);
            xVar.b(this.a, this.b, this);
        }
    }
}
