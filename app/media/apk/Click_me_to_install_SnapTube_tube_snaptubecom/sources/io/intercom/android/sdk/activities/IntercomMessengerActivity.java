package io.intercom.android.sdk.activities;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.intercom.twig.Twig;
import io.intercom.android.sdk.Injector;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.actions.Actions;
import io.intercom.android.sdk.conversation.ConversationFragment;
import io.intercom.android.sdk.helpcenter.articles.ArticleStatsArguments;
import io.intercom.android.sdk.helpcenter.collections.IntercomHelpCenterActivity;
import io.intercom.android.sdk.homescreen.HomeClickListener;
import io.intercom.android.sdk.homescreen.HomeFragment;
import io.intercom.android.sdk.inbox.InboxFragment;
import io.intercom.android.sdk.logger.LumberMill;
import io.intercom.android.sdk.metrics.MetricTracker;
import io.intercom.android.sdk.models.Conversation;
import io.intercom.android.sdk.models.LastParticipatingAdmin;
import io.intercom.android.sdk.models.Part;
import io.intercom.android.sdk.models.Participant;
import io.intercom.android.sdk.state.State;
import io.intercom.android.sdk.store.Store;
import io.intercom.android.sdk.utilities.BackgroundUtils;
import io.intercom.android.sdk.utilities.TimeFormatter;
import java.util.Collections;
import java.util.List;
/* loaded from: classes5.dex */
public class IntercomMessengerActivity extends IntercomBaseActivity implements InboxFragment.Listener, ConversationFragment.Listener, HomeClickListener {
    static final String ARTICLE_ARGS = "articleArgs";
    static final String LAST_PARTICIPANT = "last_participant";
    @VisibleForTesting
    static final String PARCEL_CONVERSATION_ID = "parcel_conversation_id";
    @VisibleForTesting
    static final String PARCEL_INITIAL_MESSAGE = "parcel_initial_message";
    static final String SHOW_HOME_SCREEN = "showHomeScreen";
    static final String SHOW_INBOX = "showInbox";
    View background;
    @VisibleForTesting
    ValueAnimator colorAnimation;
    private View containerView;
    private HomeFragment homeFragment;
    private InboxFragment inboxFragment;
    private MetricTracker metricTracker;
    private Store<State> store;
    private final Twig twig = LumberMill.getLogger();

