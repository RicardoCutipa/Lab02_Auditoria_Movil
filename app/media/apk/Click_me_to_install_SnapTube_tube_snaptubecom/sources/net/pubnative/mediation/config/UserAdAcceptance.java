package net.pubnative.mediation.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lnet/pubnative/mediation/config/UserAdAcceptance;", "", "userTagName", "", "acceptableAdTags", "", "", "(Ljava/lang/String;Ljava/util/List;)V", "getAcceptableAdTags", "()Ljava/util/List;", "getUserTagName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "mediation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class UserAdAcceptance {
    @SerializedName("acceptable_ad_tags")
    @NotNull
    private final List<Integer> acceptableAdTags;
    @SerializedName("user_tag_name")
    @NotNull
    private final String userTagName;

    public UserAdAcceptance(@NotNull String str, @NotNull List<Integer> list) {
        cr3.f(str, "userTagName");
        cr3.f(list, "acceptableAdTags");
        this.userTagName = str;
        this.acceptableAdTags = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserAdAcceptance copy$default(UserAdAcceptance userAdAcceptance, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userAdAcceptance.userTagName;
        }
        if ((i & 2) != 0) {
            list = userAdAcceptance.acceptableAdTags;
        }
        return userAdAcceptance.copy(str, list);
    }

    @NotNull
    public final String component1() {
        return this.userTagName;
    }

    @NotNull
    public final List<Integer> component2() {
        return this.acceptableAdTags;
    }

    @NotNull
    public final UserAdAcceptance copy(@NotNull String str, @NotNull List<Integer> list) {
        cr3.f(str, "userTagName");
        cr3.f(list, "acceptableAdTags");
        return new UserAdAcceptance(str, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UserAdAcceptance) {
            UserAdAcceptance userAdAcceptance = (UserAdAcceptance) obj;
            return cr3.a(this.userTagName, userAdAcceptance.userTagName) && cr3.a(this.acceptableAdTags, userAdAcceptance.acceptableAdTags);
        }
        return false;
    }

    @NotNull
    public final List<Integer> getAcceptableAdTags() {
        return this.acceptableAdTags;
    }

    @NotNull
    public final String getUserTagName() {
        return this.userTagName;
    }

    public int hashCode() {
        return (this.userTagName.hashCode() * 31) + this.acceptableAdTags.hashCode();
    }

    @NotNull
    public String toString() {
        String str = this.userTagName;
        List<Integer> list = this.acceptableAdTags;
        return "UserAdAcceptance(userTagName=" + str + ", acceptableAdTags=" + list + ")";
    }
}
