package io.intercom.android.sdk.inbox;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ProgressBar;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.intercom.twig.Twig;
import io.intercom.android.sdk.Injector;
import io.intercom.android.sdk.Provider;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.actions.Actions;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.imageloader.WallpaperLoader;
import io.intercom.android.sdk.logger.LumberMill;
import io.intercom.android.sdk.models.Conversation;
import io.intercom.android.sdk.state.InboxState;
import io.intercom.android.sdk.state.State;
import io.intercom.android.sdk.store.Selectors;
import io.intercom.android.sdk.store.Store;
import io.intercom.android.sdk.utilities.Phrase;
import io.intercom.android.sdk.utilities.StoreUtils;
import io.intercom.android.sdk.utilities.TimeFormatter;
import io.intercom.android.sdk.utilities.ViewUtils;
import io.intercom.android.sdk.utilities.WindowUtils;
import io.intercom.android.sdk.views.EndlessRecyclerScrollListener;
import io.intercom.android.sdk.views.EndlessScrollListener;
import io.intercom.android.sdk.views.IntercomErrorView;
import io.intercom.android.sdk.views.IntercomToolbar;
import java.util.List;
/* loaded from: classes5.dex */
public class InboxFragment extends Fragment implements ConversationClickListener, EndlessScrollListener, IntercomToolbar.Listener, Store.Subscriber<InboxState> {
    private static final int FADE_DURATION_MS = 150;
    private InboxAdapter adapter;
    private Provider<AppConfig> appConfigProvider;
    private EndlessRecyclerScrollListener endlessRecyclerScrollListener;
    private IntercomErrorView inboxErrorView;
    @VisibleForTesting
    RecyclerView inboxView;
    private IntercomToolbar intercomToolbar;
    private LinearLayoutManager layoutManager;
    private ProgressBar progressBar;
    private View rootView;
    private Store<State> store;
    @Nullable
    private Store.Subscription subscription;
    private WallpaperLoader wallpaperLoader;
    Listener listener = Listener.EMPTY;
    private final Twig twig = LumberMill.getLogger();

    /* renamed from: io.intercom.android.sdk.inbox.InboxFragment$4  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$io$intercom$android$sdk$state$InboxState$Status;

        static {
            int[] iArr = new int[InboxState.Status.values().length];
            $SwitchMap$io$intercom$android$sdk$state$InboxState$Status = iArr;
            try {
                iArr[InboxState.Status.INITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$intercom$android$sdk$state$InboxState$Status[InboxState.Status.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$intercom$android$sdk$state$InboxState$Status[InboxState.Status.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$intercom$android$sdk$state$InboxState$Status[InboxState.Status.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes5.dex */
    public interface Listener {
        public static final Listener EMPTY = new Listener() { // from class: io.intercom.android.sdk.inbox.InboxFragment.Listener.1
            @Override // io.intercom.android.sdk.inbox.InboxFragment.Listener, io.intercom.android.sdk.conversation.ConversationFragment.Listener
            public void onBackClicked() {
            }

            @Override // io.intercom.android.sdk.inbox.InboxFragment.Listener
            public void onConversationSelected(Conversation conversation) {
            }

            @Override // io.intercom.android.sdk.inbox.InboxFragment.Listener, io.intercom.android.sdk.conversation.ConversationFragment.Listener
            public void onToolbarCloseClicked() {
            }
        };

        void onBackClicked();

        void onConversationSelected(Conversation conversation);

        void onToolbarCloseClicked();
    }

