package com.snaptube.ad.preload;

import com.snaptube.util.ProductionEnv;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.bn1;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.jv2;
import o.se5;
import o.ud0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0018\u00010\u0001R\u00020\u0002*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo/c61;", "Lo/bn1$c;", "Lo/bn1;", "<anonymous>", "(Lo/c61;)Lo/bn1$c;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.ad.preload.AdResourceService$save$2", f = "AdResourceService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class AdResourceService$save$2 extends SuspendLambda implements jv2 {
    final /* synthetic */ String $resourceId;
    final /* synthetic */ ud0 $source;
    int label;
    final /* synthetic */ AdResourceService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdResourceService$save$2(AdResourceService adResourceService, String str, ud0 ud0Var, Continuation<? super AdResourceService$save$2> continuation) {
        super(2, continuation);
        this.this$0 = adResourceService;
        this.$resourceId = str;
        this.$source = ud0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AdResourceService$save$2(this.this$0, this.$resourceId, this.$source, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            bn1.c v = this.this$0.x().v(this.$resourceId);
            if (v != null) {
                ud0 ud0Var = this.$source;
                String str = this.$resourceId;
                try {
                    OutputStream f = v.f(0);
                    if (f != null) {
                        cr3.e(f, "newOutputStream(0)");
                        long s0 = ud0Var.s0(se5.h(f));
                        f.close();
                        ProductionEnv.d("AdResourceService", "saved " + str + " in cache with length : " + s0 + ".");
                    }
                    v.e();
                    return v;
                } catch (IOException e) {
                    v.a();
                    throw e;
                }
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super bn1.c> continuation) {
        return ((AdResourceService$save$2) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
