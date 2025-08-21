package androidx.core.os;

import androidx.annotation.Nullable;
import o.uc5;
/* loaded from: classes.dex */
public class OperationCanceledException extends RuntimeException {
    public OperationCanceledException() {
        this(null);
    }

    public OperationCanceledException(@Nullable String str) {
        super(uc5.e(str, "The operation has been canceled."));
    }
}
