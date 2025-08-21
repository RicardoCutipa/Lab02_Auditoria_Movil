package com.snaptube.premium.action;

import com.phoenix.download.DownloadInfo;
import com.snaptube.media.model.DefaultPlaylist;
import com.snaptube.premium.action.OpenMediaFileAction;
import com.wandoujia.base.config.GlobalConfig;
import o.dr7;
import o.q18;
import o.qe3;
import o.rb7;
import o.u3;
import o.yh;
/* loaded from: classes3.dex */
public class b implements u3 {
    public final String a;

    /* loaded from: classes3.dex */
    public class a extends rb7 {
        public a() {
        }

        @Override // o.rb7
        /* renamed from: d */
        public void c(qe3 qe3Var) {
            if (qe3Var != null) {
                OpenMediaFileAction.b(qe3Var.getId(), DownloadInfo.ContentType.AUDIO.name(), OpenMediaFileAction.From.PLAY_AS_MUSIC).execute();
            }
        }
    }

    public b(String str) {
        this.a = str;
    }

    @Override // o.u3
    public void execute() {
        dr7.s(GlobalConfig.getAppContext(), DefaultPlaylist.ALL_VIDEOS, this.a).x0(q18.b).W(yh.c()).v0(new a());
    }
}
