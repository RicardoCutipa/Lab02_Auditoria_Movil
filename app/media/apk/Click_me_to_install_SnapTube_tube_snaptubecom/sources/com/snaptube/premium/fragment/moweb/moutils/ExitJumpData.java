package com.snaptube.premium.fragment.moweb.moutils;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import o.gq5;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\bJ\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0004HÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/snaptube/premium/fragment/moweb/moutils/ExitJumpData;", "", "browserList", "", "", "delayMillis", "", "jumpUrl", "(Ljava/util/List;JLjava/lang/String;)V", "getBrowserList", "()Ljava/util/List;", "setBrowserList", "(Ljava/util/List;)V", "getDelayMillis", "()J", "setDelayMillis", "(J)V", "getJumpUrl", "()Ljava/lang/String;", "setJumpUrl", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ExitJumpData {
    @Nullable
    private List<String> browserList;
    private long delayMillis;
    @Nullable
    private String jumpUrl;

    public ExitJumpData() {
        this(null, 0L, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExitJumpData copy$default(ExitJumpData exitJumpData, List list, long j, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = exitJumpData.browserList;
        }
        if ((i & 2) != 0) {
            j = exitJumpData.delayMillis;
        }
        if ((i & 4) != 0) {
            str = exitJumpData.jumpUrl;
        }
        return exitJumpData.copy(list, j, str);
    }

    @Nullable
    public final List<String> component1() {
        return this.browserList;
    }

    public final long component2() {
        return this.delayMillis;
    }

    @Nullable
    public final String component3() {
        return this.jumpUrl;
    }

    @NotNull
    public final ExitJumpData copy(@Nullable List<String> list, long j, @Nullable String str) {
        return new ExitJumpData(list, j, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ExitJumpData) {
            ExitJumpData exitJumpData = (ExitJumpData) obj;
            return cr3.a(this.browserList, exitJumpData.browserList) && this.delayMillis == exitJumpData.delayMillis && cr3.a(this.jumpUrl, exitJumpData.jumpUrl);
        }
        return false;
    }

    @Nullable
    public final List<String> getBrowserList() {
        return this.browserList;
    }

    public final long getDelayMillis() {
        return this.delayMillis;
    }

    @Nullable
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public int hashCode() {
        List<String> list = this.browserList;
        int hashCode = (((list == null ? 0 : list.hashCode()) * 31) + gq5.a(this.delayMillis)) * 31;
        String str = this.jumpUrl;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public final void setBrowserList(@Nullable List<String> list) {
        this.browserList = list;
    }

    public final void setDelayMillis(long j) {
        this.delayMillis = j;
    }

    public final void setJumpUrl(@Nullable String str) {
        this.jumpUrl = str;
    }

    @NotNull
    public String toString() {
        List<String> list = this.browserList;
        long j = this.delayMillis;
        String str = this.jumpUrl;
        return "ExitJumpData(browserList=" + list + ", delayMillis=" + j + ", jumpUrl=" + str + ")";
    }

    public ExitJumpData(@Nullable List<String> list, long j, @Nullable String str) {
        this.browserList = list;
        this.delayMillis = j;
        this.jumpUrl = str;
    }

    public /* synthetic */ ExitJumpData(List list, long j, String str, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? 0L : j, (i & 4) != 0 ? null : str);
    }
}
