package com.bykv.vk.openvk.preload.geckox.a.a;

import java.io.File;
import java.util.List;
/* loaded from: classes.dex */
final class e extends b {
    @Override // com.bykv.vk.openvk.preload.geckox.a.a.b
    public final void a(a aVar, File file, List<String> list) {
        super.a(aVar, file, list);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.a.a.b
    public final void a() {
        for (String str : this.e) {
            List<File> b = com.bykv.vk.openvk.preload.geckox.utils.b.b(new File(this.d, str));
            if (b != null && b.size() > this.c.a) {
                for (File file : b.subList(0, b.size() - this.c.a)) {
                    com.bykv.vk.openvk.preload.geckox.a.c.b(file.getAbsolutePath());
                }
            }
        }
    }
}
