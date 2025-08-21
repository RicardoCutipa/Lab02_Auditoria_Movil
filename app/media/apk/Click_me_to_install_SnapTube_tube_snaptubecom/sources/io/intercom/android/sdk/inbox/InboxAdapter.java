package io.intercom.android.sdk.inbox;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.VisibleForTesting;
import androidx.recyclerview.widget.RecyclerView;
import io.intercom.android.sdk.Provider;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.identity.UserIdentity;
import io.intercom.android.sdk.models.TeamPresence;
import io.intercom.android.sdk.state.InboxState;
import io.intercom.android.sdk.state.State;
import io.intercom.android.sdk.store.Selectors;
import io.intercom.android.sdk.store.Store;
import io.intercom.android.sdk.utilities.TimeFormatter;
import io.intercom.android.sdk.views.InboxRowLayout;
import java.util.Locale;
/* loaded from: classes5.dex */
class InboxAdapter extends RecyclerView.Adapter {
    @VisibleForTesting
    static final int CONVERSATION = 0;
    @VisibleForTesting
    static final int LOADING = 1;
    private final Provider<AppConfig> appConfigProvider;
    private final ConversationClickListener conversationClickListener;
    private InboxState inboxState;
    private final LayoutInflater inflater;
    private final Store<State> store;
    private final TimeFormatter timeFormatter;
    private UserIdentity userIdentity;

    public InboxAdapter(LayoutInflater layoutInflater, ConversationClickListener conversationClickListener, Store<State> store, TimeFormatter timeFormatter, Provider<AppConfig> provider, UserIdentity userIdentity) {
        this.inflater = layoutInflater;
        this.conversationClickListener = conversationClickListener;
        this.store = store;
        this.timeFormatter = timeFormatter;
        this.appConfigProvider = provider;
        this.userIdentity = userIdentity;
        setHasStableIds(true);
    }

    private int conversationCount() {
        return this.inboxState.conversations().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        int i;
        int conversationCount = conversationCount();
        if (this.inboxState.status() == InboxState.Status.LOADING) {
            i = 1;
        } else {
            i = 0;
        }
        return conversationCount + i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        if (i == conversationCount()) {
            return -1L;
        }
        String id = this.inboxState.conversations().get(i).getId();
        if (!TextUtils.isEmpty(id) && TextUtils.isDigitsOnly(id)) {
            return Long.valueOf(id).longValue();
        }
        return id.hashCode();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (i == conversationCount()) {
            return 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.a0 a0Var, int i) {
        if (a0Var instanceof InboxRowViewHolder) {
            ((InboxRowViewHolder) a0Var).bindData(this.inboxState.conversations().get(i), this.userIdentity, this.appConfigProvider.get(), (TeamPresence) this.store.select(Selectors.TEAM_PRESENCE));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.a0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            InboxRowLayout inboxRowLayout = new InboxRowLayout(viewGroup.getContext());
            inboxRowLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            return new InboxRowViewHolder(inboxRowLayout, this.conversationClickListener, this.timeFormatter);
        } else if (i == 1) {
            return new LoadingViewHolder(this.inflater.inflate(R.layout.intercom_row_loading, viewGroup, false));
        } else {
            throw new RuntimeException(String.format(Locale.getDefault(), "View type %d not supported", Integer.valueOf(i)));
        }
    }

    public void setInboxState(InboxState inboxState) {
        this.inboxState = inboxState;
    }
}
