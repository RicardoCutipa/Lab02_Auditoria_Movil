package com.snaptube.premium.preview.audio.viewmodel;

import com.snaptube.premium.lyric.logic.MediaInfoProvider;
import com.snaptube.premium.lyric.model.LyricsInfo;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.dd8;
import o.dr3;
import o.jo2;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo/jo2;", "Lcom/snaptube/premium/lyric/model/LyricsInfo;", "Lo/dd8;", "<anonymous>", "(Lo/jo2;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.preview.audio.viewmodel.AudioPreviewViewModel$loadLyrics$1", f = "AudioPreviewViewModel.kt", i = {0}, l = {29, 30}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
/* loaded from: classes4.dex */
public final class AudioPreviewViewModel$loadLyrics$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ String $fileName;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioPreviewViewModel$loadLyrics$1(String str, Continuation<? super AudioPreviewViewModel$loadLyrics$1> continuation) {
        super(2, continuation);
        this.$fileName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        AudioPreviewViewModel$loadLyrics$1 audioPreviewViewModel$loadLyrics$1 = new AudioPreviewViewModel$loadLyrics$1(this.$fileName, continuation);
        audioPreviewViewModel$loadLyrics$1.L$0 = obj;
        return audioPreviewViewModel$loadLyrics$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        jo2 jo2Var;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    c.b(obj);
                    return dd8.a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jo2Var = (jo2) this.L$0;
            c.b(obj);
        } else {
            c.b(obj);
            jo2Var = (jo2) this.L$0;
            MediaInfoProvider a = MediaInfoProvider.c.a();
            String str = this.$fileName;
            this.L$0 = jo2Var;
            this.label = 1;
            obj = a.b(str, this);
            if (obj == f) {
                return f;
            }
        }
        this.L$0 = null;
        this.label = 2;
        if (jo2Var.emit((LyricsInfo) obj, this) == f) {
            return f;
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull jo2 jo2Var, @Nullable Continuation<? super dd8> continuation) {
        return ((AudioPreviewViewModel$loadLyrics$1) create(jo2Var, continuation)).invokeSuspend(dd8.a);
    }
}
