package retrofit2;

import java.util.Objects;
import javax.annotation.Nullable;
import o.b23;
import o.di6;
import o.gk6;
import o.hk6;
import okhttp3.Protocol;
import retrofit2.OkHttpCall;
/* loaded from: classes5.dex */
public final class Response<T> {
    @Nullable
    private final T body;
    @Nullable
    private final hk6 errorBody;
    private final gk6 rawResponse;

    private Response(gk6 gk6Var, @Nullable T t, @Nullable hk6 hk6Var) {
        this.rawResponse = gk6Var;
        this.body = t;
        this.errorBody = hk6Var;
    }

    public static <T> Response<T> error(int i, hk6 hk6Var) {
        Objects.requireNonNull(hk6Var, "body == null");
        if (i >= 400) {
            return error(hk6Var, new gk6.a().b(new OkHttpCall.NoContentResponseBody(hk6Var.contentType(), hk6Var.contentLength())).g(i).n("Response.error()").q(Protocol.HTTP_1_1).t(new di6.a().s("http://localhost/").b()).c());
        }
        throw new IllegalArgumentException("code < 400: " + i);
    }

    public static <T> Response<T> success(@Nullable T t) {
        return success(t, new gk6.a().g(200).n("OK").q(Protocol.HTTP_1_1).t(new di6.a().s("http://localhost/").b()).c());
    }

    @Nullable
    public T body() {
        return this.body;
    }

    public int code() {
        return this.rawResponse.f();
    }

    @Nullable
    public hk6 errorBody() {
        return this.errorBody;
    }

    public b23 headers() {
        return this.rawResponse.t();
    }

    public boolean isSuccessful() {
        return this.rawResponse.isSuccessful();
    }

    public String message() {
        return this.rawResponse.v();
    }

    public gk6 raw() {
        return this.rawResponse;
    }

    public String toString() {
        return this.rawResponse.toString();
    }

    public static <T> Response<T> success(int i, @Nullable T t) {
        if (i >= 200 && i < 300) {
            return success(t, new gk6.a().g(i).n("Response.success()").q(Protocol.HTTP_1_1).t(new di6.a().s("http://localhost/").b()).c());
        }
        throw new IllegalArgumentException("code < 200 or >= 300: " + i);
    }

    public static <T> Response<T> error(hk6 hk6Var, gk6 gk6Var) {
        Objects.requireNonNull(hk6Var, "body == null");
        Objects.requireNonNull(gk6Var, "rawResponse == null");
        if (!gk6Var.isSuccessful()) {
            return new Response<>(gk6Var, null, hk6Var);
        }
        throw new IllegalArgumentException("rawResponse should not be successful response");
    }

    public static <T> Response<T> success(@Nullable T t, b23 b23Var) {
        Objects.requireNonNull(b23Var, "headers == null");
        return success(t, new gk6.a().g(200).n("OK").q(Protocol.HTTP_1_1).l(b23Var).t(new di6.a().s("http://localhost/").b()).c());
    }

    public static <T> Response<T> success(@Nullable T t, gk6 gk6Var) {
        Objects.requireNonNull(gk6Var, "rawResponse == null");
        if (gk6Var.isSuccessful()) {
            return new Response<>(gk6Var, t, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }
}
