package io.intercom.android.sdk.state;

import androidx.annotation.NonNull;
import io.intercom.android.sdk.models.carousel.Carousel;
import io.intercom.android.sdk.state.ProgrammaticCarouselState;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public final class AutoValue_ProgrammaticCarouselState_Success extends ProgrammaticCarouselState.Success {
    private final Carousel carousel;

    public AutoValue_ProgrammaticCarouselState_Success(Carousel carousel) {
        if (carousel != null) {
            this.carousel = carousel;
            return;
        }
        throw new NullPointerException("Null carousel");
    }

    @Override // io.intercom.android.sdk.state.ProgrammaticCarouselState.Success
    @NonNull
    public Carousel carousel() {
        return this.carousel;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ProgrammaticCarouselState.Success) {
            return this.carousel.equals(((ProgrammaticCarouselState.Success) obj).carousel());
        }
        return false;
    }

    public int hashCode() {
        return this.carousel.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Success{carousel=" + this.carousel + "}";
    }
}
