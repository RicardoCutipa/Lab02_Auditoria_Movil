package com.snaptube.search.api.facebook.pojo.response;

import androidx.annotation.Keep;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J3\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/snaptube/search/api/facebook/pojo/response/ProfilePicture;", "", "uri", "", "width", "", "height", "scale", "(Ljava/lang/String;III)V", "getHeight", "()I", "setHeight", "(I)V", "getScale", "setScale", "getUri", "()Ljava/lang/String;", "setUri", "(Ljava/lang/String;)V", "getWidth", "setWidth", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ProfilePicture {
    private int height;
    private int scale;
    @Nullable
    private String uri;
    private int width;

    public ProfilePicture() {
        this(null, 0, 0, 0, 15, null);
    }

    public static /* synthetic */ ProfilePicture copy$default(ProfilePicture profilePicture, String str, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = profilePicture.uri;
        }
        if ((i4 & 2) != 0) {
            i = profilePicture.width;
        }
        if ((i4 & 4) != 0) {
            i2 = profilePicture.height;
        }
        if ((i4 & 8) != 0) {
            i3 = profilePicture.scale;
        }
        return profilePicture.copy(str, i, i2, i3);
    }

    @Nullable
    public final String component1() {
        return this.uri;
    }

    public final int component2() {
        return this.width;
    }

    public final int component3() {
        return this.height;
    }

    public final int component4() {
        return this.scale;
    }

    @NotNull
    public final ProfilePicture copy(@Nullable String str, int i, int i2, int i3) {
        return new ProfilePicture(str, i, i2, i3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ProfilePicture) {
            ProfilePicture profilePicture = (ProfilePicture) obj;
            return cr3.a(this.uri, profilePicture.uri) && this.width == profilePicture.width && this.height == profilePicture.height && this.scale == profilePicture.scale;
        }
        return false;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getScale() {
        return this.scale;
    }

    @Nullable
    public final String getUri() {
        return this.uri;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        String str = this.uri;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.width) * 31) + this.height) * 31) + this.scale;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setScale(int i) {
        this.scale = i;
    }

    public final void setUri(@Nullable String str) {
        this.uri = str;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    @NotNull
    public String toString() {
        String str = this.uri;
        int i = this.width;
        int i2 = this.height;
        int i3 = this.scale;
        return "ProfilePicture(uri=" + str + ", width=" + i + ", height=" + i2 + ", scale=" + i3 + ")";
    }

    public ProfilePicture(@Nullable String str, int i, int i2, int i3) {
        this.uri = str;
        this.width = i;
        this.height = i2;
        this.scale = i3;
    }

    public /* synthetic */ ProfilePicture(String str, int i, int i2, int i3, int i4, nf1 nf1Var) {
        this((i4 & 1) != 0 ? null : str, (i4 & 2) != 0 ? 0 : i, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3);
    }
}
