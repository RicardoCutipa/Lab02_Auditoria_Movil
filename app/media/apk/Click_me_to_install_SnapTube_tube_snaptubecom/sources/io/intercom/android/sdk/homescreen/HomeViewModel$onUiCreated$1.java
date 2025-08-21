package io.intercom.android.sdk.homescreen;

import io.intercom.android.sdk.actions.Actions;
import io.intercom.android.sdk.api.MessengerApi;
import io.intercom.android.sdk.helpcenter.utils.networking.NetworkResponse;
import io.intercom.android.sdk.homescreen.HomeViewState;
import io.intercom.android.sdk.models.HomeCardsResponse;
import io.intercom.android.sdk.store.Store;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.hz4;
import o.jv2;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "io.intercom.android.sdk.homescreen.HomeViewModel$onUiCreated$1", f = "HomeViewModel.kt", i = {0}, l = {60}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class HomeViewModel$onUiCreated$1 extends SuspendLambda implements jv2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HomeViewModel this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "io.intercom.android.sdk.homescreen.HomeViewModel$onUiCreated$1$1", f = "HomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: io.intercom.android.sdk.homescreen.HomeViewModel$onUiCreated$1$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements jv2 {
        final /* synthetic */ HomeCardsResponse $builtHomeCardsResponse;
        int label;
        final /* synthetic */ HomeViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(HomeViewModel homeViewModel, HomeCardsResponse homeCardsResponse, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = homeViewModel;
            this.$builtHomeCardsResponse = homeCardsResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$builtHomeCardsResponse, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Store store;
            Store store2;
            dr3.f();
            if (this.label == 0) {
                c.b(obj);
                store = this.this$0.store;
                store.dispatch(Actions.baseResponseReceived(this.$builtHomeCardsResponse));
                store2 = this.this$0.store;
                store2.dispatch(Actions.fetchHomeCardsSuccess(this.$builtHomeCardsResponse));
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
    public HomeViewModel$onUiCreated$1(HomeViewModel homeViewModel, Continuation<? super HomeViewModel$onUiCreated$1> continuation) {
        super(2, continuation);
        this.this$0 = homeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        HomeViewModel$onUiCreated$1 homeViewModel$onUiCreated$1 = new HomeViewModel$onUiCreated$1(this.this$0, continuation);
        homeViewModel$onUiCreated$1.L$0 = obj;
        return homeViewModel$onUiCreated$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        hz4 hz4Var;
        MessengerApi messengerApi;
        c61 c61Var;
        hz4 hz4Var2;
        Object obj2;
        List computeUiState;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                c.b(obj);
                c61Var = (c61) this.L$0;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            c.b(obj);
            c61 c61Var2 = (c61) this.L$0;
            hz4Var = this.this$0._viewState;
            hz4Var.setValue(HomeViewState.Loading.INSTANCE);
            messengerApi = this.this$0.messengerApi;
            this.L$0 = c61Var2;
            this.label = 1;
            Object homeCardsSuspend$default = MessengerApi.DefaultImpls.getHomeCardsSuspend$default(messengerApi, null, this, 1, null);
            if (homeCardsSuspend$default == f) {
                return f;
            }
            c61Var = c61Var2;
            obj = homeCardsSuspend$default;
        }
        NetworkResponse networkResponse = (NetworkResponse) obj;
        hz4Var2 = this.this$0._viewState;
        if (networkResponse instanceof NetworkResponse.ApiError) {
            obj2 = HomeViewState.Error.INSTANCE;
        } else if (networkResponse instanceof NetworkResponse.NetworkError) {
            obj2 = HomeViewState.Error.INSTANCE;
        } else if (networkResponse instanceof NetworkResponse.Success) {
            HomeCardsResponse build = ((HomeCardsResponse.Builder) ((NetworkResponse.Success) networkResponse).getBody()).build();
            zd0.d(c61Var, null, null, new AnonymousClass1(this.this$0, build, null), 3, null);
            HomeViewModel homeViewModel = this.this$0;
            cr3.e(build, "builtHomeCardsResponse");
            computeUiState = homeViewModel.computeUiState(build);
            obj2 = new HomeViewState.Content(computeUiState);
        } else if (networkResponse instanceof NetworkResponse.UnknownError) {
            obj2 = HomeViewState.Error.INSTANCE;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        hz4Var2.setValue(obj2);
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((HomeViewModel$onUiCreated$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
