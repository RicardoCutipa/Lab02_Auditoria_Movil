package com.snaptube.downloader.data;

import androidx.annotation.Keep;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\u000fJ\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u0017\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u0011\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003J\t\u0010.\u001a\u00020\nHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\fHÆ\u0003Ju\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\nHÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001c\u0010\r\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013R(\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#¨\u00068"}, d2 = {"Lcom/snaptube/downloader/data/DLGuideData;", "", "packageName", "", "gpReferrer", "Ljava/util/HashMap;", "iconUrl", "bootablePackages", "", "minSdkVersion", "", "browser", "Lcom/snaptube/downloader/data/WindowConfig;", NativeAdPresenter.DOWNLOAD, "banner", "(Ljava/lang/String;Ljava/util/HashMap;Ljava/lang/String;Ljava/util/List;ILcom/snaptube/downloader/data/WindowConfig;Lcom/snaptube/downloader/data/WindowConfig;Lcom/snaptube/downloader/data/WindowConfig;)V", "getBanner", "()Lcom/snaptube/downloader/data/WindowConfig;", "setBanner", "(Lcom/snaptube/downloader/data/WindowConfig;)V", "getBootablePackages", "()Ljava/util/List;", "setBootablePackages", "(Ljava/util/List;)V", "getBrowser", "setBrowser", "getDownload", "setDownload", "getGpReferrer", "()Ljava/util/HashMap;", "setGpReferrer", "(Ljava/util/HashMap;)V", "getIconUrl", "()Ljava/lang/String;", "setIconUrl", "(Ljava/lang/String;)V", "getMinSdkVersion", "()I", "setMinSdkVersion", "(I)V", "getPackageName", "setPackageName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DLGuideData {
    @Nullable
    private WindowConfig banner;
    @Nullable
    private List<String> bootablePackages;
    @Nullable
    private WindowConfig browser;
    @Nullable
    private WindowConfig download;
    @Nullable
    private HashMap<String, String> gpReferrer;
    @NotNull
    private String iconUrl;
    private int minSdkVersion;
    @NotNull
    private String packageName;

    public DLGuideData(@NotNull String str, @Nullable HashMap<String, String> hashMap, @NotNull String str2, @Nullable List<String> list, int i, @Nullable WindowConfig windowConfig, @Nullable WindowConfig windowConfig2, @Nullable WindowConfig windowConfig3) {
        cr3.f(str, "packageName");
        cr3.f(str2, "iconUrl");
        this.packageName = str;
        this.gpReferrer = hashMap;
        this.iconUrl = str2;
        this.bootablePackages = list;
        this.minSdkVersion = i;
        this.browser = windowConfig;
        this.download = windowConfig2;
        this.banner = windowConfig3;
    }

    @NotNull
    public final String component1() {
        return this.packageName;
    }

    @Nullable
    public final HashMap<String, String> component2() {
        return this.gpReferrer;
    }

    @NotNull
    public final String component3() {
        return this.iconUrl;
    }

    @Nullable
    public final List<String> component4() {
        return this.bootablePackages;
    }

    public final int component5() {
        return this.minSdkVersion;
    }

    @Nullable
    public final WindowConfig component6() {
        return this.browser;
    }

    @Nullable
    public final WindowConfig component7() {
        return this.download;
    }

    @Nullable
    public final WindowConfig component8() {
        return this.banner;
    }

    @NotNull
    public final DLGuideData copy(@NotNull String str, @Nullable HashMap<String, String> hashMap, @NotNull String str2, @Nullable List<String> list, int i, @Nullable WindowConfig windowConfig, @Nullable WindowConfig windowConfig2, @Nullable WindowConfig windowConfig3) {
        cr3.f(str, "packageName");
        cr3.f(str2, "iconUrl");
        return new DLGuideData(str, hashMap, str2, list, i, windowConfig, windowConfig2, windowConfig3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DLGuideData) {
            DLGuideData dLGuideData = (DLGuideData) obj;
            return cr3.a(this.packageName, dLGuideData.packageName) && cr3.a(this.gpReferrer, dLGuideData.gpReferrer) && cr3.a(this.iconUrl, dLGuideData.iconUrl) && cr3.a(this.bootablePackages, dLGuideData.bootablePackages) && this.minSdkVersion == dLGuideData.minSdkVersion && cr3.a(this.browser, dLGuideData.browser) && cr3.a(this.download, dLGuideData.download) && cr3.a(this.banner, dLGuideData.banner);
        }
        return false;
    }

    @Nullable
    public final WindowConfig getBanner() {
        return this.banner;
    }

    @Nullable
    public final List<String> getBootablePackages() {
        return this.bootablePackages;
    }

    @Nullable
    public final WindowConfig getBrowser() {
        return this.browser;
    }

    @Nullable
    public final WindowConfig getDownload() {
        return this.download;
    }

    @Nullable
    public final HashMap<String, String> getGpReferrer() {
        return this.gpReferrer;
    }

    @NotNull
    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final int getMinSdkVersion() {
        return this.minSdkVersion;
    }

    @NotNull
    public final String getPackageName() {
        return this.packageName;
    }

    public int hashCode() {
        int hashCode = this.packageName.hashCode() * 31;
        HashMap<String, String> hashMap = this.gpReferrer;
        int hashCode2 = (((hashCode + (hashMap == null ? 0 : hashMap.hashCode())) * 31) + this.iconUrl.hashCode()) * 31;
        List<String> list = this.bootablePackages;
        int hashCode3 = (((hashCode2 + (list == null ? 0 : list.hashCode())) * 31) + this.minSdkVersion) * 31;
        WindowConfig windowConfig = this.browser;
        int hashCode4 = (hashCode3 + (windowConfig == null ? 0 : windowConfig.hashCode())) * 31;
        WindowConfig windowConfig2 = this.download;
        int hashCode5 = (hashCode4 + (windowConfig2 == null ? 0 : windowConfig2.hashCode())) * 31;
        WindowConfig windowConfig3 = this.banner;
        return hashCode5 + (windowConfig3 != null ? windowConfig3.hashCode() : 0);
    }

    public final void setBanner(@Nullable WindowConfig windowConfig) {
        this.banner = windowConfig;
    }

    public final void setBootablePackages(@Nullable List<String> list) {
        this.bootablePackages = list;
    }

    public final void setBrowser(@Nullable WindowConfig windowConfig) {
        this.browser = windowConfig;
    }

    public final void setDownload(@Nullable WindowConfig windowConfig) {
        this.download = windowConfig;
    }

    public final void setGpReferrer(@Nullable HashMap<String, String> hashMap) {
        this.gpReferrer = hashMap;
    }

    public final void setIconUrl(@NotNull String str) {
        cr3.f(str, "<set-?>");
        this.iconUrl = str;
    }

    public final void setMinSdkVersion(int i) {
        this.minSdkVersion = i;
    }

    public final void setPackageName(@NotNull String str) {
        cr3.f(str, "<set-?>");
        this.packageName = str;
    }

    @NotNull
    public String toString() {
        String str = this.packageName;
        HashMap<String, String> hashMap = this.gpReferrer;
        String str2 = this.iconUrl;
        List<String> list = this.bootablePackages;
        int i = this.minSdkVersion;
        WindowConfig windowConfig = this.browser;
        WindowConfig windowConfig2 = this.download;
        WindowConfig windowConfig3 = this.banner;
        return "DLGuideData(packageName=" + str + ", gpReferrer=" + hashMap + ", iconUrl=" + str2 + ", bootablePackages=" + list + ", minSdkVersion=" + i + ", browser=" + windowConfig + ", download=" + windowConfig2 + ", banner=" + windowConfig3 + ")";
    }

    public /* synthetic */ DLGuideData(String str, HashMap hashMap, String str2, List list, int i, WindowConfig windowConfig, WindowConfig windowConfig2, WindowConfig windowConfig3, int i2, nf1 nf1Var) {
        this(str, hashMap, str2, list, (i2 & 16) != 0 ? 0 : i, windowConfig, windowConfig2, windowConfig3);
    }
}
