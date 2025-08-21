package com.snaptube.premium.vault;

import com.dayuwuxian.safebox.bean.MediaFile;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.cr3;
import o.qe3;
import o.vu2;
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005 \u0002*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00030\u00032*\u0010\u0004\u001a&\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0012\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Lo/qe3;", "kotlin.jvm.PlatformType", "", "it", "Lcom/dayuwuxian/safebox/bean/MediaFile;", "invoke", "(Ljava/util/List;)Ljava/util/List;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes4.dex */
final class VaultModelImpl$loadDownloadMedia$2 extends Lambda implements vu2 {
    final /* synthetic */ boolean $isLock;
    final /* synthetic */ VaultModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VaultModelImpl$loadDownloadMedia$2(VaultModelImpl vaultModelImpl, boolean z) {
        super(1);
        this.this$0 = vaultModelImpl;
        this.$isLock = z;
    }

    @Override // o.vu2
    public final List<MediaFile> invoke(List<qe3> list) {
        List<MediaFile> U;
        VaultModelImpl vaultModelImpl = this.this$0;
        cr3.e(list, "it");
        U = vaultModelImpl.U(list, this.$isLock);
        return U;
    }
}
