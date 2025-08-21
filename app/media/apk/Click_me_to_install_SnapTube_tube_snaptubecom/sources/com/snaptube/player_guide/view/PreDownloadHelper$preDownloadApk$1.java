package com.snaptube.player_guide.view;

import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.ha7;
import o.jv2;
import o.m03;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.player_guide.view.PreDownloadHelper$preDownloadApk$1", f = "PreDownloadHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class PreDownloadHelper$preDownloadApk$1 extends SuspendLambda implements jv2 {
    int label;

    public PreDownloadHelper$preDownloadApk$1(Continuation<? super PreDownloadHelper$preDownloadApk$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PreDownloadHelper$preDownloadApk$1(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            ArrayList d = ha7.c().d();
            if (d != null) {
                Iterator it2 = d.iterator();
                while (it2.hasNext()) {
                    PlayerGuideAdPos playerGuideAdPos = (PlayerGuideAdPos) it2.next();
                    if (m03.b0().v(playerGuideAdPos) && PreDownloadHelper.a(playerGuideAdPos) == null) {
                        ProductionEnv.d("PreDownloadHelper", "执行 " + playerGuideAdPos + " 静默下载");
                        m03.b0().d(playerGuideAdPos);
                    }
                }
            }
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((PreDownloadHelper$preDownloadApk$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
