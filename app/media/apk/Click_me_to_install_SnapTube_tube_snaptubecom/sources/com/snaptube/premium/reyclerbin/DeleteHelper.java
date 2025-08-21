package com.snaptube.premium.reyclerbin;

import com.snaptube.premium.files.pojo.DownloadData;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.premium.model.VideoMyThingsCardModel;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import o.av0;
import o.cr3;
import o.e74;
import o.vu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class DeleteHelper {
    public static final DeleteHelper a = new DeleteHelper();
    public static HashSet b = new HashSet();
    public static HashSet c = new HashSet();
    public static List d = new ArrayList();

    public final void a(List list) {
        cr3.f(list, "downloadDataList");
        if (b.isEmpty()) {
            return;
        }
        av0.E(list, new vu2() { // from class: com.snaptube.premium.reyclerbin.DeleteHelper$filterDownloadedDeleteCacheFile$1
            @Override // o.vu2
            @NotNull
            public final Boolean invoke(@NotNull DownloadData downloadData) {
                LocalVideoAlbumInfo n;
                String filePath;
                cr3.f(downloadData, "it");
                Object d2 = downloadData.d();
                cr3.d(d2, "null cannot be cast to non-null type com.snaptube.premium.model.VideoMyThingsCardModel");
                e74 q = ((VideoMyThingsCardModel) d2).q();
                return Boolean.valueOf((q == null || (n = q.n()) == null || (filePath = n.getFilePath()) == null) ? false : DeleteHelper.a.c().contains(filePath));
            }
        });
    }

    public final HashSet b() {
        return c;
    }

    public final HashSet c() {
        return b;
    }

    public final List d() {
        return d;
    }
}
