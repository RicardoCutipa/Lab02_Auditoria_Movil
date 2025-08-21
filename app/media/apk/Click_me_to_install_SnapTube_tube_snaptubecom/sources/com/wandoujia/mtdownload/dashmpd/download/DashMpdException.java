package com.wandoujia.mtdownload.dashmpd.download;

import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \u00112\u00060\u0001j\u0002`\u0002:\u0001\u0012B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0005\u0010\u000bB\u0019\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\rJ\r\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/wandoujia/mtdownload/dashmpd/download/DashMpdException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "cause", "<init>", "(Ljava/lang/Throwable;)V", "", "errorNo", "", "message", "(ILjava/lang/String;)V", "throwable", "(ILjava/lang/Throwable;)V", "getErrorNo", "()I", "I", "Companion", "a", "mt-download_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class DashMpdException extends Exception {
    @NotNull
    public static final a Companion = new a(null);
    public static final int ERRNO_DOWNLOAD_FILE_INVALID = 2;
    public static final int ERRNO_ENCRYPT_STREAM = 7;
    public static final int ERRNO_ERROR_SAVE_PATH = 1;
    public static final int ERRNO_ERROR_URL = 3;
    public static final int ERRNO_MERGE_SEGMENTS = 6;
    public static final int ERRNO_NOT_SUPPORT_LIVE_STREAM = 4;
    public static final int ERRNO_PARSE = 8;
    public static final int ERRNO_PARSE_SUBRANGE_SEGMENT = 5;
    public static final int ERRNO_UNKNOWN = 0;
    private int errorNo;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DashMpdException(@NotNull Throwable th) {
        super(th);
        cr3.f(th, "cause");
    }

    public final int getErrorNo() {
        return this.errorNo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DashMpdException(int i, @NotNull String str) {
        super(str);
        cr3.f(str, "message");
        this.errorNo = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DashMpdException(int i, @NotNull Throwable th) {
        super(th);
        cr3.f(th, "throwable");
        this.errorNo = i;
    }
}
