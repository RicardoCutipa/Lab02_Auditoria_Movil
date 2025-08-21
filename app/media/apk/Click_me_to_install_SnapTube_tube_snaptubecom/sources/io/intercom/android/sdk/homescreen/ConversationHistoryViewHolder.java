package io.intercom.android.sdk.homescreen;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.Group;
import io.intercom.android.sdk.Injector;
import io.intercom.android.sdk.Provider;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.databinding.IntercomConversationHistoryCardBinding;
import io.intercom.android.sdk.homescreen.CardState;
import io.intercom.android.sdk.homescreen.ConversationHistoryViewHolder;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.models.Conversation;
import io.intercom.android.sdk.utilities.ColorUtils;
import io.intercom.android.sdk.utilities.TimeFormatter;
import io.intercom.android.sdk.utilities.extensions.ViewExtensionsKt;
import io.intercom.android.sdk.views.InboxRowLayout;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lio/intercom/android/sdk/homescreen/ConversationHistoryViewHolder;", "Lio/intercom/android/sdk/homescreen/BaseConversationCardViewHolder;", "Landroid/view/View;", "itemView", "Lio/intercom/android/sdk/Provider;", "Lio/intercom/android/sdk/identity/AppConfig;", "appConfigProvider", "Lio/intercom/android/sdk/homescreen/HomeClickListener;", "homeClickListener", "<init>", "(Landroid/view/View;Lio/intercom/android/sdk/Provider;Lio/intercom/android/sdk/homescreen/HomeClickListener;)V", "Lio/intercom/android/sdk/homescreen/CardState$ConversationHistoryCard;", "conversationHistoryCard", "Lo/dd8;", "bind", "(Lio/intercom/android/sdk/homescreen/CardState$ConversationHistoryCard;)V", "Landroid/view/View;", "getItemView", "()Landroid/view/View;", "Lio/intercom/android/sdk/Provider;", "getAppConfigProvider", "()Lio/intercom/android/sdk/Provider;", "Lio/intercom/android/sdk/homescreen/HomeClickListener;", "getHomeClickListener", "()Lio/intercom/android/sdk/homescreen/HomeClickListener;", "Lio/intercom/android/sdk/databinding/IntercomConversationHistoryCardBinding;", "binding", "Lio/intercom/android/sdk/databinding/IntercomConversationHistoryCardBinding;", "getBinding", "()Lio/intercom/android/sdk/databinding/IntercomConversationHistoryCardBinding;", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public final class ConversationHistoryViewHolder extends BaseConversationCardViewHolder {
    @NotNull
    private final Provider<AppConfig> appConfigProvider;
    @NotNull
    private final IntercomConversationHistoryCardBinding binding;
    @NotNull
    private final HomeClickListener homeClickListener;
    @NotNull
    private final View itemView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConversationHistoryViewHolder(@NotNull View view, @NotNull Provider<AppConfig> provider, @NotNull HomeClickListener homeClickListener) {
        super(view, provider, homeClickListener);
        cr3.f(view, "itemView");
        cr3.f(provider, "appConfigProvider");
        cr3.f(homeClickListener, "homeClickListener");
        this.itemView = view;
        this.appConfigProvider = provider;
        this.homeClickListener = homeClickListener;
        IntercomConversationHistoryCardBinding bind = IntercomConversationHistoryCardBinding.bind(view);
        cr3.e(bind, "bind(itemView)");
        this.binding = bind;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bind$lambda-1$lambda-0  reason: not valid java name */
    public static final void m500bind$lambda1$lambda0(ConversationHistoryViewHolder conversationHistoryViewHolder, Conversation conversation, View view) {
        cr3.f(conversationHistoryViewHolder, "this$0");
        cr3.f(conversation, "$conversation");
        conversationHistoryViewHolder.getHomeClickListener().onConversationClicked(conversation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bind$lambda-2  reason: not valid java name */
    public static final void m501bind$lambda2(ConversationHistoryViewHolder conversationHistoryViewHolder, View view) {
        cr3.f(conversationHistoryViewHolder, "this$0");
        conversationHistoryViewHolder.getHomeClickListener().onSeePreviousClicked();
    }

    public final void bind(@NotNull CardState.ConversationHistoryCard conversationHistoryCard) {
        cr3.f(conversationHistoryCard, "conversationHistoryCard");
        this.binding.inboxLayout.removeAllViews();
        applyCardBorderStyle(this.binding.getRoot());
        for (final Conversation conversation : conversationHistoryCard.getRecentConversations()) {
            Context context = getBinding().getRoot().getContext();
            InboxRowLayout inboxRowLayout = new InboxRowLayout(context);
            inboxRowLayout.updateVerticalPadding(R.dimen.intercom_home_inbox_vertical_padding);
            inboxRowLayout.updateConversation(conversation, Injector.get().getUserIdentity(), this.appConfigProvider.get(), Injector.get().getStore().state().teamPresence(), new TimeFormatter(context, Injector.get().getTimeProvider()));
            inboxRowLayout.setTag(conversation);
            inboxRowLayout.setOnClickListener(new View.OnClickListener() { // from class: o.j51
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ConversationHistoryViewHolder.m500bind$lambda1$lambda0(ConversationHistoryViewHolder.this, conversation, view);
                }
            });
            getBinding().inboxLayout.addView(inboxRowLayout);
        }
        this.binding.seePrevious.setOnClickListener(new View.OnClickListener() { // from class: o.k51
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConversationHistoryViewHolder.m501bind$lambda2(ConversationHistoryViewHolder.this, view);
            }
        });
        if (conversationHistoryCard.getShowAllConversationsVisibility()) {
            Group group = this.binding.seePreviousLayout;
            cr3.e(group, "binding.seePreviousLayout");
            ViewExtensionsKt.show(group);
            ColorUtils.setTextColorPrimaryOrDark(this.binding.seePrevious, this.appConfigProvider.get());
            return;
        }
        Group group2 = this.binding.seePreviousLayout;
        cr3.e(group2, "binding.seePreviousLayout");
        ViewExtensionsKt.hide(group2);
    }

    @NotNull
    public final Provider<AppConfig> getAppConfigProvider() {
        return this.appConfigProvider;
    }

    @NotNull
    public final IntercomConversationHistoryCardBinding getBinding() {
        return this.binding;
    }

    @NotNull
    public final HomeClickListener getHomeClickListener() {
        return this.homeClickListener;
    }

    @NotNull
    public final View getItemView() {
        return this.itemView;
    }
}
