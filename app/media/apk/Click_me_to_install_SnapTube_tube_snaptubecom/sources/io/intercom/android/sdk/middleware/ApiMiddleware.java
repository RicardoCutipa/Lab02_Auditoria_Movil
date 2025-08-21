package io.intercom.android.sdk.middleware;

import androidx.annotation.NonNull;
import io.intercom.android.sdk.NotificationStatuses;
import io.intercom.android.sdk.Provider;
import io.intercom.android.sdk.actions.Action;
import io.intercom.android.sdk.actions.Actions;
import io.intercom.android.sdk.api.Api;
import io.intercom.android.sdk.models.Conversation;
import io.intercom.android.sdk.state.MessengerState;
import io.intercom.android.sdk.state.OverlayState;
import io.intercom.android.sdk.state.State;
import io.intercom.android.sdk.store.Selectors;
import io.intercom.android.sdk.store.Store;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes5.dex */
public class ApiMiddleware implements Store.Middleware<State> {
    private final Provider<Api> apiProvider;

    /* renamed from: io.intercom.android.sdk.middleware.ApiMiddleware$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$intercom$android$sdk$actions$Action$Type;

        static {
            int[] iArr = new int[Action.Type.values().length];
            $SwitchMap$io$intercom$android$sdk$actions$Action$Type = iArr;
            try {
                iArr[Action.Type.CONVERSATION_MARKED_AS_DISMISSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$intercom$android$sdk$actions$Action$Type[Action.Type.CONVERSATION_MARKED_AS_READ.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$intercom$android$sdk$actions$Action$Type[Action.Type.FETCH_INBOX_REQUEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$intercom$android$sdk$actions$Action$Type[Action.Type.FETCH_INBOX_BEFORE_DATE_REQUEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$intercom$android$sdk$actions$Action$Type[Action.Type.NEW_COMMENT_EVENT_RECEIVED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$intercom$android$sdk$actions$Action$Type[Action.Type.FETCH_CONVERSATION_SUCCESS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$io$intercom$android$sdk$actions$Action$Type[Action.Type.OPEN_PROGRAMMATIC_CAROUSEL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public ApiMiddleware(Provider<Api> provider) {
        this.apiProvider = provider;
    }

    private Api api() {
        return this.apiProvider.get();
    }

    private void fetchDataForCurrentScreen(Store<State> store, @NonNull String str) {
        if (shouldFetchUnreadConversations(store)) {
            api().getUnreadConversations();
        } else {
            api().getConversation(str, store.state().activeConversationState().getClientAssignedUuid());
        }
    }

    private void fetchProgrammaticCarousel(Store<State> store, @NonNull String str) {
        store.dispatch(Actions.programmaticCarouselLoading(str));
        api().fetchCarousel(str);
    }

    private boolean shouldFetchUnreadConversations(Store<State> store) {
        if ((((OverlayState) store.select(Selectors.OVERLAY)).resumedHostActivity() != null && !((MessengerState) store.select(Selectors.MESSENGER_STATE)).isOpened()) || ((Boolean) store.select(Selectors.APP_IS_BACKGROUNDED)).booleanValue()) {
            return true;
        }
        return false;
    }

    private boolean shouldRecordOpenedInteraction(Store<State> store, Conversation conversation) {
        String conversationId = store.state().activeConversationState().getConversationId();
        List asList = Arrays.asList(NotificationStatuses.DELIVERED_STATUS, NotificationStatuses.RENOTIFYING_STATUS);
        if (conversationId.equals(conversation.getId()) && asList.contains(conversation.getNotificationStatus())) {
            return true;
        }
        return false;
    }

    @Override // io.intercom.android.sdk.store.Store.Middleware
    public void dispatch(Store<State> store, Action<?> action, Store.NextDispatcher nextDispatcher) {
        nextDispatcher.dispatch(action);
        switch (AnonymousClass1.$SwitchMap$io$intercom$android$sdk$actions$Action$Type[action.type().ordinal()]) {
            case 1:
                api().markConversationAsDismissed(((Conversation) action.value()).getId());
                return;
            case 2:
                int size = ((OverlayState) store.select(Selectors.OVERLAY)).conversations().size();
                if (size == 1 && ((Integer) store.select(Selectors.UNREAD_COUNT)).intValue() > size) {
                    api().getUnreadConversations();
                    return;
                }
                return;
            case 3:
                api().getInbox();
                return;
            case 4:
                api().getInboxBefore(((Long) action.value()).longValue());
                return;
            case 5:
                fetchDataForCurrentScreen(store, (String) action.value());
                return;
            case 6:
                Conversation conversation = (Conversation) action.value();
                if (shouldRecordOpenedInteraction(store, conversation)) {
                    api().recordInteractions(conversation.getId(), new String[]{"opened"});
                    return;
                }
                return;
            case 7:
                fetchProgrammaticCarousel(store, (String) action.value());
                return;
            default:
                return;
        }
    }
}
