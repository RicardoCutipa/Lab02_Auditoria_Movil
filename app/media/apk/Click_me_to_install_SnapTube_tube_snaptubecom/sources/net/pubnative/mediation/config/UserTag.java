package net.pubnative.mediation.config;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lnet/pubnative/mediation/config/UserTag;", "", "tagType", "", "userTagName", "", "tagCondition", "Lnet/pubnative/mediation/config/TagCondition;", "(ILjava/lang/String;Lnet/pubnative/mediation/config/TagCondition;)V", "getTagCondition", "()Lnet/pubnative/mediation/config/TagCondition;", "getTagType", "()I", "getUserTagName", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "mediation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class UserTag {
    @SerializedName("tag_condition")
    @Nullable
    private final TagCondition tagCondition;
    @SerializedName("tag_type")
    private final int tagType;
    @SerializedName("user_tag_name")
    @NotNull
    private final String userTagName;

    public UserTag(int i, @NotNull String str, @Nullable TagCondition tagCondition) {
        cr3.f(str, "userTagName");
        this.tagType = i;
        this.userTagName = str;
        this.tagCondition = tagCondition;
    }

    public static /* synthetic */ UserTag copy$default(UserTag userTag, int i, String str, TagCondition tagCondition, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = userTag.tagType;
        }
        if ((i2 & 2) != 0) {
            str = userTag.userTagName;
        }
        if ((i2 & 4) != 0) {
            tagCondition = userTag.tagCondition;
        }
        return userTag.copy(i, str, tagCondition);
    }

    public final int component1() {
        return this.tagType;
    }

    @NotNull
    public final String component2() {
        return this.userTagName;
    }

    @Nullable
    public final TagCondition component3() {
        return this.tagCondition;
    }

    @NotNull
    public final UserTag copy(int i, @NotNull String str, @Nullable TagCondition tagCondition) {
        cr3.f(str, "userTagName");
        return new UserTag(i, str, tagCondition);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UserTag) {
            UserTag userTag = (UserTag) obj;
            return this.tagType == userTag.tagType && cr3.a(this.userTagName, userTag.userTagName) && cr3.a(this.tagCondition, userTag.tagCondition);
        }
        return false;
    }

    @Nullable
    public final TagCondition getTagCondition() {
        return this.tagCondition;
    }

    public final int getTagType() {
        return this.tagType;
    }

    @NotNull
    public final String getUserTagName() {
        return this.userTagName;
    }

    public int hashCode() {
        int hashCode = ((this.tagType * 31) + this.userTagName.hashCode()) * 31;
        TagCondition tagCondition = this.tagCondition;
        return hashCode + (tagCondition == null ? 0 : tagCondition.hashCode());
    }

    @NotNull
    public String toString() {
        int i = this.tagType;
        String str = this.userTagName;
        TagCondition tagCondition = this.tagCondition;
        return "UserTag(tagType=" + i + ", userTagName=" + str + ", tagCondition=" + tagCondition + ")";
    }
}
