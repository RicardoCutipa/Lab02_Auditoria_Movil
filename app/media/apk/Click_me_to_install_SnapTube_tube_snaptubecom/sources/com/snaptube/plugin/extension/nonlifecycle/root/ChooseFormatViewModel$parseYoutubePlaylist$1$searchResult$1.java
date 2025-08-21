package com.snaptube.plugin.extension.nonlifecycle.root;

import com.snaptube.premium.activity.a;
import com.snaptube.search.SearchResult;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.fb1;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lcom/snaptube/search/SearchResult;", "<anonymous>", "(Lo/c61;)Lcom/snaptube/search/SearchResult;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatViewModel$parseYoutubePlaylist$1$searchResult$1", f = "ChooseFormatViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class ChooseFormatViewModel$parseYoutubePlaylist$1$searchResult$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ ChooseFormatViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseFormatViewModel$parseYoutubePlaylist$1$searchResult$1(ChooseFormatViewModel chooseFormatViewModel, String str, Continuation<? super ChooseFormatViewModel$parseYoutubePlaylist$1$searchResult$1> continuation) {
        super(2, continuation);
        this.this$0 = chooseFormatViewModel;
        this.$url = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ChooseFormatViewModel$parseYoutubePlaylist$1$searchResult$1(this.this$0, this.$url, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            try {
                return ((a) fb1.a(this.this$0.y().getActivity())).w().listPlaylist(this.$url, null);
            } catch (Exception unused) {
                return null;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super SearchResult> continuation) {
        return ((ChooseFormatViewModel$parseYoutubePlaylist$1$searchResult$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