    private void animateBackgroundColor() {
        this.background = getWindow().getDecorView();
        BackgroundUtils.animateBackground(ContextCompat.getColor(this, 17170445), ContextCompat.getColor(this, R.color.intercom_transparent_black), 200, this.background, new AnimatorListenerAdapter() { // from class: io.intercom.android.sdk.activities.IntercomMessengerActivity.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                IntercomMessengerActivity.this.background.post(new Runnable() { // from class: io.intercom.android.sdk.activities.IntercomMessengerActivity.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        IntercomMessengerActivity.this.animateSdkWindowIn();
                    }
                });
            }
        });
    }

    private void applyBackOrCloseMessenger() {
        if (getSupportFragmentManager().getBackStackEntryCount() == 0) {
            this.metricTracker.closedMessengerBackButton();
            closeMessenger();
            return;
        }
        trackMoveToConversationListMetric();
        hideKeyboard();
        super.onBackPressed();
    }

    private void closeMessenger() {
        hideKeyboard();
        showBackgroundColour();
        this.containerView.animate().y(getWindow().getDecorView().getHeight()).setInterpolator(new OvershootInterpolator()).setDuration(600L).start();
        fadeOutBackground();
    }

    private void displayConversation(String str, LastParticipatingAdmin lastParticipatingAdmin, boolean z, boolean z2, String str2, ArticleStatsArguments articleStatsArguments) {
        displayConversation(str, lastParticipatingAdmin, z, z2, str2, Collections.emptyList(), articleStatsArguments);
    }

    private void displayFragment(Fragment fragment, String str, boolean z) {
        Twig twig = this.twig;
        twig.internal("frag", "displaying " + fragment);
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        beginTransaction.replace(R.id.inbox_fragment, fragment, str);
        if (z) {
            Twig twig2 = this.twig;
            twig2.internal("frag", "adding " + fragment + " to the back stack");
            beginTransaction.addToBackStack(str);
        }
        beginTransaction.commitAllowingStateLoss();
    }

    private void fadeOutBackground() {
        int color = ContextCompat.getColor(this, 17170445);
        ValueAnimator ofObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(ContextCompat.getColor(this, R.color.intercom_transparent_black)), Integer.valueOf(color));
        this.colorAnimation = ofObject;
        ofObject.setDuration(300L);
        this.colorAnimation.setStartDelay(100L);
        this.colorAnimation.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: io.intercom.android.sdk.activities.IntercomMessengerActivity.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                IntercomMessengerActivity.this.background.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        this.colorAnimation.addListener(new AnimatorListenerAdapter() { // from class: io.intercom.android.sdk.activities.IntercomMessengerActivity.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                IntercomMessengerActivity.this.finish();
                IntercomMessengerActivity.this.overridePendingTransition(0, 0);
            }
        });
        this.colorAnimation.start();
    }

    private LastParticipatingAdmin getLastParticipatingAdmin(Conversation conversation) {
        LastParticipatingAdmin lastParticipatingAdmin = conversation.getLastParticipatingAdmin();
        if (LastParticipatingAdmin.isNull(lastParticipatingAdmin)) {
            return LastParticipatingAdmin.NONE;
        }
        return lastParticipatingAdmin;
    }

    private int getScreenHeight() {
        return findViewById(16908290).getMeasuredHeight();
    }

    private boolean hasLoadedFragment(String str) {
        if (getSupportFragmentManager().findFragmentByTag(str) != null) {
            return true;
        }
        return false;
    }

    private void hideKeyboard() {
        View currentFocus = getCurrentFocus();
        if (currentFocus != null) {
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    public static Intent openComposer(Context context, String str) {
        Intent putExtra = new Intent(context, IntercomMessengerActivity.class).setFlags(268435456).putExtra(SHOW_INBOX, false);
        if (!TextUtils.isEmpty(str)) {
            putExtra.putExtra(PARCEL_INITIAL_MESSAGE, str);
        }
        return putExtra;
    }

    public static Intent openComposerFromArticle(Context context, ArticleStatsArguments articleStatsArguments) {
        return new Intent(context, IntercomMessengerActivity.class).setFlags(268435456).putExtra(ARTICLE_ARGS, articleStatsArguments).putExtra(SHOW_INBOX, false);
    }

    public static Intent openConversation(Context context, String str, LastParticipatingAdmin lastParticipatingAdmin) {
        Intent putExtra = new Intent(context, IntercomMessengerActivity.class).setFlags(268435456).putExtra(SHOW_INBOX, false);
        if (!TextUtils.isEmpty(str)) {
            putExtra.putExtra(PARCEL_CONVERSATION_ID, str);
        }
        if (!LastParticipatingAdmin.isNull(lastParticipatingAdmin)) {
            putExtra.putExtra(LAST_PARTICIPANT, lastParticipatingAdmin);
        }
        putExtra.setExtrasClassLoader(LastParticipatingAdmin.class.getClassLoader());
        return putExtra;
    }

    public static Intent openHomeScreen(Context context) {
        return new Intent(context, IntercomMessengerActivity.class).setFlags(268435456).putExtra(SHOW_HOME_SCREEN, true);
    }

    public static Intent openInbox(Context context) {
        return new Intent(context, IntercomMessengerActivity.class).setFlags(268435456).putExtra(SHOW_INBOX, true);
    }

    private void showBackgroundColour() {
        this.background.setBackgroundResource(R.color.intercom_transparent_black);
    }

    private void showMessenger() {
        LastParticipatingAdmin lastParticipatingAdmin;
        ArticleStatsArguments articleStatsArguments;
        String str;
        String str2;
        boolean z;
        boolean z2;
        Bundle extras = getIntent().getExtras();
        LastParticipatingAdmin lastParticipatingAdmin2 = LastParticipatingAdmin.NULL;
        ArticleStatsArguments articleStatsArguments2 = new ArticleStatsArguments();
        if (extras != null) {
            extras.setClassLoader(Part.class.getClassLoader());
            String string = extras.getString(PARCEL_CONVERSATION_ID, "");
            String string2 = extras.getString(PARCEL_INITIAL_MESSAGE, "");
            z = extras.getBoolean(SHOW_HOME_SCREEN);
            z2 = extras.getBoolean(SHOW_INBOX);
            if (extras.containsKey(ARTICLE_ARGS)) {
                articleStatsArguments2 = (ArticleStatsArguments) extras.getParcelable(ARTICLE_ARGS);
            }
            if (extras.containsKey(LAST_PARTICIPANT)) {
                lastParticipatingAdmin2 = (LastParticipatingAdmin) extras.getParcelable(LAST_PARTICIPANT);
            }
            lastParticipatingAdmin = lastParticipatingAdmin2;
            articleStatsArguments = articleStatsArguments2;
            str2 = string2;
            str = string;
        } else {
            lastParticipatingAdmin = lastParticipatingAdmin2;
            articleStatsArguments = articleStatsArguments2;
            str = "";
            str2 = str;
            z = false;
            z2 = false;
        }
        if (z) {
            displayFragment(this.homeFragment, HomeFragment.class.getName(), false);
        } else if (z2) {
            displayFragment(this.inboxFragment, InboxFragment.class.getName(), false);
        } else {
            displayConversation(str, lastParticipatingAdmin, false, false, str2, articleStatsArguments);
        }
        animateBackgroundColor();
    }

    private void trackMoveToConversationListMetric() {
        ConversationFragment existingConversationFragment = getExistingConversationFragment();
        if (existingConversationFragment != null) {
            String conversationId = existingConversationFragment.getConversationId();
            if (TextUtils.isEmpty(conversationId)) {
                this.metricTracker.openConversationsListFromNewConversation();
            } else {
                this.metricTracker.openConversationsListFromConversation(conversationId);
            }
        }
    }

    public void animateSdkWindowIn() {
        this.containerView.setVisibility(0);
        this.containerView.setY(getScreenHeight());
        this.containerView.animate().y(0.0f).setInterpolator(new OvershootInterpolator(0.6f)).setDuration(350L).setListener(new AnimatorListenerAdapter() { // from class: io.intercom.android.sdk.activities.IntercomMessengerActivity.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                IntercomMessengerActivity.this.hideBackgroundColor();
                ConversationFragment existingConversationFragment = IntercomMessengerActivity.this.getExistingConversationFragment();
                if (existingConversationFragment != null) {
                    existingConversationFragment.sdkWindowFinishedAnimating();
                }
            }
        }).start();
    }

    @Nullable
    public ConversationFragment getExistingConversationFragment() {
        return (ConversationFragment) getSupportFragmentManager().findFragmentByTag(ConversationFragment.class.getName());
    }

    public void hideBackgroundColor() {
        this.background.setBackgroundResource(R.color.intercom_full_transparent_full_black);
    }

    @Override // io.intercom.android.sdk.homescreen.HomeClickListener
    public void onArticleSearchClicked() {
        this.metricTracker.clickedSearchBrowseCard();
        startActivity(IntercomHelpCenterActivity.buildIntent(this, Collections.emptyList(), "search_browse"));
    }

    @Override // io.intercom.android.sdk.inbox.InboxFragment.Listener, io.intercom.android.sdk.conversation.ConversationFragment.Listener
    public void onBackClicked() {
        if (hasLoadedFragment(HomeFragment.class.getName())) {
            applyBackOrCloseMessenger();
            return;
        }
        trackMoveToConversationListMetric();
        hideKeyboard();
        displayFragment(this.homeFragment, HomeFragment.class.getName(), false);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ConversationFragment existingConversationFragment = getExistingConversationFragment();
        if (existingConversationFragment != null && existingConversationFragment.shouldHandleOnBackPressed()) {
            existingConversationFragment.handleOnBackPressed();
        } else {
            applyBackOrCloseMessenger();
        }
    }

    @Override // io.intercom.android.sdk.homescreen.HomeClickListener
    public void onCloseClicked() {
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.containerView.setY(0.0f);
        this.containerView.getLayoutParams().height = -1;
    }

    @Override // io.intercom.android.sdk.homescreen.HomeClickListener
    public void onConversationClicked(Conversation conversation) {
        this.metricTracker.openedConversationFromHomeScreen(conversation.getId());
        displayFragment(ConversationFragment.newInstance(conversation.getId(), getLastParticipatingAdmin(conversation), conversation.isRead(), "", conversation.getGroupConversationParticipants(), "", new ArticleStatsArguments()), ConversationFragment.class.getName(), true);
    }

    @Override // io.intercom.android.sdk.inbox.InboxFragment.Listener
    public void onConversationSelected(Conversation conversation) {
        LastParticipatingAdmin lastParticipatingAdmin = getLastParticipatingAdmin(conversation);
        TimeFormatter timeFormatter = new TimeFormatter(this, Injector.get().getTimeProvider());
        displayConversation(conversation.getId(), lastParticipatingAdmin, conversation.isRead(), true, "", conversation.getGroupConversationParticipants(), new ArticleStatsArguments());
        this.metricTracker.openConversationFromConversationList(conversation.getId(), Injector.get().getStore().state().teamPresence().getOfficeHours().isEmpty(), lastParticipatingAdmin.isActive(), timeFormatter.getLastActiveMinutes(lastParticipatingAdmin.getLastActiveAt()));
    }

    @Override // io.intercom.android.sdk.activities.IntercomBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.intercom_messenger_activity_layout);
        this.homeFragment = HomeFragment.newInstance();
        this.inboxFragment = new InboxFragment();
        View findViewById = findViewById(R.id.messenger_container);
        this.containerView = findViewById;
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
        getFragmentManager().executePendingTransactions();
        showMessenger();
        Injector injector = Injector.get();
        this.metricTracker = injector.getMetricTracker();
        this.store = injector.getStore();
    }

    @Override // io.intercom.android.sdk.homescreen.HomeClickListener
    public void onNewConversationClicked() {
        this.metricTracker.openedNewConversationFromHomeScreen();
        displayFragment(ConversationFragment.newInstance("", LastParticipatingAdmin.NULL, false, "", Collections.emptyList(), "", new ArticleStatsArguments()), ConversationFragment.class.getName(), true);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.store.dispatch(Actions.messengerClosed());
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.store.dispatch(Actions.messengerOpened());
    }

    @Override // io.intercom.android.sdk.homescreen.HomeClickListener
    public void onSeePreviousClicked() {
        displayFragment(this.inboxFragment, InboxFragment.class.getName(), true);
    }

    @Override // io.intercom.android.sdk.conversation.ConversationFragment.Listener
    public void onStartAnotherConversation(String str) {
        displayFragment(ConversationFragment.newInstance("", LastParticipatingAdmin.NULL, false, "", Collections.emptyList(), str, null), ConversationFragment.class.getName(), false);
    }

    @Override // io.intercom.android.sdk.inbox.InboxFragment.Listener, io.intercom.android.sdk.conversation.ConversationFragment.Listener
    public void onToolbarCloseClicked() {
        this.metricTracker.closedMessengerCloseButton();
        closeMessenger();
    }

    private void displayConversation(String str, LastParticipatingAdmin lastParticipatingAdmin, boolean z, boolean z2, String str2, List<Participant> list, ArticleStatsArguments articleStatsArguments) {
        displayFragment(ConversationFragment.newInstance(str, lastParticipatingAdmin, z, str2, list, "", articleStatsArguments), ConversationFragment.class.getName(), z2);
    }
}
