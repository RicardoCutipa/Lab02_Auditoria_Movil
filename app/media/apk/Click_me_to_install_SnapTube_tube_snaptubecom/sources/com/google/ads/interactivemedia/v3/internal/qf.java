package com.google.ads.interactivemedia.v3.internal;

import com.google.ads.interactivemedia.v3.internal.js;
/* loaded from: classes2.dex */
final class qf extends mq {
    public qf(sf sfVar) {
        super(sfVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mq, com.google.ads.interactivemedia.v3.internal.gc
    public final void a(bs bsVar) {
        js jsVar = bsVar.f;
        if (jsVar != null) {
            int a = jsVar.a();
            int i = 0;
            while (true) {
                if (i < a) {
                    js.a a2 = jsVar.a(i);
                    if ((a2 instanceof ku) && "com.apple.streaming.transportStreamTimestamp".equals(((ku) a2).a)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i != -1) {
                if (a != 1) {
                    js.a[] aVarArr = new js.a[a - 1];
                    for (int i2 = 0; i2 < a; i2++) {
                        if (i2 != i) {
                            aVarArr[i2 < i ? i2 : i2 - 1] = jsVar.a(i2);
                        }
                    }
                    jsVar = new js(aVarArr);
                }
            }
            super.a(bsVar.a(jsVar));
        }
        jsVar = null;
        super.a(bsVar.a(jsVar));
    }
}
