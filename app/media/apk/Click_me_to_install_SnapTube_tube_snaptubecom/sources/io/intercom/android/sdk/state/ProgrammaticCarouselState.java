package io.intercom.android.sdk.state;

import androidx.annotation.NonNull;
import com.google.auto.value.AutoValue;
import io.intercom.android.sdk.models.carousel.Carousel;
/* loaded from: classes5.dex */
public abstract class ProgrammaticCarouselState {

    @AutoValue
    /* loaded from: classes5.dex */
    public static abstract class Error extends ProgrammaticCarouselState {
        public static Error create(@NonNull String str, int i) {
            return new AutoValue_ProgrammaticCarouselState_Error(str, i);
        }

        @NonNull
        public abstract String carouselId();

        public abstract int errorCode();
    }

    @AutoValue
    /* loaded from: classes5.dex */
    public static abstract class Idle extends ProgrammaticCarouselState {
        public static Idle create() {
            return new AutoValue_ProgrammaticCarouselState_Idle();
        }
    }

    @AutoValue
    /* loaded from: classes5.dex */
    public static abstract class Loading extends ProgrammaticCarouselState {
        public static Loading create(@NonNull String str) {
            return new AutoValue_ProgrammaticCarouselState_Loading(str);
        }

        @NonNull
        public abstract String carouselId();
    }

    @AutoValue
    /* loaded from: classes5.dex */
    public static abstract class Success extends ProgrammaticCarouselState {
        public static Success create(@NonNull Carousel carousel) {
            return new AutoValue_ProgrammaticCarouselState_Success(carousel);
        }

        @NonNull
        public abstract Carousel carousel();
    }
}
