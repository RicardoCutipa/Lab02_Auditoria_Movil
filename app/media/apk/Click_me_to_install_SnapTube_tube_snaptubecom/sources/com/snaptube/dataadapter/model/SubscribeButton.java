package com.snaptube.dataadapter.model;
/* loaded from: classes3.dex */
public class SubscribeButton {
    private boolean enabled;
    private ServiceEndpoint subscribeEndpoint;
    private boolean subscribed;
    private String subscriberCountText;
    private String subscriberCountWithSubscribeText;
    private ServiceEndpoint unsubscribeEndpoint;

    /* loaded from: classes3.dex */
    public static class SubscribeButtonBuilder {
        private boolean enabled;
        private ServiceEndpoint subscribeEndpoint;
        private boolean subscribed;
        private String subscriberCountText;
        private String subscriberCountWithSubscribeText;
        private ServiceEndpoint unsubscribeEndpoint;

        public SubscribeButton build() {
            return new SubscribeButton(this.subscriberCountText, this.subscriberCountWithSubscribeText, this.subscribed, this.enabled, this.subscribeEndpoint, this.unsubscribeEndpoint);
        }

        public SubscribeButtonBuilder enabled(boolean z) {
            this.enabled = z;
            return this;
        }

        public SubscribeButtonBuilder subscribeEndpoint(ServiceEndpoint serviceEndpoint) {
            this.subscribeEndpoint = serviceEndpoint;
            return this;
        }

        public SubscribeButtonBuilder subscribed(boolean z) {
            this.subscribed = z;
            return this;
        }

        public SubscribeButtonBuilder subscriberCountText(String str) {
            this.subscriberCountText = str;
            return this;
        }

        public SubscribeButtonBuilder subscriberCountWithSubscribeText(String str) {
            this.subscriberCountWithSubscribeText = str;
            return this;
        }

        public String toString() {
            String str = this.subscriberCountText;
            String str2 = this.subscriberCountWithSubscribeText;
            boolean z = this.subscribed;
            boolean z2 = this.enabled;
            ServiceEndpoint serviceEndpoint = this.subscribeEndpoint;
            ServiceEndpoint serviceEndpoint2 = this.unsubscribeEndpoint;
            return "SubscribeButton.SubscribeButtonBuilder(subscriberCountText=" + str + ", subscriberCountWithSubscribeText=" + str2 + ", subscribed=" + z + ", enabled=" + z2 + ", subscribeEndpoint=" + serviceEndpoint + ", unsubscribeEndpoint=" + serviceEndpoint2 + ")";
        }

        public SubscribeButtonBuilder unsubscribeEndpoint(ServiceEndpoint serviceEndpoint) {
            this.unsubscribeEndpoint = serviceEndpoint;
            return this;
        }
    }

    public SubscribeButton(String str, String str2, boolean z, boolean z2, ServiceEndpoint serviceEndpoint, ServiceEndpoint serviceEndpoint2) {
        this.subscriberCountText = str;
        this.subscriberCountWithSubscribeText = str2;
        this.subscribed = z;
        this.enabled = z2;
        this.subscribeEndpoint = serviceEndpoint;
        this.unsubscribeEndpoint = serviceEndpoint2;
    }

