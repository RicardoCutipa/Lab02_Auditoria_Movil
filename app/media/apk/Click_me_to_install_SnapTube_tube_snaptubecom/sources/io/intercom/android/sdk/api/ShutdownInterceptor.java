package io.intercom.android.sdk.api;

import com.intercom.twig.Twig;
import io.intercom.android.sdk.logger.LumberMill;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import o.gk6;
import o.hk6;
import o.iq3;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes5.dex */
public class ShutdownInterceptor implements iq3 {
    private static final String ERROR = "error";
    private static final String MESSAGE = "message";
    private static final String MESSENGER_SHUTDOWN_RESPONSE = "messenger_shutdown_response";
    private static final String SHUTDOWN_PERIOD = "shutdown_period";
    private static final String TYPE = "type";
    private final ShutdownState shutdownState;
    private final Twig twig = LumberMill.getLogger();

    public ShutdownInterceptor(ShutdownState shutdownState) {
        this.shutdownState = shutdownState;
    }

    @Override // o.iq3
    public gk6 intercept(iq3.a aVar) throws IOException {
        if (this.shutdownState.canSendNetworkRequests()) {
            gk6 a = aVar.a(aVar.request());
            if (!a.isSuccessful()) {
                hk6 a2 = a.a();
                String string = a2.string();
                a = a.x().b(hk6.create(a2.contentType(), string)).c();
                a2.close();
                try {
                    JSONObject jSONObject = new JSONObject(string).getJSONObject("error");
                    if (jSONObject.getString(TYPE).equals(MESSENGER_SHUTDOWN_RESPONSE)) {
                        long j = jSONObject.getLong(SHUTDOWN_PERIOD);
                        this.shutdownState.updateShutdownState(TimeUnit.SECONDS.toMillis(j), jSONObject.getString("message"));
                    }
                } catch (JSONException unused) {
                    Twig twig = this.twig;
                    twig.internal("Failed to deserialise error response: `" + string + "` message: `" + a.v() + "`");
                }
            }
            return a;
        }
        this.twig.e(this.shutdownState.getShutdownReason(), new Object[0]);
        throw new IOException(this.shutdownState.getShutdownReason());
    }
}
