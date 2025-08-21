package com.snaptube.premium.action;

import com.phoenix.download.DownloadInfo;
import com.snaptube.premium.action.OpenMediaFileAction;
import o.u3;
/* loaded from: classes3.dex */
public class f implements u3 {
    public final String a;

    public f(String str) {
        this.a = str;
    }

    @Override // o.u3
    public void execute() {
        OpenMediaFileAction.b(this.a, DownloadInfo.ContentType.AUDIO.name(), OpenMediaFileAction.From.PLAY_AS_MUSIC).execute();
    }
}
