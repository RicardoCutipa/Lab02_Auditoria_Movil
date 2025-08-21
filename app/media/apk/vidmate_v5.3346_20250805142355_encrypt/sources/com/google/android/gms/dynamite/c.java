package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class c implements DynamiteModule.b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.a a(Context context, String str, DynamiteModule.b.InterfaceC0011b interfaceC0011b) {
        DynamiteModule.b.a aVar = new DynamiteModule.b.a();
        int a6 = interfaceC0011b.a(context, str);
        aVar.f440a = a6;
        if (a6 != 0) {
            aVar.f441b = interfaceC0011b.b(context, str, false);
        } else {
            aVar.f441b = interfaceC0011b.b(context, str, true);
        }
        int i6 = aVar.f440a;
        if (i6 == 0 && aVar.f441b == 0) {
            aVar.f442c = 0;
        } else if (i6 >= aVar.f441b) {
            aVar.f442c = -1;
        } else {
            aVar.f442c = 1;
        }
        return aVar;
    }
}