    public static SubscribeButtonBuilder builder() {
        return new SubscribeButtonBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof SubscribeButton;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SubscribeButton)) {
            return false;
        }
        SubscribeButton subscribeButton = (SubscribeButton) obj;
        if (!subscribeButton.canEqual(this) || isSubscribed() != subscribeButton.isSubscribed() || isEnabled() != subscribeButton.isEnabled()) {
            return false;
        }
        String subscriberCountText = getSubscriberCountText();
        String subscriberCountText2 = subscribeButton.getSubscriberCountText();
        if (subscriberCountText != null ? !subscriberCountText.equals(subscriberCountText2) : subscriberCountText2 != null) {
            return false;
        }
        String subscriberCountWithSubscribeText = getSubscriberCountWithSubscribeText();
        String subscriberCountWithSubscribeText2 = subscribeButton.getSubscriberCountWithSubscribeText();
        if (subscriberCountWithSubscribeText != null ? !subscriberCountWithSubscribeText.equals(subscriberCountWithSubscribeText2) : subscriberCountWithSubscribeText2 != null) {
            return false;
        }
        ServiceEndpoint subscribeEndpoint = getSubscribeEndpoint();
        ServiceEndpoint subscribeEndpoint2 = subscribeButton.getSubscribeEndpoint();
        if (subscribeEndpoint != null ? !subscribeEndpoint.equals(subscribeEndpoint2) : subscribeEndpoint2 != null) {
            return false;
        }
        ServiceEndpoint unsubscribeEndpoint = getUnsubscribeEndpoint();
        ServiceEndpoint unsubscribeEndpoint2 = subscribeButton.getUnsubscribeEndpoint();
        if (unsubscribeEndpoint != null ? unsubscribeEndpoint.equals(unsubscribeEndpoint2) : unsubscribeEndpoint2 == null) {
            return true;
        }
        return false;
    }

    public ServiceEndpoint getSubscribeEndpoint() {
        return this.subscribeEndpoint;
    }

    public String getSubscriberCountText() {
        return this.subscriberCountText;
    }

    public String getSubscriberCountWithSubscribeText() {
        return this.subscriberCountWithSubscribeText;
    }

    public ServiceEndpoint getUnsubscribeEndpoint() {
        return this.unsubscribeEndpoint;
    }

    public int hashCode() {
        int i;
        int hashCode;
        int hashCode2;
        int hashCode3;
        int i2 = 97;
        if (isSubscribed()) {
            i = 79;
        } else {
            i = 97;
        }
        int i3 = (i + 59) * 59;
        if (isEnabled()) {
            i2 = 79;
        }
        int i4 = i3 + i2;
        String subscriberCountText = getSubscriberCountText();
        int i5 = i4 * 59;
        int i6 = 43;
        if (subscriberCountText == null) {
            hashCode = 43;
        } else {
            hashCode = subscriberCountText.hashCode();
        }
        int i7 = i5 + hashCode;
        String subscriberCountWithSubscribeText = getSubscriberCountWithSubscribeText();
        int i8 = i7 * 59;
        if (subscriberCountWithSubscribeText == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = subscriberCountWithSubscribeText.hashCode();
        }
        int i9 = i8 + hashCode2;
        ServiceEndpoint subscribeEndpoint = getSubscribeEndpoint();
        int i10 = i9 * 59;
        if (subscribeEndpoint == null) {
            hashCode3 = 43;
        } else {
            hashCode3 = subscribeEndpoint.hashCode();
        }
        int i11 = i10 + hashCode3;
        ServiceEndpoint unsubscribeEndpoint = getUnsubscribeEndpoint();
        int i12 = i11 * 59;
        if (unsubscribeEndpoint != null) {
            i6 = unsubscribeEndpoint.hashCode();
        }
        return i12 + i6;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean isSubscribed() {
        return this.subscribed;
    }

    public void setEnabled(boolean z) {
        this.enabled = z;
    }

    public void setSubscribeEndpoint(ServiceEndpoint serviceEndpoint) {
        this.subscribeEndpoint = serviceEndpoint;
    }

    public void setSubscribed(boolean z) {
        this.subscribed = z;
    }

    public void setSubscriberCountText(String str) {
        this.subscriberCountText = str;
    }

    public void setSubscriberCountWithSubscribeText(String str) {
        this.subscriberCountWithSubscribeText = str;
    }

    public void setUnsubscribeEndpoint(ServiceEndpoint serviceEndpoint) {
        this.unsubscribeEndpoint = serviceEndpoint;
    }

    public String toString() {
        String subscriberCountText = getSubscriberCountText();
        String subscriberCountWithSubscribeText = getSubscriberCountWithSubscribeText();
        boolean isSubscribed = isSubscribed();
        boolean isEnabled = isEnabled();
        ServiceEndpoint subscribeEndpoint = getSubscribeEndpoint();
        ServiceEndpoint unsubscribeEndpoint = getUnsubscribeEndpoint();
        return "SubscribeButton(subscriberCountText=" + subscriberCountText + ", subscriberCountWithSubscribeText=" + subscriberCountWithSubscribeText + ", subscribed=" + isSubscribed + ", enabled=" + isEnabled + ", subscribeEndpoint=" + subscribeEndpoint + ", unsubscribeEndpoint=" + unsubscribeEndpoint + ")";
    }
}
