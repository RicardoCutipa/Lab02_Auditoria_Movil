package com.snaptube.premium.api_service.response;

import androidx.annotation.Keep;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006!"}, d2 = {"Lcom/snaptube/premium/api_service/response/CopyRightAlbum;", "", "upc", "", "artistName", "releaseDate", "pline", "cline", "plineYear", "clineYear", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getArtistName", "()Ljava/lang/String;", "getCline", "getClineYear", "getPline", "getPlineYear", "getReleaseDate", "getUpc", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CopyRightAlbum {
    @Nullable
    private final String artistName;
    @Nullable
    private final String cline;
    @Nullable
    private final String clineYear;
    @Nullable
    private final String pline;
    @Nullable
    private final String plineYear;
    @Nullable
    private final String releaseDate;
    @Nullable
    private final String upc;

    public CopyRightAlbum() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ CopyRightAlbum copy$default(CopyRightAlbum copyRightAlbum, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = copyRightAlbum.upc;
        }
        if ((i & 2) != 0) {
            str2 = copyRightAlbum.artistName;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            str3 = copyRightAlbum.releaseDate;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            str4 = copyRightAlbum.pline;
        }
        String str10 = str4;
        if ((i & 16) != 0) {
            str5 = copyRightAlbum.cline;
        }
        String str11 = str5;
        if ((i & 32) != 0) {
            str6 = copyRightAlbum.plineYear;
        }
        String str12 = str6;
        if ((i & 64) != 0) {
            str7 = copyRightAlbum.clineYear;
        }
        return copyRightAlbum.copy(str, str8, str9, str10, str11, str12, str7);
    }

    @Nullable
    public final String component1() {
        return this.upc;
    }

    @Nullable
    public final String component2() {
        return this.artistName;
    }

    @Nullable
    public final String component3() {
        return this.releaseDate;
    }

    @Nullable
    public final String component4() {
        return this.pline;
    }

    @Nullable
    public final String component5() {
        return this.cline;
    }

    @Nullable
    public final String component6() {
        return this.plineYear;
    }

    @Nullable
    public final String component7() {
        return this.clineYear;
    }

    @NotNull
    public final CopyRightAlbum copy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        return new CopyRightAlbum(str, str2, str3, str4, str5, str6, str7);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CopyRightAlbum) {
            CopyRightAlbum copyRightAlbum = (CopyRightAlbum) obj;
            return cr3.a(this.upc, copyRightAlbum.upc) && cr3.a(this.artistName, copyRightAlbum.artistName) && cr3.a(this.releaseDate, copyRightAlbum.releaseDate) && cr3.a(this.pline, copyRightAlbum.pline) && cr3.a(this.cline, copyRightAlbum.cline) && cr3.a(this.plineYear, copyRightAlbum.plineYear) && cr3.a(this.clineYear, copyRightAlbum.clineYear);
        }
        return false;
    }

    @Nullable
    public final String getArtistName() {
        return this.artistName;
    }

    @Nullable
    public final String getCline() {
        return this.cline;
    }

    @Nullable
    public final String getClineYear() {
        return this.clineYear;
    }

    @Nullable
    public final String getPline() {
        return this.pline;
    }

    @Nullable
    public final String getPlineYear() {
        return this.plineYear;
    }

    @Nullable
    public final String getReleaseDate() {
        return this.releaseDate;
    }

    @Nullable
    public final String getUpc() {
        return this.upc;
    }

    public int hashCode() {
        String str = this.upc;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.artistName;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.releaseDate;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.pline;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.cline;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.plineYear;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.clineYear;
        return hashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.upc;
        String str2 = this.artistName;
        String str3 = this.releaseDate;
        String str4 = this.pline;
        String str5 = this.cline;
        String str6 = this.plineYear;
        String str7 = this.clineYear;
        return "CopyRightAlbum(upc=" + str + ", artistName=" + str2 + ", releaseDate=" + str3 + ", pline=" + str4 + ", cline=" + str5 + ", plineYear=" + str6 + ", clineYear=" + str7 + ")";
    }

    public CopyRightAlbum(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this.upc = str;
        this.artistName = str2;
        this.releaseDate = str3;
        this.pline = str4;
        this.cline = str5;
        this.plineYear = str6;
        this.clineYear = str7;
    }

    public /* synthetic */ CopyRightAlbum(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7);
    }
}
