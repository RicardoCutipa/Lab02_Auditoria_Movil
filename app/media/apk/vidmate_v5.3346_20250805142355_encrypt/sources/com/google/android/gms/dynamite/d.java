package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class d implements DynamiteModule.b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.a a(Context context, String str, DynamiteModule.b.InterfaceC0011b interfaceC0011b) {
        DynamiteModule.b.a aVar = new DynamiteModule.b.a();
        aVar.f440a = interfaceC0011b.a(context, str);
        int b6 = interfaceC0011b.b(context, str, true);
        aVar.f441b = b6;
        int i6 = aVar.f440a;
        if (i6 == 0 && b6 == 0) {
            aVar.f442c = 0;
        } else if (b6 >= i6) {
            aVar.f442c = 1;
        } else {
            aVar.f442c = -1;
        }
        return aVar;
    }
}
