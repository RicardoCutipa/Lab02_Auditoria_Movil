package o;

import android.text.TextUtils;
import com.snaptube.premium.log.EventSampleConfig;
import com.snaptube.premium.log.EventSampleConfigItem;
import com.snaptube.util.ProductionEnv;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.random.Random;
/* loaded from: classes4.dex */
public final class l52 implements ia3 {
    public static final a b = new a(null);
    public volatile EventSampleConfig a;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Override // o.ia3
    public boolean a(String str) {
        EventSampleConfig eventSampleConfig;
        List<EventSampleConfigItem> events;
        if (!ProductionEnv.isLoggable() && str != null && (eventSampleConfig = this.a) != null && (events = eventSampleConfig.getEvents()) != null) {
            for (EventSampleConfigItem eventSampleConfigItem : events) {
                if (d(eventSampleConfigItem, str)) {
                    ProductionEnv.debugLog("EventSampler", "find config for event: " + str + " action:");
                    if (eventSampleConfigItem.getCanReport()) {
                        return f(eventSampleConfigItem);
                    }
                    return false;
                }
            }
        }
        return true;
    }

    @Override // o.ia3
    public void b(EventSampleConfig eventSampleConfig) {
        this.a = eventSampleConfig;
        ProductionEnv.debugLog("EventSampler", "sample config: " + eventSampleConfig);
    }

    @Override // o.ia3
    public boolean c(nf3 nf3Var) {
        EventSampleConfig eventSampleConfig;
        List<EventSampleConfigItem> events;
        cr3.f(nf3Var, "builder");
        if (!ProductionEnv.isLoggable() && !ee1.c && (eventSampleConfig = this.a) != null && (events = eventSampleConfig.getEvents()) != null) {
            for (EventSampleConfigItem eventSampleConfigItem : events) {
                String eventName = nf3Var.getEventName();
                cr3.e(eventName, "builder.eventName");
                if (e(eventSampleConfigItem, eventName, nf3Var.getAction())) {
                    String eventName2 = nf3Var.getEventName();
                    String action = nf3Var.getAction();
                    ProductionEnv.debugLog("EventSampler", "find config for event: " + eventName2 + " action: " + action);
                    if (eventSampleConfigItem.getCanReport()) {
                        return f(eventSampleConfigItem);
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean d(EventSampleConfigItem eventSampleConfigItem, String str) {
        if (TextUtils.equals(eventSampleConfigItem.getEventName(), "AppViewScreen")) {
            List<String> urls = eventSampleConfigItem.getUrls();
            if (urls == null || urls.isEmpty()) {
                return true;
            }
            List<String> urls2 = eventSampleConfigItem.getUrls();
            if (urls2 != null && urls2.contains(str)) {
                return true;
            }
        }
        return false;
    }

    public final boolean e(EventSampleConfigItem eventSampleConfigItem, String str, String str2) {
        if (TextUtils.equals(eventSampleConfigItem.getEventName(), str)) {
            List<String> actions = eventSampleConfigItem.getActions();
            if (actions != null && !actions.isEmpty()) {
                List<String> actions2 = eventSampleConfigItem.getActions();
                cr3.c(actions2);
                if (CollectionsKt___CollectionsKt.P(actions2, str2)) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean f(EventSampleConfigItem eventSampleConfigItem) {
        int i;
        Integer samplePercent = eventSampleConfigItem.getSamplePercent();
        if (samplePercent != null) {
            i = samplePercent.intValue();
        } else {
            i = 100;
        }
        if (i >= 100) {
            return true;
        }
        if (i >= 1 && ob6.f(Random.Default, new pp3(1, 100)) <= i) {
            return true;
        }
        return false;
    }
}
