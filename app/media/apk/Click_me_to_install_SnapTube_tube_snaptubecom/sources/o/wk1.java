package o;

import retrofit2.Converter;
/* loaded from: classes2.dex */
public final class wk1 implements Converter {
    public final vk1 a;
    public final y37 b;

    public wk1(vk1 vk1Var, y37 y37Var) {
        cr3.f(vk1Var, "loader");
        cr3.f(y37Var, "serializer");
        this.a = vk1Var;
        this.b = y37Var;
    }

    @Override // retrofit2.Converter
    /* renamed from: a */
    public Object convert(hk6 hk6Var) {
        cr3.f(hk6Var, "value");
        return this.b.a(this.a, hk6Var);
    }
}
