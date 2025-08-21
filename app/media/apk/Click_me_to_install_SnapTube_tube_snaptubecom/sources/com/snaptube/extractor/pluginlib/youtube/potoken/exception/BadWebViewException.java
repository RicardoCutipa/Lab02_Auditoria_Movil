package com.snaptube.extractor.pluginlib.youtube.potoken.exception;

import com.snaptube.extractor.pluginlib.common.ExtractException;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/snaptube/extractor/pluginlib/youtube/potoken/exception/BadWebViewException;", "Lcom/snaptube/extractor/pluginlib/common/ExtractException;", "message", "", "(Ljava/lang/String;)V", "extractor-plugin-lib_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BadWebViewException extends ExtractException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BadWebViewException(@NotNull String str) {
        super(24, str);
        cr3.f(str, "message");
    }
}
