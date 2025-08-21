package com.snaptube.premium.user.viewmodel;

import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.dataadapter.model.Account;
import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.cz4;
import o.dd8;
import o.dr3;
import o.fh4;
import o.ih3;
import o.jv2;
import o.nc0;
import o.nn1;
import o.t69;
import o.xd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.user.viewmodel.YtbUserAccountViewModel$fetchUserYoutubeAccount$1", f = "YtbUserAccountViewModel.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class YtbUserAccountViewModel$fetchUserYoutubeAccount$1 extends SuspendLambda implements jv2 {
    int label;
    final /* synthetic */ YtbUserAccountViewModel this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.snaptube.premium.user.viewmodel.YtbUserAccountViewModel$fetchUserYoutubeAccount$1$1", f = "YtbUserAccountViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.snaptube.premium.user.viewmodel.YtbUserAccountViewModel$fetchUserYoutubeAccount$1$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements jv2 {
        final /* synthetic */ Account $account;
        int label;
        final /* synthetic */ YtbUserAccountViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Account account, YtbUserAccountViewModel ytbUserAccountViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$account = account;
            this.this$0 = ytbUserAccountViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$account, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            ih3 ih3Var;
            String url;
            cz4 cz4Var;
            dr3.f();
            if (this.label == 0) {
                c.b(obj);
                if (this.$account != null) {
                    ih3Var = this.this$0.b;
                    t69.a c = new t69.a().d(this.$account.getUsername()).c(this.$account.getNickname());
                    if (this.$account.getAvatar() == null) {
                        url = null;
                    } else {
                        url = this.$account.getAvatar().getUrl();
                    }
                    ih3Var.a(c.b(url).a());
                    cz4Var = this.this$0.d;
                    cz4Var.p(nc0.a(true));
                    return dd8.a;
                }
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
    public YtbUserAccountViewModel$fetchUserYoutubeAccount$1(YtbUserAccountViewModel ytbUserAccountViewModel, Continuation<? super YtbUserAccountViewModel$fetchUserYoutubeAccount$1> continuation) {
        super(2, continuation);
        this.this$0 = ytbUserAccountViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new YtbUserAccountViewModel$fetchUserYoutubeAccount$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        String str;
        IYouTubeDataAdapter iYouTubeDataAdapter;
        Object f = dr3.f();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                c.b(obj);
                iYouTubeDataAdapter = this.this$0.c;
                fh4 c = nn1.c();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(iYouTubeDataAdapter.getUserAccount().getData(), this.this$0, null);
                this.label = 1;
                if (xd0.g(c, anonymousClass1, this) == f) {
                    return f;
                }
            }
        } catch (Exception e) {
            str = this.this$0.a;
            ProductionEnv.errorLog(str, e);
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((YtbUserAccountViewModel$fetchUserYoutubeAccount$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
