package com.snaptube.premium.log;

import androidx.annotation.IntRange;
import com.google.gson.annotations.Expose;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0013JR\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\nHÖ\u0001J\b\u0010!\u001a\u00020\u0003H\u0016R\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\r¨\u0006\""}, d2 = {"Lcom/snaptube/premium/log/EventSampleConfigItem;", "Ljava/io/Serializable;", "eventName", "", "actions", "", "urls", "canReport", "", "samplePercent", "", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZLjava/lang/Integer;)V", "getActions", "()Ljava/util/List;", "getCanReport", "()Z", "getEventName", "()Ljava/lang/String;", "getSamplePercent", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUrls", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZLjava/lang/Integer;)Lcom/snaptube/premium/log/EventSampleConfigItem;", "equals", "other", "", "hashCode", "toString", "base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class EventSampleConfigItem implements Serializable {
    @Expose
    @Nullable
    private final List<String> actions;
    @Expose
    private final boolean canReport;
    @Expose
    @NotNull
    private final String eventName;
    @Expose
    @Nullable
    private final Integer samplePercent;
    @Expose
    @Nullable
    private final List<String> urls;

    public EventSampleConfigItem(@NotNull String str, @Nullable List<String> list, @Nullable List<String> list2, boolean z, @IntRange(from = 0, to = 100) @Nullable Integer num) {
        cr3.f(str, "eventName");
        this.eventName = str;
        this.actions = list;
        this.urls = list2;
        this.canReport = z;
        this.samplePercent = num;
    }

    public static /* synthetic */ EventSampleConfigItem copy$default(EventSampleConfigItem eventSampleConfigItem, String str, List list, List list2, boolean z, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = eventSampleConfigItem.eventName;
        }
        List<String> list3 = list;
        if ((i & 2) != 0) {
            list3 = eventSampleConfigItem.actions;
        }
        List list4 = list3;
        List<String> list5 = list2;
        if ((i & 4) != 0) {
            list5 = eventSampleConfigItem.urls;
        }
        List list6 = list5;
        if ((i & 8) != 0) {
            z = eventSampleConfigItem.canReport;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            num = eventSampleConfigItem.samplePercent;
        }
        return eventSampleConfigItem.copy(str, list4, list6, z2, num);
    }

    @NotNull
    public final String component1() {
        return this.eventName;
    }

    @Nullable
    public final List<String> component2() {
        return this.actions;
    }

    @Nullable
    public final List<String> component3() {
        return this.urls;
    }

    public final boolean component4() {
        return this.canReport;
    }

    @Nullable
    public final Integer component5() {
        return this.samplePercent;
    }

    @NotNull
    public final EventSampleConfigItem copy(@NotNull String str, @Nullable List<String> list, @Nullable List<String> list2, boolean z, @IntRange(from = 0, to = 100) @Nullable Integer num) {
        cr3.f(str, "eventName");
        return new EventSampleConfigItem(str, list, list2, z, num);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EventSampleConfigItem) {
            EventSampleConfigItem eventSampleConfigItem = (EventSampleConfigItem) obj;
            return cr3.a(this.eventName, eventSampleConfigItem.eventName) && cr3.a(this.actions, eventSampleConfigItem.actions) && cr3.a(this.urls, eventSampleConfigItem.urls) && this.canReport == eventSampleConfigItem.canReport && cr3.a(this.samplePercent, eventSampleConfigItem.samplePercent);
        }
        return false;
    }

    @Nullable
    public final List<String> getActions() {
        return this.actions;
    }

    public final boolean getCanReport() {
        return this.canReport;
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }

    @Nullable
    public final Integer getSamplePercent() {
        return this.samplePercent;
    }

    @Nullable
    public final List<String> getUrls() {
        return this.urls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = this.eventName.hashCode() * 31;
        List<String> list = this.actions;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.urls;
        int hashCode3 = (hashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        boolean z = this.canReport;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode3 + i) * 31;
        Integer num = this.samplePercent;
        return i2 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.eventName;
        List<String> list = this.actions;
        List<String> list2 = this.urls;
        boolean z = this.canReport;
        Integer num = this.samplePercent;
        return "EventSampleConfigItem(eventName='" + str + "', actions=" + list + ", urls=" + list2 + " canReport=" + z + ", samplePercent=" + num + ")";
    }
}
