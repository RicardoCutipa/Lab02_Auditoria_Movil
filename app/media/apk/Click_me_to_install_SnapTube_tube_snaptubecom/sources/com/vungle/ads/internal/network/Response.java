package com.vungle.ads.internal.network;

import com.snaptube.extractor.pluginlib.models.Format;
import kotlin.Metadata;
import o.b23;
import o.cr3;
import o.gk6;
import o.hk6;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \u001e*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u001eB%\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0005\u0010\u0015J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0018R\u0016\u0010\u0005\u001a\u0004\u0018\u00018\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0011\u0010\u001c\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/vungle/ads/internal/network/Response;", "T", "", "Lo/gk6;", "rawResponse", "body", "Lo/hk6;", "errorBody", "<init>", "(Lo/gk6;Ljava/lang/Object;Lo/hk6;)V", "raw", "()Lo/gk6;", "", "code", "()I", "", "message", "()Ljava/lang/String;", "Lo/b23;", Format.Fields.HEADERS, "()Lo/b23;", "()Ljava/lang/Object;", "()Lo/hk6;", "toString", "Lo/gk6;", "Ljava/lang/Object;", "Lo/hk6;", "", "isSuccessful", "()Z", "Companion", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes4.dex */
public final class Response<T> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @Nullable
    private final T body;
    @Nullable
    private final hk6 errorBody;
    @NotNull
    private final gk6 rawResponse;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\b\"\u0004\b\u0001\u0010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ+\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\b\"\u0004\b\u0001\u0010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/vungle/ads/internal/network/Response$Companion;", "", "<init>", "()V", "T", "body", "Lo/gk6;", "rawResponse", "Lcom/vungle/ads/internal/network/Response;", "success", "(Ljava/lang/Object;Lo/gk6;)Lcom/vungle/ads/internal/network/Response;", "Lo/hk6;", "error", "(Lo/hk6;Lo/gk6;)Lcom/vungle/ads/internal/network/Response;", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
    /* loaded from: classes4.dex */
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final <T> Response<T> error(@Nullable hk6 hk6Var, @NotNull gk6 gk6Var) {
            cr3.f(gk6Var, "rawResponse");
            if (!gk6Var.isSuccessful()) {
                return new Response<>(gk6Var, null, hk6Var, null);
            }
            throw new IllegalArgumentException("rawResponse should not be successful response".toString());
        }

        @NotNull
        public final <T> Response<T> success(@Nullable T t, @NotNull gk6 gk6Var) {
            cr3.f(gk6Var, "rawResponse");
            if (gk6Var.isSuccessful()) {
                return new Response<>(gk6Var, t, null, null);
            }
            throw new IllegalArgumentException("rawResponse must be successful response".toString());
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    public /* synthetic */ Response(gk6 gk6Var, Object obj, hk6 hk6Var, nf1 nf1Var) {
        this(gk6Var, obj, hk6Var);
    }

    @Nullable
    public final T body() {
        return this.body;
    }

    public final int code() {
        return this.rawResponse.f();
    }

    @Nullable
    public final hk6 errorBody() {
        return this.errorBody;
    }

    @NotNull
    public final b23 headers() {
        return this.rawResponse.t();
    }

    public final boolean isSuccessful() {
        return this.rawResponse.isSuccessful();
    }

    @NotNull
    public final String message() {
        return this.rawResponse.v();
    }

    @NotNull
    public final gk6 raw() {
        return this.rawResponse;
    }

    @NotNull
    public String toString() {
        return this.rawResponse.toString();
    }

    private Response(gk6 gk6Var, T t, hk6 hk6Var) {
        this.rawResponse = gk6Var;
        this.body = t;
        this.errorBody = hk6Var;
    }
}
