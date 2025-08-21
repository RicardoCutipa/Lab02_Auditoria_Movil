package com.snaptube.dataadapter.youtube.deserializers;

import com.google.gson.JsonParseException;
import com.snaptube.dataadapter.model.SettingChoice;
import java.lang.reflect.Type;
import o.av3;
import o.c03;
import o.nv3;
import o.sv3;
import o.yu3;
import o.zu3;
/* loaded from: classes3.dex */
public class SettingsDeserializers {
    public static void register(c03 c03Var) {
        c03Var.c(SettingChoice.class, settingChoiceJsonDeserializer());
    }

    private static zu3 settingChoiceJsonDeserializer() {
        return new zu3() { // from class: com.snaptube.dataadapter.youtube.deserializers.SettingsDeserializers.1
            static final /* synthetic */ boolean $assertionsDisabled = false;

            @Override // o.zu3
            public SettingChoice deserialize(av3 av3Var, Type type, yu3 yu3Var) throws JsonParseException {
                nv3 g = av3Var.g();
                sv3 y = g.y("name");
                sv3 y2 = g.y("value");
                if (y2.q()) {
                    return SettingChoice.builder().booleanValue(Boolean.valueOf(y2.a())).name(y.k()).build();
                }
                if (y2.t()) {
                    return SettingChoice.builder().stringValue(y2.k()).name(y.k()).build();
                }
                if (y2.s()) {
                    return SettingChoice.builder().numberValue(Long.valueOf(y2.i())).name(y.k()).build();
                }
                String av3Var2 = y2.toString();
                throw new JsonParseException("unsupported value " + av3Var2);
            }
        };
    }
}
