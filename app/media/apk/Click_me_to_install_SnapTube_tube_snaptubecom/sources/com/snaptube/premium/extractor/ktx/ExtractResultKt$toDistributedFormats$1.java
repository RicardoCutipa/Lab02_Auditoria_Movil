package com.snaptube.premium.extractor.ktx;

import com.snaptube.extractor.pluginlib.models.Format;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.vu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/snaptube/extractor/pluginlib/models/Format;", "kotlin.jvm.PlatformType", "invoke", "(Lcom/snaptube/extractor/pluginlib/models/Format;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
final class ExtractResultKt$toDistributedFormats$1 extends Lambda implements vu2 {
    public static final ExtractResultKt$toDistributedFormats$1 INSTANCE = new ExtractResultKt$toDistributedFormats$1();

    public ExtractResultKt$toDistributedFormats$1() {
        super(1);
    }

    @Override // o.vu2
    @NotNull
    public final Boolean invoke(Format format) {
        return Boolean.valueOf(format.isVideo());
    }
}
