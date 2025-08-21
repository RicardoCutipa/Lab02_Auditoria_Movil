package io.intercom.android.sdk.helpcenter.articles;

import androidx.lifecycle.n;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.snaptube.dataadapter.plugin.YouTubePlugin;
import io.intercom.android.sdk.Injector;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.articles.ArticleWebViewListener;
import io.intercom.android.sdk.helpcenter.api.HelpCenterApi;
import io.intercom.android.sdk.helpcenter.articles.ArticleViewState;
import io.intercom.android.sdk.helpcenter.component.TeammateHelpKt;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.metrics.MetricTracker;
import io.intercom.android.sdk.models.TeamPresence;
import io.intercom.android.sdk.store.Selectors;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.CoroutineDispatcher;
import o.cr3;
import o.dn7;
import o.en7;
import o.gt8;
import o.hz4;
import o.it8;
import o.jt8;
import o.mo2;
import o.nf1;
import o.nn1;
import o.nt8;
import o.x71;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 :2\u00020\u00012\u00020\u0002:\u0001:BK\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001c\u001a\u00020\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u0005¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0018H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u0018H\u0016¢\u0006\u0004\b#\u0010!J\u000f\u0010$\u001a\u00020\u0018H\u0016¢\u0006\u0004\b$\u0010!J\r\u0010%\u001a\u00020\u0018¢\u0006\u0004\b%\u0010!J\r\u0010&\u001a\u00020\u0018¢\u0006\u0004\b&\u0010!J\r\u0010'\u001a\u00020\u0018¢\u0006\u0004\b'\u0010!J\u0017\u0010)\u001a\u00020\u00182\b\u0010(\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b)\u0010\u001fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010*R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010+R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010,R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010-R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010.R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010/R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00100R\u001a\u00103\u001a\b\u0012\u0004\u0012\u000202018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001d\u00106\u001a\b\u0012\u0004\u0012\u000202058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0016\u0010\u0015\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010+R\u0016\u0010\u0014\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010+¨\u0006;"}, d2 = {"Lio/intercom/android/sdk/helpcenter/articles/ArticleViewModel;", "Lo/gt8;", "Lio/intercom/android/sdk/articles/ArticleWebViewListener;", "Lio/intercom/android/sdk/helpcenter/api/HelpCenterApi;", "helpCenterApi", "", "baseUrl", "Lio/intercom/android/sdk/identity/AppConfig;", "appConfig", "Lio/intercom/android/sdk/models/TeamPresence;", "teamPresence", "Lio/intercom/android/sdk/metrics/MetricTracker;", "metricTracker", "metricPlace", "", "isFromSearchBrowse", "Lkotlinx/coroutines/CoroutineDispatcher;", "dispatcher", "<init>", "(Lio/intercom/android/sdk/helpcenter/api/HelpCenterApi;Ljava/lang/String;Lio/intercom/android/sdk/identity/AppConfig;Lio/intercom/android/sdk/models/TeamPresence;Lio/intercom/android/sdk/metrics/MetricTracker;Ljava/lang/String;ZLkotlinx/coroutines/CoroutineDispatcher;)V", "articleId", "articleContentId", "", "reactionIndex", "Lo/dd8;", "sendReactionToServer", "(Ljava/lang/String;Ljava/lang/String;I)V", "errorCode", "sendFailedMetric", "(Ljava/lang/Integer;)V", "fragmentLoaded", "(Ljava/lang/String;)V", "onArticleFinishedLoading", "()V", "onArticleLoadingError", "articleNotFound", "onArticleStartedLoading", "sadReactionTapped", "happyReactionTapped", "neutralReactionTapped", "value", "articleContentIdFetched", "Lio/intercom/android/sdk/helpcenter/api/HelpCenterApi;", "Ljava/lang/String;", "Lio/intercom/android/sdk/identity/AppConfig;", "Lio/intercom/android/sdk/models/TeamPresence;", "Lio/intercom/android/sdk/metrics/MetricTracker;", "Z", "Lkotlinx/coroutines/CoroutineDispatcher;", "Lo/hz4;", "Lio/intercom/android/sdk/helpcenter/articles/ArticleViewState;", "_state", "Lo/hz4;", "Lo/dn7;", RemoteConfigConstants$ResponseFieldKey.STATE, "Lo/dn7;", "getState", "()Lo/dn7;", "Companion", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public final class ArticleViewModel extends gt8 implements ArticleWebViewListener {
    @NotNull
    public static final Companion Companion = new Companion(null);
    public static final int HAPPY_SERVER_INDEX = 0;
    public static final int NEUTRAL_SERVER_INDEX = 1;
    public static final int SAD_SERVER_INDEX = 2;
    @NotNull
    private final hz4 _state;
    @NotNull
    private final AppConfig appConfig;
    @NotNull
    private String articleContentId;
    @NotNull
    private String articleId;
    @NotNull
    private final String baseUrl;
    @NotNull
    private final CoroutineDispatcher dispatcher;
    @NotNull
    private final HelpCenterApi helpCenterApi;
    private final boolean isFromSearchBrowse;
    @NotNull
    private final MetricTracker metricTracker;
    @NotNull
    private final dn7 state;
    @NotNull
    private final TeamPresence teamPresence;

    @Metadata(d1 = {"\u0000=\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ5\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00138\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00138\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, d2 = {"Lio/intercom/android/sdk/helpcenter/articles/ArticleViewModel$Companion;", "", "<init>", "()V", "Lio/intercom/android/sdk/helpcenter/api/HelpCenterApi;", "helpCenterApi", "", "baseUrl", "metricPlace", "", "isFromSearchBrowse", "io/intercom/android/sdk/helpcenter/articles/ArticleViewModel$Companion$factory$1", "factory", "(Lio/intercom/android/sdk/helpcenter/api/HelpCenterApi;Ljava/lang/String;Ljava/lang/String;Z)Lio/intercom/android/sdk/helpcenter/articles/ArticleViewModel$Companion$factory$1;", "Lo/nt8;", "owner", "Lio/intercom/android/sdk/helpcenter/articles/ArticleViewModel;", YouTubePlugin.METHOD_CRATE, "(Lo/nt8;Lio/intercom/android/sdk/helpcenter/api/HelpCenterApi;Ljava/lang/String;Ljava/lang/String;Z)Lio/intercom/android/sdk/helpcenter/articles/ArticleViewModel;", "", "HAPPY_SERVER_INDEX", "I", "NEUTRAL_SERVER_INDEX", "SAD_SERVER_INDEX", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [io.intercom.android.sdk.helpcenter.articles.ArticleViewModel$Companion$factory$1] */
        private final ArticleViewModel$Companion$factory$1 factory(final HelpCenterApi helpCenterApi, final String str, final String str2, final boolean z) {
            return new n.b() { // from class: io.intercom.android.sdk.helpcenter.articles.ArticleViewModel$Companion$factory$1
                @Override // androidx.lifecycle.n.b
                @NotNull
                public /* bridge */ /* synthetic */ gt8 create(@NotNull Class cls, @NotNull x71 x71Var) {
                    return jt8.b(this, cls, x71Var);
                }

                @Override // androidx.lifecycle.n.b
                public <T extends gt8> T create(@NotNull Class<T> cls) {
                    cr3.f(cls, "modelClass");
                    HelpCenterApi helpCenterApi2 = HelpCenterApi.this;
                    String str3 = str;
                    AppConfig appConfig = Injector.get().getAppConfigProvider().get();
                    cr3.e(appConfig, "get().appConfigProvider.get()");
                    AppConfig appConfig2 = appConfig;
                    Object select = Injector.get().getStore().select(Selectors.TEAM_PRESENCE);
                    cr3.e(select, "get().store.select(Selectors.TEAM_PRESENCE)");
                    TeamPresence teamPresence = (TeamPresence) select;
                    MetricTracker metricTracker = Injector.get().getMetricTracker();
                    cr3.e(metricTracker, "get().metricTracker");
                    return new ArticleViewModel(helpCenterApi2, str3, appConfig2, teamPresence, metricTracker, str2, z, null, 128, null);
                }
            };
        }

        @NotNull
        public final ArticleViewModel create(@NotNull nt8 nt8Var, @NotNull HelpCenterApi helpCenterApi, @NotNull String str, @NotNull String str2, boolean z) {
            cr3.f(nt8Var, "owner");
            cr3.f(helpCenterApi, "helpCenterApi");
            cr3.f(str, "baseUrl");
            cr3.f(str2, "metricPlace");
            gt8 a = new n(nt8Var, factory(helpCenterApi, str, str2, z)).a(ArticleViewModel.class);
            cr3.e(a, "ViewModelProvider(\n                owner,\n                factory(helpCenterApi, baseUrl, metricPlace, isFromSearchBrowse)\n            ).get(ArticleViewModel::class.java)");
            return (ArticleViewModel) a;
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    public /* synthetic */ ArticleViewModel(HelpCenterApi helpCenterApi, String str, AppConfig appConfig, TeamPresence teamPresence, MetricTracker metricTracker, String str2, boolean z, CoroutineDispatcher coroutineDispatcher, int i, nf1 nf1Var) {
        this(helpCenterApi, str, appConfig, teamPresence, metricTracker, str2, (i & 64) != 0 ? false : z, (i & 128) != 0 ? nn1.b() : coroutineDispatcher);
    }

    private final void sendFailedMetric(Integer num) {
        String num2;
        MetricTracker metricTracker = this.metricTracker;
        if (num == null) {
            num2 = null;
        } else {
            num2 = num.toString();
        }
        metricTracker.failedHelpCenter("help_center", "article", num2, this.isFromSearchBrowse);
    }

    public static /* synthetic */ void sendFailedMetric$default(ArticleViewModel articleViewModel, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        articleViewModel.sendFailedMetric(num);
    }

    private final void sendReactionToServer(String str, String str2, int i) {
        zd0.d(it8.a(this), this.dispatcher, null, new ArticleViewModel$sendReactionToServer$1(this, str, i, str2, null), 2, null);
    }

    public final void articleContentIdFetched(@Nullable String str) {
        if (str != null) {
            this.articleContentId = str;
            ArticleViewState articleViewState = (ArticleViewState) this._state.getValue();
            if (articleViewState instanceof ArticleViewState.Content) {
                ArticleViewState.Content content = (ArticleViewState.Content) articleViewState;
                this._state.setValue(ArticleViewState.Content.copy$default(content, null, null, null, ArticleViewState.ReactionState.copy$default(content.getReactionState(), 0, 0, 0, false, 14, null), null, 23, null));
            } else if (!cr3.a(articleViewState, ArticleViewState.Initial.INSTANCE)) {
                boolean z = articleViewState instanceof ArticleViewState.Error;
            }
        }
    }

    @Override // io.intercom.android.sdk.articles.ArticleWebViewListener
    public void articleNotFound() {
        sendFailedMetric(404);
        this._state.setValue(new ArticleViewState.Error(R.string.intercom_page_not_found, 8, this.appConfig.getPrimaryColor()));
    }

    public final void fragmentLoaded(@NotNull String str) {
        cr3.f(str, "articleId");
        this.articleId = str;
        this._state.setValue(new ArticleViewState.Content(this.baseUrl + "/articles/" + str, str, ArticleViewState.WebViewStatus.Idle, ArticleViewState.ReactionState.Companion.getDefaultReactionState(), ArticleViewState.TeamPresenceState.Companion.getDefaultTeamPresenceState()));
    }

    @NotNull
    public final dn7 getState() {
        return this.state;
    }

    public final void happyReactionTapped() {
        boolean z;
        ArticleViewState articleViewState = (ArticleViewState) this._state.getValue();
        if (articleViewState instanceof ArticleViewState.Content) {
            hz4 hz4Var = this._state;
            ArticleViewState.Content content = (ArticleViewState.Content) articleViewState;
            this.metricTracker.sentArticleReaction(MetricTracker.Context.REACTION_HAPPY, null, this.isFromSearchBrowse);
            sendReactionToServer(content.getArticleId(), this.articleContentId, 0);
            hz4Var.setValue(ArticleViewState.Content.copy$default(content, null, null, null, ArticleViewState.ReactionState.copy$default(content.getReactionState(), 0, R.id.happy_end, 8, false, 1, null), null, 23, null));
            return;
        }
        if (cr3.a(articleViewState, ArticleViewState.Initial.INSTANCE)) {
            z = true;
        } else {
            z = articleViewState instanceof ArticleViewState.Error;
        }
        if (z) {
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void neutralReactionTapped() {
        ArticleViewState articleViewState = (ArticleViewState) this._state.getValue();
        boolean z = true;
        if (articleViewState instanceof ArticleViewState.Content) {
            hz4 hz4Var = this._state;
            ArticleViewState.Content content = (ArticleViewState.Content) articleViewState;
            this.metricTracker.sentArticleReaction(MetricTracker.Context.REACTION_NEUTRAL, null, this.isFromSearchBrowse);
            sendReactionToServer(content.getArticleId(), this.articleContentId, 1);
            hz4Var.setValue(ArticleViewState.Content.copy$default(content, null, null, null, ArticleViewState.ReactionState.copy$default(content.getReactionState(), 0, R.id.neutral_end, 8, false, 1, null), null, 23, null));
            return;
        }
        if (!cr3.a(articleViewState, ArticleViewState.Initial.INSTANCE)) {
            z = articleViewState instanceof ArticleViewState.Error;
        }
        if (z) {
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // io.intercom.android.sdk.articles.ArticleWebViewListener
    public void onArticleFinishedLoading() {
        this.metricTracker.viewedNativeHelpCenter("article", null, this.isFromSearchBrowse);
        ArticleViewState articleViewState = (ArticleViewState) this._state.getValue();
        if (articleViewState instanceof ArticleViewState.Content) {
            this._state.setValue(ArticleViewState.Content.copy$default((ArticleViewState.Content) articleViewState, null, null, ArticleViewState.WebViewStatus.Ready, null, null, 27, null));
        } else if (!cr3.a(articleViewState, ArticleViewState.Initial.INSTANCE)) {
            boolean z = articleViewState instanceof ArticleViewState.Error;
        }
    }

    @Override // io.intercom.android.sdk.articles.ArticleWebViewListener
    public void onArticleLoadingError() {
        sendFailedMetric$default(this, null, 1, null);
        this._state.setValue(new ArticleViewState.Error(R.string.intercom_something_went_wrong_try_again, 0, this.appConfig.getPrimaryColor()));
    }

    @Override // io.intercom.android.sdk.articles.ArticleWebViewListener
    public void onArticleStartedLoading() {
        boolean z;
        ArticleViewState articleViewState = (ArticleViewState) this._state.getValue();
        if (articleViewState instanceof ArticleViewState.Content) {
            this._state.setValue(ArticleViewState.Content.copy$default((ArticleViewState.Content) articleViewState, null, null, ArticleViewState.WebViewStatus.Loading, null, null, 27, null));
            return;
        }
        if (cr3.a(articleViewState, ArticleViewState.Initial.INSTANCE)) {
            z = true;
        } else {
            z = articleViewState instanceof ArticleViewState.Error;
        }
        if (z) {
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void sadReactionTapped() {
        int i;
        boolean z;
        ArticleViewState articleViewState = (ArticleViewState) this._state.getValue();
        boolean z2 = true;
        if (articleViewState instanceof ArticleViewState.Content) {
            hz4 hz4Var = this._state;
            ArticleViewState.Content content = (ArticleViewState.Content) articleViewState;
            this.metricTracker.sentArticleReaction(MetricTracker.Context.REACTION_SAD, Boolean.valueOf(this.appConfig.isInboundMessages()), this.isFromSearchBrowse);
            sendReactionToServer(content.getArticleId(), this.articleContentId, 2);
            int i2 = R.id.sad_end;
            if (this.appConfig.isInboundMessages()) {
                i = 0;
                z = true;
            } else {
                i = 8;
                z = false;
            }
            hz4Var.setValue(ArticleViewState.Content.copy$default(content, null, null, null, ArticleViewState.ReactionState.copy$default(content.getReactionState(), 0, i2, i, z, 1, null), TeammateHelpKt.computeViewState(content.getArticleId(), content.getTeamPresenceState(), this.appConfig, this.teamPresence, "article", this.isFromSearchBrowse), 7, null));
            return;
        }
        if (!cr3.a(articleViewState, ArticleViewState.Initial.INSTANCE)) {
            z2 = articleViewState instanceof ArticleViewState.Error;
        }
        if (z2) {
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public ArticleViewModel(@NotNull HelpCenterApi helpCenterApi, @NotNull String str, @NotNull AppConfig appConfig, @NotNull TeamPresence teamPresence, @NotNull MetricTracker metricTracker, @NotNull String str2, boolean z, @NotNull CoroutineDispatcher coroutineDispatcher) {
        cr3.f(helpCenterApi, "helpCenterApi");
        cr3.f(str, "baseUrl");
        cr3.f(appConfig, "appConfig");
        cr3.f(teamPresence, "teamPresence");
        cr3.f(metricTracker, "metricTracker");
        cr3.f(str2, "metricPlace");
        cr3.f(coroutineDispatcher, "dispatcher");
        this.helpCenterApi = helpCenterApi;
        this.baseUrl = str;
        this.appConfig = appConfig;
        this.teamPresence = teamPresence;
        this.metricTracker = metricTracker;
        this.isFromSearchBrowse = z;
        this.dispatcher = coroutineDispatcher;
        hz4 a = en7.a(ArticleViewState.Initial.INSTANCE);
        this._state = a;
        this.state = mo2.b(a);
        this.articleContentId = "";
        this.articleId = "";
        if (cr3.a(str2, MetricTracker.Place.COLLECTION_LIST)) {
            return;
        }
        if (cr3.a(str2, "article")) {
            return;
        }
        metricTracker.openedNativeHelpCenter(str2, cr3.a(str2, MetricTracker.Place.API) ? "article" : MetricTracker.Context.NO_CONTEXT);
    }
}
