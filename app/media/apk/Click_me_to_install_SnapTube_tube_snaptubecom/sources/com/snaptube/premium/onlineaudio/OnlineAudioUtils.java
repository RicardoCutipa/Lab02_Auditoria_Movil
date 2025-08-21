package com.snaptube.premium.onlineaudio;

import com.snaptube.player.OnlineMediaQueueManager;
import com.wandoujia.em.common.protomodel.Card;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import o.cr3;
import o.ri0;
import o.ru0;
import o.sh5;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes4.dex */
public final class OnlineAudioUtils {
    public static final OnlineAudioUtils a = new OnlineAudioUtils();

    public static final void a(List list, boolean z, long j, String str) {
        cr3.f(list, "mediaList");
        if (ru0.c(list)) {
            return;
        }
        OnlineMediaQueueManager.k(OnlineMediaQueueManager.a, list, z, j, str, null, 16, null);
    }

    public static final void b(List list, boolean z, String str) {
        cr3.f(list, "cards");
        if (ru0.c(list)) {
            return;
        }
        OnlineMediaQueueManager.a.j(d(list, null, 2, null), z, -1L, null, str);
    }

    public static final List c(List list, final Integer num) {
        cr3.f(list, "cards");
        return SequencesKt___SequencesKt.F(SequencesKt___SequencesKt.y(SequencesKt___SequencesKt.m(CollectionsKt___CollectionsKt.N(list), new vu2() { // from class: com.snaptube.premium.onlineaudio.OnlineAudioUtils$filterMediaList$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            @NotNull
            public final Boolean invoke(@NotNull Card card) {
                boolean z;
                cr3.f(card, "it");
                Integer num2 = num;
                if (num2 != null) {
                    z = cr3.a(card.cardId, num2);
                } else {
                    Integer num3 = card.cardId;
                    z = num3 == null || num3.intValue() != 1175;
                }
                return Boolean.valueOf(z);
            }
        }), new vu2() { // from class: com.snaptube.premium.onlineaudio.OnlineAudioUtils$filterMediaList$2
            @Override // o.vu2
            @Nullable
            public final sh5 invoke(@NotNull Card card) {
                cr3.f(card, "it");
                return OnlineAudioUtils.e(card);
            }
        }));
    }

    public static /* synthetic */ List d(List list, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return c(list, num);
    }

    public static final sh5 e(Card card) {
        cr3.f(card, "card");
        String E = ri0.E(card);
        String B = ri0.B(card);
        String n = ri0.n(card);
        String o2 = ri0.o(card);
        if (f(E, n, B)) {
            cr3.e(E, "mediaUrl");
            cr3.c(B);
            cr3.c(n);
            return new sh5(E, B, n, o2, 0L, null, 0L, 0L, null, null, 0L, false, 4080, null);
        }
        return null;
    }

    public static final boolean f(String str, String str2, String str3) {
        return (str == null || str2 == null || str3 == null) ? false : true;
    }
}
