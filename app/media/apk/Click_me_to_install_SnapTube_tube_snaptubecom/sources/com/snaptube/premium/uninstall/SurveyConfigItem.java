package com.snaptube.premium.uninstall;

import androidx.annotation.Keep;
import io.intercom.android.sdk.models.carousel.AppearanceType;
import kotlin.Metadata;
import o.cr3;
import o.wq7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J5\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0006\u0010\u0017\u001a\u00020\u0013J\b\u0010\u0018\u001a\u00020\u0003H\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/snaptube/premium/uninstall/SurveyConfigItem;", "", "uri", "", AppearanceType.IMAGE, "title", "describe", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDescribe", "()Ljava/lang/String;", "getImage", "getTitle", "getUri", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "isValid", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class SurveyConfigItem {
    @Nullable
    private final String describe;
    @Nullable
    private final String image;
    @NotNull
    private final String title;
    @NotNull
    private final String uri;

    public SurveyConfigItem(@NotNull String str, @Nullable String str2, @NotNull String str3, @Nullable String str4) {
        cr3.f(str, "uri");
        cr3.f(str3, "title");
        this.uri = str;
        this.image = str2;
        this.title = str3;
        this.describe = str4;
    }

    public static /* synthetic */ SurveyConfigItem copy$default(SurveyConfigItem surveyConfigItem, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = surveyConfigItem.uri;
        }
        if ((i & 2) != 0) {
            str2 = surveyConfigItem.image;
        }
        if ((i & 4) != 0) {
            str3 = surveyConfigItem.title;
        }
        if ((i & 8) != 0) {
            str4 = surveyConfigItem.describe;
        }
        return surveyConfigItem.copy(str, str2, str3, str4);
    }

    @NotNull
    public final String component1() {
        return this.uri;
    }

    @Nullable
    public final String component2() {
        return this.image;
    }

    @NotNull
    public final String component3() {
        return this.title;
    }

    @Nullable
    public final String component4() {
        return this.describe;
    }

    @NotNull
    public final SurveyConfigItem copy(@NotNull String str, @Nullable String str2, @NotNull String str3, @Nullable String str4) {
        cr3.f(str, "uri");
        cr3.f(str3, "title");
        return new SurveyConfigItem(str, str2, str3, str4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SurveyConfigItem) {
            SurveyConfigItem surveyConfigItem = (SurveyConfigItem) obj;
            return cr3.a(this.uri, surveyConfigItem.uri) && cr3.a(this.image, surveyConfigItem.image) && cr3.a(this.title, surveyConfigItem.title) && cr3.a(this.describe, surveyConfigItem.describe);
        }
        return false;
    }

    @Nullable
    public final String getDescribe() {
        return this.describe;
    }

    @Nullable
    public final String getImage() {
        return this.image;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        int hashCode = this.uri.hashCode() * 31;
        String str = this.image;
        int hashCode2 = (((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.title.hashCode()) * 31;
        String str2 = this.describe;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isValid() {
        if ((!wq7.A(this.uri)) && this.title.length() > 0) {
            return true;
        }
        return false;
    }

    @NotNull
    public String toString() {
        String str = this.uri;
        String str2 = this.image;
        String str3 = this.title;
        String str4 = this.describe;
        return "SurveyConfigItem(uri='" + str + "', image=" + str2 + ", title=" + str3 + ", describe=" + str4 + ")";
    }
}
