package com.dayuwuxian.clean.photo.scan;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.dayuwuxian.clean.photo.scan.PhotoScanManager$reportTotalScanEnd$1$1", f = "PhotoScanManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PhotoScanManager$reportTotalScanEnd$1$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ long $duration;
    final /* synthetic */ String $from;
    final /* synthetic */ Pair<Long, Integer> $info;
    final /* synthetic */ String $type;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoScanManager$reportTotalScanEnd$1$1(long j, String str, Pair<Long, Integer> pair, String str2, Continuation<? super PhotoScanManager$reportTotalScanEnd$1$1> continuation) {
        super(2, continuation);
        this.$duration = j;
        this.$type = str;
        this.$info = pair;
        this.$from = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PhotoScanManager$reportTotalScanEnd$1$1(this.$duration, this.$type, this.$info, this.$from, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            PhotoScanManager.u(PhotoScanManager.a, "photo_scan_finish", this.$duration, this.$type, this.$info, this.$from, false, 32, null);
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((PhotoScanManager$reportTotalScanEnd$1$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
