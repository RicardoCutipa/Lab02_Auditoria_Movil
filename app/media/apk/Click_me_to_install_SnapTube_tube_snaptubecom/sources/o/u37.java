package o;

import retrofit2.Converter;
/* loaded from: classes2.dex */
public final class u37 implements Converter {
    public final fp4 a;
    public final t37 b;
    public final y37 c;

    public u37(fp4 fp4Var, t37 t37Var, y37 y37Var) {
        cr3.f(fp4Var, "contentType");
        cr3.f(t37Var, "saver");
        cr3.f(y37Var, "serializer");
        this.a = fp4Var;
        this.b = t37Var;
        this.c = y37Var;
    }

    @Override // retrofit2.Converter
    /* renamed from: a */
    public fi6 convert(Object obj) {
        return this.c.d(this.a, this.b, obj);
    }
}
