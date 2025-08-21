package com.snaptube.ad.mediation.request;

import com.snaptube.util.ProductionEnv;
import kotlin.b;
import kotlin.coroutines.CoroutineContext;
import net.pubnative.mediation.exception.AdErrorLogger;
import net.pubnative.mediation.exception.AdException;
import o.i14;
import o.tu2;
import o.z51;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public abstract class AdRequestServiceImplKt {
    public static final i14 a = b.b(new tu2() { // from class: com.snaptube.ad.mediation.request.AdRequestServiceImplKt$exceptionHandler$2

        /* loaded from: classes3.dex */
        public static final class a extends kotlin.coroutines.a implements z51 {
            public a(z51.a aVar) {
                super(aVar);
            }

            @Override // o.z51
            public void handleException(CoroutineContext coroutineContext, Throwable th) {
                AdException adException;
                ProductionEnv.w("AdRequestService", th);
                if (th instanceof AdException) {
                    adException = (AdException) th;
                } else {
                    adException = null;
                }
                if (adException == null) {
                    adException = new AdException("unknown", th, 0);
                }
                AdErrorLogger.logAdError(adException.getAdPos(), adException);
            }
        }

        @Override // o.tu2
        @NotNull
        public final z51 invoke() {
            return new a(z51.t0);
        }
    });

    public static final z51 a() {
        return (z51) a.getValue();
    }
}
