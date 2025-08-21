package com.snaptube.premium.minibar;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/snaptube/premium/minibar/FloatBarInfo;", "Ljava/io/Serializable;", "positionY", "", "isRightFloat", "", "(IZ)V", "()Z", "getPositionY", "()I", "component1", "component2", "copy", "equals", "other", "", "hashCode", "toString", "", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FloatBarInfo implements Serializable {
    private final boolean isRightFloat;
    private final int positionY;

    public FloatBarInfo(int i, boolean z) {
        this.positionY = i;
        this.isRightFloat = z;
    }

    public static /* synthetic */ FloatBarInfo copy$default(FloatBarInfo floatBarInfo, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = floatBarInfo.positionY;
        }
        if ((i2 & 2) != 0) {
            z = floatBarInfo.isRightFloat;
        }
        return floatBarInfo.copy(i, z);
    }

    public final int component1() {
        return this.positionY;
    }

    public final boolean component2() {
        return this.isRightFloat;
    }

    @NotNull
    public final FloatBarInfo copy(int i, boolean z) {
        return new FloatBarInfo(i, z);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FloatBarInfo) {
            FloatBarInfo floatBarInfo = (FloatBarInfo) obj;
            return this.positionY == floatBarInfo.positionY && this.isRightFloat == floatBarInfo.isRightFloat;
        }
        return false;
    }

    public final int getPositionY() {
        return this.positionY;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int i = this.positionY * 31;
        boolean z = this.isRightFloat;
        int i2 = z;
        if (z != 0) {
            i2 = 1;
        }
        return i + i2;
    }

    public final boolean isRightFloat() {
        return this.isRightFloat;
    }

    @NotNull
    public String toString() {
        int i = this.positionY;
        boolean z = this.isRightFloat;
        return "FloatBarInfo(positionY=" + i + ", isRightFloat=" + z + ")";
    }
}
