package com.vungle.ads.internal.network;

import androidx.core.app.NotificationCompat;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.vungle.ads.internal.network.converters.Converter;
import com.vungle.ads.internal.util.Logger;
import java.io.IOException;
import java.util.Objects;
import kotlin.Metadata;
import o.bu0;
import o.cr3;
import o.dd8;
import o.fp4;
import o.fq2;
import o.gk6;
import o.hk6;
import o.ig0;
import o.kg0;
import o.nf1;
import o.qd0;
import o.se5;
import o.ud0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0000\u0018\u0000 \"*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0003\"#$B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0005¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00122\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001eR$\u0010\u0007\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0016\u0010 \u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/vungle/ads/internal/network/OkHttpCall;", "T", "Lcom/vungle/ads/internal/network/Call;", "Lo/ig0;", "rawCall", "Lcom/vungle/ads/internal/network/converters/Converter;", "Lo/hk6;", "responseConverter", "<init>", "(Lo/ig0;Lcom/vungle/ads/internal/network/converters/Converter;)V", "body", "buffer", "(Lo/hk6;)Lo/hk6;", "Lcom/vungle/ads/internal/network/Callback;", "callback", "Lo/dd8;", "enqueue", "(Lcom/vungle/ads/internal/network/Callback;)V", "Lcom/vungle/ads/internal/network/Response;", "execute", "()Lcom/vungle/ads/internal/network/Response;", "Lo/gk6;", "rawResp", "parseResponse", "(Lo/gk6;)Lcom/vungle/ads/internal/network/Response;", "cancel", "()V", "", "isCanceled", "()Z", "Lo/ig0;", "Lcom/vungle/ads/internal/network/converters/Converter;", "canceled", "Z", "Companion", "ExceptionCatchingResponseBody", "NoContentResponseBody", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes4.dex */
public final class OkHttpCall<T> implements Call<T> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static final String TAG = "OkHttpCall";
    private volatile boolean canceled;
    @NotNull
    private final ig0 rawCall;
    @NotNull
    private final Converter<hk6, T> responseConverter;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/vungle/ads/internal/network/OkHttpCall$Companion;", "", "<init>", "()V", "", "t", "Lo/dd8;", "throwIfFatal", "(Ljava/lang/Throwable;)V", "", "TAG", "Ljava/lang/String;", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
    /* loaded from: classes4.dex */
    public static final class Companion {
        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void throwIfFatal(Throwable th) {
            if (!(th instanceof VirtualMachineError)) {
                if (!(th instanceof ThreadDeath)) {
                    if (!(th instanceof LinkageError)) {
                        return;
                    }
                    throw th;
                }
                throw th;
            }
            throw th;
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/vungle/ads/internal/network/OkHttpCall$ExceptionCatchingResponseBody;", "Lo/hk6;", "delegate", "<init>", "(Lo/hk6;)V", "Lo/fp4;", "contentType", "()Lo/fp4;", "", "contentLength", "()J", "Lo/ud0;", "source", "()Lo/ud0;", "Lo/dd8;", "close", "()V", "throwIfCaught", "Lo/hk6;", "delegateSource", "Lo/ud0;", "Ljava/io/IOException;", "thrownException", "Ljava/io/IOException;", "getThrownException", "()Ljava/io/IOException;", "setThrownException", "(Ljava/io/IOException;)V", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
    /* loaded from: classes4.dex */
    public static final class ExceptionCatchingResponseBody extends hk6 {
        @NotNull
        private final hk6 delegate;
        @NotNull
        private final ud0 delegateSource;
        @Nullable
        private IOException thrownException;

        public ExceptionCatchingResponseBody(@NotNull hk6 hk6Var) {
            cr3.f(hk6Var, "delegate");
            this.delegate = hk6Var;
            this.delegateSource = se5.d(new fq2(hk6Var.source()) { // from class: com.vungle.ads.internal.network.OkHttpCall.ExceptionCatchingResponseBody.1
                @Override // o.fq2, o.bi7
                public long read(@NotNull qd0 qd0Var, long j) throws IOException {
                    cr3.f(qd0Var, "sink");
                    try {
                        return super.read(qd0Var, j);
                    } catch (IOException e) {
                        ExceptionCatchingResponseBody.this.setThrownException(e);
                        throw e;
                    }
                }
            });
        }

        @Override // o.hk6, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.delegate.close();
        }

        @Override // o.hk6
        public long contentLength() {
            return this.delegate.contentLength();
        }

        @Override // o.hk6
        @Nullable
        public fp4 contentType() {
            return this.delegate.contentType();
        }

        @Nullable
        public final IOException getThrownException() {
            return this.thrownException;
        }

        public final void setThrownException(@Nullable IOException iOException) {
            this.thrownException = iOException;
        }

        @Override // o.hk6
        @NotNull
        public ud0 source() {
            return this.delegateSource;
        }

        public final void throwIfCaught() throws IOException {
            IOException iOException = this.thrownException;
            if (iOException == null) {
                return;
            }
            throw iOException;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\bJ\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/vungle/ads/internal/network/OkHttpCall$NoContentResponseBody;", "Lo/hk6;", "Lo/fp4;", "contentType", "", "contentLength", "<init>", "(Lo/fp4;J)V", "()Lo/fp4;", "()J", "Lo/ud0;", "source", "()Lo/ud0;", "Lo/fp4;", "J", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
    /* loaded from: classes4.dex */
    public static final class NoContentResponseBody extends hk6 {
        private final long contentLength;
        @Nullable
        private final fp4 contentType;

        public NoContentResponseBody(@Nullable fp4 fp4Var, long j) {
            this.contentType = fp4Var;
            this.contentLength = j;
        }

        @Override // o.hk6
        public long contentLength() {
            return this.contentLength;
        }

        @Override // o.hk6
        @Nullable
        public fp4 contentType() {
            return this.contentType;
        }

        @Override // o.hk6
        @NotNull
        public ud0 source() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    public OkHttpCall(@NotNull ig0 ig0Var, @NotNull Converter<hk6, T> converter) {
        cr3.f(ig0Var, "rawCall");
        cr3.f(converter, "responseConverter");
        this.rawCall = ig0Var;
        this.responseConverter = converter;
    }

    private final hk6 buffer(hk6 hk6Var) throws IOException {
        qd0 qd0Var = new qd0();
        hk6Var.source().s0(qd0Var);
        return hk6.Companion.b(qd0Var, hk6Var.contentType(), hk6Var.contentLength());
    }

    @Override // com.vungle.ads.internal.network.Call
    public void cancel() {
        ig0 ig0Var;
        this.canceled = true;
        synchronized (this) {
            ig0Var = this.rawCall;
            dd8 dd8Var = dd8.a;
        }
        ig0Var.cancel();
    }

    @Override // com.vungle.ads.internal.network.Call
    public void enqueue(@NotNull final Callback<T> callback) {
        ig0 ig0Var;
        cr3.f(callback, "callback");
        Objects.requireNonNull(callback, "callback == null");
        synchronized (this) {
            ig0Var = this.rawCall;
            dd8 dd8Var = dd8.a;
        }
        if (this.canceled) {
            ig0Var.cancel();
        }
        FirebasePerfOkHttpClient.enqueue(ig0Var, new kg0(this) { // from class: com.vungle.ads.internal.network.OkHttpCall$enqueue$2
            final /* synthetic */ OkHttpCall<T> this$0;

            {
                this.this$0 = this;
            }

            private final void callFailure(Throwable th) {
                try {
                    callback.onFailure(this.this$0, th);
                } catch (Throwable th2) {
                    OkHttpCall.Companion.throwIfFatal(th2);
                    Logger.Companion.e("OkHttpCall", "Cannot pass failure to callback", th2);
                }
            }

            @Override // o.kg0
            public void onFailure(@NotNull ig0 ig0Var2, @NotNull IOException iOException) {
                cr3.f(ig0Var2, NotificationCompat.CATEGORY_CALL);
                cr3.f(iOException, "e");
                callFailure(iOException);
            }

            @Override // o.kg0
            public void onResponse(@NotNull ig0 ig0Var2, @NotNull gk6 gk6Var) {
                cr3.f(ig0Var2, NotificationCompat.CATEGORY_CALL);
                cr3.f(gk6Var, "response");
                try {
                    try {
                        callback.onResponse(this.this$0, this.this$0.parseResponse(gk6Var));
                    } catch (Throwable th) {
                        OkHttpCall.Companion.throwIfFatal(th);
                        Logger.Companion.e("OkHttpCall", "Cannot pass response to callback", th);
                    }
                } catch (Throwable th2) {
                    OkHttpCall.Companion.throwIfFatal(th2);
                    callFailure(th2);
                }
            }
        });
    }

    @Override // com.vungle.ads.internal.network.Call
    @Nullable
    public Response<T> execute() throws IOException {
        ig0 ig0Var;
        synchronized (this) {
            ig0Var = this.rawCall;
            dd8 dd8Var = dd8.a;
        }
        if (this.canceled) {
            ig0Var.cancel();
        }
        return parseResponse(FirebasePerfOkHttpClient.execute(ig0Var));
    }

    @Override // com.vungle.ads.internal.network.Call
    public boolean isCanceled() {
        boolean isCanceled;
        if (this.canceled) {
            return true;
        }
        synchronized (this) {
            isCanceled = this.rawCall.isCanceled();
        }
        return isCanceled;
    }

    @Nullable
    public final Response<T> parseResponse(@NotNull gk6 gk6Var) throws IOException {
        cr3.f(gk6Var, "rawResp");
        hk6 a = gk6Var.a();
        if (a == null) {
            return null;
        }
        gk6 c = gk6Var.x().b(new NoContentResponseBody(a.contentType(), a.contentLength())).c();
        int f = c.f();
        if (f >= 200 && f < 300) {
            if (f != 204 && f != 205) {
                ExceptionCatchingResponseBody exceptionCatchingResponseBody = new ExceptionCatchingResponseBody(a);
                try {
                    return Response.Companion.success(this.responseConverter.convert(exceptionCatchingResponseBody), c);
                } catch (RuntimeException e) {
                    exceptionCatchingResponseBody.throwIfCaught();
                    throw e;
                }
            }
            a.close();
            return Response.Companion.success(null, c);
        }
        try {
            Response<T> error = Response.Companion.error(buffer(a), c);
            bu0.a(a, null);
            return error;
        } finally {
        }
    }
}
