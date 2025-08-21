package io.intercom.android.sdk.state;

import androidx.annotation.NonNull;
import io.intercom.android.sdk.state.ProgrammaticCarouselState;
/* loaded from: classes5.dex */
final class AutoValue_ProgrammaticCarouselState_Loading extends ProgrammaticCarouselState.Loading {
    private final String carouselId;

    public AutoValue_ProgrammaticCarouselState_Loading(String str) {
        if (str != null) {
            this.carouselId = str;
            return;
        }
        throw new NullPointerException("Null carouselId");
    }

    @Override // io.intercom.android.sdk.state.ProgrammaticCarouselState.Loading
    @NonNull
    public String carouselId() {
        return this.carouselId;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ProgrammaticCarouselState.Loading) {
            return this.carouselId.equals(((ProgrammaticCarouselState.Loading) obj).carouselId());
        }
        return false;
    }

    public int hashCode() {
        return this.carouselId.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Loading{carouselId=" + this.carouselId + "}";
    }
}
