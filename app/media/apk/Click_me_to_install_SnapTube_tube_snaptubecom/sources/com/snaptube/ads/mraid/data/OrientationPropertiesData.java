package com.snaptube.ads.mraid.data;

import com.snaptube.ads.mraid.SnapAdConstants;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/snaptube/ads/mraid/data/OrientationPropertiesData;", "", "", SnapAdConstants.KEY_ALLOW_ORI_CHANGE, "", SnapAdConstants.KEY_FORCE_ORI, "<init>", "(ZLjava/lang/String;)V", "component1", "()Z", "component2", "()Ljava/lang/String;", "copy", "(ZLjava/lang/String;)Lcom/snaptube/ads/mraid/data/OrientationPropertiesData;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getAllowOrientationChange", "b", "Ljava/lang/String;", "getForceOrientation", "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class OrientationPropertiesData {
    public final boolean a;
    public final String b;

    public OrientationPropertiesData(boolean z, @NotNull String str) {
        cr3.f(str, SnapAdConstants.KEY_FORCE_ORI);
        this.a = z;
        this.b = str;
    }

    public static /* synthetic */ OrientationPropertiesData copy$default(OrientationPropertiesData orientationPropertiesData, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = orientationPropertiesData.a;
        }
        if ((i & 2) != 0) {
            str = orientationPropertiesData.b;
        }
        return orientationPropertiesData.copy(z, str);
    }

    public final boolean component1() {
        return this.a;
    }

    @NotNull
    public final String component2() {
        return this.b;
    }

    @NotNull
    public final OrientationPropertiesData copy(boolean z, @NotNull String str) {
        cr3.f(str, SnapAdConstants.KEY_FORCE_ORI);
        return new OrientationPropertiesData(z, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OrientationPropertiesData) {
            OrientationPropertiesData orientationPropertiesData = (OrientationPropertiesData) obj;
            return this.a == orientationPropertiesData.a && cr3.a(this.b, orientationPropertiesData.b);
        }
        return false;
    }

    public final boolean getAllowOrientationChange() {
        return this.a;
    }

    @NotNull
    public final String getForceOrientation() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return (r0 * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        boolean z = this.a;
        String str = this.b;
        return "OrientationPropertiesData(allowOrientationChange=" + z + ", forceOrientation=" + str + ")";
    }
}
