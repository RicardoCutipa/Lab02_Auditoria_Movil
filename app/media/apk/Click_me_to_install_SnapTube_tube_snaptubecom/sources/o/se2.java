package o;

import com.snaptube.util.ProductionEnv;
import java.net.SocketTimeoutException;
import kotlin.text.StringsKt__StringsKt;
import o.iq3;
/* loaded from: classes3.dex */
public final class se2 implements iq3 {
    public static final a b = new a(null);
    public static final int c = 1;
    public int a;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Override // o.iq3
    public gk6 intercept(iq3.a aVar) {
        cr3.f(aVar, "chain");
        this.a = 0;
        di6 request = aVar.request();
        String m73Var = request.k().toString();
        gk6 gk6Var = null;
        if (!StringsKt__StringsKt.R(m73Var, "no-interest", false, 2, null) && !StringsKt__StringsKt.R(m73Var, "report", false, 2, null) && !StringsKt__StringsKt.R(m73Var, "upload", false, 2, null)) {
            return aVar.a(request);
        }
        boolean z = true;
        while (z) {
            try {
                gk6Var = aVar.a(request);
            } catch (SocketTimeoutException unused) {
                String simpleName = se2.class.getSimpleName();
                m73 k = request.k();
                ProductionEnv.d(simpleName, "FeedBackRetry " + k);
            }
            if (gk6Var != null && gk6Var.isSuccessful()) {
                z = false;
            }
            int i = this.a;
            if (i < c) {
                this.a = i + 1;
            } else {
                z = false;
            }
        }
        if (gk6Var != null) {
            return gk6Var;
        }
        throw new SocketTimeoutException();
    }
}
