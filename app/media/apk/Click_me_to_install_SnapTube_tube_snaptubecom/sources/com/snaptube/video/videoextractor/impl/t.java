package com.snaptube.video.videoextractor.impl;

import com.snaptube.video.videoextractor.model.PageContext;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.net.URI;
import java.util.Map;
import o.bf6;
import o.c16;
import o.dx0;
import o.ex0;
import o.fd7;
import o.gy8;
import o.kn8;
import o.ky8;
import o.lz;
import o.re2;
import o.rx8;
import o.ut5;
/* loaded from: classes4.dex */
public class t extends a {
    public static final String[] h = {"\\/v\\/\\d+\\.html.*", ".*/(?:video|photo)/\\d+/?.*", "(?:/t)?/(?:\\w{9}|[\\w-]{19})/?"};
    public fd7 g;

    public t() {
        this("tiktok.com", h);
        l();
    }

    @Override // o.in8
    public VideoInfo b(URI uri, Map map) {
        return this.g.c(new PageContext(uri.toString(), map));
    }

    public final void l() {
        this.g = new fd7();
        boolean k = kn8.j().d().k();
        if (!k) {
            this.g.b(new ky8());
        }
        this.g.b(new ex0());
        this.g.b(new c16());
        this.g.b(new lz());
        this.g.b(new re2());
        this.g.b(new gy8());
        this.g.b(new bf6());
        this.g.b(new dx0());
        this.g.b(new ut5());
        if (!k) {
            this.g.b(new rx8());
        }
    }

    public t(String str, String... strArr) {
        super(str, strArr);
    }
}
