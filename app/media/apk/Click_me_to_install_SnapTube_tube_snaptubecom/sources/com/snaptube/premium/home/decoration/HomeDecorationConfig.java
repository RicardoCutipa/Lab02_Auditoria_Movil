package com.snaptube.premium.home.decoration;

import androidx.annotation.Keep;
import java.util.Date;
import kotlin.Metadata;
import kotlin.text.Regex;
import o.cr3;
import o.nf1;
import o.rd1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0001)B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0010J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0010JP\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0010J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b$\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b%\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b&\u0010\u0010R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b'\u0010\u0010¨\u0006*"}, d2 = {"Lcom/snaptube/premium/home/decoration/HomeDecorationConfig;", "", "", "id", "Lcom/snaptube/premium/home/decoration/ResourceUrl;", "day", "night", "intent", "activeDateStart", "activeDateEnd", "<init>", "(Ljava/lang/String;Lcom/snaptube/premium/home/decoration/ResourceUrl;Lcom/snaptube/premium/home/decoration/ResourceUrl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "isValid", "()Z", "component1", "()Ljava/lang/String;", "component2", "()Lcom/snaptube/premium/home/decoration/ResourceUrl;", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Lcom/snaptube/premium/home/decoration/ResourceUrl;Lcom/snaptube/premium/home/decoration/ResourceUrl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/snaptube/premium/home/decoration/HomeDecorationConfig;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Lcom/snaptube/premium/home/decoration/ResourceUrl;", "getDay", "getNight", "getIntent", "getActiveDateStart", "getActiveDateEnd", "Companion", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class HomeDecorationConfig {
    @NotNull
    public static final a Companion = new a(null);
    @NotNull
    private static final Regex dateRegex = new Regex("^[0-9]{4}-[0-9]{1,2}-[0-9]{1,2}$");
    @NotNull
    private final String activeDateEnd;
    @NotNull
    private final String activeDateStart;
    @NotNull
    private final ResourceUrl day;
    @NotNull
    private final String id;
    @Nullable
    private final String intent;
    @Nullable
    private final ResourceUrl night;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public HomeDecorationConfig(@NotNull String str, @NotNull ResourceUrl resourceUrl, @Nullable ResourceUrl resourceUrl2, @Nullable String str2, @NotNull String str3, @NotNull String str4) {
        cr3.f(str, "id");
        cr3.f(resourceUrl, "day");
        cr3.f(str3, "activeDateStart");
        cr3.f(str4, "activeDateEnd");
        this.id = str;
        this.day = resourceUrl;
        this.night = resourceUrl2;
        this.intent = str2;
        this.activeDateStart = str3;
        this.activeDateEnd = str4;
    }

    public static /* synthetic */ HomeDecorationConfig copy$default(HomeDecorationConfig homeDecorationConfig, String str, ResourceUrl resourceUrl, ResourceUrl resourceUrl2, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = homeDecorationConfig.id;
        }
        if ((i & 2) != 0) {
            resourceUrl = homeDecorationConfig.day;
        }
        ResourceUrl resourceUrl3 = resourceUrl;
        if ((i & 4) != 0) {
            resourceUrl2 = homeDecorationConfig.night;
        }
        ResourceUrl resourceUrl4 = resourceUrl2;
        if ((i & 8) != 0) {
            str2 = homeDecorationConfig.intent;
        }
        String str5 = str2;
        if ((i & 16) != 0) {
            str3 = homeDecorationConfig.activeDateStart;
        }
        String str6 = str3;
        if ((i & 32) != 0) {
            str4 = homeDecorationConfig.activeDateEnd;
        }
        return homeDecorationConfig.copy(str, resourceUrl3, resourceUrl4, str5, str6, str4);
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final ResourceUrl component2() {
        return this.day;
    }

    @Nullable
    public final ResourceUrl component3() {
        return this.night;
    }

    @Nullable
    public final String component4() {
        return this.intent;
    }

    @NotNull
    public final String component5() {
        return this.activeDateStart;
    }

    @NotNull
    public final String component6() {
        return this.activeDateEnd;
    }

    @NotNull
    public final HomeDecorationConfig copy(@NotNull String str, @NotNull ResourceUrl resourceUrl, @Nullable ResourceUrl resourceUrl2, @Nullable String str2, @NotNull String str3, @NotNull String str4) {
        cr3.f(str, "id");
        cr3.f(resourceUrl, "day");
        cr3.f(str3, "activeDateStart");
        cr3.f(str4, "activeDateEnd");
        return new HomeDecorationConfig(str, resourceUrl, resourceUrl2, str2, str3, str4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HomeDecorationConfig) {
            HomeDecorationConfig homeDecorationConfig = (HomeDecorationConfig) obj;
            return cr3.a(this.id, homeDecorationConfig.id) && cr3.a(this.day, homeDecorationConfig.day) && cr3.a(this.night, homeDecorationConfig.night) && cr3.a(this.intent, homeDecorationConfig.intent) && cr3.a(this.activeDateStart, homeDecorationConfig.activeDateStart) && cr3.a(this.activeDateEnd, homeDecorationConfig.activeDateEnd);
        }
        return false;
    }

    @NotNull
    public final String getActiveDateEnd() {
        return this.activeDateEnd;
    }

    @NotNull
    public final String getActiveDateStart() {
        return this.activeDateStart;
    }

    @NotNull
    public final ResourceUrl getDay() {
        return this.day;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getIntent() {
        return this.intent;
    }

    @Nullable
    public final ResourceUrl getNight() {
        return this.night;
    }

    public int hashCode() {
        int hashCode = ((this.id.hashCode() * 31) + this.day.hashCode()) * 31;
        ResourceUrl resourceUrl = this.night;
        int hashCode2 = (hashCode + (resourceUrl == null ? 0 : resourceUrl.hashCode())) * 31;
        String str = this.intent;
        return ((((hashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.activeDateStart.hashCode()) * 31) + this.activeDateEnd.hashCode();
    }

    public final boolean isValid() {
        ResourceUrl resourceUrl;
        String str;
        if (this.id != null && this.day.isValid() && (((resourceUrl = this.night) == null || !(!resourceUrl.isValid())) && (str = this.activeDateStart) != null && this.activeDateEnd != null)) {
            Regex regex = dateRegex;
            if (regex.matches(str) && regex.matches(this.activeDateEnd)) {
                Date date = new Date();
                Date i = rd1.i(this.activeDateStart);
                Date i2 = rd1.i(this.activeDateEnd);
                if (i2 != null) {
                    i2.setHours(23);
                    i2.setMinutes(59);
                    i2.setSeconds(59);
                } else {
                    i2 = null;
                }
                if (i != null && i2 != null && !i2.before(date) && !i.after(i2) && !date.before(i)) {
                    return true;
                }
            }
        }
        return false;
    }

    @NotNull
    public String toString() {
        String str = this.id;
        ResourceUrl resourceUrl = this.day;
        ResourceUrl resourceUrl2 = this.night;
        String str2 = this.intent;
        String str3 = this.activeDateStart;
        String str4 = this.activeDateEnd;
        return "HomeDecorationConfig(id=" + str + ", day=" + resourceUrl + ", night=" + resourceUrl2 + ", intent=" + str2 + ", activeDateStart=" + str3 + ", activeDateEnd=" + str4 + ")";
    }
}
