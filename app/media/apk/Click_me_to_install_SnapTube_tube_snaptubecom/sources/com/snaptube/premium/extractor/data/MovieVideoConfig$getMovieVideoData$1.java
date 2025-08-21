package com.snaptube.premium.extractor.data;

import com.snaptube.premium.extractor.data.MovieVideoConfig;
import kotlin.Metadata;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lcom/snaptube/premium/extractor/data/MovieVideoConfig$MovieVideoData;", "<anonymous>", "(Lo/c61;)Lcom/snaptube/premium/extractor/data/MovieVideoConfig$MovieVideoData;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.extractor.data.MovieVideoConfig$getMovieVideoData$1", f = "MovieVideoConfig.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class MovieVideoConfig$getMovieVideoData$1 extends SuspendLambda implements jv2 {
    int label;

    public MovieVideoConfig$getMovieVideoData$1(Continuation<? super MovieVideoConfig$getMovieVideoData$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MovieVideoConfig$getMovieVideoData$1(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        MovieVideoConfig.MovieVideoData c;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            c = MovieVideoConfig.a.c();
            return c;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super MovieVideoConfig.MovieVideoData> continuation) {
        return ((MovieVideoConfig$getMovieVideoData$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
