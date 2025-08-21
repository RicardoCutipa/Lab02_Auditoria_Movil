package com.dayuwuxian.clean.photo.scan;

import com.dayuwuxian.clean.bean.PhotoSizeInfo;
import com.dayuwuxian.clean.photo.scan.PhotoScanManager;
import java.util.List;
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
import o.mt;
import o.nc0;
import o.t68;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import snap.clean.boost.fast.security.master.data.GarbageType;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.dayuwuxian.clean.photo.scan.ScreenShotsScanManager$onScreenShotScanFinish$1", f = "ScreenShotsScanManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ScreenShotsScanManager$onScreenShotScanFinish$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ long $duration;
    final /* synthetic */ String $from;
    final /* synthetic */ List<PhotoSizeInfo> $result;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenShotsScanManager$onScreenShotScanFinish$1(List<PhotoSizeInfo> list, long j, String str, Continuation<? super ScreenShotsScanManager$onScreenShotScanFinish$1> continuation) {
        super(2, continuation);
        this.$result = list;
        this.$duration = j;
        this.$from = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ScreenShotsScanManager$onScreenShotScanFinish$1(this.$result, this.$duration, this.$from, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        PhotoScanManager.a aVar;
        mt mtVar;
        mt mtVar2;
        Pair pair;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            ScreenShotsScanManager.e = true;
            aVar = ScreenShotsScanManager.d;
            if (aVar != null) {
                aVar.c(this.$result);
            }
            PhotoScanManager photoScanManager = PhotoScanManager.a;
            String i = photoScanManager.i();
            mtVar = ScreenShotsScanManager.c;
            photoScanManager.z(mtVar, this.$result);
            mtVar2 = ScreenShotsScanManager.c;
            t68 t68Var = (t68) mtVar2.get(GarbageType.TYPE_SCREENSHOTS_JUNK);
            if (t68Var == null || (pair = t68Var.a()) == null) {
                pair = new Pair(nc0.d(0L), nc0.c(0));
            }
            PhotoScanManager.u(photoScanManager, "photo_scan_screenshot_finish", this.$duration, i, pair, this.$from, false, 32, null);
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((ScreenShotsScanManager$onScreenShotScanFinish$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
