package com.snaptube.premium.home;

import android.webkit.URLUtil;
import androidx.fragment.app.FragmentManager;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.home.social.SocialPasteDownloadFragment;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.fh4;
import o.gh7;
import o.jv2;
import o.kd8;
import o.nn1;
import o.xd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.home.SearchHomeFragment$showPasteDownloadFragment$1", f = "SearchHomeFragment.kt", i = {}, l = {374}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class SearchHomeFragment$showPasteDownloadFragment$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ gh7 $socialListItem;
    int label;
    final /* synthetic */ SearchHomeFragment this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.snaptube.premium.home.SearchHomeFragment$showPasteDownloadFragment$1$1", f = "SearchHomeFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.snaptube.premium.home.SearchHomeFragment$showPasteDownloadFragment$1$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements jv2 {
        final /* synthetic */ gh7 $socialListItem;
        final /* synthetic */ String $url;
        int label;
        final /* synthetic */ SearchHomeFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SearchHomeFragment searchHomeFragment, gh7 gh7Var, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = searchHomeFragment;
            this.$socialListItem = gh7Var;
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$socialListItem, this.$url, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            dr3.f();
            if (this.label == 0) {
                c.b(obj);
                SocialPasteDownloadFragment.a aVar = SocialPasteDownloadFragment.y;
                FragmentManager childFragmentManager = this.this$0.getChildFragmentManager();
                cr3.e(childFragmentManager, "childFragmentManager");
                aVar.a(childFragmentManager, this.$socialListItem.b(), this.$url);
                return dd8.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        @Override // o.jv2
        @Nullable
        public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
            return ((AnonymousClass1) create(c61Var, continuation)).invokeSuspend(dd8.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchHomeFragment$showPasteDownloadFragment$1(SearchHomeFragment searchHomeFragment, gh7 gh7Var, Continuation<? super SearchHomeFragment$showPasteDownloadFragment$1> continuation) {
        super(2, continuation);
        this.this$0 = searchHomeFragment;
        this.$socialListItem = gh7Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new SearchHomeFragment$showPasteDownloadFragment$1(this.this$0, this.$socialListItem, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        kd8 kd8Var;
        String str;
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
            kd8Var = this.this$0.j;
            if (kd8Var == null || (str = kd8Var.c()) == null || !URLUtil.isNetworkUrl(str) || cr3.a(str, Config.L0())) {
                str = null;
            }
            fh4 c = nn1.c();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$socialListItem, str, null);
            this.label = 1;
            if (xd0.g(c, anonymousClass1, this) == f) {
                return f;
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((SearchHomeFragment$showPasteDownloadFragment$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
