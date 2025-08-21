package com.snaptube.premium.log;

import com.google.gson.annotations.Expose;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/snaptube/premium/log/EventSampleConfig;", "Ljava/io/Serializable;", DbParams.TABLE_EVENTS, "", "Lcom/snaptube/premium/log/EventSampleConfigItem;", "(Ljava/util/List;)V", "getEvents", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class EventSampleConfig implements Serializable {
    @Expose
    @Nullable
    private final List<EventSampleConfigItem> events;

    public EventSampleConfig(@Nullable List<EventSampleConfigItem> list) {
        this.events = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EventSampleConfig copy$default(EventSampleConfig eventSampleConfig, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = eventSampleConfig.events;
        }
        return eventSampleConfig.copy(list);
    }

    @Nullable
    public final List<EventSampleConfigItem> component1() {
        return this.events;
    }

    @NotNull
    public final EventSampleConfig copy(@Nullable List<EventSampleConfigItem> list) {
        return new EventSampleConfig(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EventSampleConfig) && cr3.a(this.events, ((EventSampleConfig) obj).events);
    }

    @Nullable
    public final List<EventSampleConfigItem> getEvents() {
        return this.events;
    }

    public int hashCode() {
        List<EventSampleConfigItem> list = this.events;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        List<EventSampleConfigItem> list = this.events;
        return "EventSampleConfig(events=" + list + ")";
    }
}
