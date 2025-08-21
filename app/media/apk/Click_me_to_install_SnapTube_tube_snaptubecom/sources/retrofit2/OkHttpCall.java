package retrofit2;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.IOException;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import o.di6;
import o.fp4;
import o.fq2;
import o.gk6;
import o.hk6;
import o.ig0;
import o.kg0;
import o.l38;
import o.qd0;
import o.se5;
import o.ud0;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public final class OkHttpCall<T> implements Call<T> {
    private final Object[] args;
    private final ig0.a callFactory;
    private volatile boolean canceled;
    @GuardedBy("this")
    @Nullable
    private Throwable creationFailure;
    @GuardedBy("this")
    private boolean executed;
    private final Object instance;
    @GuardedBy("this")
    @Nullable
    private ig0 rawCall;
    private final RequestFactory requestFactory;
    private final Converter<hk6, T> responseConverter;

    /* loaded from: classes5.dex */
    public static final class ExceptionCatchingResponseBody extends hk6 {
        private final hk6 delegate;
        private final ud0 delegateSource;
        @Nullable
        IOException thrownException;

        public ExceptionCatchingResponseBody(hk6 hk6Var) {
            this.delegate = hk6Var;
            this.delegateSource = se5.d(new fq2(hk6Var.source()) { // from class: retrofit2.OkHttpCall.ExceptionCatchingResponseBody.1
                @Override // o.fq2, o.bi7
                public long read(qd0 qd0Var, long j) throws IOException {
                    try {
                        return super.read(qd0Var, j);
                    } catch (IOException e) {
                        ExceptionCatchingResponseBody.this.thrownException = e;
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
        public fp4 contentType() {
            return this.delegate.contentType();
        }

        @Override // o.hk6
        public ud0 source() {
            return this.delegateSource;
        }

        public void throwIfCaught() throws IOException {
            IOException iOException = this.thrownException;
            if (iOException == null) {
                return;
            }
            throw iOException;
        }
    }

    /* loaded from: classes5.dex */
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
        public fp4 contentType() {
            return this.contentType;
        }

        @Override // o.hk6
        public ud0 source() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    public OkHttpCall(RequestFactory requestFactory, Object obj, Object[] objArr, ig0.a aVar, Converter<hk6, T> converter) {
        this.requestFactory = requestFactory;
        this.instance = obj;
        this.args = objArr;
        this.callFactory = aVar;
        this.responseConverter = converter;
    }

    private ig0 createRawCall() throws IOException {
        ig0 a = this.callFactory.a(this.requestFactory.create(this.instance, this.args));
        if (a != null) {
            return a;
        }
        throw new NullPointerException("Call.Factory returned null.");
    }

    @GuardedBy("this")
    private ig0 getRawCall() throws IOException {
        ig0 ig0Var = this.rawCall;
        if (ig0Var != null) {
            return ig0Var;
        }
        Throwable th = this.creationFailure;
        if (th != null) {
            if (!(th instanceof IOException)) {
                if (th instanceof RuntimeException) {
                    throw ((RuntimeException) th);
                }
                throw ((Error) th);
            }
            throw ((IOException) th);
        }
        try {
            ig0 createRawCall = createRawCall();
            this.rawCall = createRawCall;
            return createRawCall;
        } catch (IOException | Error | RuntimeException e) {
            Utils.throwIfFatal(e);
            this.creationFailure = e;
            throw e;
        }
    }

    @Override // retrofit2.Call
    public void cancel() {
        ig0 ig0Var;
        this.canceled = true;
        synchronized (this) {
            ig0Var = this.rawCall;
        }
        if (ig0Var != null) {
            ig0Var.cancel();
        }
    }

    @Override // retrofit2.Call
    public void enqueue(final Callback<T> callback) {
        ig0 ig0Var;
        Throwable th;
        Objects.requireNonNull(callback, "callback == null");
        synchronized (this) {
            try {
                if (!this.executed) {
                    this.executed = true;
                    ig0Var = this.rawCall;
                    th = this.creationFailure;
                    if (ig0Var == null && th == null) {
                        ig0 createRawCall = createRawCall();
                        this.rawCall = createRawCall;
                        ig0Var = createRawCall;
                    }
                } else {
                    throw new IllegalStateException("Already executed.");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (th != null) {
            callback.onFailure(this, th);
            return;
        }
        if (this.canceled) {
            ig0Var.cancel();
        }
        FirebasePerfOkHttpClient.enqueue(ig0Var, new kg0() { // from class: retrofit2.OkHttpCall.1
            private void callFailure(Throwable th3) {
                try {
                    callback.onFailure(OkHttpCall.this, th3);
                } catch (Throwable th4) {
                    Utils.throwIfFatal(th4);
                    th4.printStackTrace();
                }
            }

            @Override // o.kg0
            public void onFailure(ig0 ig0Var2, IOException iOException) {
                callFailure(iOException);
            }

            @Override // o.kg0
            public void onResponse(ig0 ig0Var2, gk6 gk6Var) {
                try {
                    try {
                        callback.onResponse(OkHttpCall.this, OkHttpCall.this.parseResponse(gk6Var));
                    } catch (Throwable th3) {
                        Utils.throwIfFatal(th3);
                        th3.printStackTrace();
                    }
                } catch (Throwable th4) {
                    Utils.throwIfFatal(th4);
                    callFailure(th4);
                }
            }
        });
    }

    @Override // retrofit2.Call
    public Response<T> execute() throws IOException {
        ig0 rawCall;
        synchronized (this) {
            if (!this.executed) {
                this.executed = true;
                rawCall = getRawCall();
            } else {
                throw new IllegalStateException("Already executed.");
            }
        }
        if (this.canceled) {
            rawCall.cancel();
        }
        return parseResponse(FirebasePerfOkHttpClient.execute(rawCall));
    }

    @Override // retrofit2.Call
    public boolean isCanceled() {
        boolean z = true;
        if (this.canceled) {
            return true;
        }
        synchronized (this) {
            try {
                ig0 ig0Var = this.rawCall;
                if (ig0Var == null || !ig0Var.isCanceled()) {
                    z = false;
                }
            } finally {
            }
        }
        return z;
    }

    @Override // retrofit2.Call
    public synchronized boolean isExecuted() {
        return this.executed;
    }

    public Response<T> parseResponse(gk6 gk6Var) throws IOException {
        hk6 a = gk6Var.a();
        gk6 c = gk6Var.x().b(new NoContentResponseBody(a.contentType(), a.contentLength())).c();
        int f = c.f();
        if (f >= 200 && f < 300) {
            if (f != 204 && f != 205) {
                ExceptionCatchingResponseBody exceptionCatchingResponseBody = new ExceptionCatchingResponseBody(a);
                try {
                    return Response.success(this.responseConverter.convert(exceptionCatchingResponseBody), c);
                } catch (RuntimeException e) {
                    exceptionCatchingResponseBody.throwIfCaught();
                    throw e;
                }
            }
            a.close();
            return Response.success((Object) null, c);
        }
        try {
            return Response.error(Utils.buffer(a), c);
        } finally {
            a.close();
        }
    }

    @Override // retrofit2.Call
    public synchronized di6 request() {
        try {
        } catch (IOException e) {
            throw new RuntimeException("Unable to create request.", e);
        }
        return getRawCall().request();
    }

    @Override // retrofit2.Call
    public synchronized l38 timeout() {
        try {
        } catch (IOException e) {
            throw new RuntimeException("Unable to create call.", e);
        }
        return getRawCall().timeout();
    }

    @Override // retrofit2.Call
    /* renamed from: clone */
    public OkHttpCall<T> mo543clone() {
        return new OkHttpCall<>(this.requestFactory, this.instance, this.args, this.callFactory, this.responseConverter);
    }
}
