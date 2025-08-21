package net.pubnative.mediation.utils;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.cr3;
import o.vu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a6\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"T", "", "Lkotlin/Function1;", "Lo/dd8;", "Lkotlin/ExtensionFunctionType;", "block", "updateLast", "(Ljava/util/List;Lo/vu2;)V", "mediation_release"}, k = 2, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class AdQualityTrackingKt {
    public static final <T> void updateLast(@NotNull List<T> list, @NotNull vu2 vu2Var) {
        cr3.f(list, "<this>");
        cr3.f(vu2Var, "block");
        Object l0 = CollectionsKt___CollectionsKt.l0(list);
        if (l0 != null) {
            vu2Var.invoke(l0);
        }
    }
}
