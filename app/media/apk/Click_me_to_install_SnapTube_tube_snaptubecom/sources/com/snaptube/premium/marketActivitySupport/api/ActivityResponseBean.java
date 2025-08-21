package com.snaptube.premium.marketActivitySupport.api;

import java.io.Serializable;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/snaptube/premium/marketActivitySupport/api/ActivityResponseBean;", "Ljava/io/Serializable;", "code", "", "data", "Lcom/snaptube/premium/marketActivitySupport/api/ActivityResponseData;", "(ILcom/snaptube/premium/marketActivitySupport/api/ActivityResponseData;)V", "getCode", "()I", "getData", "()Lcom/snaptube/premium/marketActivitySupport/api/ActivityResponseData;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ActivityResponseBean implements Serializable {
    private final int code;
    @NotNull
    private final ActivityResponseData data;

    public ActivityResponseBean(int i, @NotNull ActivityResponseData activityResponseData) {
        cr3.f(activityResponseData, "data");
        this.code = i;
        this.data = activityResponseData;
    }

    public static /* synthetic */ ActivityResponseBean copy$default(ActivityResponseBean activityResponseBean, int i, ActivityResponseData activityResponseData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = activityResponseBean.code;
        }
        if ((i2 & 2) != 0) {
            activityResponseData = activityResponseBean.data;
        }
        return activityResponseBean.copy(i, activityResponseData);
    }

    public final int component1() {
        return this.code;
    }

    @NotNull
    public final ActivityResponseData component2() {
        return this.data;
    }

    @NotNull
    public final ActivityResponseBean copy(int i, @NotNull ActivityResponseData activityResponseData) {
        cr3.f(activityResponseData, "data");
        return new ActivityResponseBean(i, activityResponseData);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ActivityResponseBean) {
            ActivityResponseBean activityResponseBean = (ActivityResponseBean) obj;
            return this.code == activityResponseBean.code && cr3.a(this.data, activityResponseBean.data);
        }
        return false;
    }

    public final int getCode() {
        return this.code;
    }

    @NotNull
    public final ActivityResponseData getData() {
        return this.data;
    }

    public int hashCode() {
        return (this.code * 31) + this.data.hashCode();
    }

    @NotNull
    public String toString() {
        int i = this.code;
        ActivityResponseData activityResponseData = this.data;
        return "ActivityResponseBean(code=" + i + ", data=" + activityResponseData + ")";
    }
}
