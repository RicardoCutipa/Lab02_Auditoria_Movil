package io.intercom.android.sdk;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.intercom.twig.Twig;
import io.intercom.android.nexus.NexusClient;
import io.intercom.android.nexus.NexusConfig;
import io.intercom.android.nexus.NexusEvent;
import io.intercom.android.nexus.NexusEventType;
import io.intercom.android.nexus.NexusListener;
import io.intercom.android.sdk.actions.Actions;
import io.intercom.android.sdk.conversation.events.AdminIsTypingEvent;
import io.intercom.android.sdk.models.events.realtime.UserContentSeenByAdminEvent;
import io.intercom.android.sdk.state.State;
import io.intercom.android.sdk.store.Store;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import o.ee5;
import o.fe0;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class NexusWrapper extends NexusClient implements NexusListener {
    private static final String ADMIN_AVATAR = "adminAvatar";
    private static final String ADMIN_ID = "adminId";
    private static final String ADMIN_NAME = "adminName";
    private static final String CONVERSATION_ID = "conversationId";
    @Nullable
    private ScheduledFuture actionFuture;
    private final fe0 bus;
    private final long debouncePeriodMs;
    private final ScheduledExecutorService executor;
    private final Store<State> store;
    private final Twig twig;

    /* renamed from: io.intercom.android.sdk.NexusWrapper$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$io$intercom$android$nexus$NexusEventType;

        static {
            int[] iArr = new int[NexusEventType.values().length];
            $SwitchMap$io$intercom$android$nexus$NexusEventType = iArr;
            try {
                iArr[NexusEventType.AdminIsTyping.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$intercom$android$nexus$NexusEventType[NexusEventType.NewComment.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$intercom$android$nexus$NexusEventType[NexusEventType.UserContentSeenByAdmin.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$intercom$android$nexus$NexusEventType[NexusEventType.ConversationSeen.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public NexusWrapper(Twig twig, ee5 ee5Var, fe0 fe0Var, Store<State> store, long j) {
        super(twig, ee5Var);
        this.executor = Executors.newSingleThreadScheduledExecutor();
        this.twig = twig;
        this.bus = fe0Var;
        this.store = store;
        this.debouncePeriodMs = j;
    }

    private void logKnownEvent(NexusEvent nexusEvent) {
        Twig twig = this.twig;
        twig.internal("Nexus", "Received " + nexusEvent.getEventType() + " event");
    }

    private void removeCallbacks() {
        ScheduledFuture scheduledFuture = this.actionFuture;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
    }

    @Override // io.intercom.android.nexus.NexusClient
    public void connect(final NexusConfig nexusConfig, final boolean z) {
        if (nexusConfig.getEndpoints().isEmpty()) {
            this.twig.w("No realtime endpoints present so we can't connect", new Object[0]);
            return;
        }
        removeCallbacks();
        this.actionFuture = this.executor.schedule(new Runnable() { // from class: io.intercom.android.sdk.NexusWrapper.1
            @Override // java.lang.Runnable
            public void run() {
                NexusWrapper.this.connectNow(nexusConfig, z);
            }
        }, this.debouncePeriodMs, TimeUnit.MILLISECONDS);
    }

    @VisibleForTesting
    public void connectNow(NexusConfig nexusConfig, boolean z) {
        if (isConnected()) {
            return;
        }
        super.connect(nexusConfig, z);
        setTopics(Collections.singletonList("*"));
        addEventListener(this);
    }

    @Override // io.intercom.android.nexus.NexusClient
    public void disconnect() {
        removeCallbacks();
        this.actionFuture = this.executor.schedule(new Runnable() { // from class: io.intercom.android.sdk.NexusWrapper.2
            @Override // java.lang.Runnable
            public void run() {
                NexusWrapper.this.disconnectNow();
            }
        }, this.debouncePeriodMs, TimeUnit.MILLISECONDS);
    }

    @VisibleForTesting
    public void disconnectNow() {
        removeEventListener(this);
        super.disconnect();
    }

    @Override // io.intercom.android.nexus.NexusListener
    public void notifyEvent(NexusEvent nexusEvent) {
        String optString = nexusEvent.getEventData().optString(CONVERSATION_ID);
        int i = AnonymousClass3.$SwitchMap$io$intercom$android$nexus$NexusEventType[nexusEvent.getEventType().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        Twig twig = this.twig;
                        twig.internal("Nexus", "Unexpected event: " + nexusEvent.getEventType());
                        return;
                    }
                    logKnownEvent(nexusEvent);
                    this.store.dispatch(Actions.conversationMarkedAsRead(optString));
                    return;
                }
                logKnownEvent(nexusEvent);
                this.bus.post(new UserContentSeenByAdminEvent(optString));
                return;
            }
            logKnownEvent(nexusEvent);
            this.store.dispatch(Actions.newCommentEventReceived(optString));
            return;
        }
        logKnownEvent(nexusEvent);
        this.bus.post(new AdminIsTypingEvent(nexusEvent.getEventData().optString(ADMIN_ID), optString, nexusEvent.getEventData().optString(ADMIN_NAME), nexusEvent.getEventData().optString(ADMIN_AVATAR)));
    }

    @Override // io.intercom.android.nexus.NexusListener
    public void onConnect() {
    }

    @Override // io.intercom.android.nexus.NexusListener
    public void onConnectFailed() {
    }

    @Override // io.intercom.android.nexus.NexusListener
    public void onShutdown() {
    }
}
