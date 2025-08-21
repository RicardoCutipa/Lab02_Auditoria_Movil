package com.dayuwuxian.safebox.exception;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002BM\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0013\u0010\u0018\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0096\u0002J\u0006\u0010\u001b\u001a\u00020\tJ\b\u0010\u001c\u001a\u00020\u001dH\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0007\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001e"}, d2 = {"Lcom/dayuwuxian/safebox/exception/VaultException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "vaultError", "Lcom/dayuwuxian/safebox/exception/VaultError;", "vaultAction", "Lcom/dayuwuxian/safebox/exception/VaultAction;", "exception", "srcPath", "", "destPath", "isLock", "", "(Lcom/dayuwuxian/safebox/exception/VaultError;Lcom/dayuwuxian/safebox/exception/VaultAction;Ljava/lang/Exception;Ljava/lang/String;Ljava/lang/String;Z)V", "getDestPath", "()Ljava/lang/String;", "getException", "()Ljava/lang/Exception;", "()Z", "getSrcPath", "getVaultAction", "()Lcom/dayuwuxian/safebox/exception/VaultAction;", "getVaultError", "()Lcom/dayuwuxian/safebox/exception/VaultError;", "equals", "other", "", "errorDetail", "hashCode", "", "safebox_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVaultException.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VaultException.kt\ncom/dayuwuxian/safebox/exception/VaultException\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,25:1\n1#2:26\n*E\n"})
/* loaded from: classes2.dex */
public final class VaultException extends Exception {
    @Nullable
    private final String destPath;
    @Nullable
    private final Exception exception;
    private final boolean isLock;
    @Nullable
    private final String srcPath;
    @Nullable
    private final VaultAction vaultAction;
    @NotNull
    private final VaultError vaultError;

    public /* synthetic */ VaultException(VaultError vaultError, VaultAction vaultAction, Exception exc, String str, String str2, boolean z, int i, nf1 nf1Var) {
        this(vaultError, (i & 2) != 0 ? null : vaultAction, (i & 4) != 0 ? null : exc, (i & 8) != 0 ? null : str, (i & 16) == 0 ? str2 : null, (i & 32) != 0 ? false : z);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj != null && (obj instanceof VaultException) && ((VaultException) obj).vaultError.getErrorCode() == this.vaultError.getErrorCode()) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String errorDetail() {
        boolean z;
        boolean z2;
        long j;
        boolean z3;
        String str = this.srcPath;
        boolean z4 = false;
        if (str != null) {
            z = new File(str).exists();
        } else {
            z = false;
        }
        String str2 = this.srcPath;
        if (str2 != null) {
            z2 = new File(str2).canWrite();
        } else {
            z2 = false;
        }
        String str3 = this.srcPath;
        long j2 = -1;
        if (str3 != null) {
            j = new File(str3).length();
        } else {
            j = -1;
        }
        String str4 = this.destPath;
        if (str4 != null) {
            z3 = new File(str4).exists();
        } else {
            z3 = false;
        }
        String str5 = this.destPath;
        if (str5 != null) {
            z4 = new File(str5).canWrite();
        }
        String str6 = this.destPath;
        if (str6 != null) {
            j2 = new File(str6).length();
        }
        return "srcPath.exist:" + z + ", srcPath.canWrite:" + z2 + ", srcPath.length:" + j + ", destPath.exist:" + z3 + ", destPath.canWrite:" + z4 + ", destPath.length:" + j2;
    }

    @Nullable
    public final String getDestPath() {
        return this.destPath;
    }

    @Nullable
    public final Exception getException() {
        return this.exception;
    }

    @Nullable
    public final String getSrcPath() {
        return this.srcPath;
    }

    @Nullable
    public final VaultAction getVaultAction() {
        return this.vaultAction;
    }

    @NotNull
    public final VaultError getVaultError() {
        return this.vaultError;
    }

    public int hashCode() {
        return this.vaultError.getErrorCode();
    }

    public final boolean isLock() {
        return this.isLock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VaultException(@NotNull VaultError vaultError, @Nullable VaultAction vaultAction, @Nullable Exception exc, @Nullable String str, @Nullable String str2, boolean z) {
        super(exc);
        cr3.f(vaultError, "vaultError");
        this.vaultError = vaultError;
        this.vaultAction = vaultAction;
        this.exception = exc;
        this.srcPath = str;
        this.destPath = str2;
        this.isLock = z;
    }
}
