package com.snaptube.premium.fragment.moweb.moutils;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/snaptube/premium/fragment/moweb/moutils/WebOuterJumpData;", "", "browserList", "", "", "hostWhiteList", "(Ljava/util/List;Ljava/util/List;)V", "getBrowserList", "()Ljava/util/List;", "setBrowserList", "(Ljava/util/List;)V", "getHostWhiteList", "setHostWhiteList", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class WebOuterJumpData {
    @Nullable
    private List<String> browserList;
    @Nullable
    private List<String> hostWhiteList;

    public WebOuterJumpData() {
        this(null, null, 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WebOuterJumpData copy$default(WebOuterJumpData webOuterJumpData, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = webOuterJumpData.browserList;
        }
        if ((i & 2) != 0) {
            list2 = webOuterJumpData.hostWhiteList;
        }
        return webOuterJumpData.copy(list, list2);
    }

    @Nullable
    public final List<String> component1() {
        return this.browserList;
    }

    @Nullable
    public final List<String> component2() {
        return this.hostWhiteList;
    }

    @NotNull
    public final WebOuterJumpData copy(@Nullable List<String> list, @Nullable List<String> list2) {
        return new WebOuterJumpData(list, list2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof WebOuterJumpData) {
            WebOuterJumpData webOuterJumpData = (WebOuterJumpData) obj;
            return cr3.a(this.browserList, webOuterJumpData.browserList) && cr3.a(this.hostWhiteList, webOuterJumpData.hostWhiteList);
        }
        return false;
    }

    @Nullable
    public final List<String> getBrowserList() {
        return this.browserList;
    }

    @Nullable
    public final List<String> getHostWhiteList() {
        return this.hostWhiteList;
    }

    public int hashCode() {
        List<String> list = this.browserList;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.hostWhiteList;
        return hashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final void setBrowserList(@Nullable List<String> list) {
        this.browserList = list;
    }

    public final void setHostWhiteList(@Nullable List<String> list) {
        this.hostWhiteList = list;
    }

    @NotNull
    public String toString() {
        List<String> list = this.browserList;
        List<String> list2 = this.hostWhiteList;
        return "WebOuterJumpData(browserList=" + list + ", hostWhiteList=" + list2 + ")";
    }

    public WebOuterJumpData(@Nullable List<String> list, @Nullable List<String> list2) {
        this.browserList = list;
        this.hostWhiteList = list2;
    }

    public /* synthetic */ WebOuterJumpData(List list, List list2, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : list2);
    }
}
