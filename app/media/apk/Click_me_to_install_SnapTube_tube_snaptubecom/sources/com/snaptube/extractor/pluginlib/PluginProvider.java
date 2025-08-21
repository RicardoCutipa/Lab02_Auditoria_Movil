package com.snaptube.extractor.pluginlib;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.snaptube.extractor.pluginlib.PluginProvider;
import com.snaptube.extractor.pluginlib.common.AvailabilityChecker;
import com.snaptube.extractor.pluginlib.sites.Facebook;
import com.snaptube.extractor.pluginlib.sites.Youtube;
import com.snaptube.extractor.pluginlib.utils.PluginContextUtil;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import o.a93;
import o.aa8;
import o.bt3;
import o.ca9;
import o.db2;
import o.e79;
import o.ef7;
import o.fe1;
import o.gm3;
import o.hb1;
import o.hb3;
import o.jh3;
import o.jj8;
import o.l28;
import o.mb3;
import o.md3;
import o.mf3;
import o.ob2;
import o.ol6;
import o.pe5;
import o.qa3;
import o.qf3;
import o.r69;
import o.s54;
import o.s83;
import o.sb2;
import o.sl3;
import o.sn;
import o.tz;
import o.uj8;
import o.vh6;
import o.x83;
import o.xb3;
import o.z63;
/* loaded from: classes3.dex */
public class PluginProvider {
    private static final String SITE_TYPE_ALL = "all";
    private static final String SITE_TYPE_OWN = "own";
    private static final Map<String, qa3> sExtractors = new HashMap();
    private static boolean sIsInited = false;
    private static volatile jh3 sVideoAudioMuxWrapper;

    /* loaded from: classes3.dex */
    public class a implements gm3.c {
        public final /* synthetic */ Context a;
        public final /* synthetic */ sb2 b;

        public a(Context context, sb2 sb2Var) {
            this.a = context;
            this.b = sb2Var;
        }

        @Override // o.gm3.c
        public Object a(Class cls) {
            if (cls == s83.class) {
                return new sn();
            }
            if (cls == qf3.class) {
                return new ol6(this.a);
            }
            if (cls == x83.class) {
                return AvailabilityChecker.with(this.a);
            }
            if (cls == fe1.class) {
                return new e79();
            }
            if (cls == mf3.class) {
                return vh6.k();
            }
            if (cls == md3.class) {
                return this.b;
            }
            if (cls == xb3.class) {
                return new ob2();
            }
            if (cls == mb3.class) {
                return new bt3();
            }
            if (cls == a93.class) {
                return tz.k();
            }
            if (cls == hb3.class) {
                return z63.i();
            }
            return null;
        }
    }

    public PluginProvider() {
        init(PluginContextUtil.getAppContext());
    }

    public static void init(Context context) {
        if (sIsInited) {
            return;
        }
        sIsInited = true;
        gm3.d().k(new a(context, new sb2()));
        preloadYouTubeJsCode();
    }

    private boolean isUnSupportedVersion(Context context) {
        int a2 = jj8.a(context);
        if ((a2 > 0 && a2 <= 4665010) || a2 == 4712410) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$preloadYouTubeJsCode$0() {
        db2.a(new Runnable() { // from class: o.iy5
            @Override // java.lang.Runnable
            public final void run() {
                PluginProvider.triggerYouTubeJsCodeDownload();
            }
        });
    }

    private static void preloadYouTubeJsCode() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: o.hy5
            @Override // java.lang.Runnable
            public final void run() {
                PluginProvider.lambda$preloadYouTubeJsCode$0();
            }
        }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void triggerYouTubeJsCodeDownload() {
        if (!gm3.d().g().g()) {
            return;
        }
        try {
            ca9.g().i("jNQXAC9IVRw");
        } catch (Throwable unused) {
        }
    }

    public qa3 getExtractor() {
        return getExtractor(SITE_TYPE_ALL);
    }

    public jh3 getVideoAudioMux() {
        jh3 jh3Var = sVideoAudioMuxWrapper;
        if (jh3Var == null) {
            synchronized (this) {
                try {
                    if (sVideoAudioMuxWrapper == null) {
                        jh3Var = new VideoAudioMuxImpl();
                        sVideoAudioMuxWrapper = jh3Var;
                    }
                } finally {
                }
            }
        }
        return jh3Var;
    }

    public qa3 getExtractor(String str) {
        Map<String, qa3> map = sExtractors;
        qa3 qa3Var = map.get(str);
        if (qa3Var == null) {
            synchronized (this) {
                try {
                    qa3Var = map.get(str);
                    if (qa3Var == null) {
                        LinkedList linkedList = new LinkedList();
                        if (!isUnSupportedVersion(PluginContextUtil.getAppContext()) && !SITE_TYPE_OWN.equals(str)) {
                            Youtube youtube = new Youtube();
                            s54 s54Var = new s54();
                            hb1 hb1Var = new hb1();
                            linkedList.add(youtube);
                            linkedList.add(new Facebook());
                            linkedList.add(new l28());
                            linkedList.add(s54Var);
                            linkedList.add(hb1Var);
                            linkedList.add(new r69());
                            linkedList.add(new ef7());
                            linkedList.add(new uj8());
                            linkedList.add(new aa8(youtube, hb1Var));
                            linkedList.add(new pe5());
                            linkedList.add(new sl3());
                        }
                        ExtractorWrapper extractorWrapper = new ExtractorWrapper(linkedList);
                        map.put(str, extractorWrapper);
                        qa3Var = extractorWrapper;
                    }
                } finally {
                }
            }
        }
        return qa3Var;
    }
}
