package io.intercom.android.sdk.homescreen;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import io.intercom.android.sdk.Provider;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.databinding.IntercomArticleSearchCardBinding;
import io.intercom.android.sdk.databinding.IntercomShowPreviousConversationCardBinding;
import io.intercom.android.sdk.homescreen.CardState;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.metrics.MetricTracker;
import io.intercom.android.sdk.models.TeamPresence;
import io.intercom.android.sdk.state.State;
import io.intercom.android.sdk.store.Selectors;
import io.intercom.android.sdk.store.Store;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import o.b03;
import o.cr3;
import o.fe0;
import o.nf1;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001/BY\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001aH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001aH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001aH\u0016¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010(R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010)R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010*R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010+R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010,R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010-R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010.¨\u00060"}, d2 = {"Lio/intercom/android/sdk/homescreen/HomeCardAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "", "Lio/intercom/android/sdk/homescreen/CardState;", "cardList", "Lio/intercom/android/sdk/store/Store;", "Lio/intercom/android/sdk/state/State;", "store", "Lio/intercom/android/sdk/Provider;", "Lio/intercom/android/sdk/identity/AppConfig;", "appConfigProvider", "Lo/fe0;", "bus", "Lo/b03;", "gson", "Lio/intercom/android/sdk/metrics/MetricTracker;", "metricTracker", "Lio/intercom/android/sdk/homescreen/HomeClickListener;", "clickListener", "Landroid/app/Activity;", "activity", "<init>", "(Ljava/util/List;Lio/intercom/android/sdk/store/Store;Lio/intercom/android/sdk/Provider;Lo/fe0;Lo/b03;Lio/intercom/android/sdk/metrics/MetricTracker;Lio/intercom/android/sdk/homescreen/HomeClickListener;Landroid/app/Activity;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$a0;", "holder", "position", "Lo/dd8;", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$a0;I)V", "getItemCount", "()I", "getItemViewType", "(I)I", "Ljava/util/List;", "Lio/intercom/android/sdk/store/Store;", "Lio/intercom/android/sdk/Provider;", "Lo/fe0;", "Lo/b03;", "Lio/intercom/android/sdk/metrics/MetricTracker;", "Lio/intercom/android/sdk/homescreen/HomeClickListener;", "Landroid/app/Activity;", "Companion", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public final class HomeCardAdapter extends RecyclerView.Adapter {
    public static final int ARTICLE_SEARCH_CARD = 3;
    @NotNull
    public static final Companion Companion = new Companion(null);
    public static final int MESSENGER_CARD = 2;
    public static final int NEW_CONVERSATION_CARD = 0;
    public static final int RECENT_CONVERSATION_CARD = 1;
    public static final int SHOW_PREVIOUS_CONVERSATION_CARD = 4;
    @NotNull
    private final Activity activity;
    @NotNull
    private final Provider<AppConfig> appConfigProvider;
    @NotNull
    private final fe0 bus;
    @NotNull
    private final List<CardState> cardList;
    @NotNull
    private final HomeClickListener clickListener;
    @NotNull
    private final b03 gson;
    @NotNull
    private final MetricTracker metricTracker;
    @NotNull
    private final Store<State> store;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lio/intercom/android/sdk/homescreen/HomeCardAdapter$Companion;", "", "()V", "ARTICLE_SEARCH_CARD", "", "MESSENGER_CARD", "NEW_CONVERSATION_CARD", "RECENT_CONVERSATION_CARD", "SHOW_PREVIOUS_CONVERSATION_CARD", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HomeCardAdapter(@NotNull List<? extends CardState> list, @NotNull Store<State> store, @NotNull Provider<AppConfig> provider, @NotNull fe0 fe0Var, @NotNull b03 b03Var, @NotNull MetricTracker metricTracker, @NotNull HomeClickListener homeClickListener, @NotNull Activity activity) {
        cr3.f(list, "cardList");
        cr3.f(store, "store");
        cr3.f(provider, "appConfigProvider");
        cr3.f(fe0Var, "bus");
        cr3.f(b03Var, "gson");
        cr3.f(metricTracker, "metricTracker");
        cr3.f(homeClickListener, "clickListener");
        cr3.f(activity, "activity");
        this.cardList = list;
        this.store = store;
        this.appConfigProvider = provider;
        this.bus = fe0Var;
        this.gson = b03Var;
        this.metricTracker = metricTracker;
        this.clickListener = homeClickListener;
        this.activity = activity;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.cardList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        CardState cardState = this.cardList.get(i);
        if (cardState instanceof CardState.ArticleSearchCard) {
            return 3;
        }
        if (cardState instanceof CardState.ConversationHistoryCard) {
            return 1;
        }
        if (cardState instanceof CardState.MessengerAppCard) {
            return 2;
        }
        if (cardState instanceof CardState.NewConversationCard) {
            return 0;
        }
        if (cardState instanceof CardState.ShowPreviousConversationsCard) {
            return 4;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i) {
        cr3.f(a0Var, "holder");
        TeamPresence teamPresence = (TeamPresence) this.store.select(Selectors.TEAM_PRESENCE);
        CardState cardState = this.cardList.get(i);
        if (cardState instanceof CardState.ArticleSearchCard) {
            cr3.e(teamPresence, "teamPresence");
            ((ArticleSearchCardViewHolder) a0Var).bindTeamPresence(teamPresence);
        } else if (cardState instanceof CardState.ConversationHistoryCard) {
            ((ConversationHistoryViewHolder) a0Var).bind((CardState.ConversationHistoryCard) cardState);
        } else if (cardState instanceof CardState.MessengerAppCard) {
            ((MessengerAppCardViewHolder) a0Var).bindCard(((CardState.MessengerAppCard) cardState).getWebViewURL());
        } else if (cardState instanceof CardState.NewConversationCard) {
            cr3.e(teamPresence, "teamPresence");
            ((NewConversationCardViewHolder) a0Var).bind(teamPresence, (CardState.NewConversationCard) cardState);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i) {
        cr3.f(viewGroup, "parent");
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return new ConversationCardLoadingViewHolder(from.inflate(R.layout.intercom_row_card_loading, viewGroup, false), this.appConfigProvider);
                        }
                        IntercomShowPreviousConversationCardBinding inflate = IntercomShowPreviousConversationCardBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
                        cr3.e(inflate, "inflate(LayoutInflater.from(parent.context), parent, false)");
                        AppConfig appConfig = this.appConfigProvider.get();
                        cr3.e(appConfig, "appConfigProvider.get()");
                        return new ShowPreviousConversationsCardViewHolder(inflate, appConfig, this.clickListener);
                    }
                    IntercomArticleSearchCardBinding inflate2 = IntercomArticleSearchCardBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
                    cr3.e(inflate2, "inflate(LayoutInflater.from(parent.context), parent, false)");
                    AppConfig appConfig2 = this.appConfigProvider.get();
                    cr3.e(appConfig2, "appConfigProvider.get()");
                    return new ArticleSearchCardViewHolder(inflate2, appConfig2, this.clickListener);
                }
                return new MessengerAppCardViewHolder(from.inflate(R.layout.intercom_messenger_app_card, viewGroup, false), this.bus, this.appConfigProvider, this.gson, this.metricTracker, this.activity);
            }
            View inflate3 = from.inflate(R.layout.intercom_conversation_history_card, viewGroup, false);
            cr3.e(inflate3, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            return new ConversationHistoryViewHolder(inflate3, this.appConfigProvider, this.clickListener);
        }
        View inflate4 = from.inflate(R.layout.intercom_new_conversation_card, viewGroup, false);
        cr3.e(inflate4, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        return new NewConversationCardViewHolder(inflate4, this.appConfigProvider, this.clickListener);
    }
}
