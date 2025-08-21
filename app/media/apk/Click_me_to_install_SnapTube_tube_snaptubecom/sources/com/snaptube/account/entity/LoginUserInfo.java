package com.snaptube.account.entity;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import o.cr3;
import o.nf1;
import o.y1;
import org.jetbrains.annotations.NotNull;
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BA\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010#\u001a\u0004\b\f\u0010$\"\u0004\b%\u0010&R\"\u0010\r\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010#\u001a\u0004\b\r\u0010$\"\u0004\b'\u0010&¨\u0006("}, d2 = {"Lcom/snaptube/account/entity/LoginUserInfo;", "Lcom/snaptube/account/entity/UserInfo;", "", "", "id", "Lo/y1;", "accessToken", "", "platformId", "", "lastTimeRefreshToken", "", "isNewUser", "isProfileCompleted", "<init>", "(Ljava/lang/String;Lo/y1;IJZZ)V", "clone", "()Lcom/snaptube/account/entity/LoginUserInfo;", "toString", "()Ljava/lang/String;", "Lo/y1;", "getAccessToken", "()Lo/y1;", "setAccessToken", "(Lo/y1;)V", "I", "getPlatformId", "()I", "setPlatformId", "(I)V", "J", "getLastTimeRefreshToken", "()J", "setLastTimeRefreshToken", "(J)V", "Z", "()Z", "setNewUser", "(Z)V", "setProfileCompleted", "account_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class LoginUserInfo extends UserInfo implements Cloneable {
    @SerializedName("accessToken")
    @NotNull
    private y1 accessToken;
    @SerializedName("isNewUser")
    private boolean isNewUser;
    @SerializedName("profileCompleted")
    private boolean isProfileCompleted;
    @SerializedName("lastTimeRefreshToken")
    private long lastTimeRefreshToken;
    @SerializedName("platformId")
    private int platformId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LoginUserInfo(@NotNull String str, @NotNull y1 y1Var) {
        this(str, y1Var, 0, 0L, false, false, 60, null);
        cr3.f(str, "id");
        cr3.f(y1Var, "accessToken");
    }

    @NotNull
    public final y1 getAccessToken() {
        return this.accessToken;
    }

    public final long getLastTimeRefreshToken() {
        return this.lastTimeRefreshToken;
    }

    public final int getPlatformId() {
        return this.platformId;
    }

    public final boolean isNewUser() {
        return this.isNewUser;
    }

    public final boolean isProfileCompleted() {
        return this.isProfileCompleted;
    }

    public final void setAccessToken(@NotNull y1 y1Var) {
        cr3.f(y1Var, "<set-?>");
        this.accessToken = y1Var;
    }

    public final void setLastTimeRefreshToken(long j) {
        this.lastTimeRefreshToken = j;
    }

    public final void setNewUser(boolean z) {
        this.isNewUser = z;
    }

    public final void setPlatformId(int i) {
        this.platformId = i;
    }

    public final void setProfileCompleted(boolean z) {
        this.isProfileCompleted = z;
    }

    @Override // com.snaptube.account.entity.UserInfo
    @NotNull
    public String toString() {
        String id = getId();
        String name = getName();
        String email = getEmail();
        String avatar = getAvatar();
        y1 y1Var = this.accessToken;
        int i = this.platformId;
        long j = this.lastTimeRefreshToken;
        boolean z = this.isNewUser;
        boolean z2 = this.isProfileCompleted;
        return "LoginUserInfo(id='" + id + "', name=" + name + ", email=" + email + ", avatar=" + avatar + ", accessToken=" + y1Var + ", platformId=" + i + ", lastTimeRefreshToken=" + j + ", isNewUser=" + z + ", isProfileCompleted=" + z2 + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LoginUserInfo(@NotNull String str, @NotNull y1 y1Var, int i) {
        this(str, y1Var, i, 0L, false, false, 56, null);
        cr3.f(str, "id");
        cr3.f(y1Var, "accessToken");
    }

    @NotNull
    /* renamed from: clone */
    public LoginUserInfo m52clone() {
        Object clone = super.clone();
        cr3.d(clone, "null cannot be cast to non-null type com.snaptube.account.entity.LoginUserInfo");
        LoginUserInfo loginUserInfo = (LoginUserInfo) clone;
        loginUserInfo.accessToken = this.accessToken.clone();
        return loginUserInfo;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LoginUserInfo(@NotNull String str, @NotNull y1 y1Var, int i, long j) {
        this(str, y1Var, i, j, false, false, 48, null);
        cr3.f(str, "id");
        cr3.f(y1Var, "accessToken");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LoginUserInfo(@NotNull String str, @NotNull y1 y1Var, int i, long j, boolean z) {
        this(str, y1Var, i, j, z, false, 32, null);
        cr3.f(str, "id");
        cr3.f(y1Var, "accessToken");
    }

    public /* synthetic */ LoginUserInfo(String str, y1 y1Var, int i, long j, boolean z, boolean z2, int i2, nf1 nf1Var) {
        this(str, y1Var, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? 0L : j, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? false : z2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LoginUserInfo(@NotNull String str, @NotNull y1 y1Var, int i, long j, boolean z, boolean z2) {
        super(str);
        cr3.f(str, "id");
        cr3.f(y1Var, "accessToken");
        this.accessToken = y1Var;
        this.platformId = i;
        this.lastTimeRefreshToken = j;
        this.isNewUser = z;
        this.isProfileCompleted = z2;
    }
}
