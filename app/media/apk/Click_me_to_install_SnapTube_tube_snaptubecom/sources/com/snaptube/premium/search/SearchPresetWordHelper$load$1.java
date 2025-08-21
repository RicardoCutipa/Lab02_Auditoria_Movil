package com.snaptube.premium.search;

import com.dayuwuxian.em.api.proto.PresetWord;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.l66;
import o.vu2;
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001aB\u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0005 \u0001*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u0004 \u0001* \u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0005 \u0001*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lrx/c;", "", "Lcom/dayuwuxian/em/api/proto/PresetWord;", "invoke", "(Ljava/lang/Integer;)Lrx/c;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes4.dex */
final class SearchPresetWordHelper$load$1 extends Lambda implements vu2 {
    public static final SearchPresetWordHelper$load$1 INSTANCE = new SearchPresetWordHelper$load$1();

    public SearchPresetWordHelper$load$1() {
        super(1);
    }

    @Override // o.vu2
    public final rx.c<? extends List<PresetWord>> invoke(Integer num) {
        l66 d;
        d = SearchPresetWordHelper.a.d();
        return d.b();
    }
}
