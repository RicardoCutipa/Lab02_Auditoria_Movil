package com.bytedance.adsdk.NP;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import android.util.JsonReader;
import com.bytedance.adsdk.NP.oA.fH;
import com.bytedance.component.sdk.annotation.RawRes;
import com.bytedance.component.sdk.annotation.WorkerThread;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
/* loaded from: classes.dex */
public class dZO {
    private static final Map<String, dms<oIF>> EW = new HashMap();
    private static final Set<Object> NP = new HashSet();
    private static final byte[] lc = {80, 75, 3, 4};

    public static dms<oIF> NP(Context context, String str) {
        return NP(context, str, "asset_".concat(String.valueOf(str)));
    }

    @WorkerThread
    public static ypP<oIF> lc(Context context, String str) {
        return lc(context, str, "asset_".concat(String.valueOf(str)));
    }

    public static dms<oIF> EW(Context context, String str) {
        return EW(context, str, "url_".concat(String.valueOf(str)));
    }

    public static dms<oIF> NP(Context context, final String str, final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return EW(str2, new Callable<ypP<oIF>>() { // from class: com.bytedance.adsdk.NP.dZO.4
            @Override // java.util.concurrent.Callable
            /* renamed from: EW */
            public ypP<oIF> call() throws Exception {
                return dZO.lc(applicationContext, str, str2);
            }
        });
    }

    @WorkerThread
    public static ypP<oIF> lc(Context context, String str, String str2) {
        try {
            if (!str.endsWith(".zip") && !str.endsWith(".lottie")) {
                return NP(context.getAssets().open(str), str2);
            }
            return EW(context, new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e) {
            return new ypP<>(e);
        }
    }

    public static dms<oIF> EW(final Context context, final String str, final String str2) {
        return EW(str2, new Callable<ypP<oIF>>() { // from class: com.bytedance.adsdk.NP.dZO.1
            @Override // java.util.concurrent.Callable
            /* renamed from: EW */
            public ypP<oIF> call() throws Exception {
                ypP<oIF> EW2 = oA.EW(context).EW(context, str, str2);
                if (str2 != null && EW2.EW() != null) {
                    com.bytedance.adsdk.NP.lc.oA.EW().EW(str2, EW2.EW());
                }
                return EW2;
            }
        });
    }

    public static dms<oIF> EW(Context context, @RawRes int i) {
        return EW(context, i, lc(context, i));
    }

    @WorkerThread
    public static ypP<oIF> NP(Context context, @RawRes int i) {
        return NP(context, i, lc(context, i));
    }

    public static dms<oIF> EW(Context context, @RawRes final int i, final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return EW(str, new Callable<ypP<oIF>>() { // from class: com.bytedance.adsdk.NP.dZO.5
            @Override // java.util.concurrent.Callable
            /* renamed from: EW */
            public ypP<oIF> call() throws Exception {
                Context context2 = (Context) weakReference.get();
                if (context2 == null) {
                    context2 = applicationContext;
                }
                return dZO.NP(context2, i, str);
            }
        });
    }

    @WorkerThread
    public static ypP<oIF> NP(Context context, @RawRes int i, String str) {
        try {
            return NP(context.getResources().openRawResource(i), lc(context, i));
        } catch (Resources.NotFoundException e) {
            return new ypP<>(e);
        }
    }

    private static String lc(Context context, @RawRes int i) {
        StringBuilder sb = new StringBuilder("rawRes");
        sb.append(EW(context) ? "_night_" : "_day_");
        sb.append(i);
        return sb.toString();
    }

    @WorkerThread
    public static ypP<oIF> NP(InputStream inputStream, String str) {
        return EW(inputStream, str, true);
    }

    private static boolean EW(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    @WorkerThread
    private static ypP<oIF> NP(Context context, ZipInputStream zipInputStream, String str) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            oIF oif = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().endsWith(".json")) {
                    oif = EW(new JsonReader(new InputStreamReader(zipInputStream)), (String) null, false).EW();
                } else {
                    if (!name.endsWith(".png") && !name.endsWith(".webp") && !name.endsWith(".jpg") && !name.endsWith(".jpeg")) {
                        if (!name.endsWith(".ttf") && !name.endsWith(".otf")) {
                            zipInputStream.closeEntry();
                        }
                        if (name.contains("../")) {
                            zipInputStream.closeEntry();
                            nextEntry = zipInputStream.getNextEntry();
                        } else {
                            String[] split = name.split("/");
                            String str2 = split[split.length - 1];
                            String str3 = str2.split("\\.")[0];
                            File file = new File(context.getCacheDir(), str2);
                            new FileOutputStream(file);
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(file);
                                byte[] bArr = new byte[4096];
                                while (true) {
                                    int read = zipInputStream.read(bArr);
                                    if (read == -1) {
                                        break;
                                    }
                                    fileOutputStream.write(bArr, 0, read);
                                }
                                fileOutputStream.flush();
                                fileOutputStream.close();
                            } catch (Throwable unused) {
                            }
                            Typeface createFromFile = Typeface.createFromFile(file);
                            if (!file.delete()) {
                                file.getAbsolutePath();
                            }
                            hashMap2.put(str3, createFromFile);
                        }
                    }
                    if (name.contains("../")) {
                        zipInputStream.closeEntry();
                        nextEntry = zipInputStream.getNextEntry();
                    } else {
                        String[] split2 = name.split("/");
                        hashMap.put(split2[split2.length - 1], BitmapFactory.decodeStream(zipInputStream));
                    }
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (oif == null) {
                return new ypP<>(new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                AJB EW2 = EW(oif, (String) entry.getKey());
                if (EW2 != null) {
                    EW2.EW(com.bytedance.adsdk.NP.bTk.bTk.EW((Bitmap) entry.getValue(), EW2.EW(), EW2.NP()));
                }
            }
            for (Map.Entry entry2 : hashMap2.entrySet()) {
                boolean z = false;
                for (com.bytedance.adsdk.NP.lc.lc lcVar : oif.Jjt().values()) {
                    if (lcVar.EW().equals(entry2.getKey())) {
                        lcVar.EW((Typeface) entry2.getValue());
                        z = true;
                    }
                }
                if (!z) {
                    String str4 = (String) entry2.getKey();
                }
            }
            if (hashMap.isEmpty()) {
                for (Map.Entry<String, AJB> entry3 : oif.Mw().entrySet()) {
                    AJB value = entry3.getValue();
                    if (value == null) {
                        return null;
                    }
                    String dZO = value.dZO();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = true;
                    options.inDensity = 160;
                    if (dZO.startsWith("data:") && dZO.indexOf("base64,") > 0) {
                        try {
                            byte[] decode = Base64.decode(dZO.substring(dZO.indexOf(44) + 1), 0);
                            value.EW(BitmapFactory.decodeByteArray(decode, 0, decode.length, options));
                        } catch (IllegalArgumentException unused2) {
                            return null;
                        }
                    }
                }
            }
            for (Map.Entry<String, AJB> entry4 : oif.Mw().entrySet()) {
                if (entry4.getValue().AJB() == null) {
                    return new ypP<>(new IllegalStateException("There is no image for " + entry4.getValue().dZO()));
                }
            }
            if (str != null) {
                com.bytedance.adsdk.NP.lc.oA.EW().EW(str, oif);
            }
            return new ypP<>(oif);
        } catch (IOException e) {
            return new ypP<>(e);
        }
    }

