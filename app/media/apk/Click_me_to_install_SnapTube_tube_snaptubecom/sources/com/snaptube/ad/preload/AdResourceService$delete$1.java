package com.snaptube.ad.preload;

import java.util.List;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import o.of0;
import o.zb;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.ad.preload.AdResourceService$delete$1", f = "AdResourceService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAdResourceService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdResourceService.kt\ncom/snaptube/ad/preload/AdResourceService$delete$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,338:1\n1855#2,2:339\n*S KotlinDebug\n*F\n+ 1 AdResourceService.kt\ncom/snaptube/ad/preload/AdResourceService$delete$1\n*L\n122#1:339,2\n*E\n"})
/* loaded from: classes3.dex */
public final class AdResourceService$delete$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ AdResourceService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdResourceService$delete$1(String str, AdResourceService adResourceService, Continuation<? super AdResourceService$delete$1> continuation) {
        super(2, continuation);
        this.$url = str;
        this.this$0 = adResourceService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AdResourceService$delete$1(this.$url, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        List<zb> b;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            String d = of0.d(this.$url);
            AdResourceService adResourceService = this.this$0;
            if (adResourceService.y().a(d) != null) {
                adResourceService.x().g0(d);
                adResourceService.y().c(d);
            } else if (adResourceService.y().b(d) != null && (b = adResourceService.y().b(d)) != null) {
                for (zb zbVar : b) {
                    adResourceService.x().g0(zbVar.d());
                    adResourceService.y().c(zbVar.d());
                }
            }
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((AdResourceService$delete$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
