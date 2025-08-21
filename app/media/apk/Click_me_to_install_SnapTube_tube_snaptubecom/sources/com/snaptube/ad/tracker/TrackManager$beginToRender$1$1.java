package com.snaptube.ad.tracker;

import com.snaptube.ads_log_v2.AdLogV2Action;
import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.jv2;
import o.v68;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.ad.tracker.TrackManager$beginToRender$1$1", f = "TrackManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class TrackManager$beginToRender$1$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ v68 $this_apply;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackManager$beginToRender$1$1(v68 v68Var, Continuation<? super TrackManager$beginToRender$1$1> continuation) {
        super(2, continuation);
        this.$this_apply = v68Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new TrackManager$beginToRender$1$1(this.$this_apply, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            if (this.$this_apply.j() && !this.$this_apply.i()) {
                ProductionEnv.d("TrackerManager", "onBeginToRenderRepeat");
                v68 v68Var = this.$this_apply;
                String str = AdLogV2Action.AD_IMPRESSION_BEGIN_TO_RENDER.name;
                cr3.e(str, "AD_IMPRESSION_BEGIN_TO_RENDER.name");
                if (v68Var.a(str)) {
                    this.$this_apply.m().onMappedImpression(true);
                } else if (this.$this_apply.e()) {
                    this.$this_apply.m().onBeginToRender(true);
                }
                this.$this_apply.z(true);
            }
            if (!this.$this_apply.j()) {
                ProductionEnv.d("TrackerManager", "onBeginToRender");
                v68 v68Var2 = this.$this_apply;
                String str2 = AdLogV2Action.AD_IMPRESSION_BEGIN_TO_RENDER.name;
                cr3.e(str2, "AD_IMPRESSION_BEGIN_TO_RENDER.name");
                if (v68Var2.a(str2)) {
                    this.$this_apply.m().onMappedImpression(false);
                } else {
                    this.$this_apply.m().onBeginToRender(false);
                }
                this.$this_apply.A(true);
                this.$this_apply.z(true);
            }
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((TrackManager$beginToRender$1$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
