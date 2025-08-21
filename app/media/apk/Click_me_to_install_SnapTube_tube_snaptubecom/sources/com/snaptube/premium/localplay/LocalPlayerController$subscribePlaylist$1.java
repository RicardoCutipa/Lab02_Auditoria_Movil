package com.snaptube.premium.localplay;

import androidx.core.app.NotificationCompat;
import com.snaptube.media.model.IPlaylist;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Lambda;
import o.cr3;
import o.jv2;
import o.qu2;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import rx.c;
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\b\u001a\u009a\u0001\u0012F\b\u0001\u0012B\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00000\u0000 \u0005* \u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00000\u0000\u0018\u00010\u00030\u0003 \u0005*L\u0012F\b\u0001\u0012B\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00000\u0000 \u0005* \u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00000\u0000\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/wandoujia/base/utils/RxBus$d;", NotificationCompat.CATEGORY_EVENT, "Lrx/c;", "Lkotlin/Pair;", "Lcom/snaptube/media/model/IPlaylist;", "kotlin.jvm.PlatformType", "invoke", "(Lcom/wandoujia/base/utils/RxBus$d;)Lrx/c;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class LocalPlayerController$subscribePlaylist$1 extends Lambda implements vu2 {
    final /* synthetic */ LocalPlayerController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalPlayerController$subscribePlaylist$1(LocalPlayerController localPlayerController) {
        super(1);
        this.this$0 = localPlayerController;
    }

    public static final Pair b(jv2 jv2Var, Object obj, Object obj2) {
        cr3.f(jv2Var, "$tmp0");
        return (Pair) jv2Var.invoke(obj, obj2);
    }

    @Override // o.vu2
    public final c<? extends Pair<IPlaylist, RxBus.d>> invoke(@NotNull RxBus.d dVar) {
        IPlaylist iPlaylist;
        c a1;
        cr3.f(dVar, NotificationCompat.CATEGORY_EVENT);
        Object obj = dVar.d;
        cr3.d(obj, "null cannot be cast to non-null type kotlin.Long");
        long longValue = ((Long) obj).longValue();
        iPlaylist = this.this$0.g;
        ProductionEnv.d("LocalPlayerController", "receive playlist update event, playlist id : " + longValue);
        if (iPlaylist != null) {
            if (longValue == Long.MAX_VALUE || iPlaylist.getId() == longValue) {
                a1 = this.this$0.a1(iPlaylist.getId());
                c O = c.O(dVar);
                final AnonymousClass1 anonymousClass1 = new jv2() { // from class: com.snaptube.premium.localplay.LocalPlayerController$subscribePlaylist$1.1
                    @Override // o.jv2
                    public final Pair<IPlaylist, RxBus.d> invoke(IPlaylist iPlaylist2, RxBus.d dVar2) {
                        return new Pair<>(iPlaylist2, dVar2);
                    }
                };
                return c.S0(a1, O, new qu2() { // from class: com.snaptube.premium.localplay.a
                    @Override // o.qu2
                    public final Object a(Object obj2, Object obj3) {
                        Pair b;
                        b = LocalPlayerController$subscribePlaylist$1.b(jv2.this, obj2, obj3);
                        return b;
                    }
                });
            }
            return null;
        }
        return null;
    }
}
