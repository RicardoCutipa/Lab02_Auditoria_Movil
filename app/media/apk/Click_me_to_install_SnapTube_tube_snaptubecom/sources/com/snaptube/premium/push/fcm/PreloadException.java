package com.snaptube.premium.push.fcm;

import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u0000  2\u00060\u0001j\u0002`\u0002:\u0001!B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J2\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010\u0011¨\u0006\""}, d2 = {"Lcom/snaptube/premium/push/fcm/PreloadException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "code", "", "msg", "", "throwable", "<init>", "(ILjava/lang/String;Ljava/lang/Throwable;)V", "toString", "()Ljava/lang/String;", "component1", "()I", "component2", "component3", "()Ljava/lang/Throwable;", "copy", "(ILjava/lang/String;Ljava/lang/Throwable;)Lcom/snaptube/premium/push/fcm/PreloadException;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getCode", "Ljava/lang/String;", "getMsg", "Ljava/lang/Throwable;", "getThrowable", "Companion", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class PreloadException extends Exception {
    @NotNull
    public static final a Companion = new a(null);
    public static final int INTENT_EMPTY = 3;
    public static final int NOT_SHOW_PUSH = 1;
    public static final int PRELOAD_NOT_SUPPORTED = 2;
    public static final int PRELOAD_OK = 0;
    public static final int TYPE_NOT_VIDEO = 4;
    public static final int UNKNOWN = 5;
    private final int code;
    @Nullable
    private final String msg;
    @Nullable
    private final Throwable throwable;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @JvmOverloads
    public PreloadException(int i, @Nullable String str) {
        this(i, str, null, 4, null);
    }

    public static /* synthetic */ PreloadException copy$default(PreloadException preloadException, int i, String str, Throwable th, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = preloadException.code;
        }
        if ((i2 & 2) != 0) {
            str = preloadException.msg;
        }
        if ((i2 & 4) != 0) {
            th = preloadException.throwable;
        }
        return preloadException.copy(i, str, th);
    }

    public final int component1() {
        return this.code;
    }

    @Nullable
    public final String component2() {
        return this.msg;
    }

    @Nullable
    public final Throwable component3() {
        return this.throwable;
    }

    @NotNull
    public final PreloadException copy(int i, @Nullable String str, @Nullable Throwable th) {
        return new PreloadException(i, str, th);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PreloadException) {
            PreloadException preloadException = (PreloadException) obj;
            return this.code == preloadException.code && cr3.a(this.msg, preloadException.msg) && cr3.a(this.throwable, preloadException.throwable);
        }
        return false;
    }

    public final int getCode() {
        return this.code;
    }

    @Nullable
    public final String getMsg() {
        return this.msg;
    }

    @Nullable
    public final Throwable getThrowable() {
        return this.throwable;
    }

    public int hashCode() {
        int i = this.code * 31;
        String str = this.msg;
        int hashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Throwable th = this.throwable;
        return hashCode + (th != null ? th.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        int i = this.code;
        String str = this.msg;
        return "PreloadException{code='" + i + "', msg='" + str + "'}";
    }

    public /* synthetic */ PreloadException(int i, String str, Throwable th, int i2, nf1 nf1Var) {
        this(i, str, (i2 & 4) != 0 ? null : th);
    }

    @JvmOverloads
    public PreloadException(int i, @Nullable String str, @Nullable Throwable th) {
        this.code = i;
        this.msg = str;
        this.throwable = th;
    }
}
