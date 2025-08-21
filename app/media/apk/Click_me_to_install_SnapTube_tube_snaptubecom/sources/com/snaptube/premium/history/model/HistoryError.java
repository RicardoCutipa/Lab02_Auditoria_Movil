package com.snaptube.premium.history.model;

import kotlin.Metadata;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/snaptube/premium/history/model/HistoryError;", "", "", "id", "", "errMsg", "<init>", "(ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "I", "getId", "()I", "Ljava/lang/String;", "Companion", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class HistoryError extends Throwable {
    @NotNull
    public static final a Companion = new a(null);
    public static final int ERROR_COMMON_ERROR = -104;
    public static final int ERROR_EMPTY_HISTORY = -100;
    public static final int ERROR_NETWORK_ERROR = -102;
    public static final int ERROR_NO_NETWORK = -103;
    public static final int ERROR_UPLOAD_INTERVAL = -101;
    @Nullable
    private final String errMsg;
    private final int id;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public HistoryError(int i, @Nullable String str) {
        this.id = i;
        this.errMsg = str;
    }

    public final int getId() {
        return this.id;
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        int i = this.id;
        String str = this.errMsg;
        return "HistoryError [" + i + ", " + str + "]";
    }

    public /* synthetic */ HistoryError(int i, String str, int i2, nf1 nf1Var) {
        this(i, (i2 & 2) != 0 ? null : str);
    }
}
