package io.intercom.android.sdk.api;

import androidx.annotation.Nullable;
import com.intercom.twig.Twig;
import io.intercom.android.sdk.logger.LumberMill;
import java.io.IOException;
import retrofit2.Response;
/* loaded from: classes5.dex */
public class ErrorObject {
    @Nullable
    private final String errorBody;
    private final int statusCode;
    private final Throwable throwable;
    private final Twig twig = LumberMill.getLogger();

    public ErrorObject(Throwable th, @Nullable Response response) {
        this.throwable = th;
        this.errorBody = parseErrorBody(response);
        this.statusCode = parseStatusCode(response);
    }

    private String parseErrorBody(@Nullable Response response) {
        if (response != null && response.errorBody() != null) {
            try {
                return response.errorBody().string();
            } catch (IOException e) {
                Twig twig = this.twig;
                twig.internal("Couldn't parse error body: " + e.getMessage());
                return null;
            }
        }
        return null;
    }

    private int parseStatusCode(@Nullable Response response) {
        if (response != null) {
            return response.code();
        }
        return -1;
    }

    @Nullable
    public String getErrorBody() {
        return this.errorBody;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public Throwable getThrowable() {
        return this.throwable;
    }

    public boolean hasErrorBody() {
        if (this.errorBody != null) {
            return true;
        }
        return false;
    }
}
