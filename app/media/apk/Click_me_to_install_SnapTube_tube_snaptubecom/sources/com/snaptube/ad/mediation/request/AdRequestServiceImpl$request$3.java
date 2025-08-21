package com.snaptube.ad.mediation.request;

import android.util.Log;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import net.pubnative.mediation.exception.AdErrorLogger;
import net.pubnative.mediation.exception.AdException;
import o.dd8;
import o.dr3;
import o.jo2;
import o.lv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lo/jo2;", "Lcom/snaptube/ad/mediation/request/a;", "", "it", "Lo/dd8;", "<anonymous>", "(Lo/jo2;Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.ad.mediation.request.AdRequestServiceImpl$request$3", f = "AdRequestServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class AdRequestServiceImpl$request$3 extends SuspendLambda implements lv2 {
    /* synthetic */ Object L$0;
    int label;

    public AdRequestServiceImpl$request$3(Continuation<? super AdRequestServiceImpl$request$3> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        AdException adException;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            Throwable th = (Throwable) this.L$0;
            Log.w("AdRequestService", th);
            if (th instanceof AdException) {
                adException = (AdException) th;
            } else {
                adException = null;
            }
            if (adException == null) {
                adException = new AdException("unknown", th, 0);
            }
            AdErrorLogger.logAdError(adException.getAdPos(), adException);
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.lv2
    @Nullable
    public final Object invoke(@NotNull jo2 jo2Var, @NotNull Throwable th, @Nullable Continuation<? super dd8> continuation) {
        AdRequestServiceImpl$request$3 adRequestServiceImpl$request$3 = new AdRequestServiceImpl$request$3(continuation);
        adRequestServiceImpl$request$3.L$0 = th;
        return adRequestServiceImpl$request$3.invokeSuspend(dd8.a);
    }
}
