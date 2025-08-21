package io.intercom.android.sdk.models.events.failure;

import androidx.annotation.NonNull;
import com.google.auto.value.AutoValue;
import io.intercom.android.sdk.api.ErrorObject;
@AutoValue
/* loaded from: classes5.dex */
public abstract class FetchCarouselFailedEvent {
    public static FetchCarouselFailedEvent create(@NonNull String str, @NonNull ErrorObject errorObject) {
        return new AutoValue_FetchCarouselFailedEvent(str, errorObject);
    }

    @NonNull
    public abstract String carouselId();

    @NonNull
    public abstract ErrorObject errorObject();
}
