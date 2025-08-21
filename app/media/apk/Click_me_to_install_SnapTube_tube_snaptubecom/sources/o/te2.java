package o;

import com.wandoujia.base.config.GlobalConfig;
import java.util.concurrent.TimeUnit;
import kotlin.text.StringsKt__StringsKt;
import o.iq3;
/* loaded from: classes3.dex */
public final class te2 implements iq3 {
    @Override // o.iq3
    public gk6 intercept(iq3.a aVar) {
        cr3.f(aVar, "chain");
        di6 request = aVar.request();
        if (StringsKt__StringsKt.R(request.k().toString(), "upload", false, 2, null)) {
            int b = q8.b(GlobalConfig.getAppContext());
            TimeUnit timeUnit = TimeUnit.SECONDS;
            aVar = aVar.withConnectTimeout(b, timeUnit).withWriteTimeout(b, timeUnit).withReadTimeout(b, timeUnit);
        }
        return aVar.a(request);
    }
}
