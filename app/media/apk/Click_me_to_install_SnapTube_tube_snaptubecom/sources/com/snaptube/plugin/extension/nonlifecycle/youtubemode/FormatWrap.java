package com.snaptube.plugin.extension.nonlifecycle.youtubemode;

import androidx.annotation.Keep;
import androidx.annotation.StringRes;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JD\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0007HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/snaptube/plugin/extension/nonlifecycle/youtubemode/FormatWrap;", "", SnaptubeAdModel.KEY_FORMAT, "Lcom/snaptube/extractor/pluginlib/models/Format;", "youtubeCodec", "Lcom/snaptube/extractor/pluginlib/youtube/YoutubeCodec;", "label", "", "info", "batchSize", "", "(Lcom/snaptube/extractor/pluginlib/models/Format;Lcom/snaptube/extractor/pluginlib/youtube/YoutubeCodec;Ljava/lang/Integer;Ljava/lang/Integer;F)V", "getBatchSize", "()F", "getFormat", "()Lcom/snaptube/extractor/pluginlib/models/Format;", "getInfo", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLabel", "getYoutubeCodec", "()Lcom/snaptube/extractor/pluginlib/youtube/YoutubeCodec;", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/snaptube/extractor/pluginlib/models/Format;Lcom/snaptube/extractor/pluginlib/youtube/YoutubeCodec;Ljava/lang/Integer;Ljava/lang/Integer;F)Lcom/snaptube/plugin/extension/nonlifecycle/youtubemode/FormatWrap;", "equals", "", "other", "hashCode", "toString", "", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FormatWrap {
    private final float batchSize;
    @NotNull
    private final Format format;
    @Nullable
    private final Integer info;
    @Nullable
    private final Integer label;
    @NotNull
    private final YoutubeCodec youtubeCodec;

    public FormatWrap(@NotNull Format format, @NotNull YoutubeCodec youtubeCodec, @StringRes @Nullable Integer num, @StringRes @Nullable Integer num2, float f) {
        cr3.f(format, SnaptubeAdModel.KEY_FORMAT);
        cr3.f(youtubeCodec, "youtubeCodec");
        this.format = format;
        this.youtubeCodec = youtubeCodec;
        this.label = num;
        this.info = num2;
        this.batchSize = f;
    }

    public static /* synthetic */ FormatWrap copy$default(FormatWrap formatWrap, Format format, YoutubeCodec youtubeCodec, Integer num, Integer num2, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            format = formatWrap.format;
        }
        if ((i & 2) != 0) {
            youtubeCodec = formatWrap.youtubeCodec;
        }
        YoutubeCodec youtubeCodec2 = youtubeCodec;
        if ((i & 4) != 0) {
            num = formatWrap.label;
        }
        Integer num3 = num;
        if ((i & 8) != 0) {
            num2 = formatWrap.info;
        }
        Integer num4 = num2;
        if ((i & 16) != 0) {
            f = formatWrap.batchSize;
        }
        return formatWrap.copy(format, youtubeCodec2, num3, num4, f);
    }

    @NotNull
    public final Format component1() {
        return this.format;
    }

    @NotNull
    public final YoutubeCodec component2() {
        return this.youtubeCodec;
    }

    @Nullable
    public final Integer component3() {
        return this.label;
    }

    @Nullable
    public final Integer component4() {
        return this.info;
    }

    public final float component5() {
        return this.batchSize;
    }

    @NotNull
    public final FormatWrap copy(@NotNull Format format, @NotNull YoutubeCodec youtubeCodec, @StringRes @Nullable Integer num, @StringRes @Nullable Integer num2, float f) {
        cr3.f(format, SnaptubeAdModel.KEY_FORMAT);
        cr3.f(youtubeCodec, "youtubeCodec");
        return new FormatWrap(format, youtubeCodec, num, num2, f);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FormatWrap) {
            FormatWrap formatWrap = (FormatWrap) obj;
            return cr3.a(this.format, formatWrap.format) && this.youtubeCodec == formatWrap.youtubeCodec && cr3.a(this.label, formatWrap.label) && cr3.a(this.info, formatWrap.info) && Float.compare(this.batchSize, formatWrap.batchSize) == 0;
        }
        return false;
    }

    public final float getBatchSize() {
        return this.batchSize;
    }

    @NotNull
    public final Format getFormat() {
        return this.format;
    }

    @Nullable
    public final Integer getInfo() {
        return this.info;
    }

    @Nullable
    public final Integer getLabel() {
        return this.label;
    }

    @NotNull
    public final YoutubeCodec getYoutubeCodec() {
        return this.youtubeCodec;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = ((this.format.hashCode() * 31) + this.youtubeCodec.hashCode()) * 31;
        Integer num = this.label;
        int i = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i2 = (hashCode2 + hashCode) * 31;
        Integer num2 = this.info;
        if (num2 != null) {
            i = num2.hashCode();
        }
        return ((i2 + i) * 31) + Float.floatToIntBits(this.batchSize);
    }

    @NotNull
    public String toString() {
        Format format = this.format;
        YoutubeCodec youtubeCodec = this.youtubeCodec;
        Integer num = this.label;
        Integer num2 = this.info;
        float f = this.batchSize;
        return "FormatWrap(format=" + format + ", youtubeCodec=" + youtubeCodec + ", label=" + num + ", info=" + num2 + ", batchSize=" + f + ")";
    }
}
