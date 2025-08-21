package io.intercom.android.sdk.helpcenter.collections;

import io.intercom.android.sdk.helpcenter.api.HelpCenterApi;
import io.intercom.android.sdk.helpcenter.articles.ArticleViewState;
import io.intercom.android.sdk.helpcenter.collections.CollectionListRow;
import io.intercom.android.sdk.helpcenter.collections.CollectionViewState;
import io.intercom.android.sdk.helpcenter.collections.HelpCenterEffects;
import io.intercom.android.sdk.helpcenter.utils.networking.NetworkResponse;
import io.intercom.android.sdk.metrics.MetricTracker;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.c;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.gz4;
import o.hz4;
import o.jv2;
import o.nc0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Token;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "io.intercom.android.sdk.helpcenter.collections.HelpCenterViewModel$fetchCollections$1", f = "HelpCenterViewModel.kt", i = {}, l = {106, 136, Token.COLONCOLON}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class HelpCenterViewModel$fetchCollections$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ Set<String> $collectionIds;
    Object L$0;
    int label;
    final /* synthetic */ HelpCenterViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HelpCenterViewModel$fetchCollections$1(HelpCenterViewModel helpCenterViewModel, Set<String> set, Continuation<? super HelpCenterViewModel$fetchCollections$1> continuation) {
        super(2, continuation);
        this.this$0 = helpCenterViewModel;
        this.$collectionIds = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new HelpCenterViewModel$fetchCollections$1(this.this$0, this.$collectionIds, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        hz4 hz4Var;
        HelpCenterApi helpCenterApi;
        hz4 hz4Var2;
        boolean z;
        MetricTracker metricTracker;
        boolean z2;
        boolean isFromSearchBrowse;
        Object obj2;
        List transformToUiModel;
        boolean z3;
        boolean shouldAddSendMessageRow;
        ArticleViewState.TeamPresenceState searchBrowseTeamPresenceState;
        gz4 gz4Var;
        gz4 gz4Var2;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        hz4 hz4Var3 = (hz4) this.L$0;
                        c.b(obj);
                        return dd8.a;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                hz4 hz4Var4 = (hz4) this.L$0;
                c.b(obj);
                return dd8.a;
            }
            c.b(obj);
        } else {
            c.b(obj);
            if (!(this.this$0.getState().getValue() instanceof CollectionViewState.Content.CollectionListContent)) {
                hz4Var = this.this$0._state;
                hz4Var.setValue(CollectionViewState.Loading.INSTANCE);
                helpCenterApi = this.this$0.helpCenterApi;
                this.label = 1;
                obj = HelpCenterApi.DefaultImpls.fetchCollectionList$default(helpCenterApi, null, this, 1, null);
                if (obj == f) {
                    return f;
                }
            } else {
                return dd8.a;
            }
        }
        NetworkResponse networkResponse = (NetworkResponse) obj;
        hz4Var2 = this.this$0._state;
        if (networkResponse instanceof NetworkResponse.ApiError) {
            NetworkResponse.ApiError apiError = (NetworkResponse.ApiError) networkResponse;
            this.this$0.sendFailedCollectionListMetric(nc0.c(apiError.getCode()));
            obj2 = apiError.getCode() == 404 ? this.this$0.notFoundError : this.this$0.genericError;
        } else if (networkResponse instanceof NetworkResponse.UnknownError) {
            HelpCenterViewModel.sendFailedCollectionListMetric$default(this.this$0, null, 1, null);
            obj2 = this.this$0.genericError;
        } else if (networkResponse instanceof NetworkResponse.NetworkError) {
            HelpCenterViewModel.sendFailedCollectionListMetric$default(this.this$0, null, 1, null);
            obj2 = this.this$0.errorWithRetry;
        } else if (networkResponse instanceof NetworkResponse.Success) {
            List list = (List) ((NetworkResponse.Success) networkResponse).getBody();
            Set<String> set = this.$collectionIds;
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : list) {
                if (nc0.a(set.contains(((HelpCenterCollection) obj3).getId())).booleanValue()) {
                    arrayList.add(obj3);
                }
            }
            HelpCenterViewModel helpCenterViewModel = this.this$0;
            if (arrayList.size() < list.size() && (!arrayList.isEmpty())) {
                z = true;
            } else {
                z = false;
            }
            helpCenterViewModel.isPartialHelpCenterLoaded = z;
            metricTracker = this.this$0.metricTracker;
            z2 = this.this$0.isPartialHelpCenterLoaded;
            Boolean a = nc0.a(z2);
            isFromSearchBrowse = this.this$0.isFromSearchBrowse();
            metricTracker.viewedNativeHelpCenter(MetricTracker.Place.COLLECTION_LIST, a, isFromSearchBrowse);
            if (arrayList.size() == 1) {
                gz4Var2 = this.this$0._effect;
                HelpCenterEffects.NavigateToCollectionContent navigateToCollectionContent = new HelpCenterEffects.NavigateToCollectionContent(((HelpCenterCollection) CollectionsKt___CollectionsKt.X(arrayList)).getId());
                this.L$0 = hz4Var2;
                this.label = 2;
                if (gz4Var2.emit(navigateToCollectionContent, this) == f) {
                    return f;
                }
                return dd8.a;
            } else if (list.size() == 1) {
                gz4Var = this.this$0._effect;
                HelpCenterEffects.NavigateToCollectionContent navigateToCollectionContent2 = new HelpCenterEffects.NavigateToCollectionContent(((HelpCenterCollection) CollectionsKt___CollectionsKt.X(list)).getId());
                this.L$0 = hz4Var2;
                this.label = 3;
                if (gz4Var.emit(navigateToCollectionContent2, this) == f) {
                    return f;
                }
                return dd8.a;
            } else {
                if (!arrayList.isEmpty()) {
                    list = arrayList;
                }
                if (!(!list.isEmpty())) {
                    obj2 = this.this$0.genericError;
                } else {
                    transformToUiModel = this.this$0.transformToUiModel(list);
                    List M0 = CollectionsKt___CollectionsKt.M0(transformToUiModel);
                    z3 = this.this$0.isPartialHelpCenterLoaded;
                    if (z3) {
                        M0.add(CollectionListRow.FullHelpCenterRow.INSTANCE);
                    }
                    shouldAddSendMessageRow = this.this$0.shouldAddSendMessageRow();
                    if (shouldAddSendMessageRow) {
                        searchBrowseTeamPresenceState = this.this$0.getSearchBrowseTeamPresenceState();
                        M0.add(new CollectionListRow.SendMessageRow(searchBrowseTeamPresenceState));
                    }
                    obj2 = new CollectionViewState.Content.CollectionListContent(M0);
                }
            }
        } else {
            throw new NoWhenBranchMatchedException();
        }
        hz4Var2.setValue(obj2);
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((HelpCenterViewModel$fetchCollections$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
