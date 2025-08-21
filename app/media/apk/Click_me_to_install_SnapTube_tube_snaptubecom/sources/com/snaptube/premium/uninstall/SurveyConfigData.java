package com.snaptube.premium.uninstall;

import androidx.annotation.Keep;
import java.util.Map;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012 \u0010\u0002\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ#\u0010\r\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0007HÆ\u0003J7\u0010\u000f\u001a\u00020\u00002\"\b\u0002\u0010\u0002\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÖ\u0001J\b\u0010\u0014\u001a\u00020\u0004H\u0016R+\u0010\u0002\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/snaptube/premium/uninstall/SurveyConfigData;", "", "configItems", "", "", "Lcom/snaptube/premium/uninstall/SurveyConfigItem;", "intervalHours", "", "(Ljava/util/Map;I)V", "getConfigItems", "()Ljava/util/Map;", "getIntervalHours", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class SurveyConfigData {
    @Nullable
    private final Map<String, Map<String, SurveyConfigItem>> configItems;
    private final int intervalHours;

    /* JADX WARN: Multi-variable type inference failed */
    public SurveyConfigData(@Nullable Map<String, ? extends Map<String, SurveyConfigItem>> map, int i) {
        this.configItems = map;
        this.intervalHours = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SurveyConfigData copy$default(SurveyConfigData surveyConfigData, Map map, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = surveyConfigData.configItems;
        }
        if ((i2 & 2) != 0) {
            i = surveyConfigData.intervalHours;
        }
        return surveyConfigData.copy(map, i);
    }

    @Nullable
    public final Map<String, Map<String, SurveyConfigItem>> component1() {
        return this.configItems;
    }

    public final int component2() {
        return this.intervalHours;
    }

    @NotNull
    public final SurveyConfigData copy(@Nullable Map<String, ? extends Map<String, SurveyConfigItem>> map, int i) {
        return new SurveyConfigData(map, i);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SurveyConfigData) {
            SurveyConfigData surveyConfigData = (SurveyConfigData) obj;
            return cr3.a(this.configItems, surveyConfigData.configItems) && this.intervalHours == surveyConfigData.intervalHours;
        }
        return false;
    }

    @Nullable
    public final Map<String, Map<String, SurveyConfigItem>> getConfigItems() {
        return this.configItems;
    }

    public final int getIntervalHours() {
        return this.intervalHours;
    }

    public int hashCode() {
        Map<String, Map<String, SurveyConfigItem>> map = this.configItems;
        return ((map == null ? 0 : map.hashCode()) * 31) + this.intervalHours;
    }

    @NotNull
    public String toString() {
        Map<String, Map<String, SurveyConfigItem>> map = this.configItems;
        return "SurveyConfigData(configItems=" + map + ")";
    }
}
