package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.R$layout;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.view.menu.g;
/* loaded from: classes.dex */
public class d implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, g.a {
    public MenuBuilder a;
    public AlertDialog b;
    public b c;
    public g.a d;

    public d(MenuBuilder menuBuilder) {
        this.a = menuBuilder;
    }

    public void a() {
        AlertDialog alertDialog = this.b;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.g.a
    public void b(MenuBuilder menuBuilder, boolean z) {
        if (z || menuBuilder == this.a) {
            a();
        }
        g.a aVar = this.d;
        if (aVar != null) {
            aVar.b(menuBuilder, z);
        }
    }

    @Override // androidx.appcompat.view.menu.g.a
    public boolean c(MenuBuilder menuBuilder) {
        g.a aVar = this.d;
        if (aVar != null) {
            return aVar.c(menuBuilder);
        }
        return false;
    }

    public void d(IBinder iBinder) {
        MenuBuilder menuBuilder = this.a;
        AlertDialog.a aVar = new AlertDialog.a(menuBuilder.w());
        b bVar = new b(aVar.getContext(), R$layout.abc_list_menu_item_layout);
        this.c = bVar;
        bVar.e(this);
        this.a.b(this.c);
        aVar.setAdapter(this.c.a(), this);
        View A = menuBuilder.A();
        if (A != null) {
            aVar.setCustomTitle(A);
        } else {
            aVar.setIcon(menuBuilder.y()).setTitle(menuBuilder.z());
        }
        aVar.setOnKeyListener(this);
        AlertDialog create = aVar.create();
        this.b = create;
        create.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.b.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.b.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.a.N((e) this.c.a().getItem(i), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.c.b(this.a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.a.e(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.a.performShortcut(i, keyEvent, 0);
    }
}
