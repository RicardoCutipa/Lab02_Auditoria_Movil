package io.intercom.android.sdk.inbox;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.identity.UserIdentity;
import io.intercom.android.sdk.models.Conversation;
import io.intercom.android.sdk.models.TeamPresence;
import io.intercom.android.sdk.utilities.TimeFormatter;
import io.intercom.android.sdk.views.InboxRowLayout;
/* loaded from: classes5.dex */
class InboxRowViewHolder extends RecyclerView.a0 implements View.OnClickListener {
    private final ConversationClickListener conversationClickListener;
    private final InboxRowLayout inboxRowLayout;
    private final TimeFormatter timeFormatter;

    public InboxRowViewHolder(InboxRowLayout inboxRowLayout, ConversationClickListener conversationClickListener, TimeFormatter timeFormatter) {
        super(inboxRowLayout);
        this.conversationClickListener = conversationClickListener;
        this.timeFormatter = timeFormatter;
        inboxRowLayout.setOnClickListener(this);
        this.inboxRowLayout = inboxRowLayout;
    }

    public void bindData(Conversation conversation, UserIdentity userIdentity, AppConfig appConfig, TeamPresence teamPresence) {
        this.inboxRowLayout.updateConversation(conversation, userIdentity, appConfig, teamPresence, this.timeFormatter);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int adapterPosition = getAdapterPosition();
        if (adapterPosition != -1) {
            this.conversationClickListener.onConversationClicked(adapterPosition);
        }
    }
}
