package com.snaptube.plugin;

import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.snaptube.extractor.pluginlib.common.AvailabilityChecker;
import com.snaptube.extractor.pluginlib.common.QuickDownloadConfigProvider;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.sites.extract.BackgroundWebExtractProvider;
import com.snaptube.extractor.pluginlib.utils.PluginContextUtil;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.taskManager.ffmpeg.FFmpegHelper;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.em.common.proto.plugin.PluginQuery;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.bo6;
import o.e08;
import o.kc2;
import o.nf3;
import o.ny5;
import o.p71;
import o.s38;
import o.se3;
import o.ub2;
import o.vv7;
import o.vw5;
import o.yl3;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public abstract class PluginId {
    public static final String LIB_UGC = "NvStreamingSdkCore";
    private volatile String mCurrentVersion;
    private final boolean mHasLocalBackup;
    private final boolean mIsSupportHotSwap;
    private volatile boolean mIsSupported;
    private int mLoadCount;
    private final String mName;
    private final String mRequiredMinVersion;
    private Set<String> versionsInUse;
    public static final PluginId VIDEO_SEARCH_ENGINE = new AnonymousClass1("VIDEO_SEARCH_ENGINE", 0, "video_search_engine", "1.4.48", true, true);
    public static final PluginId SITE_EXTRACTOR = new AnonymousClass2("SITE_EXTRACTOR", 1, "site_extractor", "2.24.339", true, true);
    public static final String PLUGIN_FFMPEG = "ffmpeg";
    public static final PluginId FFMPEG = new AnonymousClass3("FFMPEG", 2, PLUGIN_FFMPEG, "6.0.5", false, false);
    public static final PluginId YOUTUBE_DATA_ADAPTER = new AnonymousClass4("YOUTUBE_DATA_ADAPTER", 3, "youtube-data-adapter", "1.1.78", true, true);
    public static final PluginId AD_INFOMOBI = new AnonymousClass5("AD_INFOMOBI", 4, "ad_infomobi", "1.0.103", false, false);
    private static final /* synthetic */ PluginId[] $VALUES = a();
    public static final String VERSION_PATTERN_STRING = "[0-9]+\\.[0-9]+\\.[0-9]{1,10}";
    public static final Pattern VERSION_PATTERN = Pattern.compile(VERSION_PATTERN_STRING);
    private static String sPluginSuccessString = "";
    private static Map<String, PluginId> sNameToIdentityMap = new HashMap();

    /* renamed from: com.snaptube.plugin.PluginId$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public enum AnonymousClass1 extends PluginId {
        @Override // com.snaptube.plugin.PluginId
        public boolean load(String str) throws Throwable {
            return true;
        }

        @Override // com.snaptube.plugin.PluginId
        public boolean shouldDownload() {
            return true;
        }

        private AnonymousClass1(String str, int i, String str2, String str3, boolean z, boolean z2) {
            super(str, i, str2, str3, z, z2);
        }
    }

    /* renamed from: com.snaptube.plugin.PluginId$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    public enum AnonymousClass2 extends PluginId {
        @Override // com.snaptube.plugin.PluginId
        public boolean load(String str) throws Throwable {
            PluginId pluginId = PluginId.SITE_EXTRACTOR;
            boolean isSupported = pluginId.isSupported();
            ProductionEnv.d("site_extractor", "isPluginSupported = " + isSupported + ", currentVersion = " + pluginId.getCurrentVersion());
            File n = ny5.n(pluginId.getName(), str);
            if (n != null && n.exists()) {
                n.setReadOnly();
                ClassLoader a = ub2.a(n.getAbsolutePath());
                PluginContextUtil.setAppContextToPlugin(a, PhoenixApplication.y());
                AvailabilityChecker.with(PhoenixApplication.y()).loadPluginImpl(a);
                vw5.a(a);
                QuickDownloadConfigProvider.getInstance().loadPlugin(a);
                BackgroundWebExtractProvider.getInstance().loadPlugin(a);
                return PhoenixApplication.N().y(a);
            }
            return false;
        }

        @Override // com.snaptube.plugin.PluginId
        public boolean shouldDownload() {
            return true;
        }

        private AnonymousClass2(String str, int i, String str2, String str3, boolean z, boolean z2) {
            super(str, i, str2, str3, z, z2);
        }
    }

    /* renamed from: com.snaptube.plugin.PluginId$3  reason: invalid class name */
    /* loaded from: classes3.dex */
    public enum AnonymousClass3 extends PluginId {
        @Override // com.snaptube.plugin.PluginId
        public boolean load(String str) throws Throwable {
            try {
                File dir = PhoenixApplication.y().getDir("plugins", 0);
                StringBuilder sb = new StringBuilder();
                sb.append(dir.getAbsolutePath());
                String str2 = File.separator;
                sb.append(str2);
                sb.append(PluginId.PLUGIN_FFMPEG);
                sb.append("_");
                sb.append(str);
                sb.append(str2);
                sb.append("lib");
                File file = new File(sb.toString());
                s38.a(PhoenixApplication.y().getClassLoader(), file);
                ProductionEnv.d("FFMpegJni", "Hook ffmpeg so path  = " + file.getAbsolutePath());
                String str3 = file + str2 + "libffmpeg.so";
                File file2 = new File(str3);
                if (file2.exists() && file2.isFile()) {
                    kc2.f(str3);
                    FFmpegHelper.setLibInfo(getName(), str, PluginId.PLUGIN_FFMPEG);
                    ProductionEnv.d("FFMpegJni", "Set lib info success path  = " + str3);
                    return true;
                }
            } catch (Throwable th) {
                ProductionEnv.throwExceptForDebugging("FFMpegJNIDebugException", th);
            }
            return false;
        }

        @Override // com.snaptube.plugin.PluginId
        public boolean shouldDownload() {
            return true;
        }

        private AnonymousClass3(String str, int i, String str2, String str3, boolean z, boolean z2) {
            super(str, i, str2, str3, z, z2);
        }
    }

    /* renamed from: com.snaptube.plugin.PluginId$4  reason: invalid class name */
    /* loaded from: classes3.dex */
    public enum AnonymousClass4 extends PluginId {
        @Override // com.snaptube.plugin.PluginId
        public boolean load(String str) throws Throwable {
            File n = ny5.n(PluginId.YOUTUBE_DATA_ADAPTER.getName(), str);
            if (n == null || !n.exists()) {
                return false;
            }
            n.setReadOnly();
            boolean z = true;
            for (se3 se3Var : PhoenixApplication.O()) {
                if (!se3Var.load(n.getAbsolutePath())) {
                    z = false;
                }
            }
            return z;
        }

        @Override // com.snaptube.plugin.PluginId
        public boolean shouldDownload() {
            return true;
        }

        private AnonymousClass4(String str, int i, String str2, String str3, boolean z, boolean z2) {
            super(str, i, str2, str3, z, z2);
        }
    }

    /* renamed from: com.snaptube.plugin.PluginId$5  reason: invalid class name */
    /* loaded from: classes3.dex */
    public enum AnonymousClass5 extends PluginId {
        private static final boolean IS_DEBUG_INFOMOBI = false;

        public final boolean d(File file) {
            File file2 = new File(file.getParentFile(), "dex");
            File file3 = new File(file.getParentFile(), "lib");
            file2.mkdirs();
            file3.mkdirs();
            try {
                Class<?> loadClass = new DexClassLoader(file.getAbsolutePath(), file2.getAbsolutePath(), file3.getAbsolutePath(), ClassLoader.getSystemClassLoader()).loadClass("com.snaptube.ads.infomobi.lib.InfomobiApi");
                if (loadClass == null) {
                    return false;
                }
                try {
                    yl3.d(loadClass.newInstance());
                    Intent intent = new Intent("com.snaptube.ads.infomobi.TRY_INIT");
                    if (Build.VERSION.SDK_INT >= 26) {
                        intent.setPackage(PhoenixApplication.y().getPackageName());
                    }
                    PhoenixApplication.y().sendBroadcast(intent);
                    return true;
                } catch (IllegalAccessException e) {
                    ProductionEnv.throwExceptForDebugging(e);
                    return false;
                } catch (InstantiationException e2) {
                    ProductionEnv.throwExceptForDebugging(e2);
                    return false;
                }
            } catch (ClassNotFoundException e3) {
                ProductionEnv.errorLog("PluginIdentity", e3.toString());
                return false;
            }
        }

        @Override // com.snaptube.plugin.PluginId
        public boolean load(String str) {
            ProductionEnv.isLoggable();
            File n = ny5.n(PluginId.AD_INFOMOBI.getName(), str);
            if (n != null && n.exists()) {
                n.setReadOnly();
                return d(n);
            }
            return false;
        }

        @Override // com.snaptube.plugin.PluginId
        public boolean shouldDownload() {
            return Config.R6();
        }

        private AnonymousClass5(String str, int i, String str2, String str3, boolean z, boolean z2) {
            super(str, i, str2, str3, z, z2);
        }
    }

    static {
        PluginId[] values;
        for (PluginId pluginId : values()) {
            sNameToIdentityMap.put(pluginId.getName(), pluginId);
        }
    }

    public static /* synthetic */ PluginId[] a() {
        return new PluginId[]{VIDEO_SEARCH_ENGINE, SITE_EXTRACTOR, FFMPEG, YOUTUBE_DATA_ADAPTER, AD_INFOMOBI};
    }

    public static void asyncLoadAll() {
        for (PluginId pluginId : values()) {
            pluginId.tryLoadNewestVersion(null);
        }
    }

    public static void attachPluginInfo(nf3 nf3Var) {
        PluginId[] values;
        if (nf3Var == null) {
            return;
        }
        for (PluginId pluginId : values()) {
            String currentVersion = pluginId.getCurrentVersion();
            if (TextUtils.isEmpty(currentVersion) && pluginId.hasLocalBackup()) {
                currentVersion = pluginId.getRequiredMinVersion();
            }
            nf3Var.setProperty("plugin_" + pluginId.getName().replaceAll("-", "_"), currentVersion);
        }
        nf3Var.setProperty("arg4", ny5.l());
    }

    public static void b(PluginId pluginId, String str, Throwable th) {
        boolean z;
        String y;
        String str2 = (e08.y(Arrays.asList(vv7.h()), RequestTimeModel.DELIMITER) + "|" + pluginId.getName()) + "|" + str;
        File n = ny5.n(pluginId.getName(), str);
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append("|apkExists:");
        if (n != null && n.exists()) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        String sb2 = sb.toString();
        File r = ny5.r(pluginId.getName(), str);
        if (r != null && r.isDirectory()) {
            String[] list = r.list();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(sb2);
            sb3.append("|libs:");
            if (list == null) {
                y = "none";
            } else {
                y = e08.y(Arrays.asList(list), RequestTimeModel.DELIMITER);
            }
            sb3.append(y);
            sb2 = sb3.toString();
        }
        if (th != null) {
            sb2 = sb2 + "|e: " + th.toString();
        }
        bo6.K().g(new ReportPropertyBuilder().setEventName("AppError").setAction("load_plugin").setProperty("plugin", pluginId.getName()).setProperty("error", sb2).setProperty(SiteExtractLog.INFO_EXCEPTION_STACK, Log.getStackTraceString(th)));
    }

    @Nullable
    public static PluginId fromName(String str) {
        return sNameToIdentityMap.get(str);
    }

    public static Map<String, String> getPluginCurrentVersionMap() {
        PluginId[] values;
        HashMap hashMap = new HashMap();
        for (PluginId pluginId : values()) {
            hashMap.put(pluginId.getName(), pluginId.getCurrentVersionWithBackup());
        }
        return hashMap;
    }

    @NonNull
    public static String getPluginCurrentVersions() {
        String str = "";
        for (PluginId pluginId : values()) {
            str = str + pluginId.getName() + ":" + pluginId.getCurrentVersionWithBackup() + "|";
        }
        return str;
    }

    public static PluginId valueOf(String str) {
        return (PluginId) Enum.valueOf(PluginId.class, str);
    }

    public static PluginId[] values() {
        return (PluginId[]) $VALUES.clone();
    }

    public final void c(PluginInstallationStatus pluginInstallationStatus) {
        boolean z;
        if (isSupported() && !isSupportHotSwap()) {
            return;
        }
        String o2 = ny5.o(this);
        if (TextUtils.isEmpty(o2)) {
            if (pluginInstallationStatus != null) {
                pluginInstallationStatus.d("try load version is empty");
                return;
            }
            return;
        }
        try {
            z = load(o2);
            th = null;
        } catch (Throwable th) {
            th = th;
            ProductionEnv.errorLog("PluginId", " load plugin e = " + th.toString());
            th.printStackTrace();
            if (pluginInstallationStatus != null) {
                pluginInstallationStatus.d("try load error:" + Log.getStackTraceString(th));
            }
            z = false;
        }
        ny5.B(name().toLowerCase(), o2, z);
        if (z) {
            sPluginSuccessString += this.mName + ": " + this.mRequiredMinVersion + " " + this.mCurrentVersion + " -> " + o2;
            this.mCurrentVersion = o2;
            this.mIsSupported = true;
            this.versionsInUse.add(this.mCurrentVersion);
            ny5.d(this, o2, this.versionsInUse);
            if (pluginInstallationStatus != null) {
                pluginInstallationStatus.d("plugin load success");
            }
            p71.e("plugin_install", sPluginSuccessString);
            return;
        }
        b(this, o2, th);
        if (pluginInstallationStatus != null) {
            String i = ny5.i(getName(), o2, PLUGIN_FFMPEG);
            File file = new File(i);
            pluginInstallationStatus.d("try load fail: version:" + o2 + " name:" + getName() + " libPath:" + i + " exists:" + file.exists() + " isFile:" + file.isFile());
        }
    }

    public String getCurrentVersion() {
        return this.mCurrentVersion;
    }

    public String getCurrentVersionWithBackup() {
        String currentVersion = getCurrentVersion();
        if (TextUtils.isEmpty(currentVersion) && hasLocalBackup()) {
            return getRequiredMinVersion();
        }
        return currentVersion;
    }

    public String getName() {
        return this.mName;
    }

    public String getRequiredMinVersion() {
        return this.mRequiredMinVersion;
    }

    public boolean hasLocalBackup() {
        return this.mHasLocalBackup;
    }

    public boolean isSupportHotSwap() {
        return this.mIsSupportHotSwap;
    }

    public boolean isSupported() {
        return this.mIsSupported;
    }

    public abstract boolean load(String str) throws Throwable;

    public abstract boolean shouldDownload();

    public PluginQuery toPluginQuery() {
        PluginQuery pluginQuery = new PluginQuery();
        pluginQuery.setName(this.mName);
        pluginQuery.setVersion(this.mRequiredMinVersion);
        return pluginQuery;
    }

    public synchronized void tryFirstLoad() {
        if (this.mLoadCount <= 0) {
            tryLoadNewestVersion(null);
        }
    }

    public synchronized void tryLoadNewestVersion(PluginInstallationStatus pluginInstallationStatus) {
        c(pluginInstallationStatus);
        this.mLoadCount++;
    }

    private PluginId(String str, int i, String str2, String str3, boolean z, boolean z2) {
        this.mLoadCount = 0;
        this.versionsInUse = new HashSet(1);
        this.mName = str2;
        this.mRequiredMinVersion = str3;
        this.mIsSupportHotSwap = z;
        this.mHasLocalBackup = z2;
    }
}
