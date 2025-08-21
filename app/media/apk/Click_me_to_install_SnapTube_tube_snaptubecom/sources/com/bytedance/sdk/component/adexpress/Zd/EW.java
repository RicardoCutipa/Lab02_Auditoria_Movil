package com.bytedance.sdk.component.adexpress.Zd;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import com.bytedance.sdk.component.utils.ypP;
/* loaded from: classes.dex */
public class EW {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.renderscript.BaseObj] */
    /* JADX WARN: Type inference failed for: r6v5, types: [android.renderscript.BaseObj, android.renderscript.ScriptIntrinsicBlur] */
    public static Bitmap EW(Context context, Bitmap bitmap, int i) {
        RenderScript renderScript;
        Allocation allocation;
        ?? r6;
        Allocation allocation2;
        com.bytedance.sdk.component.adexpress.EW.EW.lc lc;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (com.bytedance.sdk.component.adexpress.Zd.NP() && i2 < 26) {
                try {
                    com.bytedance.sdk.component.adexpress.EW.EW.lc lc2 = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc();
                    if (lc2 != null) {
                        lc2.PS();
                    }
                } catch (Throwable th) {
                    ypP.EW("BlurUtils", "blur destroy" + th.getMessage());
                }
                return null;
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, Math.round(bitmap.getWidth() * 0.2f), Math.round(bitmap.getHeight() * 0.2f), false);
            Bitmap createBitmap = Bitmap.createBitmap(createScaledBitmap);
            renderScript = RenderScript.create(context);
            if (renderScript == null) {
                try {
                    com.bytedance.sdk.component.adexpress.EW.EW.lc lc3 = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc();
                    if (lc3 != null && lc3.PS() && renderScript != null) {
                        if (i2 >= 23) {
                            RenderScript.releaseAllContexts();
                        } else {
                            renderScript.destroy();
                        }
                    }
                } catch (Throwable th2) {
                    ypP.EW("BlurUtils", "blur destroy" + th2.getMessage());
                }
                return null;
            }
            try {
                r6 = ScriptIntrinsicBlur.create(renderScript, Element.U8_4(renderScript));
                try {
                    allocation = Allocation.createFromBitmap(renderScript, createScaledBitmap);
                    try {
                        allocation2 = Allocation.createFromBitmap(renderScript, createBitmap);
                        try {
                            r6.setRadius(i);
                            r6.setInput(allocation);
                            r6.forEach(allocation2);
                            allocation2.copyTo(createBitmap);
                            try {
                                com.bytedance.sdk.component.adexpress.EW.EW.lc lc4 = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc();
                                if (lc4 != null && lc4.PS()) {
                                    if (i2 >= 23) {
                                        RenderScript.releaseAllContexts();
                                    } else {
                                        renderScript.destroy();
                                    }
                                    if (allocation != null) {
                                        allocation.destroy();
                                    }
                                    allocation2.destroy();
                                    r6.destroy();
                                }
                            } catch (Throwable th3) {
                                ypP.EW("BlurUtils", "blur destroy" + th3.getMessage());
                            }
                            return createBitmap;
                        } catch (Throwable th4) {
                            th = th4;
                            try {
                                ypP.EW("BlurUtils", "blue has occur exception" + th.getMessage());
                                try {
                                    lc = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc();
                                    return lc == null ? null : null;
                                } catch (Throwable th5) {
                                    ypP.EW("BlurUtils", "blur destroy" + th5.getMessage());
                                    return null;
                                }
                            } catch (Throwable th6) {
                                try {
                                    com.bytedance.sdk.component.adexpress.EW.EW.lc lc5 = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc();
                                    if (lc5 != null && lc5.PS()) {
                                        if (renderScript != null) {
                                            if (Build.VERSION.SDK_INT >= 23) {
                                                RenderScript.releaseAllContexts();
                                            } else {
                                                renderScript.destroy();
                                            }
                                        }
                                        if (allocation != null) {
                                            allocation.destroy();
                                        }
                                        if (allocation2 != null) {
                                            allocation2.destroy();
                                        }
                                        if (r6 != 0) {
                                            r6.destroy();
                                        }
                                    }
                                } catch (Throwable th7) {
                                    ypP.EW("BlurUtils", "blur destroy" + th7.getMessage());
                                }
                                throw th6;
                            }
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        allocation2 = null;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    allocation = null;
                    allocation2 = null;
                }
            } catch (Throwable th10) {
                th = th10;
                allocation = null;
                r6 = allocation;
                allocation2 = r6;
                ypP.EW("BlurUtils", "blue has occur exception" + th.getMessage());
                lc = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc();
                if (lc == null && lc.PS()) {
                    if (renderScript != null) {
                        if (Build.VERSION.SDK_INT >= 23) {
                            RenderScript.releaseAllContexts();
                        } else {
                            renderScript.destroy();
                        }
                    }
                    if (allocation != null) {
                        allocation.destroy();
                    }
                    if (allocation2 != null) {
                        allocation2.destroy();
                    }
                    if (r6 == 0) {
                        return null;
                    }
                    r6.destroy();
                    return null;
                }
            }
        } catch (Throwable th11) {
            th = th11;
            renderScript = null;
            allocation = null;
        }
    }
}
