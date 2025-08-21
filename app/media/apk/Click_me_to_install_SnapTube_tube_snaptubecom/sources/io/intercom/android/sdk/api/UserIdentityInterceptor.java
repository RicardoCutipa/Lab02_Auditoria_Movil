package io.intercom.android.sdk.api;

import com.intercom.twig.Twig;
import io.intercom.android.sdk.identity.UserIdentity;
import io.intercom.android.sdk.logger.LumberMill;
import java.io.IOException;
import o.gk6;
import o.iq3;
/* loaded from: classes5.dex */
class UserIdentityInterceptor implements iq3 {
    private static final String NO_USER_IDENTITY = "A network request was made with no user registered on this device.Please call registerUnidentifiedUser() or registerIdentifiedUser(Registration).";
    private static final String USER_IDENTITY_CHANGED = "registered user changed while this request was in flight";
    private final Twig twig = LumberMill.getLogger();
    private final UserIdentity userIdentity;

    public UserIdentityInterceptor(UserIdentity userIdentity) {
        this.userIdentity = userIdentity;
    }

    @Override // o.iq3
    public gk6 intercept(iq3.a aVar) throws IOException {
        if (this.userIdentity.identityExists()) {
            String fingerprint = this.userIdentity.getFingerprint();
            gk6 a = aVar.a(aVar.request());
            if (fingerprint.equals(this.userIdentity.getFingerprint())) {
                this.twig.internal("interceptor", "proceeding");
                return a;
            }
            this.twig.internal("interceptor", "halting: user identity changed");
            if (a != null) {
                a.a().close();
            }
            throw new IOException(USER_IDENTITY_CHANGED);
        }
        throw new IOException(NO_USER_IDENTITY);
    }
}
