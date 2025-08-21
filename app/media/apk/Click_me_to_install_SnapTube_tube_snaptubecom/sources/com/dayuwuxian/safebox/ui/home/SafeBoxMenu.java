package com.dayuwuxian.safebox.ui.home;

import com.wandoujia.base.R$id;
import com.wandoujia.base.R$string;
import kotlin.Metadata;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B#\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/dayuwuxian/safebox/ui/home/SafeBoxMenu;", "", "id", "", "index", "label", "(Ljava/lang/String;IIII)V", "getId", "()I", "getIndex", "getLabel", "SETTING", "MULTI_SELECT", "SEARCH", "FEEDBACK", "safebox_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes2.dex */
public enum SafeBoxMenu {
    SETTING(R$id.action_menu_setting, 0, R$string.setting_label),
    MULTI_SELECT(R$id.action_menu_multi_select, 1, R$string.multi_select),
    SEARCH(R$id.action_menu_search, 2, R$string.search),
    FEEDBACK(R$id.action_menu_feedback, 3, R$string.feedback);
    
    private final int id;
    private final int index;
    private final int label;

    SafeBoxMenu(int i, int i2, int i3) {
        this.id = i;
        this.index = i2;
        this.label = i3;
    }

    public final int getId() {
        return this.id;
    }

    public final int getIndex() {
        return this.index;
    }

    public final int getLabel() {
        return this.label;
    }
}
