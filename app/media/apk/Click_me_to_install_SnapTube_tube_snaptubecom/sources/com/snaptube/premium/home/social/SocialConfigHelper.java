package com.snaptube.premium.home.social;

import androidx.annotation.Keep;
import com.snaptube.premium.configs.Config;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import o.cr3;
import o.g03;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes4.dex */
public final class SocialConfigHelper {
    public static final SocialConfigHelper a = new SocialConfigHelper();

    @Keep
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/snaptube/premium/home/social/SocialConfigHelper$SocialGuide;", "", "siteName", "", "img1", "img2", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getImg1", "()Ljava/lang/String;", "getImg2", "getSiteName", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class SocialGuide {
        @Nullable
        private final String img1;
        @Nullable
        private final String img2;
        @NotNull
        private final String siteName;

        public SocialGuide(@NotNull String str, @Nullable String str2, @Nullable String str3) {
            cr3.f(str, "siteName");
            this.siteName = str;
            this.img1 = str2;
            this.img2 = str3;
        }

        public static /* synthetic */ SocialGuide copy$default(SocialGuide socialGuide, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = socialGuide.siteName;
            }
            if ((i & 2) != 0) {
                str2 = socialGuide.img1;
            }
            if ((i & 4) != 0) {
                str3 = socialGuide.img2;
            }
            return socialGuide.copy(str, str2, str3);
        }

        @NotNull
        public final String component1() {
            return this.siteName;
        }

        @Nullable
        public final String component2() {
            return this.img1;
        }

        @Nullable
        public final String component3() {
            return this.img2;
        }

