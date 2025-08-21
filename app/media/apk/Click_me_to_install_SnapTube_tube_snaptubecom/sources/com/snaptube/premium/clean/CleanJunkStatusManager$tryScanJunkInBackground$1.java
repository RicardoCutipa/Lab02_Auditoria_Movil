package com.snaptube.premium.clean;

import android.content.Context;
import com.dayuwuxian.clean.CleanModule;
import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import o.no5;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.clean.CleanJunkStatusManager$tryScanJunkInBackground$1", f = "CleanJunkStatusManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class CleanJunkStatusManager$tryScanJunkInBackground$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $from;
    final /* synthetic */ boolean $isNeedCharging;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CleanJunkStatusManager$tryScanJunkInBackground$1(String str, Context context, boolean z, Continuation<? super CleanJunkStatusManager$tryScanJunkInBackground$1> continuation) {
        super(2, continuation);
        this.$from = str;
        this.$context = context;
        this.$isNeedCharging = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new CleanJunkStatusManager$tryScanJunkInBackground$1(this.$from, this.$context, this.$isNeedCharging, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        long j;
        long j2;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            CleanModule cleanModule = CleanModule.SCAN_JUNK;
            j = CleanJunkStatusManager.b;
            if (!cleanModule.shouldScanOnBackground(j)) {
                j2 = CleanJunkStatusManager.b;
                ProductionEnv.d("CleanJunkStatusManager", "scanJunkInBackground junkSize = " + j2 + " shouldScanOnBackground false return");
                CleanJunkStatusManager.g = null;
                return dd8.a;
            } else if (!no5.d()) {
                ProductionEnv.d("CleanJunkStatusManager", "scanJunkInBackground no ReadStoragePermission return");
                CleanJunkStatusManager.g = null;
                return dd8.a;
            } else {
                CleanJunkStatusManager cleanJunkStatusManager = CleanJunkStatusManager.a;
                if (!cleanJunkStatusManager.r()) {
                    CleanJunkStatusManager.h = this.$from;
                    cleanJunkStatusManager.y(this.$context, this.$isNeedCharging);
                    CleanJunkStatusManager.g = null;
                    return dd8.a;
                }
                ProductionEnv.d("CleanJunkStatusManager", "scanJunkInBackground isScanJunking return");
                CleanJunkStatusManager.g = null;
                return dd8.a;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((CleanJunkStatusManager$tryScanJunkInBackground$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
