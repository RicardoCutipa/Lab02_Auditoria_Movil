package com.snaptube.premium.api_service.response;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\"\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0011J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010\u001dJ\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010,\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u008a\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u00020\r2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\"\u0010\u001d¨\u00064"}, d2 = {"Lcom/snaptube/premium/api_service/response/CopyrightSign;", "", "crSongId", "", "compressedEncryptedUrl96k", "isrc", "sender", "copyrightAlbum", "Lcom/snaptube/premium/api_service/response/CopyRightAlbum;", "composerLyricist", "", "producer", "copyright", "", "startTime", "", "endTime", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/snaptube/premium/api_service/response/CopyRightAlbum;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;)V", "getComposerLyricist", "()Ljava/util/List;", "getCompressedEncryptedUrl96k", "()Ljava/lang/String;", "getCopyright", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCopyrightAlbum", "()Lcom/snaptube/premium/api_service/response/CopyRightAlbum;", "getCrSongId", "getEndTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getIsrc", "getProducer", "getSender", "getStartTime", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/snaptube/premium/api_service/response/CopyRightAlbum;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;)Lcom/snaptube/premium/api_service/response/CopyrightSign;", "equals", "other", "hashCode", "", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CopyrightSign {
    @NotNull
    private final List<String> composerLyricist;
    @NotNull
    private final String compressedEncryptedUrl96k;
    @Nullable
    private final Boolean copyright;
    @Nullable
    private final CopyRightAlbum copyrightAlbum;
    @NotNull
    private final String crSongId;
    @Nullable
    private final Long endTime;
    @Nullable
    private final String isrc;
    @NotNull
    private final List<String> producer;
    @Nullable
    private final String sender;
    @Nullable
    private final Long startTime;

    public CopyrightSign(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable CopyRightAlbum copyRightAlbum, @NotNull List<String> list, @NotNull List<String> list2, @Nullable Boolean bool, @Nullable Long l, @Nullable Long l2) {
        cr3.f(str, "crSongId");
        cr3.f(str2, "compressedEncryptedUrl96k");
        cr3.f(list, "composerLyricist");
        cr3.f(list2, "producer");
        this.crSongId = str;
        this.compressedEncryptedUrl96k = str2;
        this.isrc = str3;
        this.sender = str4;
        this.copyrightAlbum = copyRightAlbum;
        this.composerLyricist = list;
        this.producer = list2;
        this.copyright = bool;
        this.startTime = l;
        this.endTime = l2;
    }

    @NotNull
    public final String component1() {
        return this.crSongId;
    }

    @Nullable
    public final Long component10() {
        return this.endTime;
    }

    @NotNull
    public final String component2() {
        return this.compressedEncryptedUrl96k;
    }

    @Nullable
    public final String component3() {
        return this.isrc;
    }

    @Nullable
    public final String component4() {
        return this.sender;
    }

    @Nullable
    public final CopyRightAlbum component5() {
        return this.copyrightAlbum;
    }

    @NotNull
    public final List<String> component6() {
        return this.composerLyricist;
    }

    @NotNull
    public final List<String> component7() {
        return this.producer;
    }

    @Nullable
    public final Boolean component8() {
        return this.copyright;
    }

    @Nullable
    public final Long component9() {
        return this.startTime;
    }

    @NotNull
    public final CopyrightSign copy(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable CopyRightAlbum copyRightAlbum, @NotNull List<String> list, @NotNull List<String> list2, @Nullable Boolean bool, @Nullable Long l, @Nullable Long l2) {
        cr3.f(str, "crSongId");
        cr3.f(str2, "compressedEncryptedUrl96k");
        cr3.f(list, "composerLyricist");
        cr3.f(list2, "producer");
        return new CopyrightSign(str, str2, str3, str4, copyRightAlbum, list, list2, bool, l, l2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CopyrightSign) {
            CopyrightSign copyrightSign = (CopyrightSign) obj;
            return cr3.a(this.crSongId, copyrightSign.crSongId) && cr3.a(this.compressedEncryptedUrl96k, copyrightSign.compressedEncryptedUrl96k) && cr3.a(this.isrc, copyrightSign.isrc) && cr3.a(this.sender, copyrightSign.sender) && cr3.a(this.copyrightAlbum, copyrightSign.copyrightAlbum) && cr3.a(this.composerLyricist, copyrightSign.composerLyricist) && cr3.a(this.producer, copyrightSign.producer) && cr3.a(this.copyright, copyrightSign.copyright) && cr3.a(this.startTime, copyrightSign.startTime) && cr3.a(this.endTime, copyrightSign.endTime);
        }
        return false;
    }

    @NotNull
    public final List<String> getComposerLyricist() {
        return this.composerLyricist;
    }

    @NotNull
    public final String getCompressedEncryptedUrl96k() {
        return this.compressedEncryptedUrl96k;
    }

    @Nullable
    public final Boolean getCopyright() {
        return this.copyright;
    }

    @Nullable
    public final CopyRightAlbum getCopyrightAlbum() {
        return this.copyrightAlbum;
    }

    @NotNull
    public final String getCrSongId() {
        return this.crSongId;
    }

    @Nullable
    public final Long getEndTime() {
        return this.endTime;
    }

    @Nullable
    public final String getIsrc() {
        return this.isrc;
    }

    @NotNull
    public final List<String> getProducer() {
        return this.producer;
    }

    @Nullable
    public final String getSender() {
        return this.sender;
    }

    @Nullable
    public final Long getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        int hashCode = ((this.crSongId.hashCode() * 31) + this.compressedEncryptedUrl96k.hashCode()) * 31;
        String str = this.isrc;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.sender;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        CopyRightAlbum copyRightAlbum = this.copyrightAlbum;
        int hashCode4 = (((((hashCode3 + (copyRightAlbum == null ? 0 : copyRightAlbum.hashCode())) * 31) + this.composerLyricist.hashCode()) * 31) + this.producer.hashCode()) * 31;
        Boolean bool = this.copyright;
        int hashCode5 = (hashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l = this.startTime;
        int hashCode6 = (hashCode5 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.endTime;
        return hashCode6 + (l2 != null ? l2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.crSongId;
        String str2 = this.compressedEncryptedUrl96k;
        String str3 = this.isrc;
        String str4 = this.sender;
        CopyRightAlbum copyRightAlbum = this.copyrightAlbum;
        List<String> list = this.composerLyricist;
        List<String> list2 = this.producer;
        Boolean bool = this.copyright;
        Long l = this.startTime;
        Long l2 = this.endTime;
        return "CopyrightSign(crSongId=" + str + ", compressedEncryptedUrl96k=" + str2 + ", isrc=" + str3 + ", sender=" + str4 + ", copyrightAlbum=" + copyRightAlbum + ", composerLyricist=" + list + ", producer=" + list2 + ", copyright=" + bool + ", startTime=" + l + ", endTime=" + l2 + ")";
    }

    public /* synthetic */ CopyrightSign(String str, String str2, String str3, String str4, CopyRightAlbum copyRightAlbum, List list, List list2, Boolean bool, Long l, Long l2, int i, nf1 nf1Var) {
        this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : copyRightAlbum, list, list2, (i & 128) != 0 ? Boolean.FALSE : bool, (i & 256) != 0 ? 0L : l, (i & 512) != 0 ? 0L : l2);
    }
}
