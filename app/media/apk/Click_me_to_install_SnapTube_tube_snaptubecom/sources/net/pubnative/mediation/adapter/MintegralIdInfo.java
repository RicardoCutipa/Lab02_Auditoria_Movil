package net.pubnative.mediation.adapter;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lnet/pubnative/mediation/adapter/MintegralIdInfo;", "", "pid", "", CampaignEx.JSON_KEY_CAMPAIGN_UNITID, "(Ljava/lang/String;Ljava/lang/String;)V", "getPid", "()Ljava/lang/String;", "getUnitId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ads_mintegral_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class MintegralIdInfo {
    @NotNull
    private final String pid;
    @NotNull
    private final String unitId;

    public MintegralIdInfo(@NotNull String str, @NotNull String str2) {
        cr3.f(str, "pid");
        cr3.f(str2, CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
        this.pid = str;
        this.unitId = str2;
    }

    public static /* synthetic */ MintegralIdInfo copy$default(MintegralIdInfo mintegralIdInfo, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mintegralIdInfo.pid;
        }
        if ((i & 2) != 0) {
            str2 = mintegralIdInfo.unitId;
        }
        return mintegralIdInfo.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.pid;
    }

    @NotNull
    public final String component2() {
        return this.unitId;
    }

    @NotNull
    public final MintegralIdInfo copy(@NotNull String str, @NotNull String str2) {
        cr3.f(str, "pid");
        cr3.f(str2, CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
        return new MintegralIdInfo(str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MintegralIdInfo) {
            MintegralIdInfo mintegralIdInfo = (MintegralIdInfo) obj;
            return cr3.a(this.pid, mintegralIdInfo.pid) && cr3.a(this.unitId, mintegralIdInfo.unitId);
        }
        return false;
    }

    @NotNull
    public final String getPid() {
        return this.pid;
    }

    @NotNull
    public final String getUnitId() {
        return this.unitId;
    }

    public int hashCode() {
        return (this.pid.hashCode() * 31) + this.unitId.hashCode();
    }

    @NotNull
    public String toString() {
        String str = this.pid;
        String str2 = this.unitId;
        return "MintegralIdInfo(pid=" + str + ", unitId=" + str2 + ")";
    }
}
