package com.snaptube.downloader.data;

import androidx.annotation.Keep;
import com.snaptube.extractor.pluginlib.common.QuickDownloadConfigProvider;
import java.util.HashMap;
import kotlin.Metadata;
import o.cr3;
import o.rz3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010\u0015\u001a\u00020\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR(\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/snaptube/downloader/data/LanguageString;", "", "defaultStr", "", "strMap", "Ljava/util/HashMap;", "(Ljava/lang/String;Ljava/util/HashMap;)V", "getDefaultStr", "()Ljava/lang/String;", "setDefaultStr", "(Ljava/lang/String;)V", "getStrMap", "()Ljava/util/HashMap;", "setStrMap", "(Ljava/util/HashMap;)V", "component1", "component2", "copy", "equals", "", "other", QuickDownloadConfigProvider.METHOD_GET, "hashCode", "", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class LanguageString {
    @NotNull
    private String defaultStr;
    @Nullable
    private HashMap<String, String> strMap;

    public LanguageString(@NotNull String str, @Nullable HashMap<String, String> hashMap) {
        cr3.f(str, "defaultStr");
        this.defaultStr = str;
        this.strMap = hashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LanguageString copy$default(LanguageString languageString, String str, HashMap hashMap, int i, Object obj) {
        if ((i & 1) != 0) {
            str = languageString.defaultStr;
        }
        if ((i & 2) != 0) {
            hashMap = languageString.strMap;
        }
        return languageString.copy(str, hashMap);
    }

    @NotNull
    public final String component1() {
        return this.defaultStr;
    }

    @Nullable
    public final HashMap<String, String> component2() {
        return this.strMap;
    }

    @NotNull
    public final LanguageString copy(@NotNull String str, @Nullable HashMap<String, String> hashMap) {
        cr3.f(str, "defaultStr");
        return new LanguageString(str, hashMap);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LanguageString) {
            LanguageString languageString = (LanguageString) obj;
            return cr3.a(this.defaultStr, languageString.defaultStr) && cr3.a(this.strMap, languageString.strMap);
        }
        return false;
    }

    @NotNull
    public final String get() {
        String str;
        String a = rz3.a();
        if (a != null && a.length() > 2) {
            a = a.substring(0, 2);
            cr3.e(a, "substring(...)");
        }
        HashMap<String, String> hashMap = this.strMap;
        if (hashMap != null) {
            str = hashMap.get(a);
        } else {
            str = null;
        }
        if (str == null) {
            return this.defaultStr;
        }
        return str;
    }

    @NotNull
    public final String getDefaultStr() {
        return this.defaultStr;
    }

    @Nullable
    public final HashMap<String, String> getStrMap() {
        return this.strMap;
    }

    public int hashCode() {
        int hashCode = this.defaultStr.hashCode() * 31;
        HashMap<String, String> hashMap = this.strMap;
        return hashCode + (hashMap == null ? 0 : hashMap.hashCode());
    }

    public final void setDefaultStr(@NotNull String str) {
        cr3.f(str, "<set-?>");
        this.defaultStr = str;
    }

    public final void setStrMap(@Nullable HashMap<String, String> hashMap) {
        this.strMap = hashMap;
    }

    @NotNull
    public String toString() {
        String str = this.defaultStr;
        HashMap<String, String> hashMap = this.strMap;
        return "LanguageString(defaultStr=" + str + ", strMap=" + hashMap + ")";
    }
}
