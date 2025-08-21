package coil.network;

import kotlin.Metadata;
import o.cr3;
import o.gk6;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcoil/network/HttpException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Lo/gk6;", "response", "<init>", "(Lo/gk6;)V", "Lo/gk6;", "getResponse", "()Lo/gk6;", "coil-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes.dex */
public final class HttpException extends RuntimeException {
    @NotNull
    private final gk6 response;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpException(@NotNull gk6 gk6Var) {
        super("HTTP " + gk6Var.f() + ": " + ((Object) gk6Var.v()));
        cr3.f(gk6Var, "response");
        this.response = gk6Var;
    }

    @NotNull
    public final gk6 getResponse() {
        return this.response;
    }
}
