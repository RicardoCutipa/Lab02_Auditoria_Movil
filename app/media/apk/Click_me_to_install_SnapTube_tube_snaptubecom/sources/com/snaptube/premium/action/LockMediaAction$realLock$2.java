package com.snaptube.premium.action;

import com.dayuwuxian.safebox.bean.MediaFile;
import com.snaptube.premium.vault.LockManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.cr3;
import o.dd8;
import o.dl8;
import o.lq6;
import o.vu0;
import o.vu2;
import o.w3;
import o.xp0;
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/dayuwuxian/safebox/bean/MediaFile;", "kotlin.jvm.PlatformType", "it", "Lo/dd8;", "invoke", "(Lcom/dayuwuxian/safebox/bean/MediaFile;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class LockMediaAction$realLock$2 extends Lambda implements vu2 {
    final /* synthetic */ LockMediaAction this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LockMediaAction$realLock$2(LockMediaAction lockMediaAction) {
        super(1);
        this.this$0 = lockMediaAction;
    }

    public static final void c(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void d(LockMediaAction lockMediaAction, Throwable th) {
        MediaFile mediaFile;
        cr3.f(lockMediaAction, "this$0");
        String q = lockMediaAction.q();
        mediaFile = lockMediaAction.f;
        lq6.g("lock_failed", q, "single", vu0.f(mediaFile));
        lockMediaAction.e(th);
        lockMediaAction.v();
        dl8.e(th, lockMediaAction.p(), lockMediaAction.q(), null, 8, null);
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((MediaFile) obj);
        return dd8.a;
    }

    public final void invoke(MediaFile mediaFile) {
        MediaFile mediaFile2;
        if (mediaFile != null) {
            final LockMediaAction lockMediaAction = this.this$0;
            lockMediaAction.f = mediaFile;
            String q = lockMediaAction.q();
            mediaFile2 = lockMediaAction.f;
            lq6.g("lock_start", q, "single", vu0.f(mediaFile2));
            rx.c P = LockManager.a.P(lockMediaAction.p(), lockMediaAction.q());
            final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.action.LockMediaAction$realLock$2$1$1
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return dd8.a;
                }

                public final void invoke(String str) {
                    MediaFile mediaFile3;
                    a.h(LockMediaAction.this, null, 1, null);
                    LockManager.a.R(true, vu0.f(LockMediaAction.this.p()));
                    xp0.n0(xp0.u() + 1);
                    String q2 = LockMediaAction.this.q();
                    mediaFile3 = LockMediaAction.this.f;
                    lq6.g("lock_succeed", q2, "single", vu0.f(mediaFile3));
                }
            };
            P.s0(new w3() { // from class: com.snaptube.premium.action.c
                @Override // o.w3
                public final void call(Object obj) {
                    LockMediaAction$realLock$2.c(vu2.this, obj);
                }
            }, new w3() { // from class: com.snaptube.premium.action.d
                @Override // o.w3
                public final void call(Object obj) {
                    LockMediaAction$realLock$2.d(LockMediaAction.this, (Throwable) obj);
                }
            });
        }
    }
}
