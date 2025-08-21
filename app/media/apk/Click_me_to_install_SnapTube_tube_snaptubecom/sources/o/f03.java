package o;

import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import retrofit2.Converter;
/* loaded from: classes4.dex */
public final class f03 implements Converter {
    public final b03 a;
    public final ja8 b;

    public f03(b03 b03Var, ja8 ja8Var) {
        cr3.f(b03Var, "gson");
        cr3.f(ja8Var, PubnativeInsightCrashModel.ERROR_ADAPTER);
        this.a = b03Var;
        this.b = ja8Var;
    }

    @Override // retrofit2.Converter
    /* renamed from: a */
    public Object convert(hk6 hk6Var) {
        cr3.f(hk6Var, "value");
        try {
            Object b = this.b.b(this.a.v(hk6Var.charStream()));
            bu0.a(hk6Var, null);
            return b;
        } finally {
        }
    }
}
