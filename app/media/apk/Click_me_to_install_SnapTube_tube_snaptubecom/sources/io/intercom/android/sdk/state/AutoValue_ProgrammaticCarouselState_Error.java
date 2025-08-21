package io.intercom.android.sdk.state;

import androidx.annotation.NonNull;
import io.intercom.android.sdk.state.ProgrammaticCarouselState;
/* loaded from: classes5.dex */
final class AutoValue_ProgrammaticCarouselState_Error extends ProgrammaticCarouselState.Error {
    private final String carouselId;
    private final int errorCode;

    public AutoValue_ProgrammaticCarouselState_Error(String str, int i) {
        if (str != null) {
            this.carouselId = str;
            this.errorCode = i;
            return;
        }
        throw new NullPointerException("Null carouselId");
    }

    @Override // io.intercom.android.sdk.state.ProgrammaticCarouselState.Error
    @NonNull
    public String carouselId() {
        return this.carouselId;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ProgrammaticCarouselState.Error)) {
            return false;
        }
        ProgrammaticCarouselState.Error error = (ProgrammaticCarouselState.Error) obj;
        if (this.carouselId.equals(error.carouselId()) && this.errorCode == error.errorCode()) {
            return true;
        }
        return false;
    }

    @Override // io.intercom.android.sdk.state.ProgrammaticCarouselState.Error
    public int errorCode() {
        return this.errorCode;
    }

    public int hashCode() {
        return ((this.carouselId.hashCode() ^ 1000003) * 1000003) ^ this.errorCode;
    }

    public String toString() {
        return "Error{carouselId=" + this.carouselId + ", errorCode=" + this.errorCode + "}";
    }
}
