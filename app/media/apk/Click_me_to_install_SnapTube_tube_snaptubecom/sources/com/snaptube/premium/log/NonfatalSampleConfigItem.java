package com.snaptube.premium.log;

import androidx.annotation.IntRange;
import com.google.gson.annotations.Expose;
import java.io.Serializable;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000eJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001J\b\u0010\u0019\u001a\u00020\u0003H\u0016R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/snaptube/premium/log/NonfatalSampleConfigItem;", "Ljava/io/Serializable;", "nonFatalKey", "", "canReport", "", "samplePercent", "", "(Ljava/lang/String;ZLjava/lang/Integer;)V", "getCanReport", "()Z", "getNonFatalKey", "()Ljava/lang/String;", "getSamplePercent", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;ZLjava/lang/Integer;)Lcom/snaptube/premium/log/NonfatalSampleConfigItem;", "equals", "other", "", "hashCode", "toString", "base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class NonfatalSampleConfigItem implements Serializable {
    @Expose
    private final boolean canReport;
    @Expose
    @NotNull
    private final String nonFatalKey;
    @Expose
    @Nullable
    private final Integer samplePercent;

    public NonfatalSampleConfigItem(@NotNull String str, boolean z, @IntRange(from = 0, to = 101) @Nullable Integer num) {
        cr3.f(str, "nonFatalKey");
        this.nonFatalKey = str;
        this.canReport = z;
        this.samplePercent = num;
    }

    public static /* synthetic */ NonfatalSampleConfigItem copy$default(NonfatalSampleConfigItem nonfatalSampleConfigItem, String str, boolean z, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = nonfatalSampleConfigItem.nonFatalKey;
        }
        if ((i & 2) != 0) {
            z = nonfatalSampleConfigItem.canReport;
        }
        if ((i & 4) != 0) {
            num = nonfatalSampleConfigItem.samplePercent;
        }
        return nonfatalSampleConfigItem.copy(str, z, num);
    }

    @NotNull
    public final String component1() {
        return this.nonFatalKey;
    }

    public final boolean component2() {
        return this.canReport;
    }

    @Nullable
    public final Integer component3() {
        return this.samplePercent;
    }

    @NotNull
    public final NonfatalSampleConfigItem copy(@NotNull String str, boolean z, @IntRange(from = 0, to = 101) @Nullable Integer num) {
        cr3.f(str, "nonFatalKey");
        return new NonfatalSampleConfigItem(str, z, num);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NonfatalSampleConfigItem) {
            NonfatalSampleConfigItem nonfatalSampleConfigItem = (NonfatalSampleConfigItem) obj;
            return cr3.a(this.nonFatalKey, nonfatalSampleConfigItem.nonFatalKey) && this.canReport == nonfatalSampleConfigItem.canReport && cr3.a(this.samplePercent, nonfatalSampleConfigItem.samplePercent);
        }
        return false;
    }

    public final boolean getCanReport() {
        return this.canReport;
    }

    @NotNull
    public final String getNonFatalKey() {
        return this.nonFatalKey;
    }

    @Nullable
    public final Integer getSamplePercent() {
        return this.samplePercent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = this.nonFatalKey.hashCode() * 31;
        boolean z = this.canReport;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode + i) * 31;
        Integer num = this.samplePercent;
        return i2 + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        String str = this.nonFatalKey;
        boolean z = this.canReport;
        Integer num = this.samplePercent;
        return "NonfatalSampleConfigItem(nonFatalKey='" + str + "',  canReport=" + z + ", samplePercent=" + num + ")";
    }
}
