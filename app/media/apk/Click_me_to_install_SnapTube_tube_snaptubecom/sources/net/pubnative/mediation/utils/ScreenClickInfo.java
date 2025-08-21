package net.pubnative.mediation.utils;

import com.snaptube.ads.mraid.SnapAdConstants;
import kotlin.Metadata;
import o.gq5;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b¢\u0006\u0002\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\bHÆ\u0001J\u0013\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000b\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000fR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006&"}, d2 = {"Lnet/pubnative/mediation/utils/ScreenClickInfo;", "", "clickTime", "", SnapAdConstants.KEY_X, "", SnapAdConstants.KEY_Y, "isLongPress", "", "isDragging", "stayBackgroundTimeInMs", "isClickCta", "(JFFZZJZ)V", "getClickTime", "()J", "()Z", "setClickCta", "(Z)V", "getStayBackgroundTimeInMs", "setStayBackgroundTimeInMs", "(J)V", "getX", "()F", "getY", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "", "mediation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ScreenClickInfo {
    private final long clickTime;
    private boolean isClickCta;
    private final boolean isDragging;
    private final boolean isLongPress;
    private long stayBackgroundTimeInMs;
    private final float x;
    private final float y;

    public ScreenClickInfo(long j, float f, float f2, boolean z, boolean z2, long j2, boolean z3) {
        this.clickTime = j;
        this.x = f;
        this.y = f2;
        this.isLongPress = z;
        this.isDragging = z2;
        this.stayBackgroundTimeInMs = j2;
        this.isClickCta = z3;
    }

    public final long component1() {
        return this.clickTime;
    }

    public final float component2() {
        return this.x;
    }

    public final float component3() {
        return this.y;
    }

    public final boolean component4() {
        return this.isLongPress;
    }

    public final boolean component5() {
        return this.isDragging;
    }

    public final long component6() {
        return this.stayBackgroundTimeInMs;
    }

    public final boolean component7() {
        return this.isClickCta;
    }

    @NotNull
    public final ScreenClickInfo copy(long j, float f, float f2, boolean z, boolean z2, long j2, boolean z3) {
        return new ScreenClickInfo(j, f, f2, z, z2, j2, z3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ScreenClickInfo) {
            ScreenClickInfo screenClickInfo = (ScreenClickInfo) obj;
            return this.clickTime == screenClickInfo.clickTime && Float.compare(this.x, screenClickInfo.x) == 0 && Float.compare(this.y, screenClickInfo.y) == 0 && this.isLongPress == screenClickInfo.isLongPress && this.isDragging == screenClickInfo.isDragging && this.stayBackgroundTimeInMs == screenClickInfo.stayBackgroundTimeInMs && this.isClickCta == screenClickInfo.isClickCta;
        }
        return false;
    }

    public final long getClickTime() {
        return this.clickTime;
    }

    public final long getStayBackgroundTimeInMs() {
        return this.stayBackgroundTimeInMs;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int a = ((((gq5.a(this.clickTime) * 31) + Float.floatToIntBits(this.x)) * 31) + Float.floatToIntBits(this.y)) * 31;
        boolean z = this.isLongPress;
        int i = 1;
        int i2 = z;
        if (z != 0) {
            i2 = 1;
        }
        int i3 = (a + i2) * 31;
        boolean z2 = this.isDragging;
        int i4 = z2;
        if (z2 != 0) {
            i4 = 1;
        }
        int a2 = (((i3 + i4) * 31) + gq5.a(this.stayBackgroundTimeInMs)) * 31;
        boolean z3 = this.isClickCta;
        if (!z3) {
            i = z3 ? 1 : 0;
        }
        return a2 + i;
    }

    public final boolean isClickCta() {
        return this.isClickCta;
    }

    public final boolean isDragging() {
        return this.isDragging;
    }

    public final boolean isLongPress() {
        return this.isLongPress;
    }

    public final void setClickCta(boolean z) {
        this.isClickCta = z;
    }

    public final void setStayBackgroundTimeInMs(long j) {
        this.stayBackgroundTimeInMs = j;
    }

    @NotNull
    public String toString() {
        long j = this.clickTime;
        float f = this.x;
        float f2 = this.y;
        boolean z = this.isLongPress;
        boolean z2 = this.isDragging;
        long j2 = this.stayBackgroundTimeInMs;
        boolean z3 = this.isClickCta;
        return "ScreenClickInfo(clickTime=" + j + ", x=" + f + ", y=" + f2 + ", isLongPress=" + z + ", isDragging=" + z2 + ", stayBackgroundTimeInMs=" + j2 + ", isClickCta=" + z3 + ")";
    }

    public /* synthetic */ ScreenClickInfo(long j, float f, float f2, boolean z, boolean z2, long j2, boolean z3, int i, nf1 nf1Var) {
        this(j, f, f2, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? 0L : j2, (i & 64) != 0 ? false : z3);
    }
}
