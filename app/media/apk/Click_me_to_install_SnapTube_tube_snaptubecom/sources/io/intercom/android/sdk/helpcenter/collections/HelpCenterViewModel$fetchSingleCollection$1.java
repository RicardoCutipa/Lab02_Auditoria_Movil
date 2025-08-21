package io.intercom.android.sdk.helpcenter.collections;

import com.vungle.ads.internal.protos.Sdk;
import io.intercom.android.sdk.helpcenter.api.HelpCenterApi;
import io.intercom.android.sdk.helpcenter.articles.ArticleViewState;
import io.intercom.android.sdk.helpcenter.collections.ArticleSectionRow;
import io.intercom.android.sdk.helpcenter.collections.CollectionViewState;
import io.intercom.android.sdk.helpcenter.sections.HelpCenterCollectionContent;
import io.intercom.android.sdk.helpcenter.utils.networking.NetworkResponse;
import io.intercom.android.sdk.metrics.MetricTracker;
import java.util.List;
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
import o.hz4;
import o.jv2;
import o.nc0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "io.intercom.android.sdk.helpcenter.collections.HelpCenterViewModel$fetchSingleCollection$1", f = "HelpCenterViewModel.kt", i = {}, l = {Sdk.SDKError.Reason.AD_CONSUMED_VALUE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class HelpCenterViewModel$fetchSingleCollection$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ String $collectionId;
    int label;
    final /* synthetic */ HelpCenterViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HelpCenterViewModel$fetchSingleCollection$1(HelpCenterViewModel helpCenterViewModel, String str, Continuation<? super HelpCenterViewModel$fetchSingleCollection$1> continuation) {
        super(2, continuation);
        this.this$0 = helpCenterViewModel;
        this.$collectionId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new HelpCenterViewModel$fetchSingleCollection$1(this.this$0, this.$collectionId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        hz4 hz4Var;
        HelpCenterApi helpCenterApi;
        hz4 hz4Var2;
        List transformToUiModel;
        boolean z;
        MetricTracker metricTracker;
        boolean z2;
        boolean isFromSearchBrowse;
        boolean shouldAddSendMessageRow;
        Object collectionContent;
        ArticleViewState.TeamPresenceState searchBrowseTeamPresenceState;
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
            if (!(this.this$0.getState().getValue() instanceof CollectionViewState.Content.CollectionContent)) {
                hz4Var = this.this$0._state;
                hz4Var.setValue(CollectionViewState.Loading.INSTANCE);
                helpCenterApi = this.this$0.helpCenterApi;
                String str = this.$collectionId;
                this.label = 1;
                obj = HelpCenterApi.DefaultImpls.fetchSectionsList$default(helpCenterApi, str, null, this, 2, null);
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
            this.this$0.sendFailedSingleCollectionMetric(nc0.c(apiError.getCode()));
            collectionContent = apiError.getCode() == 404 ? this.this$0.notFoundError : this.this$0.genericError;
        } else if (networkResponse instanceof NetworkResponse.UnknownError) {
            HelpCenterViewModel.sendFailedSingleCollectionMetric$default(this.this$0, null, 1, null);
            collectionContent = this.this$0.genericError;
        } else if (networkResponse instanceof NetworkResponse.NetworkError) {
            HelpCenterViewModel.sendFailedSingleCollectionMetric$default(this.this$0, null, 1, null);
            collectionContent = this.this$0.errorWithRetry;
        } else if (networkResponse instanceof NetworkResponse.Success) {
            transformToUiModel = this.this$0.transformToUiModel((HelpCenterCollectionContent) ((NetworkResponse.Success) networkResponse).getBody());
            List M0 = CollectionsKt___CollectionsKt.M0(transformToUiModel);
            z = this.this$0.isPartialHelpCenterLoaded;
            if (z) {
                M0.add(ArticleSectionRow.FullHelpCenterRow.INSTANCE);
            }
            metricTracker = this.this$0.metricTracker;
            z2 = this.this$0.isPartialHelpCenterLoaded;
            Boolean a = nc0.a(z2);
            isFromSearchBrowse = this.this$0.isFromSearchBrowse();
            metricTracker.viewedNativeHelpCenter(MetricTracker.Place.ARTICLE_LIST, a, isFromSearchBrowse);
            shouldAddSendMessageRow = this.this$0.shouldAddSendMessageRow();
            if (shouldAddSendMessageRow) {
                searchBrowseTeamPresenceState = this.this$0.getSearchBrowseTeamPresenceState();
                M0.add(new ArticleSectionRow.SendMessageRow(searchBrowseTeamPresenceState));
            }
            collectionContent = new CollectionViewState.Content.CollectionContent(M0);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        hz4Var2.setValue(collectionContent);
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((HelpCenterViewModel$fetchSingleCollection$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
