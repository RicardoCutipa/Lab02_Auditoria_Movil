package com.snaptube.exoplayer.exception;

import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u000f2\u00060\u0001j\u0002`\u0002:\u0001\u0010B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/snaptube/exoplayer/exception/STPlaybackException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "type", "", "msg", "<init>", "(ILjava/lang/String;)V", "I", "getType", "()I", "Ljava/lang/String;", "getMsg", "()Ljava/lang/String;", "Companion", "a", "exoplayer_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class STPlaybackException extends Exception {
    @NotNull
    public static final a Companion = new a(null);
    public static final int TYPE_LIVE_NOT_SUPPORTED = 0;
    public static final int TYPE_NONE = -2;
    public static final int TYPE_UNKNOWN = -1;
    @NotNull
    private final String msg;
    private final int type;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public STPlaybackException(int i, @NotNull String str) {
        super(str);
        cr3.f(str, "msg");
        this.type = i;
        this.msg = str;
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }

    public final int getType() {
        return this.type;
    }
}
