package com.snaptube.exoplayer.formatselector;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.bb3;
import o.gb7;
import o.tu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "Lo/bb3;", "invoke", "()[Lo/bb3;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes3.dex */
final class MixedFormatSelectorImpl$mFormatSelectors$2 extends Lambda implements tu2 {
    public static final MixedFormatSelectorImpl$mFormatSelectors$2 INSTANCE = new MixedFormatSelectorImpl$mFormatSelectors$2();

    public MixedFormatSelectorImpl$mFormatSelectors$2() {
        super(0);
    }

    @Override // o.tu2
    @NotNull
    public final bb3[] invoke() {
        return new bb3[]{new BitrateFormatSelectorImpl(), new gb7()};
    }
}
