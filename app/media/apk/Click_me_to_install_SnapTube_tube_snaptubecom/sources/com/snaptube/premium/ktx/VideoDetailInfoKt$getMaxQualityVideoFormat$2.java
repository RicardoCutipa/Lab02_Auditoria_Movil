package com.snaptube.premium.ktx;

import com.snaptube.extractor.pluginlib.models.Format;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.jv2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "a", "Lcom/snaptube/extractor/pluginlib/models/Format;", "kotlin.jvm.PlatformType", "b", "invoke", "(Lcom/snaptube/extractor/pluginlib/models/Format;Lcom/snaptube/extractor/pluginlib/models/Format;)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
final class VideoDetailInfoKt$getMaxQualityVideoFormat$2 extends Lambda implements jv2 {
    public static final VideoDetailInfoKt$getMaxQualityVideoFormat$2 INSTANCE = new VideoDetailInfoKt$getMaxQualityVideoFormat$2();

    public VideoDetailInfoKt$getMaxQualityVideoFormat$2() {
        super(2);
    }

    @Override // o.jv2
    @NotNull
    public final Integer invoke(Format format, Format format2) {
        return Integer.valueOf(format.getQuality() - format2.getQuality());
    }
}
