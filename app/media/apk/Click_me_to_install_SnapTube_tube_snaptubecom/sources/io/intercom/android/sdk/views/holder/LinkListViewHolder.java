package io.intercom.android.sdk.views.holder;

import android.view.View;
import android.view.ViewGroup;
import io.intercom.android.sdk.Provider;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.models.Part;
/* loaded from: classes5.dex */
public class LinkListViewHolder extends BlocksPartViewHolder {
    private final Provider<AppConfig> appConfigProvider;

    public LinkListViewHolder(View view, ConversationListener conversationListener, Provider<AppConfig> provider) {
        super(view, conversationListener, null);
        this.appConfigProvider = provider;
    }

    @Override // io.intercom.android.sdk.views.holder.ConversationPartViewHolder
    public void bind(Part part, ViewGroup viewGroup) {
        setUpHolderBlocks(part, this.cellLayout, this.bubble, viewGroup);
        if (this.networkAvatar != null) {
            showAvatar(part.getParticipant(), this.networkAvatar, this.appConfigProvider.get());
            updateAvatarMarginForCard(part);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // io.intercom.android.sdk.views.holder.BlocksPartViewHolder, android.view.View.OnLongClickListener
    public /* bridge */ /* synthetic */ boolean onLongClick(View view) {
        return super.onLongClick(view);
    }
}
