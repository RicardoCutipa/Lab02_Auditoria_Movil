package io.intercom.android.sdk.state;

import com.google.auto.value.AutoValue;
@AutoValue
/* loaded from: classes5.dex */
public abstract class MessengerState {
    public static MessengerState create(boolean z) {
        return new AutoValue_MessengerState(z);
    }

    public abstract boolean isOpened();
}
