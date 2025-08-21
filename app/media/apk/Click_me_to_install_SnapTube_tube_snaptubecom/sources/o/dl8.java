package o;

import com.dayuwuxian.safebox.exception.VaultError;
import com.dayuwuxian.safebox.exception.VaultException;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
/* loaded from: classes2.dex */
public final class dl8 {
    public static final dl8 a = new dl8();

    public static final VaultException b(Throwable th) {
        while (th != null) {
            if (th instanceof VaultException) {
                return (VaultException) th;
            }
            th = th.getCause();
        }
        return null;
    }

    public static final void d(Throwable th, String str, String str2, String str3) {
        VaultException b = b(th);
        if (b == null) {
            b = new VaultException(VaultError.OTHER_ERROR, null, new RuntimeException((th == null || (r10 = th.getMessage()) == null) ? "throwable == null" : "throwable == null"), str, null, false, 32, null);
        }
        a.c(b, str2, str3);
    }

    public static /* synthetic */ void e(Throwable th, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        d(th, str, str2, str3);
    }

    public final String a(Throwable th) {
        if (th instanceof VaultException) {
            VaultException vaultException = (VaultException) th;
            if (vaultException.getVaultError().isNeedShowTips()) {
                return vaultException.getVaultError().getDescription();
            }
        }
        String string = GlobalConfig.getAppContext().getString(R$string.snack_lock_failed);
        cr3.e(string, "{\n      GlobalConfig.get….snack_lock_failed)\n    }");
        return string;
    }

    public final void c(VaultException vaultException, String str, String str2) {
        f(vaultException, str, str2);
        g(vaultException);
    }

    public final void f(VaultException vaultException, String str, String str2) {
        String str3;
        boolean isLock = vaultException.isLock();
        String description = vaultException.getVaultError().getDescription();
        Exception exception = vaultException.getException();
        if (exception != null) {
            str3 = exception.getMessage();
        } else {
            str3 = null;
        }
        String errorDetail = vaultException.errorDetail();
        lq6.t(isLock, description, str3 + ",errorDetail:" + errorDetail, vaultException.getSrcPath(), vaultException.getDestPath(), vaultException.getVaultError().getErrorCode(), str, str2);
    }

    public final void g(VaultException vaultException) {
    }
}