    public static dms<oIF> EW(final InputStream inputStream, final String str) {
        return EW(str, new Callable<ypP<oIF>>() { // from class: com.bytedance.adsdk.NP.dZO.6
            @Override // java.util.concurrent.Callable
            /* renamed from: EW */
            public ypP<oIF> call() throws Exception {
                return dZO.NP(inputStream, str);
            }
        });
    }

    @WorkerThread
    private static ypP<oIF> EW(InputStream inputStream, String str, boolean z) {
        try {
            return EW(new JsonReader(new InputStreamReader(inputStream)), str);
        } finally {
            if (z) {
                com.bytedance.adsdk.NP.bTk.bTk.EW(inputStream);
            }
        }
    }

    @WorkerThread
    public static ypP<oIF> EW(JsonReader jsonReader, String str) {
        return EW(jsonReader, str, true);
    }

    private static ypP<oIF> EW(JsonReader jsonReader, String str, boolean z) {
        try {
            try {
                oIF EW2 = fH.EW(jsonReader);
                com.bytedance.adsdk.NP.lc.oA.EW().EW(str, EW2);
                ypP<oIF> ypp = new ypP<>(EW2);
                if (z) {
                    EW(jsonReader);
                }
                return ypp;
            } catch (Exception e) {
                ypP<oIF> ypp2 = new ypP<>(e);
                if (z) {
                    EW(jsonReader);
                }
                return ypp2;
            }
        } catch (Throwable th) {
            if (z) {
                EW(jsonReader);
            }
            throw th;
        }
    }

    public static void EW(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    @WorkerThread
    public static ypP<oIF> EW(Context context, ZipInputStream zipInputStream, String str) {
        try {
            return NP(context, zipInputStream, str);
        } finally {
            com.bytedance.adsdk.NP.bTk.bTk.EW(zipInputStream);
        }
    }

    private static AJB EW(oIF oif, String str) {
        for (AJB ajb : oif.Mw().values()) {
            if (ajb.dZO().equals(str)) {
                return ajb;
            }
        }
        return null;
    }

    private static dms<oIF> EW(final String str, Callable<ypP<oIF>> callable) {
        final oIF EW2 = str == null ? null : com.bytedance.adsdk.NP.lc.oA.EW().EW(str);
        if (EW2 != null) {
            return new dms<>(new Callable<ypP<oIF>>() { // from class: com.bytedance.adsdk.NP.dZO.7
                @Override // java.util.concurrent.Callable
                /* renamed from: EW */
                public ypP<oIF> call() throws Exception {
                    return new ypP<>(oIF.this);
                }
            });
        }
        if (str != null) {
            Map<String, dms<oIF>> map = EW;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        dms<oIF> dmsVar = new dms<>(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            dmsVar.EW(new YB<oIF>() { // from class: com.bytedance.adsdk.NP.dZO.2
                @Override // com.bytedance.adsdk.NP.YB
                public void EW(oIF oif) {
                    dZO.EW.remove(str);
                    atomicBoolean.set(true);
                    if (dZO.EW.size() == 0) {
                        dZO.NP(true);
                    }
                }
            });
            dmsVar.lc(new YB<Throwable>() { // from class: com.bytedance.adsdk.NP.dZO.3
                @Override // com.bytedance.adsdk.NP.YB
                public void EW(Throwable th) {
                    dZO.EW.remove(str);
                    atomicBoolean.set(true);
                    if (dZO.EW.size() == 0) {
                        dZO.NP(true);
                    }
                }
            });
            if (!atomicBoolean.get()) {
                Map<String, dms<oIF>> map2 = EW;
                map2.put(str, dmsVar);
                if (map2.size() == 1) {
                    NP(false);
                }
            }
        }
        return dmsVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void NP(boolean z) {
        ArrayList arrayList = new ArrayList(NP);
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList.get(i);
        }
    }
}
