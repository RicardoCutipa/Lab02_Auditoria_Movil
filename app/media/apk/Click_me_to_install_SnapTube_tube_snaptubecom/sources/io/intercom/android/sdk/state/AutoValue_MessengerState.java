package io.intercom.android.sdk.state;
/* loaded from: classes5.dex */
final class AutoValue_MessengerState extends MessengerState {
    private final boolean opened;

    public AutoValue_MessengerState(boolean z) {
        this.opened = z;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof MessengerState) && this.opened == ((MessengerState) obj).isOpened()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        if (this.opened) {
            i = 1231;
        } else {
            i = 1237;
        }
        return i ^ 1000003;
    }

    @Override // io.intercom.android.sdk.state.MessengerState
    public boolean isOpened() {
        return this.opened;
    }

    public String toString() {
        return "MessengerState{opened=" + this.opened + "}";
    }
}
