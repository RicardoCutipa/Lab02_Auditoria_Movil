package com.snaptube.premium.preview.audio.viewmodel;

import com.snaptube.media.model.IMediaFile;
import com.snaptube.premium.app.PhoenixApplication;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.gn6;
import o.jv2;
import o.lc3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rx.c;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lcom/snaptube/media/model/IMediaFile;", "<anonymous>", "(Lo/c61;)Lcom/snaptube/media/model/IMediaFile;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.preview.audio.viewmodel.AudioPreviewViewModel$getMetaFromPlayId$2", f = "AudioPreviewViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class AudioPreviewViewModel$getMetaFromPlayId$2 extends SuspendLambda implements jv2 {
    final /* synthetic */ String $id;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioPreviewViewModel$getMetaFromPlayId$2(String str, Continuation<? super AudioPreviewViewModel$getMetaFromPlayId$2> continuation) {
        super(2, continuation);
        this.$id = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AudioPreviewViewModel$getMetaFromPlayId$2(this.$id, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        c cVar;
        IMediaFile iMediaFile;
        dr3.f();
        if (this.label == 0) {
            kotlin.c.b(obj);
            lc3 C = PhoenixApplication.B().C();
            if (C != null) {
                cVar = C.a(this.$id);
            } else {
                cVar = null;
            }
            String str = (String) gn6.e(cVar);
            if (str == null || (iMediaFile = (IMediaFile) gn6.e(C.q(str))) == null) {
                return null;
            }
            return iMediaFile;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super IMediaFile> continuation) {
        return ((AudioPreviewViewModel$getMetaFromPlayId$2) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
