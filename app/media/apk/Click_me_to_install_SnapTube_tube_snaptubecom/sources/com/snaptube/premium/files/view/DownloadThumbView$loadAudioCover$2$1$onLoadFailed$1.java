package com.snaptube.premium.files.view;

import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.cr3;
import o.d88;
import o.dd8;
import o.dr3;
import o.hi6;
import o.jv2;
import o.ti6;
import o.y91;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.files.view.DownloadThumbView$loadAudioCover$2$1$onLoadFailed$1", f = "DownloadThumbView.kt", i = {}, l = {169}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class DownloadThumbView$loadAudioCover$2$1$onLoadFailed$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ String $cover;
    final /* synthetic */ String $fallbackCover;
    int label;
    final /* synthetic */ DownloadThumbView this$0;

    /* loaded from: classes4.dex */
    public static final class a extends y91 {
        public final /* synthetic */ String d;
        public final /* synthetic */ String e;
        public final /* synthetic */ DownloadThumbView f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, DownloadThumbView downloadThumbView, int i, int i2) {
            super(i, i2);
            this.d = str;
            this.e = str2;
            this.f = downloadThumbView;
        }

        @Override // o.ax7
        /* renamed from: a */
        public void i(Drawable drawable, d88 d88Var) {
            cr3.f(drawable, "resource");
            DownloadThumbView.h0(this.d, this.e, this.f, drawable);
        }

        @Override // o.ax7
        public void p(Drawable drawable) {
        }

        @Override // o.y91, o.ax7
        public void s(Drawable drawable) {
            DownloadThumbView.g0(this.d, this.e, this.f, drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadThumbView$loadAudioCover$2$1$onLoadFailed$1(DownloadThumbView downloadThumbView, String str, String str2, Continuation<? super DownloadThumbView$loadAudioCover$2$1$onLoadFailed$1> continuation) {
        super(2, continuation);
        this.this$0 = downloadThumbView;
        this.$fallbackCover = str;
        this.$cover = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new DownloadThumbView$loadAudioCover$2$1$onLoadFailed$1(this.this$0, this.$fallbackCover, this.$cover, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Drawable defaultMusicDrawable;
        int coverSize;
        int coverSize2;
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
            DownloadThumbView downloadThumbView = this.this$0;
            ti6 w = com.bumptech.glide.a.w(downloadThumbView.getIvMusicCover());
            cr3.e(w, "with(ivMusicCover)");
            String str = this.$fallbackCover;
            defaultMusicDrawable = this.this$0.getDefaultMusicDrawable();
            this.label = 1;
            obj = downloadThumbView.j0(w, str, defaultMusicDrawable, 1, this);
            if (obj == f) {
                return f;
            }
        }
        coverSize = this.this$0.getCoverSize();
        coverSize2 = this.this$0.getCoverSize();
        ((hi6) obj).E0(new a(this.$cover, this.$fallbackCover, this.this$0, coverSize, coverSize2));
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((DownloadThumbView$loadAudioCover$2$1$onLoadFailed$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
