package com.snaptube.base.http.exception;

import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\f\b\u0086\b\u0018\u0000 \"2\u00060\u0001j\u0002`\u0002:\u0001#B%\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J0\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0013J\u0010\u0010\u0017\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0011J\u001a\u0010\u001a\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010\u0011R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\u0013¨\u0006$"}, d2 = {"Lcom/snaptube/base/http/exception/ResponseException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "throwable", "", "code", "", "msg", "<init>", "(Ljava/lang/Throwable;ILjava/lang/String;)V", "", "isServerException", "()Z", "component1", "()Ljava/lang/Throwable;", "component2", "()I", "component3", "()Ljava/lang/String;", "copy", "(Ljava/lang/Throwable;ILjava/lang/String;)Lcom/snaptube/base/http/exception/ResponseException;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Throwable;", "getThrowable", "I", "getCode", "Ljava/lang/String;", "getMsg", "Companion", "a", "base_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class ResponseException extends Exception {
    @NotNull
    public static final a Companion = new a(null);
    private static final int FORBIDDEN = 403;
    private static final int INTERNAL_SERVER_ERROR = 500;
    private static final int NOT_FOUND = 404;
    private static final int REQUEST_TIMEOUT = 408;
    private static final int SERVICE_UNAVAILABLE = 503;
    private static final int UNAUTHORIZED = 401;
    private final int code;
    @Nullable
    private final String msg;
    @NotNull
    private final Throwable throwable;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ResponseException(@NotNull Throwable th, int i) {
        this(th, i, null, 4, null);
        cr3.f(th, "throwable");
    }

    public static /* synthetic */ ResponseException copy$default(ResponseException responseException, Throwable th, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            th = responseException.throwable;
        }
        if ((i2 & 2) != 0) {
            i = responseException.code;
        }
        if ((i2 & 4) != 0) {
            str = responseException.msg;
        }
        return responseException.copy(th, i, str);
    }

    @NotNull
    public final Throwable component1() {
        return this.throwable;
    }

    public final int component2() {
        return this.code;
    }

    @Nullable
    public final String component3() {
        return this.msg;
    }

    @NotNull
    public final ResponseException copy(@NotNull Throwable th, int i, @Nullable String str) {
        cr3.f(th, "throwable");
        return new ResponseException(th, i, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ResponseException) {
            ResponseException responseException = (ResponseException) obj;
            return cr3.a(this.throwable, responseException.throwable) && this.code == responseException.code && cr3.a(this.msg, responseException.msg);
        }
        return false;
    }

    public final int getCode() {
        return this.code;
    }

    @Nullable
    public final String getMsg() {
        return this.msg;
    }

    @NotNull
    public final Throwable getThrowable() {
        return this.throwable;
    }

    public int hashCode() {
        int hashCode = ((this.throwable.hashCode() * 31) + this.code) * 31;
        String str = this.msg;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final boolean isServerException() {
        return this.throwable instanceof ServerException;
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        Throwable th = this.throwable;
        int i = this.code;
        String str = this.msg;
        return "ResponseException(throwable=" + th + ", code=" + i + ", msg=" + str + ")";
    }

    public /* synthetic */ ResponseException(Throwable th, int i, String str, int i2, nf1 nf1Var) {
        this(th, i, (i2 & 4) != 0 ? null : str);
    }

    @JvmOverloads
    public ResponseException(@NotNull Throwable th, int i, @Nullable String str) {
        cr3.f(th, "throwable");
        this.throwable = th;
        this.code = i;
        this.msg = str;
    }
}
