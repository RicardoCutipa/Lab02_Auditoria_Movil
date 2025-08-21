package io.intercom.android.sdk.models;
/* loaded from: classes5.dex */
final class AutoValue_ComposerState extends ComposerState {
    private final boolean visible;

    public AutoValue_ComposerState(boolean z) {
        this.visible = z;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof ComposerState) && this.visible == ((ComposerState) obj).isVisible()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        if (this.visible) {
            i = 1231;
        } else {
            i = 1237;
        }
        return i ^ 1000003;
    }

    @Override // io.intercom.android.sdk.models.ComposerState
    public boolean isVisible() {
        return this.visible;
    }

    public String toString() {
        return "ComposerState{visible=" + this.visible + "}";
    }
}
