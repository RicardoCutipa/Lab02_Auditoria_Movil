package o;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.phoenix.download.DownloadInfo;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.download.rpc.DownloadConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
/* loaded from: classes3.dex */
public abstract class dd1 {
    public static final String a = "dd1";

    /* loaded from: classes3.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[DownloadInfo.ContentType.values().length];
            c = iArr;
            try {
                iArr[DownloadInfo.ContentType.APP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[DownloadInfo.ContentType.AUDIO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                c[DownloadInfo.ContentType.VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                c[DownloadInfo.ContentType.VIDEO_YOUTUBE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                c[DownloadInfo.ContentType.IMAGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                c[DownloadInfo.ContentType.COMIC.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                c[DownloadInfo.ContentType.PATCH.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                c[DownloadInfo.ContentType.MISC.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                c[DownloadInfo.ContentType.DATA_PACKET.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                c[DownloadInfo.ContentType.CAPTION.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                c[DownloadInfo.ContentType.EXTENSION.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                c[DownloadInfo.ContentType.LYRIC.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                c[DownloadInfo.ContentType.UNKNOWN.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            int[] iArr2 = new int[DownloadConstants.ResourceType.values().length];
            b = iArr2;
            try {
                iArr2[DownloadConstants.ResourceType.APP.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                b[DownloadConstants.ResourceType.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                b[DownloadConstants.ResourceType.COMIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                b[DownloadConstants.ResourceType.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                b[DownloadConstants.ResourceType.MISC.ordinal()] = 5;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                b[DownloadConstants.ResourceType.MUSIC.ordinal()] = 6;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                b[DownloadConstants.ResourceType.PATCH.ordinal()] = 7;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                b[DownloadConstants.ResourceType.DATA_PACKET.ordinal()] = 8;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                b[DownloadConstants.ResourceType.VIDEO_YOUTUBE.ordinal()] = 9;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                b[DownloadConstants.ResourceType.EXTENSION.ordinal()] = 10;
            } catch (NoSuchFieldError unused23) {
            }
            int[] iArr3 = new int[DownloadInfo.Status.values().length];
            a = iArr3;
            try {
                iArr3[DownloadInfo.Status.CREATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                a[DownloadInfo.Status.DELETED.ordinal()] = 2;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                a[DownloadInfo.Status.CANCELED.ordinal()] = 3;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                a[DownloadInfo.Status.DOWNLOADING.ordinal()] = 4;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                a[DownloadInfo.Status.PAUSED.ordinal()] = 5;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                a[DownloadInfo.Status.SUCCESS.ordinal()] = 6;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                a[DownloadInfo.Status.FAILED.ordinal()] = 7;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                a[DownloadInfo.Status.PENDING.ordinal()] = 8;
            } catch (NoSuchFieldError unused31) {
            }
        }
    }

    public static String a(long j) {
        float f = (float) j;
        if (f < 1024.0f) {
            return f(R.string.byte_per_s, Long.valueOf(j));
        }
        long j2 = f / 1024.0f;
        float f2 = (float) j2;
        if (f2 < 1024.0f) {
            return f(R.string.kilo_byte_per_s, Long.valueOf(j2));
        }
        return f(R.string.mega_byte_per_s, Float.valueOf(f2 / 1024.0f));
    }

    public static DownloadInfo.ContentType b(DownloadConstants.ResourceType resourceType) {
        if (resourceType == null) {
            ProductionEnv.d(a, "catch a null resource type");
            return DownloadInfo.ContentType.UNKNOWN;
        }
        switch (a.b[resourceType.ordinal()]) {
            case 1:
                return DownloadInfo.ContentType.APP;
            case 2:
                return DownloadInfo.ContentType.VIDEO;
            case 3:
                return DownloadInfo.ContentType.COMIC;
            case 4:
                return DownloadInfo.ContentType.IMAGE;
            case 5:
                return DownloadInfo.ContentType.MISC;
            case 6:
                return DownloadInfo.ContentType.AUDIO;
            case 7:
                return DownloadInfo.ContentType.PATCH;
            case 8:
                return DownloadInfo.ContentType.DATA_PACKET;
            case 9:
                return DownloadInfo.ContentType.VIDEO_YOUTUBE;
            case 10:
                return DownloadInfo.ContentType.EXTENSION;
            default:
                return DownloadInfo.ContentType.UNKNOWN;
        }
    }

    public static DownloadInfo.Status c(int i) {
        if (i != 189) {
            if (i != 200) {
                if (i != 3003) {
                    if (i != 196 && i != 197) {
                        if (i != 299) {
                            if (i != 300) {
                                switch (i) {
                                    case 191:
                                        return DownloadInfo.Status.PENDING;
                                    case PsExtractor.AUDIO_STREAM /* 192 */:
                                        return DownloadInfo.Status.DOWNLOADING;
                                    case 193:
                                        break;
                                    default:
                                        return DownloadInfo.Status.FAILED;
                                }
                            } else {
                                return DownloadInfo.Status.DELETED;
                            }
                        } else {
                            return DownloadInfo.Status.CANCELED;
                        }
                    }
                    return DownloadInfo.Status.PAUSED;
                }
                return DownloadInfo.Status.PENDING;
            }
            return DownloadInfo.Status.SUCCESS;
        }
        return DownloadInfo.Status.CREATED;
    }

    public static DownloadConstants.ResourceType d(DownloadInfo.ContentType contentType) {
        if (contentType == null) {
            ProductionEnv.d(a, "catch a null content type");
            return DownloadConstants.ResourceType.UNKNOWN;
        }
        switch (a.c[contentType.ordinal()]) {
            case 1:
                return DownloadConstants.ResourceType.APP;
            case 2:
                return DownloadConstants.ResourceType.MUSIC;
            case 3:
                return DownloadConstants.ResourceType.VIDEO;
            case 4:
                return DownloadConstants.ResourceType.VIDEO_YOUTUBE;
            case 5:
                return DownloadConstants.ResourceType.IMAGE;
            case 6:
                return DownloadConstants.ResourceType.COMIC;
            case 7:
                return DownloadConstants.ResourceType.PATCH;
            case 8:
                return DownloadConstants.ResourceType.MISC;
            case 9:
                return DownloadConstants.ResourceType.DATA_PACKET;
            case 10:
                return DownloadConstants.ResourceType.CAPTION;
            case 11:
                return DownloadConstants.ResourceType.EXTENSION;
            case 12:
                return DownloadConstants.ResourceType.LYRIC;
            default:
                return DownloadConstants.ResourceType.UNKNOWN;
        }
    }

    public static List e(DownloadInfo.Status status) {
        if (status == null) {
            ProductionEnv.d(a, "null status");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        switch (a.a[status.ordinal()]) {
            case 1:
                arrayList.add(Integer.valueOf((int) PsExtractor.PRIVATE_STREAM_1));
                break;
            case 2:
                arrayList.add(300);
                break;
            case 3:
                arrayList.add(299);
            case 4:
                arrayList.add(Integer.valueOf((int) PsExtractor.AUDIO_STREAM));
                break;
            case 5:
                arrayList.add(197);
                arrayList.add(196);
                arrayList.add(193);
                break;
            case 6:
                arrayList.add(200);
                break;
            case 7:
                arrayList.add(491);
                arrayList.add(485);
                arrayList.add(486);
                arrayList.add(474);
                arrayList.add(1000);
                arrayList.add(1001);
                arrayList.add(492);
                arrayList.add(476);
                arrayList.add(498);
                arrayList.add(499);
                arrayList.add(473);
                arrayList.add(477);
                arrayList.add(479);
                arrayList.add(480);
                arrayList.add(481);
                arrayList.add(482);
                arrayList.add(497);
                arrayList.add(Integer.valueOf((int) PglCryptUtils.LOAD_SO_FAILED));
                break;
            case 8:
                arrayList.add(191);
                break;
            default:
                ProductionEnv.d(a, "Catch an unknown status type");
                break;
        }
        return arrayList;
    }

    public static String f(int i, Object obj) {
        return String.format(Locale.ENGLISH, PhoenixApplication.y().getString(i), obj);
    }
}
