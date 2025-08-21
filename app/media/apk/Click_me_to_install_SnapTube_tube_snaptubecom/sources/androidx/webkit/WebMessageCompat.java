package androidx.webkit;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;
import o.ny8;
/* loaded from: classes.dex */
public class WebMessageCompat {
    @Nullable
    private final ny8[] a;
    @Nullable
    private final String b;
    @Nullable
    private final byte[] c;
    private final int d;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface Type {
    }

    public WebMessageCompat(@Nullable String str, @Nullable ny8[] ny8VarArr) {
        this.b = str;
        this.c = null;
        this.a = ny8VarArr;
        this.d = 0;
    }

    @Nullable
    public String a() {
        return this.b;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public WebMessageCompat(@NonNull byte[] bArr, @Nullable ny8[] ny8VarArr) {
        Objects.requireNonNull(bArr);
        this.c = bArr;
        this.b = null;
        this.a = ny8VarArr;
        this.d = 1;
    }
}
