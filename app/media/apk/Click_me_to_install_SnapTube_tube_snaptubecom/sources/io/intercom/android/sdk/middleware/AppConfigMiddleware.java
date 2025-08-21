package io.intercom.android.sdk.middleware;

import io.intercom.android.sdk.Provider;
import io.intercom.android.sdk.actions.Action;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.models.BaseResponse;
import io.intercom.android.sdk.state.State;
import io.intercom.android.sdk.store.Store;
import o.fe0;
/* loaded from: classes5.dex */
public class AppConfigMiddleware implements Store.Middleware<State> {
    private final Provider<AppConfig> appConfigProvider;
    private final fe0 bus;

    /* renamed from: io.intercom.android.sdk.middleware.AppConfigMiddleware$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$intercom$android$sdk$actions$Action$Type;

        static {
            int[] iArr = new int[Action.Type.values().length];
            $SwitchMap$io$intercom$android$sdk$actions$Action$Type = iArr;
            try {
                iArr[Action.Type.BASE_RESPONSE_RECEIVED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$intercom$android$sdk$actions$Action$Type[Action.Type.HARD_RESET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public AppConfigMiddleware(Provider<AppConfig> provider, fe0 fe0Var) {
        this.appConfigProvider = provider;
        this.bus = fe0Var;
    }

    @Override // io.intercom.android.sdk.store.Store.Middleware
    public void dispatch(Store<State> store, Action<?> action, Store.NextDispatcher nextDispatcher) {
        nextDispatcher.dispatch(action);
        int i = AnonymousClass1.$SwitchMap$io$intercom$android$sdk$actions$Action$Type[action.type().ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.appConfigProvider.get().reset();
                return;
            }
            return;
        }
        this.appConfigProvider.get().update(((BaseResponse) action.value()).getConfig(), this.bus);
    }
}
