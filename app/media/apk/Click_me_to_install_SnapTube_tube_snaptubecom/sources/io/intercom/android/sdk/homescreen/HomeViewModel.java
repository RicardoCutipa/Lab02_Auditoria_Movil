package io.intercom.android.sdk.homescreen;

import androidx.lifecycle.n;
import com.intercom.commons.utilities.TimeProvider;
import com.snaptube.dataadapter.plugin.YouTubePlugin;
import io.intercom.android.sdk.Injector;
import io.intercom.android.sdk.api.MessengerApi;
import io.intercom.android.sdk.homescreen.CardState;
import io.intercom.android.sdk.homescreen.HomeViewState;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.metrics.MetricTracker;
import io.intercom.android.sdk.models.Conversation;
import io.intercom.android.sdk.models.HomeCardSlotType;
import io.intercom.android.sdk.models.TeamPresence;
import io.intercom.android.sdk.state.State;
import io.intercom.android.sdk.store.Store;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import o.cr3;
import o.en7;
import o.gt8;
import o.hz4;
import o.io2;
import o.it8;
import o.jt8;
import o.nf1;
import o.nn1;
import o.nt8;
import o.x71;
import o.zd0;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 02\u00020\u0001:\u00010BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001e\u001a\u00020\u00192\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0015¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\"R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010#R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010$R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010%R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010&R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020(0+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Lio/intercom/android/sdk/homescreen/HomeViewModel;", "Lo/gt8;", "Lio/intercom/android/sdk/api/MessengerApi;", "messengerApi", "Lcom/intercom/commons/utilities/TimeProvider;", "timeProvider", "Lio/intercom/android/sdk/store/Store;", "Lio/intercom/android/sdk/state/State;", "store", "Lio/intercom/android/sdk/identity/AppConfig;", "config", "Lio/intercom/android/sdk/models/TeamPresence;", "teamPresence", "Lio/intercom/android/sdk/metrics/MetricTracker;", "metricTracker", "Lkotlinx/coroutines/CoroutineDispatcher;", "dispatcher", "<init>", "(Lio/intercom/android/sdk/api/MessengerApi;Lcom/intercom/commons/utilities/TimeProvider;Lio/intercom/android/sdk/store/Store;Lio/intercom/android/sdk/identity/AppConfig;Lio/intercom/android/sdk/models/TeamPresence;Lio/intercom/android/sdk/metrics/MetricTracker;Lkotlinx/coroutines/CoroutineDispatcher;)V", "Lio/intercom/android/sdk/models/HomeCardsResponse;", "homeCardResponse", "", "Lio/intercom/android/sdk/homescreen/CardState;", "computeUiState", "(Lio/intercom/android/sdk/models/HomeCardsResponse;)Ljava/util/List;", "Lo/dd8;", "onUiCreated", "()V", "Lio/intercom/android/sdk/models/Conversation;", "conversations", "onRealTimeEvent", "(Ljava/util/List;)V", "Lio/intercom/android/sdk/api/MessengerApi;", "Lcom/intercom/commons/utilities/TimeProvider;", "Lio/intercom/android/sdk/store/Store;", "Lio/intercom/android/sdk/identity/AppConfig;", "Lio/intercom/android/sdk/models/TeamPresence;", "Lio/intercom/android/sdk/metrics/MetricTracker;", "Lkotlinx/coroutines/CoroutineDispatcher;", "Lo/hz4;", "Lio/intercom/android/sdk/homescreen/HomeViewState;", "_viewState", "Lo/hz4;", "Lo/io2;", "viewState", "Lo/io2;", "getViewState", "()Lo/io2;", "Companion", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public final class HomeViewModel extends gt8 {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final hz4 _viewState;
    @NotNull
    private final AppConfig config;
    @NotNull
    private final CoroutineDispatcher dispatcher;
    @NotNull
    private final MessengerApi messengerApi;
    @NotNull
    private final MetricTracker metricTracker;
    @NotNull
    private final Store<State> store;
    @NotNull
    private final TeamPresence teamPresence;
    @NotNull
    private final TimeProvider timeProvider;
    @NotNull
    private final io2 viewState;

    @Metadata(d1 = {"\u0000!\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lio/intercom/android/sdk/homescreen/HomeViewModel$Companion;", "", "<init>", "()V", "io/intercom/android/sdk/homescreen/HomeViewModel$Companion$factory$1", "factory", "()Lio/intercom/android/sdk/homescreen/HomeViewModel$Companion$factory$1;", "Lo/nt8;", "owner", "Lio/intercom/android/sdk/homescreen/HomeViewModel;", YouTubePlugin.METHOD_CRATE, "(Lo/nt8;)Lio/intercom/android/sdk/homescreen/HomeViewModel;", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [io.intercom.android.sdk.homescreen.HomeViewModel$Companion$factory$1] */
        private final HomeViewModel$Companion$factory$1 factory() {
            return new n.b() { // from class: io.intercom.android.sdk.homescreen.HomeViewModel$Companion$factory$1
                @Override // androidx.lifecycle.n.b
                @NotNull
                public /* bridge */ /* synthetic */ gt8 create(@NotNull Class cls, @NotNull x71 x71Var) {
                    return jt8.b(this, cls, x71Var);
                }

                @Override // androidx.lifecycle.n.b
                public <T extends gt8> T create(@NotNull Class<T> cls) {
                    cr3.f(cls, "modelClass");
                    MessengerApi messengerApi = Injector.get().getMessengerApi();
                    TimeProvider timeProvider = Injector.get().getTimeProvider();
                    Store<State> store = Injector.get().getStore();
                    MetricTracker metricTracker = Injector.get().getMetricTracker();
                    AppConfig appConfig = Injector.get().getAppConfigProvider().get();
                    TeamPresence teamPresence = Injector.get().getStore().state().teamPresence();
                    cr3.e(messengerApi, "messengerApi");
                    cr3.e(timeProvider, "timeProvider");
                    cr3.e(store, "store");
                    cr3.e(appConfig, "get()");
                    cr3.e(teamPresence, "teamPresence()");
                    cr3.e(metricTracker, "metricTracker");
                    return new HomeViewModel(messengerApi, timeProvider, store, appConfig, teamPresence, metricTracker, null, 64, null);
                }
            };
        }

        @NotNull
        public final HomeViewModel create(@NotNull nt8 nt8Var) {
            cr3.f(nt8Var, "owner");
            gt8 a = new n(nt8Var, factory()).a(HomeViewModel.class);
            cr3.e(a, "ViewModelProvider(\n            owner,\n            factory()\n        ).get(HomeViewModel::class.java)");
            return (HomeViewModel) a;
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HomeCardSlotType.values().length];
            iArr[HomeCardSlotType.NEW_CONVERSATION.ordinal()] = 1;
            iArr[HomeCardSlotType.ARTICLE_SEARCH.ordinal()] = 2;
            iArr[HomeCardSlotType.MESSENGER_APP.ordinal()] = 3;
            iArr[HomeCardSlotType.UNKNOWN_CARD.ordinal()] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ HomeViewModel(MessengerApi messengerApi, TimeProvider timeProvider, Store store, AppConfig appConfig, TeamPresence teamPresence, MetricTracker metricTracker, CoroutineDispatcher coroutineDispatcher, int i, nf1 nf1Var) {
        this(messengerApi, timeProvider, store, appConfig, teamPresence, metricTracker, (i & 64) != 0 ? nn1.b() : coroutineDispatcher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<io.intercom.android.sdk.homescreen.CardState> computeUiState(io.intercom.android.sdk.models.HomeCardsResponse r19) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.intercom.android.sdk.homescreen.HomeViewModel.computeUiState(io.intercom.android.sdk.models.HomeCardsResponse):java.util.List");
    }

    @NotNull
    public final io2 getViewState() {
        return this.viewState;
    }

    public final void onRealTimeEvent(@NotNull List<? extends Conversation> list) {
        Object obj;
        CardState.ConversationHistoryCard conversationHistoryCard;
        cr3.f(list, "conversations");
        HomeViewState homeViewState = (HomeViewState) this._viewState.getValue();
        if (homeViewState instanceof HomeViewState.Content) {
            List M0 = CollectionsKt___CollectionsKt.M0(((HomeViewState.Content) homeViewState).getCards());
            Iterator it2 = M0.iterator();
            while (true) {
                if (it2.hasNext()) {
                    obj = it2.next();
                    if (((CardState) obj) instanceof CardState.ConversationHistoryCard) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            CardState cardState = (CardState) obj;
            if (cardState instanceof CardState.ConversationHistoryCard) {
                conversationHistoryCard = (CardState.ConversationHistoryCard) cardState;
            } else {
                conversationHistoryCard = null;
            }
            if (conversationHistoryCard != null) {
                M0.remove(conversationHistoryCard);
                M0.add(0, CardState.ConversationHistoryCard.copy$default(conversationHistoryCard, ConversationListExtensionsKt.filterRecentConversations(list, this.timeProvider.currentTimeMillis()), false, 2, null));
                this._viewState.setValue(new HomeViewState.Content(M0));
            }
        }
    }

    public final void onUiCreated() {
        zd0.d(it8.a(this), this.dispatcher, null, new HomeViewModel$onUiCreated$1(this, null), 2, null);
    }

    public HomeViewModel(@NotNull MessengerApi messengerApi, @NotNull TimeProvider timeProvider, @NotNull Store<State> store, @NotNull AppConfig appConfig, @NotNull TeamPresence teamPresence, @NotNull MetricTracker metricTracker, @NotNull CoroutineDispatcher coroutineDispatcher) {
        cr3.f(messengerApi, "messengerApi");
        cr3.f(timeProvider, "timeProvider");
        cr3.f(store, "store");
        cr3.f(appConfig, "config");
        cr3.f(teamPresence, "teamPresence");
        cr3.f(metricTracker, "metricTracker");
        cr3.f(coroutineDispatcher, "dispatcher");
        this.messengerApi = messengerApi;
        this.timeProvider = timeProvider;
        this.store = store;
        this.config = appConfig;
        this.teamPresence = teamPresence;
        this.metricTracker = metricTracker;
        this.dispatcher = coroutineDispatcher;
        hz4 a = en7.a(HomeViewState.Initial.INSTANCE);
        this._viewState = a;
        this.viewState = a;
    }
}
