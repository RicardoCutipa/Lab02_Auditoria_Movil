package o;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.os.ParcelFileDescriptor;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import com.beaglebuddy.id3.enums.PictureType;
import com.beaglebuddy.id3.pojo.AttachedPicture;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.extractor.pluginlib.utils.MediaUtil;
import com.snaptube.premium.R;
import com.snaptube.taskManager.M4ANativeLib;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.MediaUtilsV30;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
/* loaded from: classes4.dex */
public class jn4 {
    public static boolean A(MediaMetadataCompat mediaMetadataCompat, String str) {
        boolean z = false;
        if (mediaMetadataCompat == null || TextUtils.isEmpty(str)) {
            return false;
        }
        Context applicationContext = GlobalConfig.getAppContext().getApplicationContext();
        MediaMetadataCompat d = d(mediaMetadataCompat);
        ParcelFileDescriptor parcelFileDescriptor = null;
        try {
            if (new File(str).canWrite()) {
                if (!M4ANativeLib.isSupported() || !M4ANativeLib.storeM4aMetadata(str, d)) {
                    return false;
                }
                return true;
            }
            ParcelFileDescriptor openFileDescriptor = applicationContext.getContentResolver().openFileDescriptor(MediaUtilsV30.f(applicationContext, str), "rw", null);
            if (M4ANativeLib.isSupported() && M4ANativeLib.storeM4aMetadataByFD(openFileDescriptor.detachFd(), d)) {
                z = true;
            }
            if (openFileDescriptor != null) {
                openFileDescriptor.close();
            }
            return z;
        } catch (Throwable th) {
            if (0 != 0) {
                parcelFileDescriptor.close();
            }
            throw th;
        }
    }

    public static void B(MediaMetadataCompat mediaMetadataCompat, String str) {
        if (mediaMetadataCompat != null && !TextUtils.isEmpty(str)) {
            vg4 c = c(str);
            C(d(mediaMetadataCompat), c);
            c.save();
            return;
        }
        throw new IllegalArgumentException("failed to save meta to mp3, meta is " + mediaMetadataCompat + ", filePath:" + str);
    }

    public static void C(MediaMetadataCompat mediaMetadataCompat, vg4 vg4Var) {
        AttachedPicture a;
        if (mediaMetadataCompat != null && vg4Var != null) {
            String string = mediaMetadataCompat.getString("com.snaptube.metadata.PROVIDER_ID");
            if (!j(string)) {
                vg4Var.k("MP3-META Search Provider ID", string);
            }
            String string2 = mediaMetadataCompat.getString("com.snaptube.metadata.PROVIDER_NAME");
            if (!j(string2)) {
                vg4Var.k("MP3-META Search Provider Name", string2);
            }
            String string3 = mediaMetadataCompat.getString("com.snaptube.metadata.PROVIDER_URI");
            if (!j(string3)) {
                vg4Var.l("MP3-META Search URL", string3);
            }
            String string4 = mediaMetadataCompat.getString("com.snaptube.metadata.SEARCH_RESULT");
            if (!j(string4)) {
                vg4Var.k("MP3-META Search Result", string4);
            }
            String string5 = mediaMetadataCompat.getString("com.snaptube.metadata.REFERRER_URL");
            if (!j(string5)) {
                vg4Var.l("M3P-META Referrer URL", string5);
            }
            String string6 = mediaMetadataCompat.getString(MediaMetadataCompat.METADATA_KEY_TITLE);
            if (!j(string6)) {
                vg4Var.setTitle(string6);
            }
            String string7 = mediaMetadataCompat.getString(MediaMetadataCompat.METADATA_KEY_ARTIST);
            if (!j(string7)) {
                vg4Var.setLeadPerformer(string7);
            }
            long j = mediaMetadataCompat.getLong(MediaMetadataCompat.METADATA_KEY_DURATION);
            if (j > 0) {
                vg4Var.setAudioDuration((int) j);
            }
            String string8 = mediaMetadataCompat.getString(MediaMetadataCompat.METADATA_KEY_ALBUM);
            if (!j(string8)) {
                vg4Var.setAlbum(string8);
            }
            int i = (int) mediaMetadataCompat.getLong(MediaMetadataCompat.METADATA_KEY_YEAR);
            if (i > 0) {
                vg4Var.setYear(i);
            }
            String string9 = mediaMetadataCompat.getString(MediaMetadataCompat.METADATA_KEY_GENRE);
            if (!j(string9)) {
                vg4Var.setMusicType(string9);
            }
            Bitmap bitmap = mediaMetadataCompat.getBitmap(MediaMetadataCompat.METADATA_KEY_ALBUM_ART);
            if (bitmap != null && (a = a(bitmap, PictureType.FRONT_COVER)) != null) {
                vg4Var.setPicture(a);
            }
            String string10 = mediaMetadataCompat.getString(MediaMetadataCompat.METADATA_KEY_ALBUM_ART_URI);
            if (!j(string10)) {
                vg4Var.l("MP3-META Front Cover URL", string10);
            }
            String string11 = mediaMetadataCompat.getString("com.snaptube.metadata.LYRIC_URI");
            if (!j(string11)) {
                vg4Var.l("MP3-META Lyric URL", string11);
            }
            String string12 = mediaMetadataCompat.getString("com.snaptube.metadata.AUDIO_ID");
            if (!j(string12)) {
                vg4Var.k("M3P-META Audio ID", string12);
            }
        }
    }

