package com.snaptube.premium.extractor.ktx;

import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.Format;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.cr3;
import o.lo1;
import o.vu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/snaptube/extractor/pluginlib/models/Format;", "kotlin.jvm.PlatformType", "it", "Lo/lo1;", "invoke", "(Lcom/snaptube/extractor/pluginlib/models/Format;)Lo/lo1;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes4.dex */
final class ExtractResultKt$toDistributedFormats$2 extends Lambda implements vu2 {
    final /* synthetic */ ExtractResult $this_toDistributedFormats;
    final /* synthetic */ String $videoId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtractResultKt$toDistributedFormats$2(String str, ExtractResult extractResult) {
        super(1);
        this.$videoId = str;
        this.$this_toDistributedFormats = extractResult;
    }

    @Override // o.vu2
    @NotNull
    public final lo1 invoke(Format format) {
        cr3.e(format, "it");
        String str = this.$videoId;
        String j = this.$this_toDistributedFormats.g().j();
        cr3.e(j, "pageContext.url");
        return ExtractResultKt.b(format, str, j);
    }
}
