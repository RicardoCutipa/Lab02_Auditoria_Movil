package com.snaptube.mixed_list.ktx;

import com.wandoujia.em.common.protomodel.CardAnnotation;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.cr3;
import o.vu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "anno", "Lcom/wandoujia/em/common/protomodel/CardAnnotation;", "invoke", "(Lcom/wandoujia/em/common/protomodel/CardAnnotation;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
final class CardKt$rebuildWithNewAnnotation$1 extends Lambda implements vu2 {
    final /* synthetic */ int $annotationId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardKt$rebuildWithNewAnnotation$1(int i) {
        super(1);
        this.$annotationId = i;
    }

    @Override // o.vu2
    @NotNull
    public final Boolean invoke(@NotNull CardAnnotation cardAnnotation) {
        cr3.f(cardAnnotation, "anno");
        Integer num = cardAnnotation.annotationId;
        return Boolean.valueOf(num != null && num.intValue() == this.$annotationId);
    }
}
