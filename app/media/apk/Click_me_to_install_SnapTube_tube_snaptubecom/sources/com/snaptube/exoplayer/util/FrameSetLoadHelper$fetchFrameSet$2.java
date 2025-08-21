package com.snaptube.exoplayer.util;

import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.dataadapter.model.AdapterResult;
import com.snaptube.dataadapter.model.FrameSet;
import com.snaptube.util.ProductionEnv;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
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
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0005\u001a(\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u0001 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00040\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lo/c61;", "", "Lcom/snaptube/dataadapter/model/FrameSet;", "kotlin.jvm.PlatformType", "", "<anonymous>", "(Lo/c61;)Ljava/util/List;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.exoplayer.util.FrameSetLoadHelper$fetchFrameSet$2", f = "FrameSetLoadHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class FrameSetLoadHelper$fetchFrameSet$2 extends SuspendLambda implements jv2 {
    final /* synthetic */ String $videoId;
    final /* synthetic */ String $videoUrl;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ FrameSetLoadHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameSetLoadHelper$fetchFrameSet$2(FrameSetLoadHelper frameSetLoadHelper, String str, String str2, Continuation<? super FrameSetLoadHelper$fetchFrameSet$2> continuation) {
        super(2, continuation);
        this.this$0 = frameSetLoadHelper;
        this.$videoUrl = str;
        this.$videoId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        FrameSetLoadHelper$fetchFrameSet$2 frameSetLoadHelper$fetchFrameSet$2 = new FrameSetLoadHelper$fetchFrameSet$2(this.this$0, this.$videoUrl, this.$videoId, continuation);
        frameSetLoadHelper$fetchFrameSet$2.L$0 = obj;
        return frameSetLoadHelper$fetchFrameSet$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object m508constructorimpl;
        IYouTubeDataAdapter iYouTubeDataAdapter;
        List<FrameSet> list;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            c61 c61Var = (c61) this.L$0;
            FrameSetLoadHelper frameSetLoadHelper = this.this$0;
            String str = this.$videoUrl;
            try {
                Result.a aVar = Result.Companion;
                iYouTubeDataAdapter = frameSetLoadHelper.b;
                AdapterResult<List<FrameSet>> framesV2 = iYouTubeDataAdapter.getFramesV2(str);
                if (framesV2 != null) {
                    list = framesV2.getData();
                } else {
                    list = null;
                }
                m508constructorimpl = Result.m508constructorimpl(list);
            } catch (Throwable th) {
                Result.a aVar2 = Result.Companion;
                m508constructorimpl = Result.m508constructorimpl(c.a(th));
            }
            Throwable m511exceptionOrNullimpl = Result.m511exceptionOrNullimpl(m508constructorimpl);
            if (m511exceptionOrNullimpl != null) {
                ProductionEnv.printStacktrace(m511exceptionOrNullimpl);
            }
            String str2 = this.$videoId;
            if (Result.m514isSuccessimpl(m508constructorimpl)) {
                List list2 = (List) m508constructorimpl;
                ProductionEnv.d("FrameSetLoadHelper", str2 + " frame set load success from getFramesV2");
            }
            if (Result.m513isFailureimpl(m508constructorimpl)) {
                return null;
            }
            return m508constructorimpl;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super List<FrameSet>> continuation) {
        return ((FrameSetLoadHelper$fetchFrameSet$2) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
