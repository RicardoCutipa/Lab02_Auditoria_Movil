package o;

import net.pubnative.mediation.request.model.PubnativeAdModel;
/* loaded from: classes3.dex */
public final class dl3 implements al3 {
    public final String a;
    public al3 b;

    public dl3(String str) {
        cr3.f(str, "messageTag");
        this.a = str;
    }

    @Override // o.al3
    public void a() {
        al3 al3Var = this.b;
        if (al3Var != null) {
            al3Var.a();
        }
    }

    @Override // o.al3
    public void b(PubnativeAdModel pubnativeAdModel) {
        al3 al3Var = this.b;
        if (al3Var != null) {
            al3Var.b(pubnativeAdModel);
        }
    }

    @Override // o.al3
    public void c() {
        al3 al3Var = this.b;
        if (al3Var != null) {
            al3Var.c();
        }
    }

    @Override // o.al3
    public void d() {
        al3 al3Var = this.b;
        if (al3Var != null) {
            al3Var.d();
        }
    }

    @Override // o.al3
    public void e() {
        al3 al3Var = this.b;
        if (al3Var != null) {
            al3Var.e();
        }
    }

    @Override // o.al3
    public void f(String str) {
        cr3.f(str, "trackInfo");
        al3 al3Var = this.b;
        if (al3Var != null) {
            String str2 = this.a;
            al3Var.f(str2 + ":" + str);
        }
    }

    public final void g(al3 al3Var) {
        this.b = al3Var;
    }
}
