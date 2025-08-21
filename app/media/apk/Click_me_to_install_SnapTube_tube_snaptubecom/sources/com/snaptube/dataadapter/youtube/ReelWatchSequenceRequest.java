package com.snaptube.dataadapter.youtube;

import o.nv3;
/* loaded from: classes3.dex */
public class ReelWatchSequenceRequest extends AbsWebClientRequest {
    private final String sequenceParams;

    public ReelWatchSequenceRequest(ClientSettings clientSettings, String str) {
        super(clientSettings);
        this.sequenceParams = str;
    }

    @Override // com.snaptube.dataadapter.youtube.AbsWebClientRequest
    public String apiPath() {
        return "/youtubei/v1/reel/reel_watch_sequence";
    }

    @Override // com.snaptube.dataadapter.youtube.AbsWebClientRequest
    public nv3 extraParams() {
        nv3 nv3Var = new nv3();
        nv3Var.t("sequenceParams", this.sequenceParams);
        return nv3Var;
    }
}
