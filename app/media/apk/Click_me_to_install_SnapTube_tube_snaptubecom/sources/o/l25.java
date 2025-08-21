package o;

import android.content.Context;
import android.view.SubMenu;
import androidx.appcompat.view.menu.MenuBuilder;
/* loaded from: classes2.dex */
public class l25 extends MenuBuilder {
    public l25(Context context) {
        super(context);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder, android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) a(i, i2, i3, charSequence);
        n25 n25Var = new n25(w(), this, eVar);
        eVar.x(n25Var);
        return n25Var;
    }
}
