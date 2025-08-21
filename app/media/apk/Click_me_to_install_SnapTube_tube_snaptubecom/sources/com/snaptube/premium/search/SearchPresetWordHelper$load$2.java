package com.snaptube.premium.search;

import com.dayuwuxian.em.api.proto.PresetWord;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.dd8;
import o.vu2;
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Lcom/dayuwuxian/em/api/proto/PresetWord;", "kotlin.jvm.PlatformType", "it", "Lo/dd8;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes4.dex */
final class SearchPresetWordHelper$load$2 extends Lambda implements vu2 {
    public static final SearchPresetWordHelper$load$2 INSTANCE = new SearchPresetWordHelper$load$2();

    public SearchPresetWordHelper$load$2() {
        super(1);
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((List) obj);
        return dd8.a;
    }

    public final void invoke(List<PresetWord> list) {
        if (list.isEmpty()) {
            SearchPresetWordHelper.a.g();
        } else {
            SearchPresetWordHelper.a.h(list.get(0).text, list.get(0).action);
        }
    }
}
