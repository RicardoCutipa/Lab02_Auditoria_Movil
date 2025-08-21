package com.dayuwuxian.clean.photo.scan;

import androidx.work.ListenableWorker;
import com.dayuwuxian.clean.photo.scan.PhotoMediaStoreScanWorker;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.jv2;
import o.nc0;
import o.s59;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Landroidx/work/ListenableWorker$a;", "<anonymous>", "(Lo/c61;)Landroidx/work/ListenableWorker$a;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.dayuwuxian.clean.photo.scan.PhotoMediaStoreScanWorker$doWork$2", f = "PhotoMediaStoreScanWorker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PhotoMediaStoreScanWorker$doWork$2 extends SuspendLambda implements jv2 {
    int label;
    final /* synthetic */ PhotoMediaStoreScanWorker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoMediaStoreScanWorker$doWork$2(PhotoMediaStoreScanWorker photoMediaStoreScanWorker, Continuation<? super PhotoMediaStoreScanWorker$doWork$2> continuation) {
        super(2, continuation);
        this.this$0 = photoMediaStoreScanWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PhotoMediaStoreScanWorker$doWork$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ListenableWorker.a a;
        PhotoMediaStoreScanWorker.a aVar;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            if (this.this$0.isRunning()) {
                return ListenableWorker.a.a();
            }
            try {
                try {
                    s59.l.m(new Pair(nc0.c(3), nc0.d(0L)));
                    this.this$0.setRunning(true);
                    aVar = PhotoMediaStoreScanWorker.g;
                    aVar.b(true);
                    a = this.this$0.onRealWork();
                    this.this$0.setRunning(false);
                } catch (Exception e) {
                    e.printStackTrace();
                    a = ListenableWorker.a.a();
                    cr3.e(a, "{\n        e.printStackTr… Result.failure()\n      }");
                    this.this$0.setRunning(false);
                    aVar = PhotoMediaStoreScanWorker.g;
                }
                aVar.b(false);
                PhotoScanManager.a.g();
                return a;
            } catch (Throwable th) {
                this.this$0.setRunning(false);
                PhotoMediaStoreScanWorker.g.b(false);
                PhotoScanManager.a.g();
                throw th;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super ListenableWorker.a> continuation) {
        return ((PhotoMediaStoreScanWorker$doWork$2) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
