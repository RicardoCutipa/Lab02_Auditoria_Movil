package com.snaptube.premium.localplay;

import android.os.Bundle;
import android.support.v4.media.session.MediaSessionCompat;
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
import o.pm4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.localplay.LocalPlayerController$handlePlayRequestInner$1", f = "LocalPlayerController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class LocalPlayerController$handlePlayRequestInner$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ String $source;
    int label;
    final /* synthetic */ LocalPlayerController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalPlayerController$handlePlayRequestInner$1(LocalPlayerController localPlayerController, String str, Continuation<? super LocalPlayerController$handlePlayRequestInner$1> continuation) {
        super(2, continuation);
        this.this$0 = localPlayerController;
        this.$source = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new LocalPlayerController$handlePlayRequestInner$1(this.this$0, this.$source, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        MediaSessionCompat mediaSessionCompat;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            mediaSessionCompat = this.this$0.d;
            if (mediaSessionCompat == null) {
                cr3.w("mSession");
                mediaSessionCompat = null;
            }
            mediaSessionCompat.sendSessionEvent("could_not_find_any_playable_file", new Bundle());
            pm4.e(this.$source, false, null);
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((LocalPlayerController$handlePlayRequestInner$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
