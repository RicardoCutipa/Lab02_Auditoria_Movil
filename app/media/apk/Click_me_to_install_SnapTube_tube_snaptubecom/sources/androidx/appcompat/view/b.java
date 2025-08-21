package androidx.appcompat.view;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.a;
import androidx.appcompat.view.menu.MenuItemWrapperICS;
import java.util.ArrayList;
import o.at7;
import o.ct7;
import o.xa7;
import o.yq4;
/* loaded from: classes.dex */
public class b extends ActionMode {
    public final Context a;
    public final androidx.appcompat.view.a b;

    /* loaded from: classes.dex */
    public static class a implements a.InterfaceC0002a {
        public final ActionMode.Callback a;
        public final Context b;
        public final ArrayList c = new ArrayList();
        public final xa7 d = new xa7();

        public a(Context context, ActionMode.Callback callback) {
            this.b = context;
            this.a = callback;
        }

        public ActionMode a(androidx.appcompat.view.a aVar) {
            int size = this.c.size();
            for (int i = 0; i < size; i++) {
                b bVar = (b) this.c.get(i);
                if (bVar != null && bVar.b == aVar) {
                    return bVar;
                }
            }
            b bVar2 = new b(this.b, aVar);
            this.c.add(bVar2);
            return bVar2;
        }

        public final Menu b(Menu menu) {
            Menu menu2 = (Menu) this.d.get(menu);
            if (menu2 == null) {
                yq4 yq4Var = new yq4(this.b, (at7) menu);
                this.d.put(menu, yq4Var);
                return yq4Var;
            }
            return menu2;
        }

        @Override // androidx.appcompat.view.a.InterfaceC0002a
        public boolean onActionItemClicked(androidx.appcompat.view.a aVar, MenuItem menuItem) {
            return this.a.onActionItemClicked(a(aVar), new MenuItemWrapperICS(this.b, (ct7) menuItem));
        }

        @Override // androidx.appcompat.view.a.InterfaceC0002a
        public boolean onCreateActionMode(androidx.appcompat.view.a aVar, Menu menu) {
            return this.a.onCreateActionMode(a(aVar), b(menu));
        }

        @Override // androidx.appcompat.view.a.InterfaceC0002a
        public void onDestroyActionMode(androidx.appcompat.view.a aVar) {
            this.a.onDestroyActionMode(a(aVar));
        }

        @Override // androidx.appcompat.view.a.InterfaceC0002a
        public boolean onPrepareActionMode(androidx.appcompat.view.a aVar, Menu menu) {
            return this.a.onPrepareActionMode(a(aVar), b(menu));
        }
    }

    public b(Context context, androidx.appcompat.view.a aVar) {
        this.a = context;
        this.b = aVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.b.finish();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.b.getCustomView();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new yq4(this.a, (at7) this.b.getMenu());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.b.getMenuInflater();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.b.getSubtitle();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.b.getTag();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.b.getTitle();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.b.getTitleOptionalHint();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.b.invalidate();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.b.isTitleOptional();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.b.setCustomView(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.b.setSubtitle(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.b.setTag(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.b.setTitle(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.b.setTitleOptionalHint(z);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.b.setSubtitle(i);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.b.setTitle(i);
    }
}
