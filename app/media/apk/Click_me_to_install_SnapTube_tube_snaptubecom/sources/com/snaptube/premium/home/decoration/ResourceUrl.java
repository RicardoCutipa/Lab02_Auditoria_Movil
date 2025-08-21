package com.snaptube.premium.home.decoration;

import android.webkit.URLUtil;
import androidx.annotation.Keep;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0001 B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ8\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\r¨\u0006!"}, d2 = {"Lcom/snaptube/premium/home/decoration/ResourceUrl;", "", "", "bgHome", "label", "bgSearch", "icSearch", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "isValid", "()Z", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/snaptube/premium/home/decoration/ResourceUrl;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBgHome", "getLabel", "getBgSearch", "getIcSearch", "Companion", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class ResourceUrl {
    @NotNull
    public static final a Companion = new a(null);
    @NotNull
    private static final ResourceUrl EMPTY = new ResourceUrl("", "", "", "");
    @NotNull
    private final String bgHome;
    @NotNull
    private final String bgSearch;
    @NotNull
    private final String icSearch;
    @NotNull
    private final String label;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final ResourceUrl a() {
            return ResourceUrl.EMPTY;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public ResourceUrl(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        cr3.f(str, "bgHome");
        cr3.f(str2, "label");
        cr3.f(str3, "bgSearch");
        cr3.f(str4, "icSearch");
        this.bgHome = str;
        this.label = str2;
        this.bgSearch = str3;
        this.icSearch = str4;
    }

    public static /* synthetic */ ResourceUrl copy$default(ResourceUrl resourceUrl, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = resourceUrl.bgHome;
        }
        if ((i & 2) != 0) {
            str2 = resourceUrl.label;
        }
        if ((i & 4) != 0) {
            str3 = resourceUrl.bgSearch;
        }
        if ((i & 8) != 0) {
            str4 = resourceUrl.icSearch;
        }
        return resourceUrl.copy(str, str2, str3, str4);
    }

    @NotNull
    public final String component1() {
        return this.bgHome;
    }

    @NotNull
    public final String component2() {
        return this.label;
    }

    @NotNull
    public final String component3() {
        return this.bgSearch;
    }

    @NotNull
    public final String component4() {
        return this.icSearch;
    }

    @NotNull
    public final ResourceUrl copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        cr3.f(str, "bgHome");
        cr3.f(str2, "label");
        cr3.f(str3, "bgSearch");
        cr3.f(str4, "icSearch");
        return new ResourceUrl(str, str2, str3, str4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ResourceUrl) {
            ResourceUrl resourceUrl = (ResourceUrl) obj;
            return cr3.a(this.bgHome, resourceUrl.bgHome) && cr3.a(this.label, resourceUrl.label) && cr3.a(this.bgSearch, resourceUrl.bgSearch) && cr3.a(this.icSearch, resourceUrl.icSearch);
        }
        return false;
    }

    @NotNull
    public final String getBgHome() {
        return this.bgHome;
    }

    @NotNull
    public final String getBgSearch() {
        return this.bgSearch;
    }

    @NotNull
    public final String getIcSearch() {
        return this.icSearch;
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    public int hashCode() {
        return (((((this.bgHome.hashCode() * 31) + this.label.hashCode()) * 31) + this.bgSearch.hashCode()) * 31) + this.icSearch.hashCode();
    }

    public final boolean isValid() {
        if (URLUtil.isNetworkUrl(this.bgHome) && URLUtil.isNetworkUrl(this.label) && URLUtil.isNetworkUrl(this.bgSearch) && URLUtil.isNetworkUrl(this.icSearch)) {
            return true;
        }
        return false;
    }

    @NotNull
    public String toString() {
        String str = this.bgHome;
        String str2 = this.label;
        String str3 = this.bgSearch;
        String str4 = this.icSearch;
        return "ResourceUrl(bgHome=" + str + ", label=" + str2 + ", bgSearch=" + str3 + ", icSearch=" + str4 + ")";
    }
}
