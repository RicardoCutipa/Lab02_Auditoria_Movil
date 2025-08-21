package o;

import android.webkit.WebView;
/* loaded from: classes4.dex */
public class d09 {
    public static long a(String str) {
        return lc5.f(str, -1L);
    }

    public static void b(WebView webView) {
        webView.loadUrl("javascript:document.addEventListener('DOMContentLoaded', function() {prompt('dom_build:' + new Date().getTime());});");
        webView.loadUrl("javascript:document.addEventListener('DOMContentLoaded', function() {var imgs = document.getElementsByTagName(\"img\"), fs = +new Date;var fsItems = [], that = this;\n    function getOffsetTop(elem) {        var top = 0;        top = window.pageYOffset ? window.pageYOffset : document.documentElement.scrollTop;        try{            top += elem.getBoundingClientRect().top;            }catch(e){        }finally{            return top;        }    }\n    var loadEvent = function() {        if (this.removeEventListener) {            this.removeEventListener(\"load\", loadEvent, false);        }        fsItems.push({            img : this,            time : +new Date        });    };    for (var i = 0; i < imgs.length; i++) {        (function() {            var img = imgs[i];            if (img.addEventListener) {                !img.complete && img.addEventListener(\"load\", loadEvent, false);            } else if (img.attachEvent) {                img.attachEvent(\"onreadystatechange\", function() {                    if (img.readyState == \"complete\") {                        loadEvent.call(img, loadEvent);                    }                });            }        })();    }    function first_screen_time() {        var sh = document.documentElement.clientHeight;        for (var i = 0; i < fsItems.length; i++) {            var item = fsItems[i], img = item['img'], time = item['time'], top = getOffsetTop(img);            if (top > 0 && top < sh) {                fs = time > fs ? time : fs;            }        }        return fs;    }    window.addEventListener('load', function() {    prompt('first_screen:' + first_screen_time());    });    });");
        webView.loadUrl("javascript:window.addEventListener('load', function() {prompt('all_page_load:' + new Date().getTime());});");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
        if (r2.equals("all_page_load") == false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean c(o.g09 r6, java.lang.String r7) {
        /*
            r0 = 1
            r1 = 2
            boolean r2 = android.text.TextUtils.isEmpty(r7)
            r3 = 0
            if (r2 == 0) goto La
            return r3
        La:
            java.lang.String r2 = ":"
            java.lang.String[] r7 = r7.split(r2)
            int r2 = r7.length
            if (r2 == r1) goto L14
            return r3
        L14:
            r2 = r7[r3]
            r2.hashCode()
            r4 = -1
            int r5 = r2.hashCode()
            switch(r5) {
                case 56984795: goto L37;
                case 589116721: goto L2c;
                case 1258224504: goto L23;
                default: goto L21;
            }
        L21:
            r1 = -1
            goto L41
        L23:
            java.lang.String r5 = "all_page_load"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L41
            goto L21
        L2c:
            java.lang.String r1 = "dom_build"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L35
            goto L21
        L35:
            r1 = 1
            goto L41
        L37:
            java.lang.String r1 = "first_screen"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L40
            goto L21
        L40:
            r1 = 0
        L41:
            switch(r1) {
                case 0: goto L59;
                case 1: goto L4f;
                case 2: goto L45;
                default: goto L44;
            }
        L44:
            return r3
        L45:
            r7 = r7[r0]
            long r1 = a(r7)
            r6.a(r1)
            return r0
        L4f:
            r7 = r7[r0]
            long r1 = a(r7)
            r6.b(r1)
            return r0
        L59:
            r7 = r7[r0]
            long r1 = a(r7)
            r6.c(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.d09.c(o.g09, java.lang.String):boolean");
    }
}
