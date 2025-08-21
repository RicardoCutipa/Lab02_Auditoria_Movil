package com.snaptube.premium.reyclerbin;

import com.phoenix.download.card.model.TaskCardModel;
import com.snaptube.premium.files.pojo.DownloadData;
import com.snaptube.taskManager.datasets.TaskInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.ay7;
import o.cr3;
import o.vu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/snaptube/premium/files/pojo/DownloadData;", "invoke", "(Lcom/snaptube/premium/files/pojo/DownloadData;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
final class DeleteHelper$filterDownloadingDeleteCacheFile$1 extends Lambda implements vu2 {
    public static final DeleteHelper$filterDownloadingDeleteCacheFile$1 INSTANCE = new DeleteHelper$filterDownloadingDeleteCacheFile$1();

    public DeleteHelper$filterDownloadingDeleteCacheFile$1() {
        super(1);
    }

    @Override // o.vu2
    @NotNull
    public final Boolean invoke(@NotNull DownloadData downloadData) {
        cr3.f(downloadData, "it");
        Object d = downloadData.d();
        cr3.d(d, "null cannot be cast to non-null type com.phoenix.download.card.model.TaskCardModel");
        ay7 p = ((TaskCardModel) d).p();
        TaskInfo b = p != null ? p.b() : null;
        if (b == null) {
            return Boolean.FALSE;
        }
        DeleteHelper deleteHelper = DeleteHelper.a;
        return Boolean.valueOf(deleteHelper.c().contains(b.i()) || deleteHelper.b().contains(Long.valueOf(b.a)));
    }
}
