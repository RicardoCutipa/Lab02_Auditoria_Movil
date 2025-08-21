package com.snaptube.plugin.extension.nonlifecycle.youtubemode;

import androidx.annotation.Keep;
import androidx.annotation.StringRes;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010&\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\fHÆ\u0003J\\\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0003HÖ\u0001J\t\u0010.\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006/"}, d2 = {"Lcom/snaptube/plugin/extension/nonlifecycle/youtubemode/YoutubeFormatBean;", "", "qualityType", "", "identityTag", "", "icon", "label", "info", SnaptubeAdModel.KEY_FORMAT, "Lcom/snaptube/extractor/pluginlib/models/Format;", "youtubeCodec", "Lcom/snaptube/extractor/pluginlib/youtube/YoutubeCodec;", "(ILjava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Lcom/snaptube/extractor/pluginlib/models/Format;Lcom/snaptube/extractor/pluginlib/youtube/YoutubeCodec;)V", "getFormat", "()Lcom/snaptube/extractor/pluginlib/models/Format;", "setFormat", "(Lcom/snaptube/extractor/pluginlib/models/Format;)V", "getIcon", "()I", "getIdentityTag", "()Ljava/lang/String;", "setIdentityTag", "(Ljava/lang/String;)V", "getInfo", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLabel", "getQualityType", "getYoutubeCodec", "()Lcom/snaptube/extractor/pluginlib/youtube/YoutubeCodec;", "setYoutubeCodec", "(Lcom/snaptube/extractor/pluginlib/youtube/YoutubeCodec;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(ILjava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Lcom/snaptube/extractor/pluginlib/models/Format;Lcom/snaptube/extractor/pluginlib/youtube/YoutubeCodec;)Lcom/snaptube/plugin/extension/nonlifecycle/youtubemode/YoutubeFormatBean;", "equals", "", "other", "hashCode", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class YoutubeFormatBean {
    @Nullable
    private Format format;
    private final int icon;
    @NotNull
    private String identityTag;
    @Nullable
    private final Integer info;
    @Nullable
    private final Integer label;
    private final int qualityType;
    @Nullable
    private YoutubeCodec youtubeCodec;

    public YoutubeFormatBean(int i, @NotNull String str, int i2, @StringRes @Nullable Integer num, @StringRes @Nullable Integer num2, @Nullable Format format, @Nullable YoutubeCodec youtubeCodec) {
        cr3.f(str, "identityTag");
        this.qualityType = i;
        this.identityTag = str;
        this.icon = i2;
        this.label = num;
        this.info = num2;
        this.format = format;
        this.youtubeCodec = youtubeCodec;
    }

    public static /* synthetic */ YoutubeFormatBean copy$default(YoutubeFormatBean youtubeFormatBean, int i, String str, int i2, Integer num, Integer num2, Format format, YoutubeCodec youtubeCodec, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = youtubeFormatBean.qualityType;
        }
        if ((i3 & 2) != 0) {
            str = youtubeFormatBean.identityTag;
        }
        String str2 = str;
        if ((i3 & 4) != 0) {
            i2 = youtubeFormatBean.icon;
        }
        int i4 = i2;
        if ((i3 & 8) != 0) {
            num = youtubeFormatBean.label;
        }
        Integer num3 = num;
        if ((i3 & 16) != 0) {
            num2 = youtubeFormatBean.info;
        }
        Integer num4 = num2;
        if ((i3 & 32) != 0) {
            format = youtubeFormatBean.format;
        }
        Format format2 = format;
        if ((i3 & 64) != 0) {
            youtubeCodec = youtubeFormatBean.youtubeCodec;
        }
        return youtubeFormatBean.copy(i, str2, i4, num3, num4, format2, youtubeCodec);
    }

    public final int component1() {
        return this.qualityType;
    }

    @NotNull
    public final String component2() {
        return this.identityTag;
    }

    public final int component3() {
        return this.icon;
    }

    @Nullable
    public final Integer component4() {
        return this.label;
    }

    @Nullable
    public final Integer component5() {
        return this.info;
    }

    @Nullable
    public final Format component6() {
        return this.format;
    }

    @Nullable
    public final YoutubeCodec component7() {
        return this.youtubeCodec;
    }

    @NotNull
    public final YoutubeFormatBean copy(int i, @NotNull String str, int i2, @StringRes @Nullable Integer num, @StringRes @Nullable Integer num2, @Nullable Format format, @Nullable YoutubeCodec youtubeCodec) {
        cr3.f(str, "identityTag");
        return new YoutubeFormatBean(i, str, i2, num, num2, format, youtubeCodec);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof YoutubeFormatBean) {
            YoutubeFormatBean youtubeFormatBean = (YoutubeFormatBean) obj;
            return this.qualityType == youtubeFormatBean.qualityType && cr3.a(this.identityTag, youtubeFormatBean.identityTag) && this.icon == youtubeFormatBean.icon && cr3.a(this.label, youtubeFormatBean.label) && cr3.a(this.info, youtubeFormatBean.info) && cr3.a(this.format, youtubeFormatBean.format) && this.youtubeCodec == youtubeFormatBean.youtubeCodec;
        }
        return false;
    }

    @Nullable
    public final Format getFormat() {
        return this.format;
    }

    public final int getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getIdentityTag() {
        return this.identityTag;
    }

    @Nullable
    public final Integer getInfo() {
        return this.info;
    }

    @Nullable
    public final Integer getLabel() {
        return this.label;
    }

    public final int getQualityType() {
        return this.qualityType;
    }

    @Nullable
    public final YoutubeCodec getYoutubeCodec() {
        return this.youtubeCodec;
    }

    public int hashCode() {
        int hashCode = ((((this.qualityType * 31) + this.identityTag.hashCode()) * 31) + this.icon) * 31;
        Integer num = this.label;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.info;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Format format = this.format;
        int hashCode4 = (hashCode3 + (format == null ? 0 : format.hashCode())) * 31;
        YoutubeCodec youtubeCodec = this.youtubeCodec;
        return hashCode4 + (youtubeCodec != null ? youtubeCodec.hashCode() : 0);
    }

    public final void setFormat(@Nullable Format format) {
        this.format = format;
    }

    public final void setIdentityTag(@NotNull String str) {
        cr3.f(str, "<set-?>");
        this.identityTag = str;
    }

    public final void setYoutubeCodec(@Nullable YoutubeCodec youtubeCodec) {
        this.youtubeCodec = youtubeCodec;
    }

    @NotNull
    public String toString() {
        int i = this.qualityType;
        String str = this.identityTag;
        int i2 = this.icon;
        Integer num = this.label;
        Integer num2 = this.info;
        Format format = this.format;
        YoutubeCodec youtubeCodec = this.youtubeCodec;
        return "YoutubeFormatBean(qualityType=" + i + ", identityTag=" + str + ", icon=" + i2 + ", label=" + num + ", info=" + num2 + ", format=" + format + ", youtubeCodec=" + youtubeCodec + ")";
    }

    public /* synthetic */ YoutubeFormatBean(int i, String str, int i2, Integer num, Integer num2, Format format, YoutubeCodec youtubeCodec, int i3, nf1 nf1Var) {
        this(i, str, i2, num, num2, (i3 & 32) != 0 ? null : format, (i3 & 64) != 0 ? null : youtubeCodec);
    }
}
