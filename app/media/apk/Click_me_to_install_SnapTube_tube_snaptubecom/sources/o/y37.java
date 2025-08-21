package o;

import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import java.lang.reflect.Type;
/* loaded from: classes2.dex */
public abstract class y37 {

    /* loaded from: classes2.dex */
    public static final class a extends y37 {
        public final aq7 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(aq7 aq7Var) {
            super(null);
            cr3.f(aq7Var, SnaptubeAdModel.KEY_FORMAT);
            this.a = aq7Var;
        }

        @Override // o.y37
        public Object a(vk1 vk1Var, hk6 hk6Var) {
            cr3.f(vk1Var, "loader");
            cr3.f(hk6Var, "body");
            String string = hk6Var.string();
            cr3.e(string, "body.string()");
            return b().b(vk1Var, string);
        }

        @Override // o.y37
        public fi6 d(fp4 fp4Var, t37 t37Var, Object obj) {
            cr3.f(fp4Var, "contentType");
            cr3.f(t37Var, "saver");
            fi6 create = fi6.create(fp4Var, b().c(t37Var, obj));
            cr3.e(create, "RequestBody.create(contentType, string)");
            return create;
        }

        @Override // o.y37
        /* renamed from: e */
        public aq7 b() {
            return this.a;
        }
    }

    public y37() {
    }

    public abstract Object a(vk1 vk1Var, hk6 hk6Var);

    public abstract n37 b();

    public final ux3 c(Type type) {
        cr3.f(type, "type");
        return b47.b(b().a(), type);
    }

    public abstract fi6 d(fp4 fp4Var, t37 t37Var, Object obj);

    public /* synthetic */ y37(nf1 nf1Var) {
        this();
    }
}
