package io.intercom.android.sdk.helpcenter.collections;

import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
import io.intercom.android.sdk.helpcenter.articles.ArticleViewState;
import io.intercom.android.sdk.helpcenter.collections.ArticleSectionRow;
import io.intercom.android.sdk.helpcenter.collections.CollectionViewState;
import io.intercom.android.sdk.helpcenter.collections.HelpCenterEffects;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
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
import o.yi1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "io.intercom.android.sdk.helpcenter.collections.HelpCenterViewModel$onArticleClicked$1", f = "HelpCenterViewModel.kt", i = {}, l = {239, 245}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class HelpCenterViewModel$onArticleClicked$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ String $articleId;
    Object L$0;
    int label;
    final /* synthetic */ HelpCenterViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HelpCenterViewModel$onArticleClicked$1(HelpCenterViewModel helpCenterViewModel, String str, Continuation<? super HelpCenterViewModel$onArticleClicked$1> continuation) {
        super(2, continuation);
        this.this$0 = helpCenterViewModel;
        this.$articleId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new HelpCenterViewModel$onArticleClicked$1(this.this$0, this.$articleId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        gz4 gz4Var;
        boolean shouldAddSendMessageRow;
        hz4 hz4Var;
        CollectionViewState collectionViewState;
        hz4 hz4Var2;
        ArticleViewState.TeamPresenceState searchBrowseTeamPresenceState;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    collectionViewState = (CollectionViewState) this.L$0;
                    c.b(obj);
                    hz4Var2 = this.this$0._state;
                    CollectionViewState.Content.CollectionContent collectionContent = (CollectionViewState.Content.CollectionContent) collectionViewState;
                    List<ArticleSectionRow> sectionsUiModel = collectionContent.getSectionsUiModel();
                    searchBrowseTeamPresenceState = this.this$0.getSearchBrowseTeamPresenceState();
                    hz4Var2.setValue(collectionContent.copy(CollectionsKt___CollectionsKt.s0(sectionsUiModel, new ArticleSectionRow.SendMessageRow(searchBrowseTeamPresenceState))));
                    return dd8.a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c.b(obj);
        } else {
            c.b(obj);
            this.this$0.hasClickedAtLeastOneArticle = true;
            gz4Var = this.this$0._effect;
            HelpCenterEffects.NavigateToArticle navigateToArticle = new HelpCenterEffects.NavigateToArticle(this.$articleId);
            this.label = 1;
            if (gz4Var.emit(navigateToArticle, this) == f) {
                return f;
            }
        }
        shouldAddSendMessageRow = this.this$0.shouldAddSendMessageRow();
        if (shouldAddSendMessageRow) {
            hz4Var = this.this$0._state;
            CollectionViewState collectionViewState2 = (CollectionViewState) hz4Var.getValue();
            if (collectionViewState2 instanceof CollectionViewState.Content.CollectionContent) {
                List<ArticleSectionRow> sectionsUiModel2 = ((CollectionViewState.Content.CollectionContent) collectionViewState2).getSectionsUiModel();
                if (!(sectionsUiModel2 instanceof Collection) || !sectionsUiModel2.isEmpty()) {
                    for (ArticleSectionRow articleSectionRow : sectionsUiModel2) {
                        if (nc0.a(articleSectionRow instanceof ArticleSectionRow.SendMessageRow).booleanValue()) {
                            break;
                        }
                    }
                }
                this.L$0 = collectionViewState2;
                this.label = 2;
                if (yi1.a(AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS, this) == f) {
                    return f;
                }
                collectionViewState = collectionViewState2;
                hz4Var2 = this.this$0._state;
                CollectionViewState.Content.CollectionContent collectionContent2 = (CollectionViewState.Content.CollectionContent) collectionViewState;
                List<ArticleSectionRow> sectionsUiModel3 = collectionContent2.getSectionsUiModel();
                searchBrowseTeamPresenceState = this.this$0.getSearchBrowseTeamPresenceState();
                hz4Var2.setValue(collectionContent2.copy(CollectionsKt___CollectionsKt.s0(sectionsUiModel3, new ArticleSectionRow.SendMessageRow(searchBrowseTeamPresenceState))));
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((HelpCenterViewModel$onArticleClicked$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
