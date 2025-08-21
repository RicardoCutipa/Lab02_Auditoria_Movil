package io.intercom.android.sdk.api;

import java.util.Map;
/* loaded from: classes5.dex */
final class AutoValue_UserUpdateRequest extends UserUpdateRequest {
    private final Map<String, Object> attributes;
    private final boolean internalUpdate;
    private final boolean newSession;
    private final boolean sentFromBackground;

    public AutoValue_UserUpdateRequest(boolean z, boolean z2, boolean z3, Map<String, Object> map) {
        this.newSession = z;
        this.sentFromBackground = z2;
        this.internalUpdate = z3;
        if (map != null) {
            this.attributes = map;
            return;
        }
        throw new NullPointerException("Null attributes");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UserUpdateRequest)) {
            return false;
        }
        UserUpdateRequest userUpdateRequest = (UserUpdateRequest) obj;
        if (this.newSession == userUpdateRequest.isNewSession() && this.sentFromBackground == userUpdateRequest.isSentFromBackground() && this.internalUpdate == userUpdateRequest.isInternalUpdate() && this.attributes.equals(userUpdateRequest.getAttributes())) {
            return true;
        }
        return false;
    }

    @Override // io.intercom.android.sdk.api.UserUpdateRequest
    public Map<String, Object> getAttributes() {
        return this.attributes;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3 = 1237;
        if (this.newSession) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i4 = (i ^ 1000003) * 1000003;
        if (this.sentFromBackground) {
            i2 = 1231;
        } else {
            i2 = 1237;
        }
        int i5 = (i4 ^ i2) * 1000003;
        if (this.internalUpdate) {
            i3 = 1231;
        }
        return ((i5 ^ i3) * 1000003) ^ this.attributes.hashCode();
    }

    @Override // io.intercom.android.sdk.api.UserUpdateRequest
    public boolean isInternalUpdate() {
        return this.internalUpdate;
    }

    @Override // io.intercom.android.sdk.api.UserUpdateRequest
    public boolean isNewSession() {
        return this.newSession;
    }

    @Override // io.intercom.android.sdk.api.UserUpdateRequest
    public boolean isSentFromBackground() {
        return this.sentFromBackground;
    }

    public String toString() {
        return "UserUpdateRequest{newSession=" + this.newSession + ", sentFromBackground=" + this.sentFromBackground + ", internalUpdate=" + this.internalUpdate + ", attributes=" + this.attributes + "}";
    }
}
