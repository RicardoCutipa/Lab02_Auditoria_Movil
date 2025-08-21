package com.snaptube.premium.files.view;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import o.vv7;
import o.yi1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.files.view.DownloadThumbView$loadAudioCover$1", f = "DownloadThumbView.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class DownloadThumbView$loadAudioCover$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ String $cover;
    final /* synthetic */ String $fallbackCover;
    int label;
    final /* synthetic */ DownloadThumbView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadThumbView$loadAudioCover$1(String str, String str2, DownloadThumbView downloadThumbView, Continuation<? super DownloadThumbView$loadAudioCover$1> continuation) {
        super(2, continuation);
        this.$cover = str;
        this.$fallbackCover = str2;
        this.this$0 = downloadThumbView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new DownloadThumbView$loadAudioCover$1(this.$cover, this.$fallbackCover, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        boolean z;
        Drawable defaultMusicDrawable;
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
            this.label = 1;
            if (yi1.a(100L, this) == f) {
                return f;
            }
        }
        String str = this.$cover;
        if (str == null) {
            str = this.$fallbackCover;
        }
        if (TextUtils.equals(str, this.this$0.getCoverTag())) {
            z = this.this$0.p;
            if (!z && this.this$0.isAttachedToWindow() && vv7.U(this.this$0.getIvMusicCover().getContext())) {
                this.this$0.setMusicCoverVisible(false);
                ImageView ivCover = this.this$0.getIvCover();
                defaultMusicDrawable = this.this$0.getDefaultMusicDrawable();
                ivCover.setImageDrawable(defaultMusicDrawable);
                return dd8.a;
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((DownloadThumbView$loadAudioCover$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
