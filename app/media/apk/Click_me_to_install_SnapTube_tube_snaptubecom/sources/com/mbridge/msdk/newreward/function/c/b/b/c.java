package com.mbridge.msdk.newreward.function.c.b.b;
/* loaded from: classes3.dex */
public final class c {
    private com.mbridge.msdk.newreward.function.c.a.a a;
    private com.mbridge.msdk.newreward.function.c.b.b.a b;
    private b c;
    private d d;
    private boolean e = false;
    private boolean f = false;

    public c(com.mbridge.msdk.newreward.function.c.a.a aVar) {
        this.a = aVar;
    }

    /* loaded from: classes3.dex */
    public class a implements com.mbridge.msdk.newreward.a.b.b {
        private final c b;
        private final com.mbridge.msdk.newreward.a.b.b c;

        public a(c cVar, com.mbridge.msdk.newreward.a.b.b bVar) {
            this.b = cVar;
            this.c = bVar;
        }

        @Override // com.mbridge.msdk.newreward.a.b.b
        public final void a(Object obj) {
            if (this.b.e) {
                return;
            }
            this.b.e = true;
            this.c.a(obj);
        }

        @Override // com.mbridge.msdk.newreward.a.b.b
        public final void a(com.mbridge.msdk.foundation.c.b bVar) {
            if (bVar.a() == 1) {
                if (!c.this.b.a() || !c.this.c.a() || this.b.f) {
                    return;
                }
                this.b.f = true;
            }
            this.c.a(bVar);
        }
    }

    public final void a(e eVar, final com.mbridge.msdk.newreward.a.b.b bVar) {
        int c = eVar.c();
        if (c == 1) {
            if (this.b == null) {
                a();
            }
            this.b.a(eVar, new a(this, bVar));
        } else if (c == 2) {
            if (this.d == null) {
                this.d = new d();
            }
            this.d.a(eVar, new com.mbridge.msdk.newreward.a.b.b() { // from class: com.mbridge.msdk.newreward.function.c.b.b.c.1
                @Override // com.mbridge.msdk.newreward.a.b.b
                public final void a(Object obj) {
                    com.mbridge.msdk.newreward.a.b.b bVar2 = bVar;
                    if (bVar2 != null) {
                        bVar2.a(obj);
                    }
                }

                @Override // com.mbridge.msdk.newreward.a.b.b
                public final void a(com.mbridge.msdk.foundation.c.b bVar2) {
                    com.mbridge.msdk.newreward.a.b.b bVar3 = bVar;
                    if (bVar3 != null) {
                        bVar3.a(bVar2);
                    }
                }
            });
        } else if (c != 3) {
        } else {
            if (this.c == null) {
                this.c = new b(this.a);
            }
            this.c.a(eVar, new a(this, bVar));
        }
    }

    private void a() {
        this.b = new com.mbridge.msdk.newreward.function.c.b.b.a(this.a);
    }

    public final boolean a(e eVar) {
        if (eVar.c() == 1) {
            if (this.b == null) {
                a();
            }
            return this.b.a(eVar.a(), eVar, eVar.b());
        } else if (eVar.c() == 2) {
            if (this.d == null) {
                this.d = new d();
            }
            return this.d.a(eVar);
        } else if (eVar.c() == 3) {
            if (this.c == null) {
                this.c = new b(this.a);
            }
            return this.c.a(eVar);
        } else {
            return false;
        }
    }
}
