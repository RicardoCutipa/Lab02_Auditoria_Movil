package com.snaptube.premium.vault;

import com.dayuwuxian.safebox.bean.MediaFile;
import com.snaptube.media.MediaFileScanner;
import com.snaptube.media.model.IMediaFile;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.cr3;
import o.lc3;
import o.pu2;
import o.uu0;
import o.vu2;
import rx.c;
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a*\u0012\u000e\b\u0001\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004 \u0001*\u0014\u0012\u000e\b\u0001\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/snaptube/media/model/IMediaFile;", "kotlin.jvm.PlatformType", "it", "Lrx/c;", "Lcom/dayuwuxian/safebox/bean/MediaFile;", "invoke", "(Lcom/snaptube/media/model/IMediaFile;)Lrx/c;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class LockManager$lockMediaInternal$1 extends Lambda implements vu2 {
    final /* synthetic */ String $path;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LockManager$lockMediaInternal$1(String str) {
        super(1);
        this.$path = str;
    }

    public static final MediaFile b(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (MediaFile) vu2Var.invoke(obj);
    }

    @Override // o.vu2
    public final c<? extends MediaFile> invoke(IMediaFile iMediaFile) {
        lc3 lc3Var;
        MediaFile f0;
        if (iMediaFile != null) {
            f0 = LockManager.a.f0(iMediaFile);
            return c.O(f0);
        }
        final IMediaFile r = MediaFileScanner.r(this.$path);
        lc3Var = LockManager.f;
        c o2 = lc3Var.o(uu0.d(r));
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.vault.LockManager$lockMediaInternal$1.1
            {
                super(1);
            }

            @Override // o.vu2
            public final MediaFile invoke(Integer num) {
                MediaFile f02;
                LockManager lockManager = LockManager.a;
                IMediaFile iMediaFile2 = IMediaFile.this;
                cr3.e(iMediaFile2, "element");
                f02 = lockManager.f0(iMediaFile2);
                return f02;
            }
        };
        return o2.S(new pu2() { // from class: com.snaptube.premium.vault.a
            @Override // o.pu2
            public final Object call(Object obj) {
                MediaFile b;
                b = LockManager$lockMediaInternal$1.b(vu2.this, obj);
                return b;
            }
        });
    }
}
