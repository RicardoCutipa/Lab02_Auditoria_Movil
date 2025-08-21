package o;

import java.io.IOException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public abstract class fq2 implements bi7 {
    @NotNull
    private final bi7 delegate;

    public fq2(bi7 bi7Var) {
        cr3.f(bi7Var, "delegate");
        this.delegate = bi7Var;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "delegate", imports = {}))
    @JvmName(name = "-deprecated_delegate")
    @NotNull
    /* renamed from: -deprecated_delegate  reason: not valid java name */
    public final bi7 m535deprecated_delegate() {
        return this.delegate;
    }

    @Override // o.bi7, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.delegate.close();
    }

    @JvmName(name = "delegate")
    @NotNull
    public final bi7 delegate() {
        return this.delegate;
    }

    @Override // o.bi7
    public long read(qd0 qd0Var, long j) {
        cr3.f(qd0Var, "sink");
        return this.delegate.read(qd0Var, j);
    }

    @Override // o.bi7
    @NotNull
    public l38 timeout() {
        return this.delegate.timeout();
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((Object) getClass().getSimpleName());
        sb.append('(');
        sb.append(this.delegate);
        sb.append(')');
        return sb.toString();
    }
}
