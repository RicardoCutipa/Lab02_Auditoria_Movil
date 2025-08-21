package com.snaptube.premium.files.view;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.snaptube.premium.files.view.DownloadThumbView", f = "DownloadThumbView.kt", i = {}, l = {PsExtractor.PRIVATE_STREAM_1}, m = "loadUrl", n = {}, s = {})
/* loaded from: classes4.dex */
public final class DownloadThumbView$loadUrl$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DownloadThumbView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadThumbView$loadUrl$1(DownloadThumbView downloadThumbView, Continuation<? super DownloadThumbView$loadUrl$1> continuation) {
        super(continuation);
        this.this$0 = downloadThumbView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.j0(null, null, null, 0, this);
    }
}
