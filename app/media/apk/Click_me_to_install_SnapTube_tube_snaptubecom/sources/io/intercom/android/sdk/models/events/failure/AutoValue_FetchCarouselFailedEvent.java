package io.intercom.android.sdk.models.events.failure;

import androidx.annotation.NonNull;
import io.intercom.android.sdk.api.ErrorObject;
/* loaded from: classes5.dex */
final class AutoValue_FetchCarouselFailedEvent extends FetchCarouselFailedEvent {
    private final String carouselId;
    private final ErrorObject errorObject;

    public AutoValue_FetchCarouselFailedEvent(String str, ErrorObject errorObject) {
        if (str != null) {
            this.carouselId = str;
            if (errorObject != null) {
                this.errorObject = errorObject;
                return;
            }
            throw new NullPointerException("Null errorObject");
        }
        throw new NullPointerException("Null carouselId");
    }

    @Override // io.intercom.android.sdk.models.events.failure.FetchCarouselFailedEvent
    @NonNull
    public String carouselId() {
        return this.carouselId;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FetchCarouselFailedEvent)) {
            return false;
        }
        FetchCarouselFailedEvent fetchCarouselFailedEvent = (FetchCarouselFailedEvent) obj;
        if (this.carouselId.equals(fetchCarouselFailedEvent.carouselId()) && this.errorObject.equals(fetchCarouselFailedEvent.errorObject())) {
            return true;
        }
        return false;
    }

    @Override // io.intercom.android.sdk.models.events.failure.FetchCarouselFailedEvent
    @NonNull
    public ErrorObject errorObject() {
        return this.errorObject;
    }

    public int hashCode() {
        return ((this.carouselId.hashCode() ^ 1000003) * 1000003) ^ this.errorObject.hashCode();
    }

    public String toString() {
        return "FetchCarouselFailedEvent{carouselId=" + this.carouselId + ", errorObject=" + this.errorObject + "}";
    }
}
