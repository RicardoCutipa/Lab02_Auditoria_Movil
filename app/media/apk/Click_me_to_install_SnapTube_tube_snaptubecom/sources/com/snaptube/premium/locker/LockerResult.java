package com.snaptube.premium.locker;

import kotlin.Metadata;
import o.cr3;
import o.nf1;
/* loaded from: classes4.dex */
public final class LockerResult {
    public static final a f = new a(null);
    public final boolean a;
    public final String b;
    public final String c;
    public final Exception d;
    public final boolean e;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/snaptube/premium/locker/LockerResult$ErrorType;", "", "(Ljava/lang/String;I)V", "SRC_PATH_INVALID", "DEST_PATH_INVALID", "CREATE_NO_MEDIA_ERROR", "DEST_IS_NULL", "SRC_NOT_EXIST", "DEST_EXIST", "NO_PERMISSION", "SRC_IS_NOT_FILE", "DEST_IS_NOT_FILE", "COPY_FAIL", "UNKNOWN", "DELETE_FAIL", "locker_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public enum ErrorType {
        SRC_PATH_INVALID,
        DEST_PATH_INVALID,
        CREATE_NO_MEDIA_ERROR,
        DEST_IS_NULL,
        SRC_NOT_EXIST,
        DEST_EXIST,
        NO_PERMISSION,
        SRC_IS_NOT_FILE,
        DEST_IS_NOT_FILE,
        COPY_FAIL,
        UNKNOWN,
        DELETE_FAIL
    }

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public static /* synthetic */ LockerResult b(a aVar, String str, Exception exc, int i, Object obj) {
            if ((i & 2) != 0) {
                exc = null;
            }
            return aVar.a(str, exc);
        }

        public final LockerResult a(String str, Exception exc) {
            return new LockerResult(false, str, null, exc, false, 20, null);
        }

        public final LockerResult c(String str) {
            return new LockerResult(true, null, str, null, false, 26, null);
        }

        public final LockerResult d(String str, boolean z) {
            return new LockerResult(true, null, str, null, z, 10, null);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public LockerResult(boolean z, String str, String str2, Exception exc, boolean z2) {
        this.a = z;
        this.b = str;
        this.c = str2;
        this.d = exc;
        this.e = z2;
    }

    public final String a() {
        return this.c;
    }

    public final Exception b() {
        return this.d;
    }

    public final boolean c() {
        return this.a;
    }

    public final boolean d() {
        return this.e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LockerResult) {
            LockerResult lockerResult = (LockerResult) obj;
            return this.a == lockerResult.a && cr3.a(this.b, lockerResult.b) && cr3.a(this.c, lockerResult.c) && cr3.a(this.d, lockerResult.d) && this.e == lockerResult.e;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    public int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        String str = this.b;
        int hashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Exception exc = this.d;
        int hashCode3 = (hashCode2 + (exc != null ? exc.hashCode() : 0)) * 31;
        boolean z2 = this.e;
        return hashCode3 + (z2 ? 1 : z2 ? 1 : 0);
    }

    public String toString() {
        boolean z = this.a;
        String str = this.b;
        String str2 = this.c;
        Exception exc = this.d;
        boolean z2 = this.e;
        return "LockerResult(success=" + z + ", msg=" + str + ", destFilePath=" + str2 + ", exception=" + exc + ", isUseSecondPath=" + z2 + ")";
    }

    public /* synthetic */ LockerResult(boolean z, String str, String str2, Exception exc, boolean z2, int i, nf1 nf1Var) {
        this(z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : exc, (i & 16) != 0 ? false : z2);
    }
}
