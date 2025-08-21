package o;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.appcompat.view.menu.MenuItemWrapperICS;
/* loaded from: classes.dex */
public abstract class o50 {
    public final Context a;
    public xa7 b;
    public xa7 c;

    public o50(Context context) {
        this.a = context;
    }

    public final MenuItem c(MenuItem menuItem) {
        if (menuItem instanceof ct7) {
            ct7 ct7Var = (ct7) menuItem;
            if (this.b == null) {
                this.b = new xa7();
            }
            MenuItem menuItem2 = (MenuItem) this.b.get(ct7Var);
            if (menuItem2 == null) {
                MenuItemWrapperICS menuItemWrapperICS = new MenuItemWrapperICS(this.a, ct7Var);
                this.b.put(ct7Var, menuItemWrapperICS);
                return menuItemWrapperICS;
            }
            return menuItem2;
        }
        return menuItem;
    }

    public final void e() {
        xa7 xa7Var = this.b;
        if (xa7Var != null) {
            xa7Var.clear();
        }
        xa7 xa7Var2 = this.c;
        if (xa7Var2 != null) {
            xa7Var2.clear();
        }
    }

    public final void f(int i) {
        if (this.b == null) {
            return;
        }
        int i2 = 0;
        while (i2 < this.b.size()) {
            if (((ct7) this.b.j(i2)).getGroupId() == i) {
                this.b.l(i2);
                i2--;
            }
            i2++;
        }
    }

    public final void g(int i) {
        if (this.b == null) {
            return;
        }
        for (int i2 = 0; i2 < this.b.size(); i2++) {
            if (((ct7) this.b.j(i2)).getItemId() == i) {
                this.b.l(i2);
                return;
            }
        }
    }

    public final SubMenu d(SubMenu subMenu) {
        return subMenu;
    }
}
