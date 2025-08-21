package com.snaptube.premium.api_service.response;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\bHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001d\"\u0004\b \u0010!R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001d¨\u00062"}, d2 = {"Lcom/snaptube/premium/api_service/response/MediaInfo;", "", "songId", "", "songName", "album", "Lcom/snaptube/premium/api_service/response/Album;", "artists", "", "Lcom/snaptube/premium/api_service/response/Artists;", "backgrounds", "Lcom/snaptube/premium/api_service/response/Background;", "copyrightSign", "Lcom/snaptube/premium/api_service/response/CopyrightSign;", "externalTmeSingpalId", "(Ljava/lang/String;Ljava/lang/String;Lcom/snaptube/premium/api_service/response/Album;Ljava/util/List;Ljava/util/List;Lcom/snaptube/premium/api_service/response/CopyrightSign;Ljava/lang/String;)V", "getAlbum", "()Lcom/snaptube/premium/api_service/response/Album;", "setAlbum", "(Lcom/snaptube/premium/api_service/response/Album;)V", "getArtists", "()Ljava/util/List;", "setArtists", "(Ljava/util/List;)V", "getBackgrounds", "setBackgrounds", "getCopyrightSign", "()Lcom/snaptube/premium/api_service/response/CopyrightSign;", "getExternalTmeSingpalId", "()Ljava/lang/String;", "referrerUrl", "getReferrerUrl", "setReferrerUrl", "(Ljava/lang/String;)V", "getSongId", "getSongName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MediaInfo {
    @Nullable
    private Album album;
    @Nullable
    private List<Artists> artists;
    @Nullable
    private List<Background> backgrounds;
    @Nullable
    private final CopyrightSign copyrightSign;
    @Nullable
    private final String externalTmeSingpalId;
    @Nullable
    private String referrerUrl;
    @Nullable
    private final String songId;
    @Nullable
    private final String songName;

    public MediaInfo() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ MediaInfo copy$default(MediaInfo mediaInfo, String str, String str2, Album album, List list, List list2, CopyrightSign copyrightSign, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mediaInfo.songId;
        }
        if ((i & 2) != 0) {
            str2 = mediaInfo.songName;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            album = mediaInfo.album;
        }
        Album album2 = album;
        List<Artists> list3 = list;
        if ((i & 8) != 0) {
            list3 = mediaInfo.artists;
        }
        List list4 = list3;
        List<Background> list5 = list2;
        if ((i & 16) != 0) {
            list5 = mediaInfo.backgrounds;
        }
        List list6 = list5;
        if ((i & 32) != 0) {
            copyrightSign = mediaInfo.copyrightSign;
        }
        CopyrightSign copyrightSign2 = copyrightSign;
        if ((i & 64) != 0) {
            str3 = mediaInfo.externalTmeSingpalId;
        }
        return mediaInfo.copy(str, str4, album2, list4, list6, copyrightSign2, str3);
    }

    @Nullable
    public final String component1() {
        return this.songId;
    }

    @Nullable
    public final String component2() {
        return this.songName;
    }

    @Nullable
    public final Album component3() {
        return this.album;
    }

    @Nullable
    public final List<Artists> component4() {
        return this.artists;
    }

    @Nullable
    public final List<Background> component5() {
        return this.backgrounds;
    }

    @Nullable
    public final CopyrightSign component6() {
        return this.copyrightSign;
    }

    @Nullable
    public final String component7() {
        return this.externalTmeSingpalId;
    }

    @NotNull
    public final MediaInfo copy(@Nullable String str, @Nullable String str2, @Nullable Album album, @Nullable List<Artists> list, @Nullable List<Background> list2, @Nullable CopyrightSign copyrightSign, @Nullable String str3) {
        return new MediaInfo(str, str2, album, list, list2, copyrightSign, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MediaInfo) {
            MediaInfo mediaInfo = (MediaInfo) obj;
            return cr3.a(this.songId, mediaInfo.songId) && cr3.a(this.songName, mediaInfo.songName) && cr3.a(this.album, mediaInfo.album) && cr3.a(this.artists, mediaInfo.artists) && cr3.a(this.backgrounds, mediaInfo.backgrounds) && cr3.a(this.copyrightSign, mediaInfo.copyrightSign) && cr3.a(this.externalTmeSingpalId, mediaInfo.externalTmeSingpalId);
        }
        return false;
    }

    @Nullable
    public final Album getAlbum() {
        return this.album;
    }

    @Nullable
    public final List<Artists> getArtists() {
        return this.artists;
    }

    @Nullable
    public final List<Background> getBackgrounds() {
        return this.backgrounds;
    }

    @Nullable
    public final CopyrightSign getCopyrightSign() {
        return this.copyrightSign;
    }

    @Nullable
    public final String getExternalTmeSingpalId() {
        return this.externalTmeSingpalId;
    }

    @Nullable
    public final String getReferrerUrl() {
        return this.referrerUrl;
    }

    @Nullable
    public final String getSongId() {
        return this.songId;
    }

    @Nullable
    public final String getSongName() {
        return this.songName;
    }

    public int hashCode() {
        String str = this.songId;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.songName;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Album album = this.album;
        int hashCode3 = (hashCode2 + (album == null ? 0 : album.hashCode())) * 31;
        List<Artists> list = this.artists;
        int hashCode4 = (hashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<Background> list2 = this.backgrounds;
        int hashCode5 = (hashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        CopyrightSign copyrightSign = this.copyrightSign;
        int hashCode6 = (hashCode5 + (copyrightSign == null ? 0 : copyrightSign.hashCode())) * 31;
        String str3 = this.externalTmeSingpalId;
        return hashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setAlbum(@Nullable Album album) {
        this.album = album;
    }

    public final void setArtists(@Nullable List<Artists> list) {
        this.artists = list;
    }

    public final void setBackgrounds(@Nullable List<Background> list) {
        this.backgrounds = list;
    }

    public final void setReferrerUrl(@Nullable String str) {
        this.referrerUrl = str;
    }

    @NotNull
    public String toString() {
        String str = this.songId;
        String str2 = this.songName;
        Album album = this.album;
        List<Artists> list = this.artists;
        List<Background> list2 = this.backgrounds;
        CopyrightSign copyrightSign = this.copyrightSign;
        String str3 = this.externalTmeSingpalId;
        return "MediaInfo(songId=" + str + ", songName=" + str2 + ", album=" + album + ", artists=" + list + ", backgrounds=" + list2 + ", copyrightSign=" + copyrightSign + ", externalTmeSingpalId=" + str3 + ")";
    }

    public MediaInfo(@Nullable String str, @Nullable String str2, @Nullable Album album, @Nullable List<Artists> list, @Nullable List<Background> list2, @Nullable CopyrightSign copyrightSign, @Nullable String str3) {
        this.songId = str;
        this.songName = str2;
        this.album = album;
        this.artists = list;
        this.backgrounds = list2;
        this.copyrightSign = copyrightSign;
        this.externalTmeSingpalId = str3;
    }

    public /* synthetic */ MediaInfo(String str, String str2, Album album, List list, List list2, CopyrightSign copyrightSign, String str3, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : album, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : list2, (i & 32) != 0 ? null : copyrightSign, (i & 64) != 0 ? null : str3);
    }
}
