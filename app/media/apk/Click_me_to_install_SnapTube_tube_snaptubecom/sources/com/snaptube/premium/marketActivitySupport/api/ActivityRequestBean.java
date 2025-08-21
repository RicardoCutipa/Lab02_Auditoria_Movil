package com.snaptube.premium.marketActivitySupport.api;

import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/snaptube/premium/marketActivitySupport/api/ActivityRequestBean;", "", "u", "", "language", "(Ljava/lang/String;Ljava/lang/String;)V", "getLanguage", "()Ljava/lang/String;", "getU", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ActivityRequestBean {
    @NotNull
    private final String language;
    @NotNull
    private final String u;

    public ActivityRequestBean(@NotNull String str, @NotNull String str2) {
        cr3.f(str, "u");
        cr3.f(str2, "language");
        this.u = str;
        this.language = str2;
    }

    public static /* synthetic */ ActivityRequestBean copy$default(ActivityRequestBean activityRequestBean, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = activityRequestBean.u;
        }
        if ((i & 2) != 0) {
            str2 = activityRequestBean.language;
        }
        return activityRequestBean.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.u;
    }

    @NotNull
    public final String component2() {
        return this.language;
    }

    @NotNull
    public final ActivityRequestBean copy(@NotNull String str, @NotNull String str2) {
        cr3.f(str, "u");
        cr3.f(str2, "language");
        return new ActivityRequestBean(str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ActivityRequestBean) {
            ActivityRequestBean activityRequestBean = (ActivityRequestBean) obj;
            return cr3.a(this.u, activityRequestBean.u) && cr3.a(this.language, activityRequestBean.language);
        }
        return false;
    }

    @NotNull
    public final String getLanguage() {
        return this.language;
    }

    @NotNull
    public final String getU() {
        return this.u;
    }

    public int hashCode() {
        return (this.u.hashCode() * 31) + this.language.hashCode();
    }

    @NotNull
    public String toString() {
        String str = this.u;
        String str2 = this.language;
        return "ActivityRequestBean(u=" + str + ", language=" + str2 + ")";
    }
}
