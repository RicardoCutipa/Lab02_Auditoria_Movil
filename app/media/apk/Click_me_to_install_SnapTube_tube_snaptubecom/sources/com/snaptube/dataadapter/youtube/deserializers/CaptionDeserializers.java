package com.snaptube.dataadapter.youtube.deserializers;

import com.google.firebase.remoteconfig.RemoteConfigConstants$RequestFieldKey;
import com.google.gson.JsonParseException;
import com.snaptube.dataadapter.model.CaptionTrack;
import com.snaptube.dataadapter.utils.Preconditions;
import com.snaptube.dataadapter.youtube.YouTubeJsonUtil;
import java.lang.reflect.Type;
import o.av3;
import o.c03;
import o.nv3;
import o.yu3;
import o.zu3;
/* loaded from: classes3.dex */
public class CaptionDeserializers {
    private static zu3 captionTrackJsonDeserializer() {
        return new zu3() { // from class: com.snaptube.dataadapter.youtube.deserializers.CaptionDeserializers.1
            @Override // o.zu3
            public CaptionTrack deserialize(av3 av3Var, Type type, yu3 yu3Var) throws JsonParseException {
                nv3 checkObject = Preconditions.checkObject(av3Var, "CaptionTrack must be JsonObject");
                return CaptionTrack.builder().baseUrl(checkObject.v("baseUrl").k()).isTranslatable(Boolean.valueOf(YouTubeJsonUtil.getBoolean(checkObject.v("isTranslatable")))).languageCode(checkObject.v(RemoteConfigConstants$RequestFieldKey.LANGUAGE_CODE).k()).name(YouTubeJsonUtil.getString(checkObject.v("name"))).build();
            }
        };
    }

    public static void register(c03 c03Var) {
        c03Var.c(CaptionTrack.class, captionTrackJsonDeserializer());
    }
}
