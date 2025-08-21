package com.snaptube.premium.service.playback;

import kotlin.Metadata;
import o.kn4;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/snaptube/premium/service/playback/PlayerType;", "", "Lo/kn4;", "config", "<init>", "(Ljava/lang/String;ILo/kn4;)V", "Lo/kn4;", "getConfig", "()Lo/kn4;", "LOCAL", "ONLINE_AUDIO", "ONLINE_VIDEO", "ONLINE_WINDOW", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public enum PlayerType {
    LOCAL(new kn4(100)),
    ONLINE_AUDIO(new kn4(101)),
    ONLINE_VIDEO(new kn4(104)),
    ONLINE_WINDOW(new kn4(101));
    
    @NotNull
    private final kn4 config;

    PlayerType(kn4 kn4Var) {
        this.config = kn4Var;
    }

    @NotNull
    public final kn4 getConfig() {
        return this.config;
    }
}
