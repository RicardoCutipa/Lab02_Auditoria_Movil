package o;

import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import com.snaptube.plugin.PluginId;
import com.snaptube.premium.configs.Config;
import com.snaptube.taskManager.CombinTask;
import com.snaptube.taskManager.FfmpegTaskScheduler;
import com.snaptube.taskManager.M4a2Mp3Task;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes4.dex */
public class up2 {
    public boolean a;
    public boolean b;
    public boolean c;

    /* loaded from: classes4.dex */
    public static final class a {
        public boolean a;
        public boolean b;
        public boolean c;

        public up2 d() {
            return new up2(this);
        }

        public a e(boolean z) {
            this.a = z;
            return this;
        }

        public a f(boolean z) {
            this.b = z;
            return this;
        }

        public a g(boolean z) {
            this.c = z;
            return this;
        }
    }

    public final List a(List list, boolean z) {
        boolean z2;
        ArrayList arrayList = new ArrayList();
        if (FfmpegTaskScheduler.z() < Config.s2()) {
            z2 = true;
        } else {
            z2 = false;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Format format = (Format) it2.next();
            if (this.a || !TextUtils.equals(format.getTag(), YoutubeCodec.MP4_2K.getTag())) {
                if (this.b || !TextUtils.equals(format.getTag(), YoutubeCodec.MP4_4K.getTag())) {
                    if (!this.c || !xp2.q(format) || YoutubeCodec.isM4aTag(format.getTag())) {
                        if (Config.L4() || !TextUtils.equals(format.getTag(), YoutubeCodec.MP3_50K.getTag())) {
                            if (Config.O4() || !YoutubeCodec.isMock256Mp3Tag(format.getTag())) {
                                if (Config.P4() || !YoutubeCodec.isMock320Mp3Tag(format.getTag())) {
                                    if (!YoutubeCodec.isWebMAudio(format.getTag()) || (z2 && Config.M4())) {
                                        if (!YoutubeCodec.isWebMVideo(format.getTag()) || z2) {
                                            YoutubeCodec originCodec = YoutubeCodec.getOriginCodec(format.getTag());
                                            if (originCodec != null) {
                                                if (!originCodec.isNeedNativeMux() || g()) {
                                                    if (!YoutubeCodec.isMp3Tag(originCodec.getTag()) || h()) {
                                                        if (YoutubeCodec.isWebM2Mp3Tag(originCodec.getTag()) && !i()) {
                                                        }
                                                    }
                                                }
                                            }
                                            if (z) {
                                                if (!xp2.q(format) && xp2.v(format)) {
                                                    arrayList.add(format);
                                                }
                                            } else if (xp2.q(format)) {
                                                arrayList.add(format);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public final List b(List list, boolean z) {
        lj2 f = f();
        if (f == null) {
            return list;
        }
        if (z) {
            return f.b(list);
        }
        return f.a(list);
    }

    public List c(List list) {
        return d(list, false);
    }

    public final List d(List list, boolean z) {
        return b(a(list, z), z);
    }

    public List e(List list, String str) {
        List d = d(list, true);
        if (qd7.a(str)) {
            dd2.n(d);
        }
        return d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0020, code lost:
        if (r0.equals("default") != false) goto L5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final o.lj2 f() {
        /*
            r5 = this;
            android.content.Context r0 = com.snaptube.premium.app.PhoenixApplication.y()
            java.lang.String r1 = "pref.switches"
            r2 = 0
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r1, r2)
            java.lang.String r1 = "key.download_format_filter_strategy"
            java.lang.String r3 = "default"
            java.lang.String r0 = r0.getString(r1, r3)
            int r1 = r0.hashCode()
            r4 = 1
            switch(r1) {
                case -1165461084: goto L37;
                case -766246460: goto L2d;
                case 3387192: goto L23;
                case 1544803905: goto L1c;
                default: goto L1b;
            }
        L1b:
            goto L41
        L1c:
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L41
            goto L42
        L23:
            java.lang.String r1 = "none"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L41
            r2 = 3
            goto L42
        L2d:
            java.lang.String r1 = "most_download"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L41
            r2 = 2
            goto L42
        L37:
            java.lang.String r1 = "priority"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L41
            r2 = 1
            goto L42
        L41:
            r2 = -1
        L42:
            if (r2 == 0) goto L52
            if (r2 == r4) goto L4c
            o.mv4 r0 = new o.mv4
            r0.<init>()
            return r0
        L4c:
            o.x36 r0 = new o.x36
            r0.<init>()
            return r0
        L52:
            o.xf1 r0 = new o.xf1
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.up2.f():o.lj2");
    }

    public final boolean g() {
        if ((PluginId.FFMPEG.isSupported() && Config.q3()) || CombinTask.isSupported()) {
            return true;
        }
        return false;
    }

    public final boolean h() {
        if ((PluginId.FFMPEG.isSupported() && Config.r3()) || M4a2Mp3Task.isSupported()) {
            return true;
        }
        return false;
    }

    public final boolean i() {
        return PluginId.FFMPEG.isSupported();
    }

    public up2() {
    }

    public up2(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
    }
}
