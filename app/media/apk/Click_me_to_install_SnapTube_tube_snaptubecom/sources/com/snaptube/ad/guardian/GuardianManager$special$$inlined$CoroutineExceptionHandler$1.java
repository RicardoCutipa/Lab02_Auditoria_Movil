package com.snaptube.ad.guardian;

import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.a;
import kotlin.jvm.internal.SourceDebugExtension;
import o.z51;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/snaptube/ad/guardian/GuardianManager$special$$inlined$CoroutineExceptionHandler$1", "Lkotlin/coroutines/a;", "Lo/z51;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "Lo/dd8;", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 GuardianManager.kt\ncom/snaptube/ad/guardian/GuardianManager\n*L\n1#1,110:1\n71#2,2:111\n*E\n"})
/* loaded from: classes3.dex */
public final class GuardianManager$special$$inlined$CoroutineExceptionHandler$1 extends a implements z51 {
    public final /* synthetic */ GuardianManager b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuardianManager$special$$inlined$CoroutineExceptionHandler$1(z51.a aVar, GuardianManager guardianManager) {
        super(aVar);
        this.b = guardianManager;
    }

    @Override // o.z51
    public void handleException(@NotNull CoroutineContext coroutineContext, @NotNull Throwable th) {
        String str;
        str = this.b.a;
        ProductionEnv.errorLog(str, "scanCoroutineExceptionHandler " + th);
    }
}
