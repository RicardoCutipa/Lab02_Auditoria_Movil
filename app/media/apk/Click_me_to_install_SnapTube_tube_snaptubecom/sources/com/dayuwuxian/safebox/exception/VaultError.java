package com.dayuwuxian.safebox.exception;

import com.mbridge.msdk.newreward.function.common.MBridgeError;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
import kotlin.Metadata;
import net.pubnative.library.request.PubnativeAsset;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum NO_PERMISSION uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:444)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:368)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:333)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:318)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:258)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:289)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B)\b\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tB\u001f\b\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000ej\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%¨\u0006&"}, d2 = {"Lcom/dayuwuxian/safebox/exception/VaultError;", "", "errorCode", "", PubnativeAsset.DESCRIPTION, "", "reportAction", "isNeedShowTips", "", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Z)V", "(Ljava/lang/String;IILjava/lang/String;Z)V", "getDescription", "()Ljava/lang/String;", "setDescription", "(Ljava/lang/String;)V", "getErrorCode", "()I", "setErrorCode", "(I)V", "()Z", "setNeedShowTips", "(Z)V", "getReportAction", "setReportAction", "UNKNOWN_ERROR", "NO_PERMISSION", "ORIGINAL_NOT_EXIST", "NOT_ENOUGH_SPACE", "CREATE_SECRET_DIRECTORY_FAIL", "MAKE_TARGET_PATH_FAIL", "UPDATE_MEDIA_DB_ERROR", "RENAME_FILE_ERROR", "LOCK_UNLOCK_ERROR_TYPE_COPY_ERROR", "LOCK_UNLOCK_ERROR_TYPE_DEST_NO_FILE", "LOCK_UNLOCK_ERROR_TYPE_SRC_NO_FILE", "FILE_PATH_EXIST", "LOG_ERROR", "OTHER_ERROR", "safebox_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class VaultError {
    public static final VaultError CREATE_SECRET_DIRECTORY_FAIL;
    public static final VaultError FILE_PATH_EXIST;
    public static final VaultError LOCK_UNLOCK_ERROR_TYPE_COPY_ERROR;
    public static final VaultError LOCK_UNLOCK_ERROR_TYPE_DEST_NO_FILE;
    public static final VaultError LOCK_UNLOCK_ERROR_TYPE_SRC_NO_FILE;
    public static final VaultError LOG_ERROR;
    public static final VaultError MAKE_TARGET_PATH_FAIL;
    public static final VaultError NOT_ENOUGH_SPACE;
    public static final VaultError NO_PERMISSION;
    public static final VaultError ORIGINAL_NOT_EXIST;
    public static final VaultError OTHER_ERROR;
    public static final VaultError RENAME_FILE_ERROR;
    public static final VaultError UNKNOWN_ERROR = new VaultError("UNKNOWN_ERROR", 0, -1, MBridgeError.ERROR_MESSAGE_UN_KNOWN, "", false);
    public static final VaultError UPDATE_MEDIA_DB_ERROR;
    public static final /* synthetic */ VaultError[] a;
    @NotNull
    private String description;
    private int errorCode;
    private boolean isNeedShowTips;
    @Nullable
    private String reportAction;

    static {
        String string = GlobalConfig.getAppContext().getString(R$string.vault_lock_failed_no_access);
        cr3.e(string, "getAppContext().getStrin…lt_lock_failed_no_access)");
        NO_PERMISSION = new VaultError("NO_PERMISSION", 1, 0, string, "", true);
        String string2 = GlobalConfig.getAppContext().getString(R$string.vault_lock_failed_not_exist);
        cr3.e(string2, "getAppContext().getStrin…lt_lock_failed_not_exist)");
        ORIGINAL_NOT_EXIST = new VaultError("ORIGINAL_NOT_EXIST", 2, 2, string2, "src_no_exit", true);
        String string3 = GlobalConfig.getAppContext().getString(R$string.vault_lock_failed_no_space);
        cr3.e(string3, "getAppContext().getStrin…ult_lock_failed_no_space)");
        NOT_ENOUGH_SPACE = new VaultError("NOT_ENOUGH_SPACE", 3, 3, string3, "", true);
        CREATE_SECRET_DIRECTORY_FAIL = new VaultError("CREATE_SECRET_DIRECTORY_FAIL", 4, 4, "create secrete dir error", "create_secret_error", false);
        MAKE_TARGET_PATH_FAIL = new VaultError("MAKE_TARGET_PATH_FAIL", 5, 5, "makeSecretPath failed", "dest_file_null", false);
        UPDATE_MEDIA_DB_ERROR = new VaultError("UPDATE_MEDIA_DB_ERROR", 6, 6, "lock media on db error", "media_db", false);
        RENAME_FILE_ERROR = new VaultError("RENAME_FILE_ERROR", 7, 7, "rename file error", false);
        LOCK_UNLOCK_ERROR_TYPE_COPY_ERROR = new VaultError("LOCK_UNLOCK_ERROR_TYPE_COPY_ERROR", 8, 8, "copy error", false);
        LOCK_UNLOCK_ERROR_TYPE_DEST_NO_FILE = new VaultError("LOCK_UNLOCK_ERROR_TYPE_DEST_NO_FILE", 9, 9, "dest is no file", false);
        LOCK_UNLOCK_ERROR_TYPE_SRC_NO_FILE = new VaultError("LOCK_UNLOCK_ERROR_TYPE_SRC_NO_FILE", 10, 10, "src is no file", false);
        FILE_PATH_EXIST = new VaultError("FILE_PATH_EXIST", 11, 11, "file path exist", false);
        LOG_ERROR = new VaultError("LOG_ERROR", 12, 12, "log error", false);
        OTHER_ERROR = new VaultError("OTHER_ERROR", 13, 13, "other error", false);
        a = a();
    }

    public VaultError(String str, int i, int i2, String str2, String str3, boolean z) {
        this.errorCode = i2;
        this.description = str2;
        this.reportAction = str3;
        this.isNeedShowTips = z;
    }

    public static final /* synthetic */ VaultError[] a() {
        return new VaultError[]{UNKNOWN_ERROR, NO_PERMISSION, ORIGINAL_NOT_EXIST, NOT_ENOUGH_SPACE, CREATE_SECRET_DIRECTORY_FAIL, MAKE_TARGET_PATH_FAIL, UPDATE_MEDIA_DB_ERROR, RENAME_FILE_ERROR, LOCK_UNLOCK_ERROR_TYPE_COPY_ERROR, LOCK_UNLOCK_ERROR_TYPE_DEST_NO_FILE, LOCK_UNLOCK_ERROR_TYPE_SRC_NO_FILE, FILE_PATH_EXIST, LOG_ERROR, OTHER_ERROR};
    }

    public static VaultError valueOf(String str) {
        return (VaultError) Enum.valueOf(VaultError.class, str);
    }

    public static VaultError[] values() {
        return (VaultError[]) a.clone();
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    @Nullable
    public final String getReportAction() {
        return this.reportAction;
    }

    public final boolean isNeedShowTips() {
        return this.isNeedShowTips;
    }

    public final void setDescription(@NotNull String str) {
        cr3.f(str, "<set-?>");
        this.description = str;
    }

    public final void setErrorCode(int i) {
        this.errorCode = i;
    }

    public final void setNeedShowTips(boolean z) {
        this.isNeedShowTips = z;
    }

    public final void setReportAction(@Nullable String str) {
        this.reportAction = str;
    }

    public VaultError(String str, int i, int i2, String str2, boolean z) {
        this.errorCode = i2;
        this.description = str2;
        this.isNeedShowTips = z;
    }
}