    private void animateHeaderIn() {
        this.intercomToolbar.findViewById(R.id.intercom_toolbar_title).startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.intercom_profile_slide_in));
    }

    private void displayEmptyView() {
        this.inboxErrorView.setTitle(R.string.intercom_no_conversations);
        this.inboxErrorView.setSubtitle(Phrase.from(getContext(), R.string.intercom_empty_conversations).put("name", this.appConfigProvider.get().getName()).format());
        this.inboxErrorView.setActionButtonVisibility(8);
        this.inboxErrorView.setVisibility(0);
        this.inboxView.setVisibility(8);
        this.progressBar.setVisibility(8);
    }

    private void displayErrorView() {
        this.inboxErrorView.setTitle(R.string.intercom_inbox_error_state_title);
        this.inboxErrorView.setSubtitle(R.string.intercom_failed_to_load_conversation);
        this.inboxErrorView.setActionButtonText(R.string.intercom_retry);
        this.inboxErrorView.setActionButtonVisibility(0);
        this.inboxErrorView.setVisibility(0);
        this.inboxView.setVisibility(8);
        this.progressBar.setVisibility(8);
    }

    private void displayInbox() {
        this.inboxView.setVisibility(0);
        this.inboxErrorView.setVisibility(8);
        this.progressBar.setVisibility(8);
    }

    private void displayLoadingView() {
        this.inboxErrorView.setVisibility(8);
        this.inboxView.setVisibility(8);
        this.progressBar.setVisibility(0);
    }

    private void fadeOutInbox(Animator.AnimatorListener animatorListener) {
        this.intercomToolbar.fadeOutTitle(150);
        this.inboxView.animate().alpha(0.0f).setDuration(150L).setListener(animatorListener).start();
    }

    private boolean isInboundMessageEnabled() {
        return this.appConfigProvider.get().isInboundMessages();
    }

    private void setColorScheme() {
        AppConfig appConfig = this.appConfigProvider.get();
        appConfig.getPrimaryColor();
        this.intercomToolbar.setBackgroundColor(appConfig.getSecondaryColor());
    }

    private void setToolbarTitle() {
        this.intercomToolbar.setTitle(getString(R.string.intercom_conversations));
        animateHeaderIn();
    }

    private void setUpRecyclerView() {
        RecyclerView recyclerView = (RecyclerView) this.rootView.findViewById(R.id.inbox_recycler_view);
        this.inboxView = recyclerView;
        recyclerView.setLayoutManager(this.layoutManager);
        this.inboxView.addOnScrollListener(this.endlessRecyclerScrollListener);
        this.inboxView.setAdapter(this.adapter);
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(getContext(), 1);
        dividerItemDecoration.setDrawable(ContextCompat.getDrawable(getContext(), R.drawable.intercom_list_divider));
        this.inboxView.addItemDecoration(dividerItemDecoration);
    }

    private void setUpToolbar() {
        IntercomToolbar intercomToolbar = (IntercomToolbar) this.rootView.findViewById(R.id.intercom_toolbar);
        this.intercomToolbar = intercomToolbar;
        intercomToolbar.updateToolbarSize();
        this.intercomToolbar.updateToolbarColors(this.appConfigProvider.get());
        this.intercomToolbar.setListener(this);
        this.intercomToolbar.setSubtitleVisibility(8);
        this.intercomToolbar.setLeftNavigationItemVisibility(0);
        setToolbarTitle();
        View findViewById = this.rootView.findViewById(R.id.intercom_inbox_content);
        findViewById.setPadding(findViewById.getPaddingLeft(), findViewById.getPaddingTop() + WindowUtils.getStatusBarHeight(getResources()), findViewById.getPaddingRight(), findViewById.getPaddingBottom());
        WallpaperLoader create = WallpaperLoader.create(getContext(), this.appConfigProvider);
        this.wallpaperLoader = create;
        this.intercomToolbar.loadWallpaper(create);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            this.listener = (Listener) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context + " must implement InboxFragment.Listener");
        }
    }

    @Override // io.intercom.android.sdk.views.IntercomToolbar.Listener
    public void onCloseClicked() {
        this.listener.onToolbarCloseClicked();
    }

    @Override // io.intercom.android.sdk.inbox.ConversationClickListener
    public void onConversationClicked(int i) {
        final Conversation conversation = this.store.state().inboxState().conversations().get(i);
        fadeOutInbox(new AnimatorListenerAdapter() { // from class: io.intercom.android.sdk.inbox.InboxFragment.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                InboxFragment.this.listener.onConversationSelected(conversation);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Injector injector = Injector.get();
        this.store = injector.getStore();
        this.appConfigProvider = injector.getAppConfigProvider();
        FragmentActivity activity = getActivity();
        this.adapter = new InboxAdapter(LayoutInflater.from(activity), this, this.store, new TimeFormatter(activity, injector.getTimeProvider()), this.appConfigProvider, injector.getUserIdentity());
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(activity);
        this.layoutManager = linearLayoutManager;
        this.endlessRecyclerScrollListener = new EndlessRecyclerScrollListener(linearLayoutManager, this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.twig.internal("inbox frag", "creating view for fragment");
        View view = this.rootView;
        if (view == null) {
            View inflate = layoutInflater.inflate(R.layout.intercom_fragment_inbox, viewGroup, false);
            this.rootView = inflate;
            this.progressBar = (ProgressBar) inflate.findViewById(R.id.progress_bar);
            setUpRecyclerView();
            IntercomErrorView intercomErrorView = (IntercomErrorView) this.rootView.findViewById(R.id.error_layout_inbox);
            this.inboxErrorView = intercomErrorView;
            intercomErrorView.setActionButtonTextColor(this.appConfigProvider.get().getPrimaryColor());
            this.inboxErrorView.setActionButtonClickListener(new View.OnClickListener() { // from class: io.intercom.android.sdk.inbox.InboxFragment.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    InboxFragment.this.store.dispatch(Actions.fetchInboxRequest());
                }
            });
            setUpToolbar();
            AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: io.intercom.android.sdk.inbox.InboxFragment.2
                @Override // java.lang.Runnable
                public void run() {
                    InboxFragment.this.store.dispatch(Actions.fetchInboxRequest());
                }
            });
        } else {
            ViewGroup viewGroup2 = (ViewGroup) view.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(this.rootView);
            }
            setToolbarTitle();
            this.inboxView.setAdapter(this.adapter);
            this.inboxView.scheduleLayoutAnimation();
        }
        return this.rootView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.intercomToolbar.closeWallpaperLoader(this.wallpaperLoader);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.listener = Listener.EMPTY;
    }

    @Override // io.intercom.android.sdk.views.IntercomToolbar.Listener
    public void onInboxClicked() {
        this.listener.onBackClicked();
    }

    @Override // io.intercom.android.sdk.views.EndlessScrollListener
    public void onLoadMore() {
        boolean z;
        InboxState inboxState = this.store.state().inboxState();
        List<Conversation> conversations = inboxState.conversations();
        if (conversations.size() <= 3) {
            z = true;
        } else {
            z = false;
        }
        if (inboxState.status() != InboxState.Status.LOADING && !z) {
            this.store.dispatch(Actions.fetchInboxBeforeDateRequest(conversations.get(conversations.size() - 1).getLastPart().getCreatedAt()));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        this.store.dispatch(Actions.inboxOpened());
        this.inboxView.setAlpha(1.0f);
        setColorScheme();
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.subscription = this.store.subscribeToChanges(Selectors.INBOX, this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        StoreUtils.safeUnsubscribe(this.subscription);
        super.onStop();
    }

    @Override // io.intercom.android.sdk.views.IntercomToolbar.Listener
    public void onToolbarClicked() {
    }

    @Override // io.intercom.android.sdk.views.EndlessScrollListener
    public void setOverScrollColour() {
        ViewUtils.setOverScrollColour(this.inboxView, this.appConfigProvider.get().getPrimaryColor());
    }

    @Override // io.intercom.android.sdk.store.Store.Subscriber
    public void onStateChange(InboxState inboxState) {
        this.adapter.setInboxState(inboxState);
        this.adapter.notifyDataSetChanged();
        this.endlessRecyclerScrollListener.setMorePagesAvailable(inboxState.hasMorePages());
        if (!isAdded() || getView() == null) {
            return;
        }
        int i = AnonymousClass4.$SwitchMap$io$intercom$android$sdk$state$InboxState$Status[inboxState.status().ordinal()];
        if (i == 1) {
            displayLoadingView();
        } else if (i == 2) {
            if (inboxState.conversations().isEmpty()) {
                displayLoadingView();
            } else {
                displayInbox();
            }
        } else if (i != 3) {
            displayErrorView();
        } else {
            if (this.layoutManager.findFirstCompletelyVisibleItemPosition() == 0) {
                this.layoutManager.scrollToPosition(0);
            }
            if (inboxState.conversations().isEmpty()) {
                displayEmptyView();
            } else {
                displayInbox();
            }
        }
    }
}
