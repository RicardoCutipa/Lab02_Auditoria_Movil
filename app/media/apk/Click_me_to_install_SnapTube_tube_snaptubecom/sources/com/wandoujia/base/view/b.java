package com.wandoujia.base.view;

import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import com.wandoujia.base.R$layout;
import com.wandoujia.base.view.c;
import o.hm1;
/* loaded from: classes4.dex */
public final class b extends c {

    /* loaded from: classes4.dex */
    public static class a extends c.e {
        public a(Context context) {
            super(context);
        }

        @Override // com.wandoujia.base.view.c.e
        public c a() {
            b bVar = new b(this.a);
            b(bVar);
            return bVar;
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            hm1.a(window);
        }
    }

    @Override // com.wandoujia.base.view.c
    public int r() {
        return R$layout.material_design_dialog_only_message;
    }

    public b(Context context) {
        super(context);
    }
}
