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
@DebugMetadata(c = "com.snaptube.ad.tracker.TrackManager$displayImpression$1", f = "TrackManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class TrackManager$displayImpression$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ v68 $model;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackManager$displayImpression$1(v68 v68Var, Continuation<? super TrackManager$displayImpression$1> continuation) {
        super(2, continuation);
        this.$model = v68Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new TrackManager$displayImpression$1(this.$model, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            v68 v68Var = this.$model;
            if (v68Var.l() && !v68Var.k()) {
                ProductionEnv.d("TrackerManager", "onDisplayRepeat");
                String str = AdLogV2Action.AD_IMPRESSION_DISPLAY.name;
                cr3.e(str, "AD_IMPRESSION_DISPLAY.name");
                if (v68Var.a(str)) {
                    v68Var.m().onMappedImpression(true);
                } else if (v68Var.e()) {
                    v68Var.m().onDisplayImpression(true);
                }
                v68Var.B(true);
            }
            if (!v68Var.l()) {
                ProductionEnv.d("TrackerManager", "onDisplay");
                String str2 = AdLogV2Action.AD_IMPRESSION_DISPLAY.name;
                cr3.e(str2, "AD_IMPRESSION_DISPLAY.name");
                if (v68Var.a(str2)) {
                    v68Var.m().onMappedImpression(false);
                } else {
                    v68Var.m().onDisplayImpression(false);
                }
                v68Var.C(true);
                v68Var.B(true);
            }
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((TrackManager$displayImpression$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
