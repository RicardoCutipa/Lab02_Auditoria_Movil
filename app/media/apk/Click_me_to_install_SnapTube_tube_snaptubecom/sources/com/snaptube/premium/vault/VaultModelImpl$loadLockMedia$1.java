package com.snaptube.premium.vault;

import com.snaptube.media.model.IPlaylist;
import com.snaptube.premium.app.PhoenixApplication;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.cr3;
import o.gw5;
import o.lc3;
import o.lq6;
import o.qe3;
import o.vu2;
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\u0010\b\u001a&\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004 \u0001*\u0012\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00050\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/snaptube/media/model/IPlaylist;", "kotlin.jvm.PlatformType", "it", "", "Lo/qe3;", "", "invoke", "(Lcom/snaptube/media/model/IPlaylist;)Ljava/util/List;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes4.dex */
final class VaultModelImpl$loadLockMedia$1 extends Lambda implements vu2 {
    final /* synthetic */ int $type;
    final /* synthetic */ VaultModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VaultModelImpl$loadLockMedia$1(VaultModelImpl vaultModelImpl, int i) {
        super(1);
        this.this$0 = vaultModelImpl;
        this.$type = i;
    }

    @Override // o.vu2
    public final List<qe3> invoke(IPlaylist iPlaylist) {
        int W;
        List f;
        int size = (iPlaylist == null || (f = iPlaylist.f()) == null) ? 0 : f.size();
        lc3 Y = this.this$0.Y();
        W = this.this$0.W(this.$type);
        if (size != Y.s(W).size()) {
            PhoenixApplication.D().o().Z();
            LockManager.a.X(true, new HashSet(), true);
            lq6.c("dirty_vault_data");
            return null;
        }
        List c = gw5.c(iPlaylist);
        cr3.e(c, "sort(it)");
        return gw5.b(this.this$0.X(), c);
    }
}
