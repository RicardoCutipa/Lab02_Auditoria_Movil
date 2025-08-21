package com.snaptube.search.api.ins.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003JA\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/snaptube/search/api/ins/model/InsUser;", "", "pk", "", "username", "fullName", "socialContext", "profilePicUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFullName", "()Ljava/lang/String;", "getPk", "getProfilePicUrl", "getSocialContext", "getUsername", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class InsUser {
    @SerializedName("full_name")
    @Nullable
    private final String fullName;
    @NotNull
    private final String pk;
    @SerializedName("profile_pic_url")
    @Nullable
    private final String profilePicUrl;
    @SerializedName("social_context")
    @Nullable
    private final String socialContext;
    @NotNull
    private final String username;

    public InsUser(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        cr3.f(str, "pk");
        cr3.f(str2, "username");
        this.pk = str;
        this.username = str2;
        this.fullName = str3;
        this.socialContext = str4;
        this.profilePicUrl = str5;
    }

    public static /* synthetic */ InsUser copy$default(InsUser insUser, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = insUser.pk;
        }
        if ((i & 2) != 0) {
            str2 = insUser.username;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = insUser.fullName;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = insUser.socialContext;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = insUser.profilePicUrl;
        }
        return insUser.copy(str, str6, str7, str8, str5);
    }

    @NotNull
    public final String component1() {
        return this.pk;
    }

    @NotNull
    public final String component2() {
        return this.username;
    }

    @Nullable
    public final String component3() {
        return this.fullName;
    }

    @Nullable
    public final String component4() {
        return this.socialContext;
    }

    @Nullable
    public final String component5() {
        return this.profilePicUrl;
    }

    @NotNull
    public final InsUser copy(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        cr3.f(str, "pk");
        cr3.f(str2, "username");
        return new InsUser(str, str2, str3, str4, str5);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InsUser) {
            InsUser insUser = (InsUser) obj;
            return cr3.a(this.pk, insUser.pk) && cr3.a(this.username, insUser.username) && cr3.a(this.fullName, insUser.fullName) && cr3.a(this.socialContext, insUser.socialContext) && cr3.a(this.profilePicUrl, insUser.profilePicUrl);
        }
        return false;
    }

    @Nullable
    public final String getFullName() {
        return this.fullName;
    }

    @NotNull
    public final String getPk() {
        return this.pk;
    }

    @Nullable
    public final String getProfilePicUrl() {
        return this.profilePicUrl;
    }

    @Nullable
    public final String getSocialContext() {
        return this.socialContext;
    }

    @NotNull
    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        int hashCode = ((this.pk.hashCode() * 31) + this.username.hashCode()) * 31;
        String str = this.fullName;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.socialContext;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.profilePicUrl;
        return hashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.pk;
        String str2 = this.username;
        String str3 = this.fullName;
        String str4 = this.socialContext;
        String str5 = this.profilePicUrl;
        return "InsUser(pk=" + str + ", username=" + str2 + ", fullName=" + str3 + ", socialContext=" + str4 + ", profilePicUrl=" + str5 + ")";
    }
}