        @NotNull
        public final SocialGuide copy(@NotNull String str, @Nullable String str2, @Nullable String str3) {
            cr3.f(str, "siteName");
            return new SocialGuide(str, str2, str3);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof SocialGuide) {
                SocialGuide socialGuide = (SocialGuide) obj;
                return cr3.a(this.siteName, socialGuide.siteName) && cr3.a(this.img1, socialGuide.img1) && cr3.a(this.img2, socialGuide.img2);
            }
            return false;
        }

        @Nullable
        public final String getImg1() {
            return this.img1;
        }

        @Nullable
        public final String getImg2() {
            return this.img2;
        }

        @NotNull
        public final String getSiteName() {
            return this.siteName;
        }

        public int hashCode() {
            int hashCode = this.siteName.hashCode() * 31;
            String str = this.img1;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.img2;
            return hashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            String str = this.siteName;
            String str2 = this.img1;
            String str3 = this.img2;
            return "SocialGuide(siteName=" + str + ", img1=" + str2 + ", img2=" + str3 + ")";
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003¢\u0006\u0002\u0010\u0006J\u0017\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003HÆ\u0003J!\u0010\n\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/snaptube/premium/home/social/SocialConfigHelper$SocialGuideConfig;", "", "siteData", "", "", "Lcom/snaptube/premium/home/social/SocialConfigHelper$SocialGuide;", "(Ljava/util/Map;)V", "getSiteData", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class SocialGuideConfig {
        @NotNull
        private final Map<String, SocialGuide> siteData;

        public SocialGuideConfig(@NotNull Map<String, SocialGuide> map) {
            cr3.f(map, "siteData");
            this.siteData = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SocialGuideConfig copy$default(SocialGuideConfig socialGuideConfig, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                map = socialGuideConfig.siteData;
            }
            return socialGuideConfig.copy(map);
        }

        @NotNull
        public final Map<String, SocialGuide> component1() {
            return this.siteData;
        }

        @NotNull
        public final SocialGuideConfig copy(@NotNull Map<String, SocialGuide> map) {
            cr3.f(map, "siteData");
            return new SocialGuideConfig(map);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SocialGuideConfig) && cr3.a(this.siteData, ((SocialGuideConfig) obj).siteData);
        }

        @NotNull
        public final Map<String, SocialGuide> getSiteData() {
            return this.siteData;
        }

        public int hashCode() {
            return this.siteData.hashCode();
        }

        @NotNull
        public String toString() {
            Map<String, SocialGuide> map = this.siteData;
            return "SocialGuideConfig(siteData=" + map + ")";
        }
    }

    public final SocialGuideConfig a() {
        HashMap hashMap = new HashMap();
        hashMap.put("pinterest", new SocialGuide("pinterest", "https://intranet.thejeu.com/cmbqdbvxp0008071glxifyley", "https://intranet.thejeu.com/cmbqdcg2b000706z643blt9ay"));
        hashMap.put("twitter", new SocialGuide("twitter", "https://intranet.thejeu.com/cmbqdf3lh0009071gyiwdc9hs", "https://intranet.thejeu.com/cmbqdgbwu000806z6fsxixqtb"));
        hashMap.put("threads", new SocialGuide("threads", "https://intranet.thejeu.com/cmbqdi863000a071gklf3lmwv", "https://intranet.thejeu.com/cmbqdirkg000906z6fjcchs5l"));
        hashMap.put("kwai", new SocialGuide("kwai", "https://intranet.thejeu.com/cmbqdr4s2000a06z6gllpn7qo", "https://intranet.thejeu.com/cmbqdrwfr000b06z6je3ccp9h"));
        hashMap.put("snapchat", new SocialGuide("snapchat", "https://intranet.thejeu.com/cmbqdtiqo000b071goekc9dx1", "https://intranet.thejeu.com/cmbqdvdst000c06z65jabn9rt"));
        hashMap.put("dailymotion", new SocialGuide("dailymotion", "https://intranet.thejeu.com/cmbqdwf21000d06z6p4q07ca5", "https://intranet.thejeu.com/cmbqdwsaw000e06z6urw913y3"));
        hashMap.put("soundcloud", new SocialGuide("soundcloud", "https://intranet.thejeu.com/cmbqe0kjt000f06z6s83fq623", "https://intranet.thejeu.com/cmbqe1drm000h06z6tfwii0cy"));
        hashMap.put("bluesky", new SocialGuide("bluesky", "https://intranet.thejeu.com/cmbqe2hph000i06z6svegrdos", "https://intranet.thejeu.com/cmbqe2vck000j06z6bxt3vjqh"));
        hashMap.put("okru", new SocialGuide("okru", "https://intranet.thejeu.com/cmbqe7q2l000k06z6b5coffnn", "https://intranet.thejeu.com/cmbqe86du000l06z6y8hlyhoi"));
        return new SocialGuideConfig(hashMap);
    }

    public final SocialConfig b() {
        String S1 = Config.S1();
        if (S1 != null) {
            return (SocialConfig) g03.a(S1, SocialConfig.class);
        }
        return null;
    }

    public final SocialGuideConfig c() {
        String T1 = Config.T1();
        if (T1 != null) {
            try {
                Object a2 = g03.a(T1, SocialGuideConfig.class);
                cr3.e(a2, "fromJson(socialGuideConf…lGuideConfig::class.java)");
                return (SocialGuideConfig) a2;
            } catch (Exception unused) {
            }
        }
        return a();
    }

    @Keep
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u001a\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007¢\u0006\u0002\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0003J1\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR%\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/snaptube/premium/home/social/SocialConfigHelper$SocialConfig;", "", "enable", "", "socialList", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "(ZLjava/util/ArrayList;)V", "getEnable", "()Z", "getSocialList", "()Ljava/util/ArrayList;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class SocialConfig {
        private final boolean enable;
        @Nullable
        private final ArrayList<String> socialList;

        public SocialConfig(boolean z, @Nullable ArrayList<String> arrayList) {
            this.enable = z;
            this.socialList = arrayList;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SocialConfig copy$default(SocialConfig socialConfig, boolean z, ArrayList arrayList, int i, Object obj) {
            if ((i & 1) != 0) {
                z = socialConfig.enable;
            }
            if ((i & 2) != 0) {
                arrayList = socialConfig.socialList;
            }
            return socialConfig.copy(z, arrayList);
        }

        public final boolean component1() {
            return this.enable;
        }

        @Nullable
        public final ArrayList<String> component2() {
            return this.socialList;
        }

        @NotNull
        public final SocialConfig copy(boolean z, @Nullable ArrayList<String> arrayList) {
            return new SocialConfig(z, arrayList);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof SocialConfig) {
                SocialConfig socialConfig = (SocialConfig) obj;
                return this.enable == socialConfig.enable && cr3.a(this.socialList, socialConfig.socialList);
            }
            return false;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        @Nullable
        public final ArrayList<String> getSocialList() {
            return this.socialList;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        public int hashCode() {
            boolean z = this.enable;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            int i = r0 * 31;
            ArrayList<String> arrayList = this.socialList;
            return i + (arrayList == null ? 0 : arrayList.hashCode());
        }

        @NotNull
        public String toString() {
            boolean z = this.enable;
            ArrayList<String> arrayList = this.socialList;
            return "SocialConfig(enable=" + z + ", socialList=" + arrayList + ")";
        }

        public /* synthetic */ SocialConfig(boolean z, ArrayList arrayList, int i, nf1 nf1Var) {
            this((i & 1) != 0 ? false : z, arrayList);
        }
    }
}
