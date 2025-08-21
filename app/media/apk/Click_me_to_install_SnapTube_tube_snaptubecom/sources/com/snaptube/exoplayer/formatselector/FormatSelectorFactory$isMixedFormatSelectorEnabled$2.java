package com.snaptube.exoplayer.formatselector;

import com.wandoujia.base.config.GlobalConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.tu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
final class FormatSelectorFactory$isMixedFormatSelectorEnabled$2 extends Lambda implements tu2 {
    public static final FormatSelectorFactory$isMixedFormatSelectorEnabled$2 INSTANCE = new FormatSelectorFactory$isMixedFormatSelectorEnabled$2();

    public FormatSelectorFactory$isMixedFormatSelectorEnabled$2() {
        super(0);
    }

    @Override // o.tu2
    @NotNull
    public final Boolean invoke() {
        return Boolean.valueOf(GlobalConfig.getAppContext().getSharedPreferences("pref.switches", 0).getBoolean("key.is_mixed_format_selector_enabled", true));
    }
}
