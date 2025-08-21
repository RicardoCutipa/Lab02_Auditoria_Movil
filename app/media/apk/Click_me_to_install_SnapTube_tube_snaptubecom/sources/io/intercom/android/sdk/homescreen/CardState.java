package io.intercom.android.sdk.homescreen;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import io.intercom.android.sdk.models.Conversation;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, d2 = {"Lio/intercom/android/sdk/homescreen/CardState;", "", "()V", "ArticleSearchCard", "ConversationHistoryCard", "MessengerAppCard", "NewConversationCard", "ShowPreviousConversationsCard", "Lio/intercom/android/sdk/homescreen/CardState$ConversationHistoryCard;", "Lio/intercom/android/sdk/homescreen/CardState$ShowPreviousConversationsCard;", "Lio/intercom/android/sdk/homescreen/CardState$NewConversationCard;", "Lio/intercom/android/sdk/homescreen/CardState$ArticleSearchCard;", "Lio/intercom/android/sdk/homescreen/CardState$MessengerAppCard;", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes5.dex */
public abstract class CardState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lio/intercom/android/sdk/homescreen/CardState$ArticleSearchCard;", "Lio/intercom/android/sdk/homescreen/CardState;", "()V", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class ArticleSearchCard extends CardState {
        @NotNull
        public static final ArticleSearchCard INSTANCE = new ArticleSearchCard();

        private ArticleSearchCard() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lio/intercom/android/sdk/homescreen/CardState$ConversationHistoryCard;", "Lio/intercom/android/sdk/homescreen/CardState;", "recentConversations", "", "Lio/intercom/android/sdk/models/Conversation;", "showAllConversationsVisibility", "", "(Ljava/util/List;Z)V", "getRecentConversations", "()Ljava/util/List;", "getShowAllConversationsVisibility", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class ConversationHistoryCard extends CardState {
        @NotNull
        private final List<Conversation> recentConversations;
        private final boolean showAllConversationsVisibility;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ConversationHistoryCard(@NotNull List<? extends Conversation> list, boolean z) {
            super(null);
            cr3.f(list, "recentConversations");
            this.recentConversations = list;
            this.showAllConversationsVisibility = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ConversationHistoryCard copy$default(ConversationHistoryCard conversationHistoryCard, List list, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                list = conversationHistoryCard.recentConversations;
            }
            if ((i & 2) != 0) {
                z = conversationHistoryCard.showAllConversationsVisibility;
            }
            return conversationHistoryCard.copy(list, z);
        }

        @NotNull
        public final List<Conversation> component1() {
            return this.recentConversations;
        }

        public final boolean component2() {
            return this.showAllConversationsVisibility;
        }

        @NotNull
        public final ConversationHistoryCard copy(@NotNull List<? extends Conversation> list, boolean z) {
            cr3.f(list, "recentConversations");
            return new ConversationHistoryCard(list, z);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ConversationHistoryCard) {
                ConversationHistoryCard conversationHistoryCard = (ConversationHistoryCard) obj;
                return cr3.a(this.recentConversations, conversationHistoryCard.recentConversations) && this.showAllConversationsVisibility == conversationHistoryCard.showAllConversationsVisibility;
            }
            return false;
        }

        @NotNull
        public final List<Conversation> getRecentConversations() {
            return this.recentConversations;
        }

        public final boolean getShowAllConversationsVisibility() {
            return this.showAllConversationsVisibility;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int hashCode = this.recentConversations.hashCode() * 31;
            boolean z = this.showAllConversationsVisibility;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            return hashCode + i;
        }

        @NotNull
        public String toString() {
            return "ConversationHistoryCard(recentConversations=" + this.recentConversations + ", showAllConversationsVisibility=" + this.showAllConversationsVisibility + ')';
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lio/intercom/android/sdk/homescreen/CardState$MessengerAppCard;", "Lio/intercom/android/sdk/homescreen/CardState;", "webViewURL", "", "(Ljava/lang/String;)V", "getWebViewURL", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class MessengerAppCard extends CardState {
        @NotNull
        private final String webViewURL;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MessengerAppCard(@NotNull String str) {
            super(null);
            cr3.f(str, "webViewURL");
            this.webViewURL = str;
        }

        public static /* synthetic */ MessengerAppCard copy$default(MessengerAppCard messengerAppCard, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = messengerAppCard.webViewURL;
            }
            return messengerAppCard.copy(str);
        }

        @NotNull
        public final String component1() {
            return this.webViewURL;
        }

        @NotNull
        public final MessengerAppCard copy(@NotNull String str) {
            cr3.f(str, "webViewURL");
            return new MessengerAppCard(str);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MessengerAppCard) && cr3.a(this.webViewURL, ((MessengerAppCard) obj).webViewURL);
        }

        @NotNull
        public final String getWebViewURL() {
            return this.webViewURL;
        }

        public int hashCode() {
            return this.webViewURL.hashCode();
        }

        @NotNull
        public String toString() {
            return "MessengerAppCard(webViewURL=" + this.webViewURL + ')';
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0004*+,-BK\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\rHÆ\u0003JY\u0010#\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0003\u0010\b\u001a\u00020\u00032\b\b\u0003\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010$\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012¨\u0006."}, d2 = {"Lio/intercom/android/sdk/homescreen/CardState$NewConversationCard;", "Lio/intercom/android/sdk/homescreen/CardState;", "cardTitle", "", "areTeammateElementsVisible", "", "expectedResponseDelay", "Lio/intercom/android/sdk/homescreen/CardState$NewConversationCard$ExpectedResponseDelay;", "startConversationButtonText", "startConversationButtonIcon", "hasOlderConversations", "hasOlderUnreadConversations", "newConversationButtonStyle", "Lio/intercom/android/sdk/homescreen/CardState$NewConversationCard$NewConversationButtonStyle;", "(IZLio/intercom/android/sdk/homescreen/CardState$NewConversationCard$ExpectedResponseDelay;IIZZLio/intercom/android/sdk/homescreen/CardState$NewConversationCard$NewConversationButtonStyle;)V", "getAreTeammateElementsVisible", "()Z", "getCardTitle", "()I", "getExpectedResponseDelay", "()Lio/intercom/android/sdk/homescreen/CardState$NewConversationCard$ExpectedResponseDelay;", "getHasOlderConversations", "getHasOlderUnreadConversations", "getNewConversationButtonStyle", "()Lio/intercom/android/sdk/homescreen/CardState$NewConversationCard$NewConversationButtonStyle;", "getStartConversationButtonIcon", "getStartConversationButtonText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "toString", "", "BotExpectedResponseDelay", "ExpectedResponseDelay", "NewConversationButtonStyle", "TeammateExpectedResponseDelay", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class NewConversationCard extends CardState {
        private final boolean areTeammateElementsVisible;
        private final int cardTitle;
        @NotNull
        private final ExpectedResponseDelay expectedResponseDelay;
        private final boolean hasOlderConversations;
        private final boolean hasOlderUnreadConversations;
        @NotNull
        private final NewConversationButtonStyle newConversationButtonStyle;
        private final int startConversationButtonIcon;
        private final int startConversationButtonText;

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lio/intercom/android/sdk/homescreen/CardState$NewConversationCard$BotExpectedResponseDelay;", "Lio/intercom/android/sdk/homescreen/CardState$NewConversationCard$ExpectedResponseDelay;", "header", "", "(I)V", "getHeader", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        /* loaded from: classes5.dex */
        public static final class BotExpectedResponseDelay extends ExpectedResponseDelay {
            private final int header;

            public BotExpectedResponseDelay(@StringRes int i) {
                super(null);
                this.header = i;
            }

            public static /* synthetic */ BotExpectedResponseDelay copy$default(BotExpectedResponseDelay botExpectedResponseDelay, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = botExpectedResponseDelay.header;
                }
                return botExpectedResponseDelay.copy(i);
            }

            public final int component1() {
                return this.header;
            }

            @NotNull
            public final BotExpectedResponseDelay copy(@StringRes int i) {
                return new BotExpectedResponseDelay(i);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof BotExpectedResponseDelay) && this.header == ((BotExpectedResponseDelay) obj).header;
            }

            public final int getHeader() {
                return this.header;
            }

            public int hashCode() {
                return this.header;
            }

            @NotNull
            public String toString() {
                return "BotExpectedResponseDelay(header=" + this.header + ')';
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lio/intercom/android/sdk/homescreen/CardState$NewConversationCard$ExpectedResponseDelay;", "", "()V", "Lio/intercom/android/sdk/homescreen/CardState$NewConversationCard$BotExpectedResponseDelay;", "Lio/intercom/android/sdk/homescreen/CardState$NewConversationCard$TeammateExpectedResponseDelay;", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        /* loaded from: classes5.dex */
        public static abstract class ExpectedResponseDelay {
            private ExpectedResponseDelay() {
            }

            public /* synthetic */ ExpectedResponseDelay(nf1 nf1Var) {
                this();
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lio/intercom/android/sdk/homescreen/CardState$NewConversationCard$NewConversationButtonStyle;", "", "(Ljava/lang/String;I)V", "FILLED", "OUTLINE", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        /* loaded from: classes5.dex */
        public enum NewConversationButtonStyle {
            FILLED,
            OUTLINE
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lio/intercom/android/sdk/homescreen/CardState$NewConversationCard$TeammateExpectedResponseDelay;", "Lio/intercom/android/sdk/homescreen/CardState$NewConversationCard$ExpectedResponseDelay;", "header", "", "details", "(Ljava/lang/String;Ljava/lang/String;)V", "getDetails", "()Ljava/lang/String;", "getHeader", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        /* loaded from: classes5.dex */
        public static final class TeammateExpectedResponseDelay extends ExpectedResponseDelay {
            @NotNull
            private final String details;
            @NotNull
            private final String header;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TeammateExpectedResponseDelay(@NotNull String str, @NotNull String str2) {
                super(null);
                cr3.f(str, "header");
                cr3.f(str2, "details");
                this.header = str;
                this.details = str2;
            }

            public static /* synthetic */ TeammateExpectedResponseDelay copy$default(TeammateExpectedResponseDelay teammateExpectedResponseDelay, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = teammateExpectedResponseDelay.header;
                }
                if ((i & 2) != 0) {
                    str2 = teammateExpectedResponseDelay.details;
                }
                return teammateExpectedResponseDelay.copy(str, str2);
            }

            @NotNull
            public final String component1() {
                return this.header;
            }

            @NotNull
            public final String component2() {
                return this.details;
            }

            @NotNull
            public final TeammateExpectedResponseDelay copy(@NotNull String str, @NotNull String str2) {
                cr3.f(str, "header");
                cr3.f(str2, "details");
                return new TeammateExpectedResponseDelay(str, str2);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof TeammateExpectedResponseDelay) {
                    TeammateExpectedResponseDelay teammateExpectedResponseDelay = (TeammateExpectedResponseDelay) obj;
                    return cr3.a(this.header, teammateExpectedResponseDelay.header) && cr3.a(this.details, teammateExpectedResponseDelay.details);
                }
                return false;
            }

            @NotNull
            public final String getDetails() {
                return this.details;
            }

            @NotNull
            public final String getHeader() {
                return this.header;
            }

            public int hashCode() {
                return (this.header.hashCode() * 31) + this.details.hashCode();
            }

            @NotNull
            public String toString() {
                return "TeammateExpectedResponseDelay(header=" + this.header + ", details=" + this.details + ')';
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewConversationCard(@StringRes int i, boolean z, @NotNull ExpectedResponseDelay expectedResponseDelay, @StringRes int i2, @DrawableRes int i3, boolean z2, boolean z3, @NotNull NewConversationButtonStyle newConversationButtonStyle) {
            super(null);
            cr3.f(expectedResponseDelay, "expectedResponseDelay");
            cr3.f(newConversationButtonStyle, "newConversationButtonStyle");
            this.cardTitle = i;
            this.areTeammateElementsVisible = z;
            this.expectedResponseDelay = expectedResponseDelay;
            this.startConversationButtonText = i2;
            this.startConversationButtonIcon = i3;
            this.hasOlderConversations = z2;
            this.hasOlderUnreadConversations = z3;
            this.newConversationButtonStyle = newConversationButtonStyle;
        }

        public final int component1() {
            return this.cardTitle;
        }

        public final boolean component2() {
            return this.areTeammateElementsVisible;
        }

        @NotNull
        public final ExpectedResponseDelay component3() {
            return this.expectedResponseDelay;
        }

        public final int component4() {
            return this.startConversationButtonText;
        }

        public final int component5() {
            return this.startConversationButtonIcon;
        }

        public final boolean component6() {
            return this.hasOlderConversations;
        }

        public final boolean component7() {
            return this.hasOlderUnreadConversations;
        }

        @NotNull
        public final NewConversationButtonStyle component8() {
            return this.newConversationButtonStyle;
        }

        @NotNull
        public final NewConversationCard copy(@StringRes int i, boolean z, @NotNull ExpectedResponseDelay expectedResponseDelay, @StringRes int i2, @DrawableRes int i3, boolean z2, boolean z3, @NotNull NewConversationButtonStyle newConversationButtonStyle) {
            cr3.f(expectedResponseDelay, "expectedResponseDelay");
            cr3.f(newConversationButtonStyle, "newConversationButtonStyle");
            return new NewConversationCard(i, z, expectedResponseDelay, i2, i3, z2, z3, newConversationButtonStyle);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof NewConversationCard) {
                NewConversationCard newConversationCard = (NewConversationCard) obj;
                return this.cardTitle == newConversationCard.cardTitle && this.areTeammateElementsVisible == newConversationCard.areTeammateElementsVisible && cr3.a(this.expectedResponseDelay, newConversationCard.expectedResponseDelay) && this.startConversationButtonText == newConversationCard.startConversationButtonText && this.startConversationButtonIcon == newConversationCard.startConversationButtonIcon && this.hasOlderConversations == newConversationCard.hasOlderConversations && this.hasOlderUnreadConversations == newConversationCard.hasOlderUnreadConversations && this.newConversationButtonStyle == newConversationCard.newConversationButtonStyle;
            }
            return false;
        }

        public final boolean getAreTeammateElementsVisible() {
            return this.areTeammateElementsVisible;
        }

        public final int getCardTitle() {
            return this.cardTitle;
        }

        @NotNull
        public final ExpectedResponseDelay getExpectedResponseDelay() {
            return this.expectedResponseDelay;
        }

        public final boolean getHasOlderConversations() {
            return this.hasOlderConversations;
        }

        public final boolean getHasOlderUnreadConversations() {
            return this.hasOlderUnreadConversations;
        }

        @NotNull
        public final NewConversationButtonStyle getNewConversationButtonStyle() {
            return this.newConversationButtonStyle;
        }

        public final int getStartConversationButtonIcon() {
            return this.startConversationButtonIcon;
        }

        public final int getStartConversationButtonText() {
            return this.startConversationButtonText;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int i = this.cardTitle * 31;
            boolean z = this.areTeammateElementsVisible;
            int i2 = z;
            if (z != 0) {
                i2 = 1;
            }
            int hashCode = (((((((i + i2) * 31) + this.expectedResponseDelay.hashCode()) * 31) + this.startConversationButtonText) * 31) + this.startConversationButtonIcon) * 31;
            boolean z2 = this.hasOlderConversations;
            int i3 = z2;
            if (z2 != 0) {
                i3 = 1;
            }
            int i4 = (hashCode + i3) * 31;
            boolean z3 = this.hasOlderUnreadConversations;
            return ((i4 + (z3 ? 1 : z3 ? 1 : 0)) * 31) + this.newConversationButtonStyle.hashCode();
        }

        @NotNull
        public String toString() {
            return "NewConversationCard(cardTitle=" + this.cardTitle + ", areTeammateElementsVisible=" + this.areTeammateElementsVisible + ", expectedResponseDelay=" + this.expectedResponseDelay + ", startConversationButtonText=" + this.startConversationButtonText + ", startConversationButtonIcon=" + this.startConversationButtonIcon + ", hasOlderConversations=" + this.hasOlderConversations + ", hasOlderUnreadConversations=" + this.hasOlderUnreadConversations + ", newConversationButtonStyle=" + this.newConversationButtonStyle + ')';
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lio/intercom/android/sdk/homescreen/CardState$ShowPreviousConversationsCard;", "Lio/intercom/android/sdk/homescreen/CardState;", "()V", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class ShowPreviousConversationsCard extends CardState {
        @NotNull
        public static final ShowPreviousConversationsCard INSTANCE = new ShowPreviousConversationsCard();

        private ShowPreviousConversationsCard() {
            super(null);
        }
    }

    private CardState() {
    }

    public /* synthetic */ CardState(nf1 nf1Var) {
        this();
    }
}
