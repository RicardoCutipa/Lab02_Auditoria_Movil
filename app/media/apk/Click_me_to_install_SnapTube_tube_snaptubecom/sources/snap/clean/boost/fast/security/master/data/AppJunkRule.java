package snap.clean.boost.fast.security.master.data;

import androidx.annotation.Keep;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@TypeConverters({CleanRuleConvert.class})
@Keep
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JJ\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0005HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lsnap/clean/boost/fast/security/master/data/AppJunkRule;", "", "pn", "", "rank", "", "version", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP, "rules", "", "Lsnap/clean/boost/fast/security/master/data/CleanRule;", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;)V", "getApp", "()Ljava/lang/String;", "getPn", "getRank", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRules", "()Ljava/util/List;", "getVersion", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;)Lsnap/clean/boost/fast/security/master/data/AppJunkRule;", "equals", "", "other", "hashCode", "toString", "lib-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Entity(tableName = "app_junk_rule")
/* loaded from: classes5.dex */
public final class AppJunkRule {
    @ColumnInfo(name = "app_name")
    @NotNull
    private final String app;
    @PrimaryKey
    @ColumnInfo(name = CampaignEx.JSON_KEY_PACKAGE_NAME)
    @NotNull
    private final String pn;
    @ColumnInfo(name = "rank")
    @Nullable
    private final Integer rank;
    @ColumnInfo(name = "clean_rule")
    @NotNull
    private final List<CleanRule> rules;
    @ColumnInfo(name = "version")
    @Nullable
    private final Long version;

    public AppJunkRule(@NotNull String str, @Nullable Integer num, @Nullable Long l, @NotNull String str2, @NotNull List<CleanRule> list) {
        cr3.f(str, "pn");
        cr3.f(str2, MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        cr3.f(list, "rules");
        this.pn = str;
        this.rank = num;
        this.version = l;
        this.app = str2;
        this.rules = list;
    }

    public static /* synthetic */ AppJunkRule copy$default(AppJunkRule appJunkRule, String str, Integer num, Long l, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = appJunkRule.pn;
        }
        if ((i & 2) != 0) {
            num = appJunkRule.rank;
        }
        Integer num2 = num;
        if ((i & 4) != 0) {
            l = appJunkRule.version;
        }
        Long l2 = l;
        if ((i & 8) != 0) {
            str2 = appJunkRule.app;
        }
        String str3 = str2;
        List<CleanRule> list2 = list;
        if ((i & 16) != 0) {
            list2 = appJunkRule.rules;
        }
        return appJunkRule.copy(str, num2, l2, str3, list2);
    }

    @NotNull
    public final String component1() {
        return this.pn;
    }

    @Nullable
    public final Integer component2() {
        return this.rank;
    }

    @Nullable
    public final Long component3() {
        return this.version;
    }

    @NotNull
    public final String component4() {
        return this.app;
    }

    @NotNull
    public final List<CleanRule> component5() {
        return this.rules;
    }

    @NotNull
    public final AppJunkRule copy(@NotNull String str, @Nullable Integer num, @Nullable Long l, @NotNull String str2, @NotNull List<CleanRule> list) {
        cr3.f(str, "pn");
        cr3.f(str2, MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        cr3.f(list, "rules");
        return new AppJunkRule(str, num, l, str2, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AppJunkRule) {
            AppJunkRule appJunkRule = (AppJunkRule) obj;
            return cr3.a(this.pn, appJunkRule.pn) && cr3.a(this.rank, appJunkRule.rank) && cr3.a(this.version, appJunkRule.version) && cr3.a(this.app, appJunkRule.app) && cr3.a(this.rules, appJunkRule.rules);
        }
        return false;
    }

    @NotNull
    public final String getApp() {
        return this.app;
    }

    @NotNull
    public final String getPn() {
        return this.pn;
    }

    @Nullable
    public final Integer getRank() {
        return this.rank;
    }

    @NotNull
    public final List<CleanRule> getRules() {
        return this.rules;
    }

    @Nullable
    public final Long getVersion() {
        return this.version;
    }

    public int hashCode() {
        int hashCode = this.pn.hashCode() * 31;
        Integer num = this.rank;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.version;
        return ((((hashCode2 + (l != null ? l.hashCode() : 0)) * 31) + this.app.hashCode()) * 31) + this.rules.hashCode();
    }

    @NotNull
    public String toString() {
        return "AppJunkRule(pn=" + this.pn + ", rank=" + this.rank + ", version=" + this.version + ", app=" + this.app + ", rules=" + this.rules + ')';
    }
}
