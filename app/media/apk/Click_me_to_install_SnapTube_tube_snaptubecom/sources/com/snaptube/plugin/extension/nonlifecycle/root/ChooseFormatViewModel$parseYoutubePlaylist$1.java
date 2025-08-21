package com.snaptube.plugin.extension.nonlifecycle.root;

import android.content.Context;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.ChooseFormatAdRewardViewModel;
import com.snaptube.premium.NavigationManager;
import com.snaptube.search.SearchResult;
import com.wandoujia.base.config.GlobalConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineDispatcher;
import o.c61;
import o.dd8;
import o.dr3;
import o.fh4;
import o.jv2;
import o.nn1;
import o.o54;
import o.xd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatViewModel$parseYoutubePlaylist$1", f = "ChooseFormatViewModel.kt", i = {}, l = {293, 307}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class ChooseFormatViewModel$parseYoutubePlaylist$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ ChooseFormatViewModel this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatViewModel$parseYoutubePlaylist$1$2", f = "ChooseFormatViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatViewModel$parseYoutubePlaylist$1$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements jv2 {
        int label;
        final /* synthetic */ ChooseFormatViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ChooseFormatViewModel chooseFormatViewModel, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = chooseFormatViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            dr3.f();
            if (this.label == 0) {
                c.b(obj);
                this.this$0.B().p(o54.a.a(null));
                return dd8.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        @Override // o.jv2
        @Nullable
        public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
            return ((AnonymousClass2) create(c61Var, continuation)).invokeSuspend(dd8.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseFormatViewModel$parseYoutubePlaylist$1(String str, ChooseFormatViewModel chooseFormatViewModel, Continuation<? super ChooseFormatViewModel$parseYoutubePlaylist$1> continuation) {
        super(2, continuation);
        this.$url = str;
        this.this$0 = chooseFormatViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ChooseFormatViewModel$parseYoutubePlaylist$1(this.$url, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        List<SearchResult.Entity> entities;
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
            c.b(obj);
        } else {
            c.b(obj);
            CoroutineDispatcher b = nn1.b();
            ChooseFormatViewModel$parseYoutubePlaylist$1$searchResult$1 chooseFormatViewModel$parseYoutubePlaylist$1$searchResult$1 = new ChooseFormatViewModel$parseYoutubePlaylist$1$searchResult$1(this.this$0, this.$url, null);
            this.label = 1;
            obj = xd0.g(b, chooseFormatViewModel$parseYoutubePlaylist$1$searchResult$1, this);
            if (obj == f) {
                return f;
            }
        }
        SearchResult searchResult = (SearchResult) obj;
        if (searchResult != null && (entities = searchResult.getEntities()) != null && !entities.isEmpty()) {
            String str = this.$url;
            if (str != null) {
                ChooseFormatViewModel chooseFormatViewModel = this.this$0;
                ChooseFormatAdRewardViewModel.j.d();
                Context context = chooseFormatViewModel.y().getContext();
                if (context == null) {
                    context = GlobalConfig.getAppContext();
                }
                NavigationManager.M(context, str, "clip_internal_playlist", null);
                chooseFormatViewModel.v();
            }
        } else {
            fh4 c = nn1.c();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, null);
            this.label = 2;
            if (xd0.g(c, anonymousClass2, this) == f) {
                return f;
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((ChooseFormatViewModel$parseYoutubePlaylist$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
