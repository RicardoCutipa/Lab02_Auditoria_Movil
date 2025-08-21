package c3;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import y2.h;
/* compiled from: HostPkgInterceptor.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: d  reason: collision with root package name */
    public static C0010a f393d = new C0010a();
    public static b e = new b();

    /* renamed from: a  reason: collision with root package name */
    public Random f394a = new Random();

    /* renamed from: b  reason: collision with root package name */
    public String f395b = "";

    /* renamed from: c  reason: collision with root package name */
    public String f396c = "";

    /* compiled from: HostPkgInterceptor.java */
    /* renamed from: c3.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0010a extends ArrayList<String> {
        public C0010a() {
            c.b.d(this, "com.android.chrome", "com.sec.android.app.sbrowser", "com.UCMobile.intl", "com.opera.mini.native");
            c.b.d(this, "com.app.downloadmanager", "org.mozilla.firefox", "com.yandex.browser", "com.uc.browser.en");
            c.b.d(this, "com.opera.browser", "com.ksmobile.cb", "mobi.mgeek.TunnyBrowser", "com.cloudmosa.puffinFree");
            c.b.d(this, "com.explore.web.browser", "browser4g.fast.internetwebexplorer", "com.ucturbo", "com.ume.browser.international");
            c.b.d(this, "com.opera.browser.beta", "com.mx.browser", "com.microsoft.emmx", "fast.explorer.web.browser");
            c.b.d(this, "com.opera.mini.native.beta", "com.hsv.freeadblockerbrowser", "org.torproject.android", "com.mcent.browser");
            c.b.d(this, "com.hawk.android.browser", "com.brave.browser", "com.mi.globalbrowser.mini", "org.easyweb.browser");
            c.b.d(this, "hero.browser4g.internet", "com.ecosia.android", "webexplorer.amazing.speed", "mark.via.gp");
            c.b.d(this, "com.opera.touch", "com.jio.web", "com.microsoft.bing", "org.mozilla.focus");
            c.b.d(this, "com.micromaxinfo.browser", "com.coccoc.trinhduyet", "com.wSpeedBrowser4G", "explore.web.browser");
            c.b.d(this, "reactivephone.msearch", "web.browser.emu.explorer", "it.nikodroid.offline", "netexplore.internetweb.browser4g");
            c.b.d(this, "com.noxgroup.app.browser", "com.dolphin.browser.zero", "com.cake.browser", "org.mozilla.rocket");
            c.b.d(this, "com.ghostery.android.ghostery", "com.kaweapp.webexplorer", "org.torproject.torbrowser_alpha", "com.yandex.browser.beta");
            c.b.d(this, "com.browser.tssomas", "net.fast.web.browser", "quick.browser.secure", "nu.tommie.inbrowser");
            c.b.d(this, "com.microsoft.intune.mam.managedbrowser", "com.sec.android.app.sbrowser.beta", "com.mobiu.browser", "com.orbitum.browser");
            c.b.d(this, "com.disconnect.samsungcontentblocker", "com.yandex.browser.alpha", "com.gl9.cloudBrowser", "com.mirmay.privatedownloader");
            c.b.d(this, "com.ape.apps.networkbrowser", "com.visvanoid.secretbrowse", "com.getfilefrom.browserdownloader", "acr.browser.raisebrowserfull");
            c.b.d(this, "com.kiddoware.kidsafebrowser", "iron.web.jalepano.browser", "org.torproject.torbrowser", "acr.browser.barebones");
            c.b.d(this, "com.roidtechnologies.appbrowzer", "privacy.explorer.fast.safe.browser", "com.kiwibrowser.browser", "com.alohamobile.browser.lite");
            c.b.d(this, "plus.browser.speedbrowser7g", "com.unittools.unlockwebsite", "com.kwah.privatebrowser", "com.mebrowser.webapp");
            c.b.d(this, "com.exsoul", "com.aloha.browser", "com.robinapps.speedbrowser", "com.ucimini.internetbrowser");
            c.b.d(this, "com.nationaledtech.spinbrowser", "com.lechneralexander.privatebrowser", "fast.private.secure.browser", "com.appfour.wearbrowser");
            c.b.d(this, "com.getfilefrom.browserproxy", "org.xbrowser.prosuperfast", "net.rocket.browser", "tools.browser.webbrowser");
            add("com.lenovo.anyshare.gps");
            add("com.CHSGamez.Videodownloder");
            add("com.imo.android.imoim");
        }
    }

    /* compiled from: HostPkgInterceptor.java */
    /* loaded from: classes.dex */
    public class b extends ArrayList<h> {
        public b() {
            add(new h("org.chromium.base.BuildInfo", ""));
            add(new h("android.webkit.WebViewCore", "loadUrl"));
            add(new h("com.android.org.chromium.base.BuildInfo", ""));
        }
    }

    public static boolean a() {
        boolean z5;
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace != null && stackTrace.length != 0) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                String className = stackTraceElement.getClassName();
                String methodName = stackTraceElement.getMethodName();
                Iterator<h> it = e.iterator();
                while (it.hasNext()) {
                    h next = it.next();
                    if (className.equalsIgnoreCase(next.f4788a) && (TextUtils.isEmpty(next.f4789b) || methodName.equalsIgnoreCase(next.f4789b))) {
                        z5 = true;
                        break;
                    }
                }
                z5 = false;
                if (z5) {
                    return true;
                }
            }
        }
        return false;
    }
}
