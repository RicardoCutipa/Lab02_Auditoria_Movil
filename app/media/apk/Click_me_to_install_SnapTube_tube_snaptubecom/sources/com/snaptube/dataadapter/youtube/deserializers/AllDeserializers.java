package com.snaptube.dataadapter.youtube.deserializers;

import o.c03;
/* loaded from: classes3.dex */
public class AllDeserializers {
    public static c03 register(c03 c03Var) {
        AuthorDeserializers.register(c03Var);
        CommonDeserializers.register(c03Var);
        SettingsDeserializers.register(c03Var);
        VideoDeserializers.register(c03Var);
        CommentDeserializers.register(c03Var);
        CaptionDeserializers.register(c03Var);
        ReelVideoDeserializers.register(c03Var);
        MusicJsonDeserializer.register(c03Var);
        return c03Var;
    }
}
