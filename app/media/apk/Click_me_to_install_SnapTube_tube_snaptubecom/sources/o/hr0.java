package o;

import com.mbridge.msdk.MBridgeConstans;
/* loaded from: classes5.dex */
public final class hr0 {
    public static final hr0 a = new hr0();

    public static final void a() {
        rh6 rh6Var = new rh6();
        rh6Var.f("Trigger");
        rh6Var.e("special_model");
        rh6Var.d(jb1.i());
    }

    public static final void b(String str) {
        cr3.f(str, "statusesFolderPath");
        rh6 rh6Var = new rh6();
        rh6Var.f("Clean");
        rh6Var.e("statuses_folder_path");
        rh6Var.g(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, str);
        rh6Var.d(jb1.i());
    }

    public static final void c(String str) {
        cr3.f(str, "vaultFolderPath");
        rh6 rh6Var = new rh6();
        rh6Var.f("Clean");
        rh6Var.e("vault_folder_path");
        rh6Var.g(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, str);
        rh6Var.d(jb1.i());
    }
}
