package o;

import o.oc3;
/* loaded from: classes4.dex */
public class fu4 implements oc3 {
    public oc3 a;
    public oc3 b;

    /* loaded from: classes4.dex */
    public class a implements oc3.a {
        public final /* synthetic */ oc3.a a;

        public a(oc3.a aVar) {
            this.a = aVar;
        }

        @Override // o.oc3.a
        public void a(boolean z, String str) {
            if (z) {
                oc3.a aVar = this.a;
                if (aVar != null) {
                    aVar.a(true, str);
                    return;
                }
                return;
            }
            fu4.this.b.a(this.a);
        }
    }

    public fu4(oc3 oc3Var, oc3 oc3Var2) {
        this.a = oc3Var;
        this.b = oc3Var2;
    }

    @Override // o.oc3
    public void a(oc3.a aVar) {
        this.a.a(new a(aVar));
    }

    @Override // o.oc3
    public void b() {
        this.a.b();
        this.b.b();
    }
}
