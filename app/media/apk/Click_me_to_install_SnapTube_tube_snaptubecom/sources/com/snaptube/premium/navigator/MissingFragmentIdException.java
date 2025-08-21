package com.snaptube.premium.navigator;

import kotlin.Metadata;
import o.cr3;
import o.dm6;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/snaptube/premium/navigator/MissingFragmentIdException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lo/dm6;", "route", "<init>", "(Lo/dm6;)V", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class MissingFragmentIdException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MissingFragmentIdException(@NotNull dm6 dm6Var) {
        super("missing fragment_id for route: " + dm6Var);
        cr3.f(dm6Var, "route");
    }
}
