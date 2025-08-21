package com.dayuwuxian.clean.photo.scan;

import androidx.work.ListenableWorker;
import com.dayuwuxian.clean.photo.scan.ScreenShotsScanWorker;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Landroidx/work/ListenableWorker$a;", "<anonymous>", "(Lo/c61;)Landroidx/work/ListenableWorker$a;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.dayuwuxian.clean.photo.scan.ScreenShotsScanWorker$doWork$2", f = "ScreenShotsScanWorker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ScreenShotsScanWorker$doWork$2 extends SuspendLambda implements jv2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ScreenShotsScanWorker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenShotsScanWorker$doWork$2(ScreenShotsScanWorker screenShotsScanWorker, Continuation<? super ScreenShotsScanWorker$doWork$2> continuation) {
        super(2, continuation);
        this.this$0 = screenShotsScanWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        ScreenShotsScanWorker$doWork$2 screenShotsScanWorker$doWork$2 = new ScreenShotsScanWorker$doWork$2(this.this$0, continuation);
        screenShotsScanWorker$doWork$2.L$0 = obj;
        return screenShotsScanWorker$doWork$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ListenableWorker.a a;
        ScreenShotsScanWorker.a aVar;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            c61 c61Var = (c61) this.L$0;
            if (this.this$0.isRunning()) {
                return ListenableWorker.a.a();
            }
            try {
                try {
                    this.this$0.setRunning(true);
                    aVar = ScreenShotsScanWorker.f;
                    aVar.a(true);
                    a = this.this$0.j(c61Var);
                    this.this$0.setRunning(false);
                } catch (Exception e) {
                    e.printStackTrace();
                    a = ListenableWorker.a.a();
                    cr3.e(a, "{\n                e.prin…t.failure()\n            }");
                    this.this$0.setRunning(false);
                    aVar = ScreenShotsScanWorker.f;
                }
                aVar.a(false);
                return a;
            } catch (Throwable th) {
                this.this$0.setRunning(false);
                ScreenShotsScanWorker.f.a(false);
                throw th;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super ListenableWorker.a> continuation) {
        return ((ScreenShotsScanWorker$doWork$2) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
