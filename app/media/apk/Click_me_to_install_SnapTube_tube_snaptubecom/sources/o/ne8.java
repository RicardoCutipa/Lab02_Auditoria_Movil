package o;

import com.google.gson.reflect.TypeToken;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import retrofit2.Converter;
import retrofit2.Retrofit;
/* loaded from: classes4.dex */
public final class ne8 extends Converter.Factory {
    public static final a b = new a(null);
    public final b03 a;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public static /* synthetic */ ne8 b(a aVar, b03 b03Var, int i, Object obj) {
            if ((i & 1) != 0) {
                b03Var = new b03();
            }
            return aVar.a(b03Var);
        }

        public final ne8 a(b03 b03Var) {
            cr3.f(b03Var, "gson");
            return new ne8(b03Var, null);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public /* synthetic */ ne8(b03 b03Var, nf1 nf1Var) {
        this(b03Var);
    }

    @Override // retrofit2.Converter.Factory
    public Converter requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        return new th2();
    }

    @Override // retrofit2.Converter.Factory
    public Converter responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        b03 b03Var = this.a;
        cr3.c(b03Var);
        cr3.c(type);
        ja8 r = b03Var.r(TypeToken.get(type));
        b03 b03Var2 = this.a;
        cr3.e(r, PubnativeInsightCrashModel.ERROR_ADAPTER);
        return new f03(b03Var2, r);
    }

    public ne8(b03 b03Var) {
        this.a = b03Var;
        if (b03Var == null) {
            throw new NullPointerException("gson == null");
        }
    }
}
