package com.snaptube.base.ktx;

import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/snaptube/base/ktx/AdFrequencyControlException;", "Ljava/lang/Exception;", "details", "", "(Ljava/lang/String;)V", "getDetails", "()Ljava/lang/String;", "mediation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AdFrequencyControlException extends Exception {
    @NotNull
    private final String details;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdFrequencyControlException(@NotNull String str) {
        super(str);
        cr3.f(str, "details");
        this.details = str;
    }

    @NotNull
    public final String getDetails() {
        return this.details;
    }
}
