package com.snaptube.premium.preview.bar;

import androidx.annotation.Keep;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010(\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001bJ\t\u0010)\u001a\u00020\fHÆ\u0003J\t\u0010*\u001a\u00020\u000eHÆ\u0003Jf\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001¢\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020\u000e2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u0005HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u001e\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0011¨\u00061"}, d2 = {"Lcom/snaptube/premium/preview/bar/MusicBarData;", "", "filePath", "", "mediaType", "", "iconUrl", "title", RemoteConfigConstants$ResponseFieldKey.STATE, IntentUtil.POS, "", "from", "Lcom/snaptube/premium/preview/bar/MusicBarDataFrom;", "isValid", "", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Lcom/snaptube/premium/preview/bar/MusicBarDataFrom;Z)V", "getFilePath", "()Ljava/lang/String;", "getFrom", "()Lcom/snaptube/premium/preview/bar/MusicBarDataFrom;", "getIconUrl", "()Z", "setValid", "(Z)V", "getMediaType", "()I", "getPos", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getState", "()Ljava/lang/Integer;", "setState", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Lcom/snaptube/premium/preview/bar/MusicBarDataFrom;Z)Lcom/snaptube/premium/preview/bar/MusicBarData;", "equals", "other", "hashCode", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class MusicBarData {
    @NotNull
    private final String filePath;
    @NotNull
    private final MusicBarDataFrom from;
    @Nullable
    private final String iconUrl;
    private boolean isValid;
    private final int mediaType;
    @Nullable
    private final Long pos;
    @Nullable
    private Integer state;
    @Nullable
    private final String title;

    public MusicBarData(@NotNull String str, int i, @Nullable String str2, @Nullable String str3, @Nullable Integer num, @Nullable Long l, @NotNull MusicBarDataFrom musicBarDataFrom, boolean z) {
        cr3.f(str, "filePath");
        cr3.f(musicBarDataFrom, "from");
        this.filePath = str;
        this.mediaType = i;
        this.iconUrl = str2;
        this.title = str3;
        this.state = num;
        this.pos = l;
        this.from = musicBarDataFrom;
        this.isValid = z;
    }

    @NotNull
    public final String component1() {
        return this.filePath;
    }

    public final int component2() {
        return this.mediaType;
    }

    @Nullable
    public final String component3() {
        return this.iconUrl;
    }

    @Nullable
    public final String component4() {
        return this.title;
    }

    @Nullable
    public final Integer component5() {
        return this.state;
    }

    @Nullable
    public final Long component6() {
        return this.pos;
    }

    @NotNull
    public final MusicBarDataFrom component7() {
        return this.from;
    }

    public final boolean component8() {
        return this.isValid;
    }

    @NotNull
    public final MusicBarData copy(@NotNull String str, int i, @Nullable String str2, @Nullable String str3, @Nullable Integer num, @Nullable Long l, @NotNull MusicBarDataFrom musicBarDataFrom, boolean z) {
        cr3.f(str, "filePath");
        cr3.f(musicBarDataFrom, "from");
        return new MusicBarData(str, i, str2, str3, num, l, musicBarDataFrom, z);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MusicBarData) {
            MusicBarData musicBarData = (MusicBarData) obj;
            return cr3.a(this.filePath, musicBarData.filePath) && this.mediaType == musicBarData.mediaType && cr3.a(this.iconUrl, musicBarData.iconUrl) && cr3.a(this.title, musicBarData.title) && cr3.a(this.state, musicBarData.state) && cr3.a(this.pos, musicBarData.pos) && this.from == musicBarData.from && this.isValid == musicBarData.isValid;
        }
        return false;
    }

    @NotNull
    public final String getFilePath() {
        return this.filePath;
    }

    @NotNull
    public final MusicBarDataFrom getFrom() {
        return this.from;
    }

    @Nullable
    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final int getMediaType() {
        return this.mediaType;
    }

    @Nullable
    public final Long getPos() {
        return this.pos;
    }

    @Nullable
    public final Integer getState() {
        return this.state;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((this.filePath.hashCode() * 31) + this.mediaType) * 31;
        String str = this.iconUrl;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.state;
        int hashCode4 = (hashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.pos;
        int hashCode5 = (((hashCode4 + (l != null ? l.hashCode() : 0)) * 31) + this.from.hashCode()) * 31;
        boolean z = this.isValid;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return hashCode5 + i;
    }

    public final boolean isValid() {
        return this.isValid;
    }

    public final void setState(@Nullable Integer num) {
        this.state = num;
    }

    public final void setValid(boolean z) {
        this.isValid = z;
    }

    @NotNull
    public String toString() {
        String str = this.filePath;
        int i = this.mediaType;
        String str2 = this.iconUrl;
        String str3 = this.title;
        Integer num = this.state;
        Long l = this.pos;
        MusicBarDataFrom musicBarDataFrom = this.from;
        boolean z = this.isValid;
        return "MusicBarData(filePath=" + str + ", mediaType=" + i + ", iconUrl=" + str2 + ", title=" + str3 + ", state=" + num + ", pos=" + l + ", from=" + musicBarDataFrom + ", isValid=" + z + ")";
    }

    public /* synthetic */ MusicBarData(String str, int i, String str2, String str3, Integer num, Long l, MusicBarDataFrom musicBarDataFrom, boolean z, int i2, nf1 nf1Var) {
        this(str, i, str2, str3, num, l, musicBarDataFrom, (i2 & 128) != 0 ? true : z);
    }
}
