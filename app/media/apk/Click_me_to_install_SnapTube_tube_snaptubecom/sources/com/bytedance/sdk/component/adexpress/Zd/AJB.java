package com.bytedance.sdk.component.adexpress.Zd;

import android.net.Uri;
import android.text.TextUtils;
/* loaded from: classes.dex */
public class AJB {

    /* loaded from: classes.dex */
    public enum EW {
        HTML("text/html"),
        CSS("text/css"),
        JS("application/x-javascript"),
        IMAGE("image/*");
        
        private String oA;

        EW(String str) {
            this.oA = str;
        }

        public String EW() {
            return this.oA;
        }
    }

    public static EW EW(String str) {
        EW ew = EW.IMAGE;
        if (!TextUtils.isEmpty(str)) {
            try {
                String path = Uri.parse(str).getPath();
                if (path != null) {
                    if (path.endsWith(".css")) {
                        ew = EW.CSS;
                    } else if (path.endsWith(".js")) {
                        ew = EW.JS;
                    } else if (!path.endsWith(".jpg") && !path.endsWith(".gif") && !path.endsWith(".png") && !path.endsWith(".jpeg") && !path.endsWith(".webp") && !path.endsWith(".bmp") && !path.endsWith(".ico") && path.endsWith(".html")) {
                        ew = EW.HTML;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return ew;
    }

    public static boolean NP(String str) {
        Uri parse;
        if (TextUtils.isEmpty(str) || (parse = Uri.parse(str)) == null) {
            return false;
        }
        String path = parse.getPath();
        if (TextUtils.isEmpty(path)) {
            return false;
        }
        return path.endsWith(".gif");
    }
}
