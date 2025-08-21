package com.snaptube.downloader.data;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001e"}, d2 = {"Lcom/snaptube/downloader/data/VisibleRule;", "", "excludeRule", "", "showFrequency", "", "", "maxShowPerProcess", "(Ljava/lang/String;Ljava/util/List;I)V", "getExcludeRule", "()Ljava/lang/String;", "setExcludeRule", "(Ljava/lang/String;)V", "getMaxShowPerProcess", "()I", "setMaxShowPerProcess", "(I)V", "getShowFrequency", "()Ljava/util/List;", "setShowFrequency", "(Ljava/util/List;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class VisibleRule {
    @Nullable
    private String excludeRule;
    private int maxShowPerProcess;
    @Nullable
    private List<Integer> showFrequency;

    public VisibleRule(@Nullable String str, @Nullable List<Integer> list, int i) {
        this.excludeRule = str;
        this.showFrequency = list;
        this.maxShowPerProcess = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VisibleRule copy$default(VisibleRule visibleRule, String str, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = visibleRule.excludeRule;
        }
        if ((i2 & 2) != 0) {
            list = visibleRule.showFrequency;
        }
        if ((i2 & 4) != 0) {
            i = visibleRule.maxShowPerProcess;
        }
        return visibleRule.copy(str, list, i);
    }

    @Nullable
    public final String component1() {
        return this.excludeRule;
    }

    @Nullable
    public final List<Integer> component2() {
        return this.showFrequency;
    }

    public final int component3() {
        return this.maxShowPerProcess;
    }

    @NotNull
    public final VisibleRule copy(@Nullable String str, @Nullable List<Integer> list, int i) {
        return new VisibleRule(str, list, i);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VisibleRule) {
            VisibleRule visibleRule = (VisibleRule) obj;
            return cr3.a(this.excludeRule, visibleRule.excludeRule) && cr3.a(this.showFrequency, visibleRule.showFrequency) && this.maxShowPerProcess == visibleRule.maxShowPerProcess;
        }
        return false;
    }

    @Nullable
    public final String getExcludeRule() {
        return this.excludeRule;
    }

    public final int getMaxShowPerProcess() {
        return this.maxShowPerProcess;
    }

    @Nullable
    public final List<Integer> getShowFrequency() {
        return this.showFrequency;
    }

    public int hashCode() {
        String str = this.excludeRule;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Integer> list = this.showFrequency;
        return ((hashCode + (list != null ? list.hashCode() : 0)) * 31) + this.maxShowPerProcess;
    }

    public final void setExcludeRule(@Nullable String str) {
        this.excludeRule = str;
    }

    public final void setMaxShowPerProcess(int i) {
        this.maxShowPerProcess = i;
    }

    public final void setShowFrequency(@Nullable List<Integer> list) {
        this.showFrequency = list;
    }

    @NotNull
    public String toString() {
        String str = this.excludeRule;
        List<Integer> list = this.showFrequency;
        int i = this.maxShowPerProcess;
        return "VisibleRule(excludeRule=" + str + ", showFrequency=" + list + ", maxShowPerProcess=" + i + ")";
    }
}
