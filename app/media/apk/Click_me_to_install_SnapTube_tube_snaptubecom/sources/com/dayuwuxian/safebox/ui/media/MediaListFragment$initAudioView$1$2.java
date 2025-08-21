package com.dayuwuxian.safebox.ui.media;

import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.dd8;
import o.dr3;
import o.lv2;
import o.xv5;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "mediaFileId", "", RemoteConfigConstants$ResponseFieldKey.STATE, "Lo/xv5;", "<anonymous>", "(JI)Lo/xv5;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.dayuwuxian.safebox.ui.media.MediaListFragment$initAudioView$1$2", f = "MediaListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class MediaListFragment$initAudioView$1$2 extends SuspendLambda implements lv2 {
    /* synthetic */ int I$0;
    /* synthetic */ long J$0;
    int label;

    public MediaListFragment$initAudioView$1$2(Continuation<? super MediaListFragment$initAudioView$1$2> continuation) {
        super(3, continuation);
    }

    @Nullable
    public final Object invoke(long j, int i, @Nullable Continuation<? super xv5> continuation) {
        MediaListFragment$initAudioView$1$2 mediaListFragment$initAudioView$1$2 = new MediaListFragment$initAudioView$1$2(continuation);
        mediaListFragment$initAudioView$1$2.J$0 = j;
        mediaListFragment$initAudioView$1$2.I$0 = i;
        return mediaListFragment$initAudioView$1$2.invokeSuspend(dd8.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            return new xv5(this.J$0, this.I$0);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.lv2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke(((Number) obj).longValue(), ((Number) obj2).intValue(), (Continuation) obj3);
    }
}
