package o;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.snaptube.util.ProductionEnv;
import dagger.Lazy;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import net.pubnative.mediation.request.model.PubnativeAdModel;
/* loaded from: classes3.dex */
public class a15 implements zc3 {
    @Inject
    Lazy<o96> a;
    public zc3 b;
    public SharedPreferences c;
    public final a d = new a();

    /* loaded from: classes3.dex */
    public static class a extends na implements zc3 {
        public List b;

        @Override // o.i83
        public boolean a(String str) {
            return false;
        }

        @Override // o.i83
        public void b(List list) {
            this.b = list;
        }

        @Override // o.zc3
        public PubnativeAdModel h(qb qbVar) {
            return null;
        }

        public a() {
        }

        @Override // o.zc3
        public void c(String str) {
        }

        @Override // o.zc3
        public void f(qb qbVar) {
        }

        @Override // o.zc3
        public void e(String str, Object obj) {
        }

        @Override // o.zc3
        public void g(String str, Map map, Map map2, boolean z) {
        }
    }

    public a15(Context context) {
        ((com.snaptube.premium.app.a) fb1.a(context)).h0(this);
        this.c = context.getSharedPreferences(PubnativeAdModel.PREF_NAME, 0);
    }

    @Override // o.i83
    public boolean a(String str) {
        return j().a(str);
    }

    @Override // o.i83
    public void b(List list) {
        j().b(list);
    }

    @Override // o.zc3
    public void c(String str) {
        j().c(str);
    }

    @Override // o.i83
    public void d(aa aaVar) {
        j().d(aaVar);
    }

    @Override // o.zc3
    public void e(String str, Object obj) {
        j().e(str, obj);
    }

    @Override // o.zc3
    public void f(qb qbVar) {
        j().f(qbVar);
    }

    @Override // o.zc3
    public void g(String str, Map map, Map map2, boolean z) {
        j().g(str, map, map2, z);
    }

    @Override // o.zc3
    public PubnativeAdModel h(qb qbVar) {
        return j().h(qbVar);
    }

    @Override // o.i83
    public void i(aa aaVar) {
        j().i(aaVar);
    }

    public zc3 j() {
        Lazy<o96> lazy;
        zc3 zc3Var = this.b;
        if (zc3Var == null || zc3Var == this.d) {
            if (TextUtils.equals(this.c.getString("/native_ad_engine", "pubnative_mediation"), "pubnative_mediation") && (lazy = this.a) != null && lazy.get() != null) {
                ProductionEnv.d("NativeAdManagerProvider", "native ad engine: mediation");
                this.b = (zc3) this.a.get();
            } else {
                ProductionEnv.d("NativeAdManagerProvider", "native ad engine: dummy");
                this.b = this.d;
            }
            zc3 zc3Var2 = this.b;
            a aVar = this.d;
            if (zc3Var2 != aVar) {
                List<aa> E = aVar.E();
                if (E != null) {
                    for (aa aaVar : E) {
                        this.b.i(aaVar);
                    }
                }
                this.d.F();
                this.b.b(this.d.b);
                this.d.b(null);
            }
        }
        return this.b;
    }
}
