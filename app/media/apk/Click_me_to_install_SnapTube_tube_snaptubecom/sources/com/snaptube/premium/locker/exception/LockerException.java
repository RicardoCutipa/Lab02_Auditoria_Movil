package com.snaptube.premium.locker.exception;

import com.snaptube.premium.locker.LockerResult;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00060\u0001j\u0002`\u0002B1\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\tR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/snaptube/premium/locker/exception/LockerException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "errorType", "Lcom/snaptube/premium/locker/LockerResult$ErrorType;", "msg", "", "srcPath", "destPath", "(Lcom/snaptube/premium/locker/LockerResult$ErrorType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDestPath", "()Ljava/lang/String;", "getErrorType", "()Lcom/snaptube/premium/locker/LockerResult$ErrorType;", "getMsg", "getSrcPath", "locker_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class LockerException extends Exception {
    @Nullable
    private final String destPath;
    @NotNull
    private final LockerResult.ErrorType errorType;
    @Nullable
    private final String msg;
    @Nullable
    private final String srcPath;

    public /* synthetic */ LockerException(LockerResult.ErrorType errorType, String str, String str2, String str3, int i, nf1 nf1Var) {
        this(errorType, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3);
    }

    @Nullable
    public final String getDestPath() {
        return this.destPath;
    }

    @NotNull
    public final LockerResult.ErrorType getErrorType() {
        return this.errorType;
    }

    @Nullable
    public final String getMsg() {
        return this.msg;
    }

    @Nullable
    public final String getSrcPath() {
        return this.srcPath;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LockerException(@NotNull LockerResult.ErrorType errorType, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        super(str);
        cr3.f(errorType, "errorType");
        this.errorType = errorType;
        this.msg = str;
        this.srcPath = str2;
        this.destPath = str3;
    }
}
