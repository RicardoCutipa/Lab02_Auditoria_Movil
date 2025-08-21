package io.intercom.android.sdk.store;

import io.intercom.android.sdk.actions.Action;
import io.intercom.android.sdk.state.MessengerState;
import io.intercom.android.sdk.store.Store;
/* loaded from: classes5.dex */
public class MessengerStateReducer implements Store.Reducer<MessengerState> {
    static final MessengerState INITIAL_STATE = MessengerState.create(false);

    /* renamed from: io.intercom.android.sdk.store.MessengerStateReducer$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$intercom$android$sdk$actions$Action$Type;

        static {
            int[] iArr = new int[Action.Type.values().length];
            $SwitchMap$io$intercom$android$sdk$actions$Action$Type = iArr;
            try {
                iArr[Action.Type.MESSENGER_OPENED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$intercom$android$sdk$actions$Action$Type[Action.Type.MESSENGER_CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // io.intercom.android.sdk.store.Store.Reducer
    public /* bridge */ /* synthetic */ MessengerState reduce(Action action, MessengerState messengerState) {
        return reduce2((Action<?>) action, messengerState);
    }

    /* renamed from: reduce  reason: avoid collision after fix types in other method */
    public MessengerState reduce2(Action<?> action, MessengerState messengerState) {
        int i = AnonymousClass1.$SwitchMap$io$intercom$android$sdk$actions$Action$Type[action.type().ordinal()];
        if (i != 1) {
            return i != 2 ? messengerState : MessengerState.create(false);
        }
        return MessengerState.create(true);
    }
}
