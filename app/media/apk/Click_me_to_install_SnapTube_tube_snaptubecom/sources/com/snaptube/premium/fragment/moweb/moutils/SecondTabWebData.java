package com.snaptube.premium.fragment.moweb.moutils;

import androidx.annotation.Keep;
import java.util.HashMap;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0017\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003JC\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u000e\"\u0004\b\u000f\u0010\u0010R(\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\r¨\u0006!"}, d2 = {"Lcom/snaptube/premium/fragment/moweb/moutils/SecondTabWebData;", "", "isOpen", "", "defaultTitle", "", "titles", "Ljava/util/HashMap;", "url", "(ZLjava/lang/String;Ljava/util/HashMap;Ljava/lang/String;)V", "getDefaultTitle", "()Ljava/lang/String;", "setDefaultTitle", "(Ljava/lang/String;)V", "()Z", "setOpen", "(Z)V", "getTitles", "()Ljava/util/HashMap;", "setTitles", "(Ljava/util/HashMap;)V", "getUrl", "setUrl", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class SecondTabWebData {
    @Nullable
    private String defaultTitle;
    private boolean isOpen;
    @Nullable
    private HashMap<String, String> titles;
    @Nullable
    private String url;

    public SecondTabWebData() {
        this(false, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SecondTabWebData copy$default(SecondTabWebData secondTabWebData, boolean z, String str, HashMap hashMap, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = secondTabWebData.isOpen;
        }
        if ((i & 2) != 0) {
            str = secondTabWebData.defaultTitle;
        }
        if ((i & 4) != 0) {
            hashMap = secondTabWebData.titles;
        }
        if ((i & 8) != 0) {
            str2 = secondTabWebData.url;
        }
        return secondTabWebData.copy(z, str, hashMap, str2);
    }

    public final boolean component1() {
        return this.isOpen;
    }

    @Nullable
    public final String component2() {
        return this.defaultTitle;
    }

    @Nullable
    public final HashMap<String, String> component3() {
        return this.titles;
    }

    @Nullable
    public final String component4() {
        return this.url;
    }

    @NotNull
    public final SecondTabWebData copy(boolean z, @Nullable String str, @Nullable HashMap<String, String> hashMap, @Nullable String str2) {
        return new SecondTabWebData(z, str, hashMap, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SecondTabWebData) {
            SecondTabWebData secondTabWebData = (SecondTabWebData) obj;
            return this.isOpen == secondTabWebData.isOpen && cr3.a(this.defaultTitle, secondTabWebData.defaultTitle) && cr3.a(this.titles, secondTabWebData.titles) && cr3.a(this.url, secondTabWebData.url);
        }
        return false;
    }

    @Nullable
    public final String getDefaultTitle() {
        return this.defaultTitle;
    }

    @Nullable
    public final HashMap<String, String> getTitles() {
        return this.titles;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public int hashCode() {
        boolean z = this.isOpen;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        String str = this.defaultTitle;
        int hashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        HashMap<String, String> hashMap = this.titles;
        int hashCode2 = (hashCode + (hashMap == null ? 0 : hashMap.hashCode())) * 31;
        String str2 = this.url;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isOpen() {
        return this.isOpen;
    }

    public final void setDefaultTitle(@Nullable String str) {
        this.defaultTitle = str;
    }

    public final void setOpen(boolean z) {
        this.isOpen = z;
    }

    public final void setTitles(@Nullable HashMap<String, String> hashMap) {
        this.titles = hashMap;
    }

    public final void setUrl(@Nullable String str) {
        this.url = str;
    }

    @NotNull
    public String toString() {
        boolean z = this.isOpen;
        String str = this.defaultTitle;
        HashMap<String, String> hashMap = this.titles;
        String str2 = this.url;
        return "SecondTabWebData(isOpen=" + z + ", defaultTitle=" + str + ", titles=" + hashMap + ", url=" + str2 + ")";
    }

    public SecondTabWebData(boolean z, @Nullable String str, @Nullable HashMap<String, String> hashMap, @Nullable String str2) {
        this.isOpen = z;
        this.defaultTitle = str;
        this.titles = hashMap;
        this.url = str2;
    }

    public /* synthetic */ SecondTabWebData(boolean z, String str, HashMap hashMap, String str2, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : hashMap, (i & 8) != 0 ? null : str2);
    }
}
