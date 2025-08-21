package io.intercom.android.sdk.identity;

import android.text.TextUtils;
import com.google.auto.value.AutoValue;
/* JADX INFO: Access modifiers changed from: package-private */
@AutoValue
/* loaded from: classes5.dex */
public abstract class SoftUserIdentity {
    static final SoftUserIdentity NONE = create("", "", "", "", "", "", "");

    public static SoftUserIdentity create(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        return new AutoValue_SoftUserIdentity(str, str2, str3, str4, str5, str6, str7);
    }

    public abstract String anonymousId();

    public abstract String email();

    public abstract String encryptedUserId();

    public abstract String fingerprint();

    public abstract String hmac();

    public abstract String intercomId();

    public boolean isPresent() {
        return !equals(NONE);
    }

    public boolean isSameUser(Registration registration) {
        boolean z;
        String userId = registration.getUserId();
        String email = registration.getEmail();
        boolean z2 = true;
        if (TextUtils.isEmpty(userId) && TextUtils.isEmpty(email)) {
            z = false;
        } else {
            z = true;
        }
        if (!TextUtils.isEmpty(userId)) {
            if (z && userId.equals(userId())) {
                z = true;
            } else {
                z = false;
            }
        }
        if (!TextUtils.isEmpty(email)) {
            return (z && email.equals(email())) ? false : false;
        }
        return z;
    }

    public abstract String userId();
}
