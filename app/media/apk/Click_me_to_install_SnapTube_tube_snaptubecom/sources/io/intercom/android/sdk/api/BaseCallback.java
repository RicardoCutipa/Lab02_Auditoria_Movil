package io.intercom.android.sdk.api;

import com.intercom.twig.Twig;
import com.mbridge.msdk.newreward.function.common.MBridgeError;
import io.intercom.android.sdk.logger.LumberMill;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
/* loaded from: classes5.dex */
public abstract class BaseCallback<T> implements Callback<T> {
    private final Twig twig = LumberMill.getLogger();

    public static String getDetails(ErrorObject errorObject) {
        String message;
        if (errorObject.hasErrorBody()) {
            message = errorObject.getErrorBody();
        } else {
            message = errorObject.getThrowable().getMessage();
        }
        if (message == null) {
            return MBridgeError.ERROR_MESSAGE_UN_KNOWN;
        }
        return message;
    }

    private void handleError(ErrorObject errorObject) {
        logFailure("Api call failed", errorObject);
        onError(errorObject);
    }

    public void logFailure(String str, ErrorObject errorObject) {
        Twig twig = this.twig;
        twig.e(str + ": " + getDetails(errorObject), new Object[0]);
    }

    public void onError(ErrorObject errorObject) {
    }

    @Override // retrofit2.Callback
    public final void onFailure(Call<T> call, Throwable th) {
        handleError(new ErrorObject(th, null));
    }

    @Override // retrofit2.Callback
    public final void onResponse(Call<T> call, Response<T> response) {
        if (response == null) {
            handleError(new ErrorObject(new IllegalStateException("No body returned from the server"), null));
        } else if (response.body() == null) {
            handleError(new ErrorObject(new IllegalStateException("No body returned from the server"), response));
        } else if (!response.isSuccessful()) {
            handleError(new ErrorObject(new Exception("Status code outside the 200-300 range"), response));
        } else {
            onSuccess(response.body());
        }
    }

    public abstract void onSuccess(T t);
}
