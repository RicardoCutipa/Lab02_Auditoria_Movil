package com.dayuwuxian.clean.viewmodel;

import android.content.Context;
import com.dayuwuxian.clean.photo.scan.PhotoScanManager;
import com.wandoujia.base.config.GlobalConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.io2;
import o.jv2;
import o.mo2;
import o.no5;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo/c61;", "it", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$tryScan$1", f = "PhotoHomeViewModel.kt", i = {}, l = {117}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PhotoHomeViewModel$tryScan$1 extends SuspendLambda implements jv2 {
    int label;
    final /* synthetic */ PhotoHomeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoHomeViewModel$tryScan$1(PhotoHomeViewModel photoHomeViewModel, Continuation<? super PhotoHomeViewModel$tryScan$1> continuation) {
        super(2, continuation);
        this.this$0 = photoHomeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PhotoHomeViewModel$tryScan$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        io2 io2Var;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            c.b(obj);
            io2Var = this.this$0.h;
            this.label = 1;
            obj = mo2.x(io2Var, this);
            if (obj == f) {
                return f;
            }
        }
        List list = (List) obj;
        if (no5.c() && (list == null || list.isEmpty())) {
            PhotoScanManager photoScanManager = PhotoScanManager.a;
            Context appContext = GlobalConfig.getAppContext();
            cr3.e(appContext, "getAppContext()");
            photoScanManager.b(appContext);
            Context appContext2 = GlobalConfig.getAppContext();
            cr3.e(appContext2, "getAppContext()");
            photoScanManager.c(appContext2);
        } else {
            PhotoScanManager photoScanManager2 = PhotoScanManager.a;
            Context appContext3 = GlobalConfig.getAppContext();
            cr3.e(appContext3, "getAppContext()");
            photoScanManager2.a(appContext3, "normal");
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((PhotoHomeViewModel$tryScan$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
