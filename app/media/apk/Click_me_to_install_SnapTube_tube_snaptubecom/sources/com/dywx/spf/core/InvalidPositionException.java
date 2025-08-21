package com.dywx.spf.core;

import kotlin.Metadata;
import o.nf1;
import org.jetbrains.annotations.Nullable;
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/dywx/spf/core/InvalidPositionException;", "Lcom/dywx/spf/core/PrivateFileIOException;", "reason", "", "(Ljava/lang/String;)V", "library_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class InvalidPositionException extends PrivateFileIOException {
    public InvalidPositionException() {
        this(null, 1, null);
    }

    public /* synthetic */ InvalidPositionException(String str, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : str);
    }

    public InvalidPositionException(@Nullable String str) {
        super(str);
    }
}
