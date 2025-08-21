package com.snaptube.playerv2.exception;

import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/snaptube/playerv2/exception/MediaSourceNotFoundException;", "Lcom/snaptube/playerv2/exception/MediaSourceException;", "reason", "", "(Ljava/lang/String;)V", "cause", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MediaSourceNotFoundException extends MediaSourceException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaSourceNotFoundException(@NotNull String str) {
        super(str);
        cr3.f(str, "reason");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaSourceNotFoundException(@NotNull String str, @NotNull Throwable th) {
        super(str, th);
        cr3.f(str, "reason");
        cr3.f(th, "cause");
    }
}
