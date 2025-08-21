package io.intercom.android.sdk.helpcenter.utils.networking;

import androidx.core.app.NotificationCompat;
import com.vungle.ads.internal.ui.AdActivity;
import io.intercom.android.sdk.helpcenter.utils.networking.NetworkResponse;
import java.io.IOException;
import kotlin.Metadata;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.cr3;
import o.di6;
import o.l38;
import org.jetbrains.annotations.NotNull;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00020\n2\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00018\u00008\u00000\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u000fJ\u000f\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001f¨\u0006 "}, d2 = {"Lio/intercom/android/sdk/helpcenter/utils/networking/NetworkResponseCall;", "", "S", "Lretrofit2/Call;", "Lio/intercom/android/sdk/helpcenter/utils/networking/NetworkResponse;", "delegate", "<init>", "(Lretrofit2/Call;)V", "Lretrofit2/Callback;", "callback", "Lo/dd8;", "enqueue", "(Lretrofit2/Callback;)V", "", "isExecuted", "()Z", "kotlin.jvm.PlatformType", "clone", "()Lio/intercom/android/sdk/helpcenter/utils/networking/NetworkResponseCall;", "isCanceled", "cancel", "()V", "Lretrofit2/Response;", "execute", "()Lretrofit2/Response;", "Lo/di6;", AdActivity.REQUEST_KEY_EXTRA, "()Lo/di6;", "Lo/l38;", PubnativeInsightCrashModel.ERROR_TIMEOUT, "()Lo/l38;", "Lretrofit2/Call;", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public final class NetworkResponseCall<S> implements Call<NetworkResponse<? extends S>> {
    @NotNull
    private final Call<S> delegate;

    public NetworkResponseCall(@NotNull Call<S> call) {
        cr3.f(call, "delegate");
        this.delegate = call;
    }

    @Override // retrofit2.Call
    public void cancel() {
        this.delegate.cancel();
    }

    @Override // retrofit2.Call
    public void enqueue(@NotNull final Callback<NetworkResponse<S>> callback) {
        cr3.f(callback, "callback");
        this.delegate.enqueue(new Callback<S>() { // from class: io.intercom.android.sdk.helpcenter.utils.networking.NetworkResponseCall$enqueue$1
            @Override // retrofit2.Callback
            public void onFailure(@NotNull Call<S> call, @NotNull Throwable th) {
                Object unknownError;
                cr3.f(call, NotificationCompat.CATEGORY_CALL);
                cr3.f(th, "throwable");
                if (th instanceof IOException) {
                    unknownError = new NetworkResponse.NetworkError((IOException) th);
                } else {
                    unknownError = new NetworkResponse.UnknownError(th);
                }
                callback.onResponse(this, Response.success(unknownError));
            }

            @Override // retrofit2.Callback
            public void onResponse(@NotNull Call<S> call, @NotNull Response<S> response) {
                cr3.f(call, NotificationCompat.CATEGORY_CALL);
                cr3.f(response, "response");
                S body = response.body();
                int code = response.code();
                if (response.isSuccessful()) {
                    if (body != null) {
                        callback.onResponse(this, Response.success(new NetworkResponse.Success(body)));
                        return;
                    } else {
                        callback.onResponse(this, Response.success(new NetworkResponse.UnknownError(new Throwable())));
                        return;
                    }
                }
                callback.onResponse(this, Response.success(new NetworkResponse.ApiError(code)));
            }
        });
    }

    @Override // retrofit2.Call
    @NotNull
    public Response<NetworkResponse<S>> execute() {
        throw new UnsupportedOperationException("NetworkResponseCall doesn't support execute");
    }

    @Override // retrofit2.Call
    public boolean isCanceled() {
        return this.delegate.isCanceled();
    }

    @Override // retrofit2.Call
    public boolean isExecuted() {
        return this.delegate.isExecuted();
    }

    @Override // retrofit2.Call
    @NotNull
    public di6 request() {
        di6 request = this.delegate.request();
        cr3.e(request, "delegate.request()");
        return request;
    }

    @Override // retrofit2.Call
    @NotNull
    public l38 timeout() {
        l38 timeout = this.delegate.timeout();
        cr3.e(timeout, "delegate.timeout()");
        return timeout;
    }

    @Override // retrofit2.Call
    @NotNull
    /* renamed from: clone */
    public NetworkResponseCall<S> mo543clone() {
        Call<S> mo543clone = this.delegate.mo543clone();
        cr3.e(mo543clone, "delegate.clone()");
        return new NetworkResponseCall<>(mo543clone);
    }
}
