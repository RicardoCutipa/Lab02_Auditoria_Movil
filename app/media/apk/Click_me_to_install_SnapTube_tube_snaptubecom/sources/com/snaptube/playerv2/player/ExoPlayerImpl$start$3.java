package com.snaptube.playerv2.player;

import com.snaptube.extractor.pluginlib.models.VideoInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import o.cr3;
import o.dd8;
import o.vu2;
import org.jetbrains.annotations.NotNull;
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public /* synthetic */ class ExoPlayerImpl$start$3 extends FunctionReferenceImpl implements vu2 {
    public ExoPlayerImpl$start$3(Object obj) {
        super(1, obj, ExoPlayerImpl.class, "onExtractSucceed", "onExtractSucceed(Lcom/snaptube/extractor/pluginlib/models/VideoInfo;)V", 0);
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((VideoInfo) obj);
        return dd8.a;
    }

    public final void invoke(@NotNull VideoInfo videoInfo) {
        cr3.f(videoInfo, "p0");
        ((ExoPlayerImpl) this.receiver).n0(videoInfo);
    }
}
