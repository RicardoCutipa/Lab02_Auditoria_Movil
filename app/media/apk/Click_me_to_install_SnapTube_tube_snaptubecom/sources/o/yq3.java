package o;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import java.util.List;
import java.util.Map;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
/* loaded from: classes4.dex */
public abstract /* synthetic */ class yq3 {
    public static final WireEnum a(Class cls) {
        WireEnum wireEnum;
        cr3.f(cls, "$this$identityOrNull");
        Object[] enumConstants = cls.getEnumConstants();
        cr3.e(enumConstants, "enumConstants");
        int length = enumConstants.length;
        int i = 0;
        while (true) {
            if (i < length) {
                wireEnum = enumConstants[i];
                WireEnum wireEnum2 = (WireEnum) wireEnum;
                if (wireEnum2 != null) {
                    if (wireEnum2.getValue() == 0) {
                        break;
                    }
                    i++;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.squareup.wire.WireEnum");
                }
            } else {
                wireEnum = null;
                break;
            }
        }
        return wireEnum;
    }

    public static final void b(List list, ProtoAdapter protoAdapter) {
        cr3.f(list, "list");
        cr3.f(protoAdapter, PubnativeInsightCrashModel.ERROR_ADAPTER);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            list.set(i, protoAdapter.redact(list.get(i)));
        }
    }

    public static final void c(Map map, ProtoAdapter protoAdapter) {
        cr3.f(map, "map");
        cr3.f(protoAdapter, PubnativeInsightCrashModel.ERROR_ADAPTER);
        for (Map.Entry entry : map.entrySet()) {
            entry.setValue(protoAdapter.redact(entry.getValue()));
        }
    }
}
