package com.snaptube.dataadapter.youtube;

import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.dataadapter.utils.TextUtils;
import o.nv3;
/* loaded from: classes3.dex */
public class ReelItemWatchRequest extends AbsWebClientRequest {
    private final String id;
    private final String params;
    private final boolean seed;

    public ReelItemWatchRequest(ClientSettings clientSettings, String str, String str2, boolean z) {
        super(clientSettings);
        this.id = str;
        this.params = str2;
        this.seed = z;
    }

    @Override // com.snaptube.dataadapter.youtube.AbsWebClientRequest
    public String apiPath() {
        return "/youtubei/v1/reel/reel_item_watch";
    }

    @Override // com.snaptube.dataadapter.youtube.AbsWebClientRequest
    public nv3 extraParams() {
        nv3 nv3Var = new nv3();
        if (!TextUtils.isEmpty(this.params)) {
            nv3Var.t(SnapAdConstants.KEY_PARAMS, this.params);
        }
        nv3 nv3Var2 = new nv3();
        nv3Var2.t(IntentUtil.KEY_SNAPTUBE_VIDEO_ID, this.id);
        nv3Var.p("playerRequest", nv3Var2);
        nv3Var.q("disablePlayerResponse", Boolean.TRUE);
        if (this.seed) {
            nv3Var.t("inputType", "REEL_WATCH_INPUT_TYPE_SEEDLESS");
        }
        return nv3Var;
    }
}