    public static AttachedPicture a(Bitmap bitmap, PictureType pictureType) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                try {
                    if (bitmap.compress(Bitmap.CompressFormat.JPEG, 25, byteArrayOutputStream)) {
                        AttachedPicture attachedPicture = new AttachedPicture(pictureType, "image/jpg", "attached picture", byteArrayOutputStream.toByteArray());
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        return attachedPicture;
                    }
                    byteArrayOutputStream.close();
                    return null;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return null;
                }
            } catch (Exception e3) {
                e3.printStackTrace();
                byteArrayOutputStream.close();
                return null;
            }
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            throw th;
        }
    }

    public static Long b(MediaMetadataRetriever mediaMetadataRetriever, int i) {
        try {
            return Long.valueOf(mediaMetadataRetriever.extractMetadata(i));
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static vg4 c(String str) {
        File file = new File(str);
        if (file.canWrite()) {
            return new vg4(file);
        }
        Context applicationContext = GlobalConfig.getAppContext().getApplicationContext();
        try {
            ParcelFileDescriptor openFileDescriptor = applicationContext.getContentResolver().openFileDescriptor(MediaUtilsV30.f(applicationContext, str), CampaignEx.JSON_KEY_AD_R, null);
            FileInputStream fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
            try {
                vg4 vg4Var = new vg4(fileInputStream);
                fileInputStream.close();
                openFileDescriptor.close();
                return vg4Var;
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (FileNotFoundException e) {
            throw new IOException("File not found: " + str, e);
        }
    }

    public static MediaMetadataCompat d(MediaMetadataCompat mediaMetadataCompat) {
        MediaMetadataCompat.Builder builder;
        String string = mediaMetadataCompat.getString(MediaMetadataCompat.METADATA_KEY_TITLE);
        if (!TextUtils.isEmpty(string)) {
            String t = t(string.replace("\n", ""));
            builder = new MediaMetadataCompat.Builder(mediaMetadataCompat);
            builder.putString(MediaMetadataCompat.METADATA_KEY_TITLE, t);
        } else {
            builder = null;
        }
        if (builder != null) {
            return builder.build();
        }
        return mediaMetadataCompat;
    }

    public static String e(String str) {
        if (TextUtils.isEmpty(str)) {
            return g();
        }
        return str;
    }

    public static String f(String str) {
        if (TextUtils.isEmpty(str)) {
            return h();
        }
        return str;
    }

    public static String g() {
        return "<unknown>";
    }

    public static String h() {
        return "<unknown>";
    }

    public static String i(Context context) {
        String string = context.getResources().getString(R.string.unknown);
        return Character.toUpperCase(string.charAt(0)) + string.subSequence(1, string.length()).toString();
    }

    public static boolean j(String str) {
        if (!TextUtils.isEmpty(str) && str.trim().length() != 0) {
            return false;
        }
        return true;
    }

    public static MediaMetadataCompat k(String str) {
        return m(str, true, true);
    }

    public static MediaMetadataCompat l(String str, boolean z) {
        return m(str, z, true);
    }

    public static MediaMetadataCompat m(String str, boolean z, boolean z2) {
        MediaMetadataCompat.Builder r;
        Bitmap bitmap;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String a = qj7.a(str);
        if (ws4.h(str) && !MediaUtil.g(a)) {
            return s(str);
        }
        if (MediaUtil.g(a)) {
            return p(str, z, z2);
        }
        if (MediaUtil.f(a)) {
            return o(str);
        }
        if (!MediaUtil.n(a) || (r = r(str, z)) == null) {
            return null;
        }
        if (!z2) {
            return r.build();
        }
        MediaMetadataCompat o2 = o(str);
        if (o2 != null && (bitmap = o2.getBitmap(MediaMetadataCompat.METADATA_KEY_ALBUM_ART)) != null) {
            r.putBitmap(MediaMetadataCompat.METADATA_KEY_ALBUM_ART, bitmap);
        }
        return r.build();
    }

    public static MediaMetadataCompat n(String str) {
        return m(str, true, false);
    }

    public static MediaMetadataCompat o(String str) {
        ParcelFileDescriptor parcelFileDescriptor;
        ParcelFileDescriptor parcelFileDescriptor2;
        MediaMetadataCompat loadM4aMetadataByFd;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            if (new File(str).canRead()) {
                loadM4aMetadataByFd = M4ANativeLib.loadM4aMetadata(str);
                parcelFileDescriptor2 = null;
            } else {
                ParcelFileDescriptor openFileDescriptor = GlobalConfig.getAppContext().getContentResolver().openFileDescriptor(MediaUtilsV30.f(GlobalConfig.getAppContext().getApplicationContext(), str), CampaignEx.JSON_KEY_AD_R, null);
                try {
                    parcelFileDescriptor2 = openFileDescriptor;
                    loadM4aMetadataByFd = M4ANativeLib.loadM4aMetadataByFd(openFileDescriptor.detachFd());
                } catch (Throwable th) {
                    parcelFileDescriptor = openFileDescriptor;
                    th = th;
                    try {
                        ProductionEnv.logException("MediaMetaException", new IllegalStateException("loadMetadataFromM4aFile fail", th));
                        if (parcelFileDescriptor == null) {
                            return null;
                        }
                        try {
                            parcelFileDescriptor.close();
                            return null;
                        } catch (IOException e) {
                            e.printStackTrace();
                            return null;
                        }
                    } finally {
                        if (parcelFileDescriptor != null) {
                            try {
                                parcelFileDescriptor.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                }
            }
            if (loadM4aMetadataByFd == null) {
                return null;
            }
            if (parcelFileDescriptor != null) {
                try {
                    parcelFileDescriptor.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
            return loadM4aMetadataByFd;
        } catch (Throwable th2) {
            th = th2;
            parcelFileDescriptor = null;
        }
    }

    public static MediaMetadataCompat p(String str, boolean z, boolean z2) {
        ParcelFileDescriptor parcelFileDescriptor;
        ParcelFileDescriptor openFileDescriptor;
        vg4 vg4Var;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            if (ws4.h(str)) {
                vg4Var = new vg4(new so6(str));
            } else if (new File(str).canRead()) {
                vg4Var = new vg4(str);
            } else {
                openFileDescriptor = GlobalConfig.getAppContext().getContentResolver().openFileDescriptor(MediaUtilsV30.f(GlobalConfig.getAppContext().getApplicationContext(), str), CampaignEx.JSON_KEY_AD_R, null);
                try {
                    vg4Var = new vg4(new FileInputStream(openFileDescriptor.getFileDescriptor()));
                    return q(vg4Var, z, z2);
                } catch (Throwable th) {
                    parcelFileDescriptor = parcelFileDescriptor;
                    th = th;
                    try {
                        ProductionEnv.logException("MediaMetaException", new IllegalStateException("loadMetadataFromMp3File fail", th));
                        return null;
                    } finally {
                        gd3.a(parcelFileDescriptor);
                    }
                }
            }
            openFileDescriptor = null;
            return q(vg4Var, z, z2);
        } catch (Throwable th2) {
            th = th2;
            parcelFileDescriptor = null;
        }
    }

    public static MediaMetadataCompat q(vg4 vg4Var, boolean z, boolean z2) {
        String album;
        if (vg4Var == null) {
            return null;
        }
        MediaMetadataCompat.Builder builder = new MediaMetadataCompat.Builder();
        MediaMetadataCompat.Builder putString = builder.putString(MediaMetadataCompat.METADATA_KEY_TITLE, vg4Var.getTitle());
        String leadPerformer = vg4Var.getLeadPerformer();
        if (z) {
            leadPerformer = f(leadPerformer);
        }
        MediaMetadataCompat.Builder putString2 = putString.putString(MediaMetadataCompat.METADATA_KEY_ARTIST, leadPerformer);
        if (z) {
            album = e(vg4Var.getAlbum());
        } else {
            album = vg4Var.getAlbum();
        }
        putString2.putString(MediaMetadataCompat.METADATA_KEY_ALBUM, album).putLong(MediaMetadataCompat.METADATA_KEY_YEAR, vg4Var.getYear()).putLong(MediaMetadataCompat.METADATA_KEY_DURATION, vg4Var.getAudioDuration()).putString(MediaMetadataCompat.METADATA_KEY_GENRE, vg4Var.getMusicType()).putString(MediaMetadataCompat.METADATA_KEY_ALBUM_ART_URI, vg4Var.b("MP3-META Front Cover URL")).putString("com.snaptube.metadata.PROVIDER_ID", vg4Var.a("MP3-META Search Provider ID")).putString("com.snaptube.metadata.PROVIDER_NAME", vg4Var.a("MP3-META Search Provider Name")).putString("com.snaptube.metadata.PROVIDER_URI", vg4Var.b("MP3-META Search URL")).putString("com.snaptube.metadata.LYRIC_URI", vg4Var.b("MP3-META Lyric URL")).putString("com.snaptube.metadata.AUDIO_ID", vg4Var.a("M3P-META Audio ID")).putString("com.snaptube.metadata.SEARCH_RESULT", vg4Var.a("MP3-META Search Result")).putString("com.snaptube.metadata.REFERRER_URL", vg4Var.b("M3P-META Referrer URL"));
        if (!z2) {
            return builder.build();
        }
        AttachedPicture picture = vg4Var.getPicture(PictureType.FRONT_COVER);
        if (picture == null) {
            picture = vg4Var.getPicture(PictureType.OTHER);
        }
        if (picture != null) {
            byte[] image = picture.getImage();
            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(image, 0, image.length);
            if (decodeByteArray != null) {
                builder.putBitmap(MediaMetadataCompat.METADATA_KEY_ALBUM_ART, decodeByteArray);
            }
        }
        return builder.build();
    }

    public static MediaMetadataCompat.Builder r(String str, boolean z) {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        MediaMetadataCompat.Builder builder = new MediaMetadataCompat.Builder();
        try {
            if (new File(str).canRead()) {
                mediaMetadataRetriever.setDataSource(str);
            } else {
                mediaMetadataRetriever.setDataSource(GlobalConfig.getAppContext(), MediaUtilsV30.f(GlobalConfig.getAppContext().getApplicationContext(), str));
            }
            builder.putLong(MediaMetadataCompat.METADATA_KEY_DURATION, lc5.e(mediaMetadataRetriever.extractMetadata(9)) / 1000);
            String extractMetadata = mediaMetadataRetriever.extractMetadata(7);
            if (z && TextUtils.isEmpty(extractMetadata)) {
                extractMetadata = rh2.b(str);
            }
            String extractMetadata2 = mediaMetadataRetriever.extractMetadata(2);
            String extractMetadata3 = mediaMetadataRetriever.extractMetadata(1);
            MediaMetadataCompat.Builder putString = builder.putString(MediaMetadataCompat.METADATA_KEY_TITLE, extractMetadata);
            if (z) {
                extractMetadata2 = f(extractMetadata2);
            }
            MediaMetadataCompat.Builder putString2 = putString.putString(MediaMetadataCompat.METADATA_KEY_ARTIST, extractMetadata2).putString(MediaMetadataCompat.METADATA_KEY_AUTHOR, mediaMetadataRetriever.extractMetadata(3));
            if (z) {
                extractMetadata3 = e(extractMetadata3);
            }
            putString2.putString(MediaMetadataCompat.METADATA_KEY_ALBUM, extractMetadata3);
        } catch (Exception e) {
            ProductionEnv.logException("MediaMetaException", new IllegalStateException("loadMetadataFromVideoFile", e));
        }
        u(mediaMetadataRetriever);
        return builder;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0096, code lost:
        if (r0 == null) goto L11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [int] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v4, types: [o.rm2] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.support.v4.media.MediaMetadataCompat s(java.lang.String r5) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 23
            r2 = 0
            if (r0 < r1) goto La0
            o.rm2 r0 = new o.rm2     // Catch: java.lang.Throwable -> L86 java.lang.Exception -> L88
            r0.<init>()     // Catch: java.lang.Throwable -> L86 java.lang.Exception -> L88
            o.to6 r1 = new o.to6     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L84
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L84
            o.in4.a(r0, r1)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L84
            android.support.v4.media.MediaMetadataCompat$Builder r5 = new android.support.v4.media.MediaMetadataCompat$Builder     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L84
            r5.<init>()     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L84
            java.lang.String r1 = "android.media.metadata.TITLE"
            r3 = 7
            java.lang.String r3 = r0.extractMetadata(r3)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L84
            android.support.v4.media.MediaMetadataCompat$Builder r5 = r5.putString(r1, r3)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L84
            java.lang.String r1 = "android.media.metadata.ARTIST"
            r3 = 2
            java.lang.String r3 = r0.extractMetadata(r3)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L84
            java.lang.String r3 = f(r3)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L84
            android.support.v4.media.MediaMetadataCompat$Builder r5 = r5.putString(r1, r3)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L84
            java.lang.String r1 = "android.media.metadata.ALBUM"
            r3 = 1
            java.lang.String r3 = r0.extractMetadata(r3)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L84
            java.lang.String r3 = e(r3)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L84
            android.support.v4.media.MediaMetadataCompat$Builder r5 = r5.putString(r1, r3)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L84
            java.lang.String r1 = "android.media.metadata.YEAR"
            r3 = 8
            java.lang.Long r3 = b(r0, r3)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L84
            long r3 = r3.longValue()     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L84
            android.support.v4.media.MediaMetadataCompat$Builder r5 = r5.putLong(r1, r3)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L84
            java.lang.String r1 = "android.media.metadata.DURATION"
            r3 = 9
            java.lang.Long r3 = b(r0, r3)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L84
            long r3 = r3.longValue()     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L84
            android.support.v4.media.MediaMetadataCompat$Builder r5 = r5.putLong(r1, r3)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L84
            java.lang.String r1 = "android.media.metadata.GENRE"
            r3 = 6
            java.lang.String r3 = r0.extractMetadata(r3)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L84
            android.support.v4.media.MediaMetadataCompat$Builder r5 = r5.putString(r1, r3)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L84
            java.lang.String r1 = "android.media.metadata.ALBUM_ART_URI"
            r3 = 13
            java.lang.String r3 = r0.extractMetadata(r3)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L84
            android.support.v4.media.MediaMetadataCompat$Builder r5 = r5.putString(r1, r3)     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L84
            android.support.v4.media.MediaMetadataCompat r2 = r5.build()     // Catch: java.lang.Throwable -> L81 java.lang.Exception -> L84
        L7d:
            r0.release()
            goto L99
        L81:
            r5 = move-exception
            r2 = r0
            goto L9a
        L84:
            r5 = move-exception
            goto L8a
        L86:
            r5 = move-exception
            goto L9a
        L88:
            r5 = move-exception
            r0 = r2
        L8a:
            java.lang.String r1 = "MediaMetaException"
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L81
            java.lang.String r4 = "loadPrivateFileMetadata fail"
            r3.<init>(r4, r5)     // Catch: java.lang.Throwable -> L81
            com.snaptube.util.ProductionEnv.logException(r1, r3)     // Catch: java.lang.Throwable -> L81
            if (r0 == 0) goto L99
            goto L7d
        L99:
            return r2
        L9a:
            if (r2 == 0) goto L9f
            r2.release()
        L9f:
            throw r5
        La0:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: o.jn4.s(java.lang.String):android.support.v4.media.MediaMetadataCompat");
    }

    public static String t(String str) {
        return str.replaceAll("\u0084|[\\p{So}\\p{Cn}]", "");
    }

    public static void u(MediaMetadataRetriever mediaMetadataRetriever) {
        if (mediaMetadataRetriever == null) {
            return;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (IOException e) {
            ProductionEnv.throwExceptForDebugging("UnExpectedException", e);
        }
    }

    public static boolean v(MediaMetadataCompat mediaMetadataCompat, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String C = di2.C(str);
        if (MediaUtil.g(C)) {
            return x(mediaMetadataCompat, str);
        }
        if (!MediaUtil.f(C)) {
            return false;
        }
        return w(mediaMetadataCompat, str);
    }

    public static boolean w(MediaMetadataCompat mediaMetadataCompat, String str) {
        try {
            return A(mediaMetadataCompat, str);
        } catch (Throwable th) {
            ProductionEnv.printStacktrace(th);
            return false;
        }
    }

    public static boolean x(MediaMetadataCompat mediaMetadataCompat, String str) {
        if (mediaMetadataCompat != null && !TextUtils.isEmpty(str)) {
            try {
                vg4 c = c(str);
                C(mediaMetadataCompat, c);
                c.save();
                return true;
            } catch (Throwable th) {
                ProductionEnv.printStacktrace(th);
            }
        }
        return false;
    }

    public static void y(MediaMetadataCompat mediaMetadataCompat, String str) {
        String C = di2.C(str);
        if (MediaUtil.g(C)) {
            B(mediaMetadataCompat, str);
        } else if (MediaUtil.f(C)) {
            z(mediaMetadataCompat, str);
        } else {
            throw new IllegalArgumentException("unknown message type:" + str);
        }
    }

    public static void z(MediaMetadataCompat mediaMetadataCompat, String str) {
        if (mediaMetadataCompat != null && !TextUtils.isEmpty(str)) {
            A(mediaMetadataCompat, str);
            return;
        }
        throw new IllegalArgumentException("failed to save meta to m4a, meta is " + mediaMetadataCompat + ", filePath:" + str);
    }
}
