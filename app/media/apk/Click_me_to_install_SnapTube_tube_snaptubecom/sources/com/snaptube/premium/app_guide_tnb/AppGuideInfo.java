package com.snaptube.premium.app_guide_tnb;

import androidx.annotation.Keep;
import androidx.fragment.app.FragmentTransaction;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b6\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003¢\u0006\u0002\u0010\u0012J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u000eHÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\u0095\u0001\u0010A\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0013\u0010B\u001a\u00020\u000e2\b\u0010C\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010D\u001a\u00020EHÖ\u0001J\t\u0010F\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0014\"\u0004\b$\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0014\"\u0004\b(\u0010\u0016R\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0014\"\u0004\b*\u0010\u0016R\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0014\"\u0004\b,\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0014\"\u0004\b.\u0010\u0016R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0014\"\u0004\b0\u0010\u0016R\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0014\"\u0004\b2\u0010\u0016¨\u0006G"}, d2 = {"Lcom/snaptube/premium/app_guide_tnb/AppGuideInfo;", "", "appName", "", "imgBg", "imgIcon", "imgAppName", "textDescription", "textTitle", "btnInstall", "btnInstallColorStart", "btnInstallColorEnd", "packageName", "enable", "", "webUrl", "gpReferrer", "regex", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppName", "()Ljava/lang/String;", "setAppName", "(Ljava/lang/String;)V", "getBtnInstall", "setBtnInstall", "getBtnInstallColorEnd", "setBtnInstallColorEnd", "getBtnInstallColorStart", "setBtnInstallColorStart", "getEnable", "()Z", "setEnable", "(Z)V", "getGpReferrer", "setGpReferrer", "getImgAppName", "setImgAppName", "getImgBg", "setImgBg", "getImgIcon", "setImgIcon", "getPackageName", "setPackageName", "getRegex", "setRegex", "getTextDescription", "setTextDescription", "getTextTitle", "setTextTitle", "getWebUrl", "setWebUrl", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AppGuideInfo {
    @NotNull
    private String appName;
    @NotNull
    private String btnInstall;
    @NotNull
    private String btnInstallColorEnd;
    @NotNull
    private String btnInstallColorStart;
    private boolean enable;
    @NotNull
    private String gpReferrer;
    @NotNull
    private String imgAppName;
    @NotNull
    private String imgBg;
    @NotNull
    private String imgIcon;
    @NotNull
    private String packageName;
    @NotNull
    private String regex;
    @NotNull
    private String textDescription;
    @NotNull
    private String textTitle;
    @NotNull
    private String webUrl;

    public AppGuideInfo() {
        this(null, null, null, null, null, null, null, null, null, null, false, null, null, null, 16383, null);
    }

    @NotNull
    public final String component1() {
        return this.appName;
    }

    @NotNull
    public final String component10() {
        return this.packageName;
    }

    public final boolean component11() {
        return this.enable;
    }

    @NotNull
    public final String component12() {
        return this.webUrl;
    }

    @NotNull
    public final String component13() {
        return this.gpReferrer;
    }

    @NotNull
    public final String component14() {
        return this.regex;
    }

    @NotNull
    public final String component2() {
        return this.imgBg;
    }

    @NotNull
    public final String component3() {
        return this.imgIcon;
    }

    @NotNull
    public final String component4() {
        return this.imgAppName;
    }

    @NotNull
    public final String component5() {
        return this.textDescription;
    }

    @NotNull
    public final String component6() {
        return this.textTitle;
    }

    @NotNull
    public final String component7() {
        return this.btnInstall;
    }

    @NotNull
    public final String component8() {
        return this.btnInstallColorStart;
    }

    @NotNull
    public final String component9() {
        return this.btnInstallColorEnd;
    }

    @NotNull
    public final AppGuideInfo copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, boolean z, @NotNull String str11, @NotNull String str12, @NotNull String str13) {
        cr3.f(str, "appName");
        cr3.f(str2, "imgBg");
        cr3.f(str3, "imgIcon");
        cr3.f(str4, "imgAppName");
        cr3.f(str5, "textDescription");
        cr3.f(str6, "textTitle");
        cr3.f(str7, "btnInstall");
        cr3.f(str8, "btnInstallColorStart");
        cr3.f(str9, "btnInstallColorEnd");
        cr3.f(str10, "packageName");
        cr3.f(str11, "webUrl");
        cr3.f(str12, "gpReferrer");
        cr3.f(str13, "regex");
        return new AppGuideInfo(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, z, str11, str12, str13);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AppGuideInfo) {
            AppGuideInfo appGuideInfo = (AppGuideInfo) obj;
            return cr3.a(this.appName, appGuideInfo.appName) && cr3.a(this.imgBg, appGuideInfo.imgBg) && cr3.a(this.imgIcon, appGuideInfo.imgIcon) && cr3.a(this.imgAppName, appGuideInfo.imgAppName) && cr3.a(this.textDescription, appGuideInfo.textDescription) && cr3.a(this.textTitle, appGuideInfo.textTitle) && cr3.a(this.btnInstall, appGuideInfo.btnInstall) && cr3.a(this.btnInstallColorStart, appGuideInfo.btnInstallColorStart) && cr3.a(this.btnInstallColorEnd, appGuideInfo.btnInstallColorEnd) && cr3.a(this.packageName, appGuideInfo.packageName) && this.enable == appGuideInfo.enable && cr3.a(this.webUrl, appGuideInfo.webUrl) && cr3.a(this.gpReferrer, appGuideInfo.gpReferrer) && cr3.a(this.regex, appGuideInfo.regex);
        }
        return false;
    }

    @NotNull
    public final String getAppName() {
        return this.appName;
    }

    @NotNull
    public final String getBtnInstall() {
        return this.btnInstall;
    }

    @NotNull
    public final String getBtnInstallColorEnd() {
        return this.btnInstallColorEnd;
    }

    @NotNull
    public final String getBtnInstallColorStart() {
        return this.btnInstallColorStart;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    @NotNull
    public final String getGpReferrer() {
        return this.gpReferrer;
    }

    @NotNull
    public final String getImgAppName() {
        return this.imgAppName;
    }

    @NotNull
    public final String getImgBg() {
        return this.imgBg;
    }

    @NotNull
    public final String getImgIcon() {
        return this.imgIcon;
    }

    @NotNull
    public final String getPackageName() {
        return this.packageName;
    }

    @NotNull
    public final String getRegex() {
        return this.regex;
    }

    @NotNull
    public final String getTextDescription() {
        return this.textDescription;
    }

    @NotNull
    public final String getTextTitle() {
        return this.textTitle;
    }

    @NotNull
    public final String getWebUrl() {
        return this.webUrl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((((((((((((((((((this.appName.hashCode() * 31) + this.imgBg.hashCode()) * 31) + this.imgIcon.hashCode()) * 31) + this.imgAppName.hashCode()) * 31) + this.textDescription.hashCode()) * 31) + this.textTitle.hashCode()) * 31) + this.btnInstall.hashCode()) * 31) + this.btnInstallColorStart.hashCode()) * 31) + this.btnInstallColorEnd.hashCode()) * 31) + this.packageName.hashCode()) * 31;
        boolean z = this.enable;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return ((((((hashCode + i) * 31) + this.webUrl.hashCode()) * 31) + this.gpReferrer.hashCode()) * 31) + this.regex.hashCode();
    }

    public final void setAppName(@NotNull String str) {
        cr3.f(str, "<set-?>");
        this.appName = str;
    }

    public final void setBtnInstall(@NotNull String str) {
        cr3.f(str, "<set-?>");
        this.btnInstall = str;
    }

    public final void setBtnInstallColorEnd(@NotNull String str) {
        cr3.f(str, "<set-?>");
        this.btnInstallColorEnd = str;
    }

    public final void setBtnInstallColorStart(@NotNull String str) {
        cr3.f(str, "<set-?>");
        this.btnInstallColorStart = str;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setGpReferrer(@NotNull String str) {
        cr3.f(str, "<set-?>");
        this.gpReferrer = str;
    }

    public final void setImgAppName(@NotNull String str) {
        cr3.f(str, "<set-?>");
        this.imgAppName = str;
    }

    public final void setImgBg(@NotNull String str) {
        cr3.f(str, "<set-?>");
        this.imgBg = str;
    }

    public final void setImgIcon(@NotNull String str) {
        cr3.f(str, "<set-?>");
        this.imgIcon = str;
    }

    public final void setPackageName(@NotNull String str) {
        cr3.f(str, "<set-?>");
        this.packageName = str;
    }

    public final void setRegex(@NotNull String str) {
        cr3.f(str, "<set-?>");
        this.regex = str;
    }

    public final void setTextDescription(@NotNull String str) {
        cr3.f(str, "<set-?>");
        this.textDescription = str;
    }

    public final void setTextTitle(@NotNull String str) {
        cr3.f(str, "<set-?>");
        this.textTitle = str;
    }

    public final void setWebUrl(@NotNull String str) {
        cr3.f(str, "<set-?>");
        this.webUrl = str;
    }

    @NotNull
    public String toString() {
        String str = this.appName;
        String str2 = this.imgBg;
        String str3 = this.imgIcon;
        String str4 = this.imgAppName;
        String str5 = this.textDescription;
        String str6 = this.textTitle;
        String str7 = this.btnInstall;
        String str8 = this.btnInstallColorStart;
        String str9 = this.btnInstallColorEnd;
        String str10 = this.packageName;
        boolean z = this.enable;
        String str11 = this.webUrl;
        String str12 = this.gpReferrer;
        String str13 = this.regex;
        return "AppGuideInfo(appName=" + str + ", imgBg=" + str2 + ", imgIcon=" + str3 + ", imgAppName=" + str4 + ", textDescription=" + str5 + ", textTitle=" + str6 + ", btnInstall=" + str7 + ", btnInstallColorStart=" + str8 + ", btnInstallColorEnd=" + str9 + ", packageName=" + str10 + ", enable=" + z + ", webUrl=" + str11 + ", gpReferrer=" + str12 + ", regex=" + str13 + ")";
    }

    public AppGuideInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, boolean z, @NotNull String str11, @NotNull String str12, @NotNull String str13) {
        cr3.f(str, "appName");
        cr3.f(str2, "imgBg");
        cr3.f(str3, "imgIcon");
        cr3.f(str4, "imgAppName");
        cr3.f(str5, "textDescription");
        cr3.f(str6, "textTitle");
        cr3.f(str7, "btnInstall");
        cr3.f(str8, "btnInstallColorStart");
        cr3.f(str9, "btnInstallColorEnd");
        cr3.f(str10, "packageName");
        cr3.f(str11, "webUrl");
        cr3.f(str12, "gpReferrer");
        cr3.f(str13, "regex");
        this.appName = str;
        this.imgBg = str2;
        this.imgIcon = str3;
        this.imgAppName = str4;
        this.textDescription = str5;
        this.textTitle = str6;
        this.btnInstall = str7;
        this.btnInstallColorStart = str8;
        this.btnInstallColorEnd = str9;
        this.packageName = str10;
        this.enable = z;
        this.webUrl = str11;
        this.gpReferrer = str12;
        this.regex = str13;
    }

    public /* synthetic */ AppGuideInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z, String str11, String str12, String str13, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & 128) != 0 ? "" : str8, (i & 256) != 0 ? "" : str9, (i & 512) != 0 ? "" : str10, (i & 1024) != 0 ? false : z, (i & 2048) != 0 ? "" : str11, (i & 4096) != 0 ? "" : str12, (i & FragmentTransaction.TRANSIT_EXIT_MASK) == 0 ? str13 : "");
    }
}
