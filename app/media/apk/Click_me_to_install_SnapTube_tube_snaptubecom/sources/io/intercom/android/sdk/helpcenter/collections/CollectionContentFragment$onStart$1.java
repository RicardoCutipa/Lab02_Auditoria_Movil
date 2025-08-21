package io.intercom.android.sdk.helpcenter.collections;

import io.intercom.android.sdk.databinding.IntercomFragmentHelpCenterBinding;
import io.intercom.android.sdk.helpcenter.collections.CollectionViewState;
import io.intercom.android.sdk.helpcenter.component.HelpCenterUiComponentsKt;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.cr3;
import o.dd8;
import o.dn7;
import o.dr3;
import o.jo2;
import o.jv2;
import o.tu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Token;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "io.intercom.android.sdk.helpcenter.collections.CollectionContentFragment$onStart$1", f = "CollectionContentFragment.kt", i = {}, l = {Token.XML}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CollectionContentFragment$onStart$1 extends SuspendLambda implements jv2 {
    int label;
    final /* synthetic */ CollectionContentFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionContentFragment$onStart$1(CollectionContentFragment collectionContentFragment, Continuation<? super CollectionContentFragment$onStart$1> continuation) {
        super(2, continuation);
        this.this$0 = collectionContentFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new CollectionContentFragment$onStart$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        HelpCenterViewModel viewModel;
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
            viewModel = this.this$0.getViewModel();
            dn7 state = viewModel.getState();
            final CollectionContentFragment collectionContentFragment = this.this$0;
            jo2 jo2Var = new jo2() { // from class: io.intercom.android.sdk.helpcenter.collections.CollectionContentFragment$onStart$1$invokeSuspend$$inlined$collect$1
                @Override // o.jo2
                @Nullable
                public Object emit(CollectionViewState collectionViewState, @NotNull Continuation<? super dd8> continuation) {
                    boolean a;
                    IntercomFragmentHelpCenterBinding binding;
                    IntercomFragmentHelpCenterBinding binding2;
                    CollectionViewState collectionViewState2 = collectionViewState;
                    if (cr3.a(collectionViewState2, CollectionViewState.Initial.INSTANCE)) {
                        a = true;
                    } else {
                        a = cr3.a(collectionViewState2, CollectionViewState.Loading.INSTANCE);
                    }
                    if (a) {
                        binding2 = CollectionContentFragment.this.getBinding();
                        HelpCenterUiComponentsKt.showLoading(binding2);
                    } else if (collectionViewState2 instanceof CollectionViewState.Content) {
                        CollectionContentFragment.this.renderContent((CollectionViewState.Content) collectionViewState2);
                    } else if (collectionViewState2 instanceof CollectionViewState.Error) {
                        binding = CollectionContentFragment.this.getBinding();
                        final CollectionContentFragment collectionContentFragment2 = CollectionContentFragment.this;
                        HelpCenterUiComponentsKt.showError(binding, (CollectionViewState.Error) collectionViewState2, new tu2() { // from class: io.intercom.android.sdk.helpcenter.collections.CollectionContentFragment$onStart$1$1$1
                            {
                                super(0);
                            }

                            @Override // o.tu2
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m483invoke();
                                return dd8.a;
                            }

                            /* renamed from: invoke  reason: collision with other method in class */
                            public final void m483invoke() {
                                String collectionId;
                                CollectionContentFragment collectionContentFragment3 = CollectionContentFragment.this;
                                collectionId = collectionContentFragment3.getCollectionId();
                                cr3.e(collectionId, "collectionId");
                                collectionContentFragment3.requestArticlesListData(collectionId);
                            }
                        });
                    }
                    return dd8.a;
                }
            };
            this.label = 1;
            if (state.collect(jo2Var, this) == f) {
                return f;
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((CollectionContentFragment$onStart$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
