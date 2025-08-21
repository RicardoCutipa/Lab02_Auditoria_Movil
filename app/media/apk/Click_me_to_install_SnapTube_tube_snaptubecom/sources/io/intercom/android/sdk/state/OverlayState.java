package io.intercom.android.sdk.state;

import android.app.Activity;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import io.intercom.android.sdk.Intercom;
import io.intercom.android.sdk.models.Conversation;
import io.intercom.android.sdk.models.carousel.Carousel;
import io.intercom.android.sdk.state.AutoValue_OverlayState;
import java.util.List;
import java.util.Set;
@AutoValue
/* loaded from: classes5.dex */
public abstract class OverlayState {

    /* loaded from: classes5.dex */
    public static abstract class Builder {
        public abstract Builder bottomPadding(int i);

        public abstract OverlayState build();

        public abstract Builder carousel(Carousel carousel);

        public abstract Builder conversations(List<Conversation> list);

        public abstract Builder dismissedPartIds(Set<String> set);

        public abstract Builder launcherVisibility(Intercom.Visibility visibility);

        public abstract Builder notificationVisibility(Intercom.Visibility visibility);

        public abstract Builder pausedHostActivity(@Nullable Activity activity);

        public abstract Builder resumedHostActivity(@Nullable Activity activity);
    }

    public static Builder builder() {
        return new AutoValue_OverlayState.Builder();
    }

    public static OverlayState create(List<Conversation> list, Set<String> set, Intercom.Visibility visibility, Intercom.Visibility visibility2, @Nullable Activity activity, @Nullable Activity activity2, int i, Carousel carousel) {
        return builder().conversations(list).dismissedPartIds(set).notificationVisibility(visibility).launcherVisibility(visibility2).bottomPadding(i).resumedHostActivity(activity).pausedHostActivity(activity2).carousel(carousel).build();
    }

    public abstract int bottomPadding();

    public abstract Carousel carousel();

    public abstract List<Conversation> conversations();

    public abstract Set<String> dismissedPartIds();

    public abstract Intercom.Visibility launcherVisibility();

    public abstract Intercom.Visibility notificationVisibility();

    @Nullable
    public abstract Activity pausedHostActivity();

    @Nullable
    public abstract Activity resumedHostActivity();

    public abstract Builder toBuilder();
}
