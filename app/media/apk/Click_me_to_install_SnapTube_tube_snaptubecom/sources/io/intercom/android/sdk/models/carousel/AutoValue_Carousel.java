package io.intercom.android.sdk.models.carousel;

import java.util.List;
/* loaded from: classes5.dex */
final class AutoValue_Carousel extends Carousel {
    private final boolean dismissible;
    private final String instanceId;
    private final List<CarouselScreen> screens;

    public AutoValue_Carousel(List<CarouselScreen> list, boolean z, String str) {
        if (list != null) {
            this.screens = list;
            this.dismissible = z;
            if (str != null) {
                this.instanceId = str;
                return;
            }
            throw new NullPointerException("Null instanceId");
        }
        throw new NullPointerException("Null screens");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Carousel)) {
            return false;
        }
        Carousel carousel = (Carousel) obj;
        if (this.screens.equals(carousel.getScreens()) && this.dismissible == carousel.isDismissible() && this.instanceId.equals(carousel.getInstanceId())) {
            return true;
        }
        return false;
    }

    @Override // io.intercom.android.sdk.models.carousel.Carousel
    public String getInstanceId() {
        return this.instanceId;
    }

    @Override // io.intercom.android.sdk.models.carousel.Carousel
    public List<CarouselScreen> getScreens() {
        return this.screens;
    }

    public int hashCode() {
        int i;
        int hashCode = (this.screens.hashCode() ^ 1000003) * 1000003;
        if (this.dismissible) {
            i = 1231;
        } else {
            i = 1237;
        }
        return ((hashCode ^ i) * 1000003) ^ this.instanceId.hashCode();
    }

    @Override // io.intercom.android.sdk.models.carousel.Carousel
    public boolean isDismissible() {
        return this.dismissible;
    }

    public String toString() {
        return "Carousel{screens=" + this.screens + ", dismissible=" + this.dismissible + ", instanceId=" + this.instanceId + "}";
    }
}
