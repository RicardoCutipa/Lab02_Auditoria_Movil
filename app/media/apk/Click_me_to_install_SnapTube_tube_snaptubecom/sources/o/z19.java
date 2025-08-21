package o;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.ImageView;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.phoenix.download.DownloadInfo;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.share.GenericFileProvider;
import com.snaptube.premium.whatsapp.WhatsAppStatusHelper;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.TimeUnit;
/* loaded from: classes4.dex */
public class z19 {
    public static String a = "";
    public static boolean b = true;

    /* loaded from: classes4.dex */
    public class a implements TaskInfoDBUtils.n {
        public final /* synthetic */ Context a;
        public final /* synthetic */ boolean b;

        /* renamed from: o.z19$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class RunnableC0581a implements Runnable {
            public RunnableC0581a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                q48.l(a.this.a, R.string.toast_file_exist);
            }
        }

        public a(Context context, boolean z) {
            this.a = context;
            this.b = z;
        }

        @Override // com.snaptube.taskManager.provider.TaskInfoDBUtils.n
        public void a(TaskInfoDBUtils.m mVar) {
            if (this.a != null && this.b && mVar != null && mVar.a) {
                q18.c(new RunnableC0581a());
            }
        }
    }

    public static void a(Context context, Card card, boolean z, String str) {
        DownloadInfo.ContentType contentType;
        String y;
        TaskInfo.ContentType contentType2;
        if (card == null) {
            return;
        }
        String l = l(card);
        if (!new File(l).exists()) {
            return;
        }
        TaskInfo.ContentType contentType3 = TaskInfo.ContentType.VIDEO;
        if (k(card) == 2) {
            contentType = DownloadInfo.ContentType.VIDEO;
            y = q99.y("", q99.E(MimeTypes.VIDEO_MP4));
            contentType2 = TaskInfo.ContentType.VIDEO;
        } else if (k(card) == 1) {
            contentType = DownloadInfo.ContentType.IMAGE;
            y = q99.y("", q99.E("image/jpeg"));
            contentType2 = TaskInfo.ContentType.IMAGE;
        } else {
            return;
        }
        TaskInfo taskInfo = new TaskInfo(TaskInfo.TaskType.TASK_WHATSAPP);
        taskInfo.f487o = l;
        taskInfo.w = WhatsAppStatusHelper.b(l);
        taskInfo.k = j(card);
        taskInfo.l = d(card);
        taskInfo.r = contentType;
        taskInfo.B = contentType2;
        taskInfo.x = true;
        taskInfo.f487o = l;
        taskInfo.p = "dl_whatsapp_status";
        taskInfo.s = e(card) / 1000;
        taskInfo.d = new File(l).length();
        taskInfo.L("position_source", str);
        taskInfo.L("from", j19.a);
        taskInfo.L("card_pos", Integer.valueOf(g(card)));
        taskInfo.L("media_count", Integer.valueOf(c(card)));
        taskInfo.L("file_history_time", Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - i(card))));
        String P = q99.P(new File(l).getName());
        taskInfo.P(y + File.separator + P);
        TaskInfoDBUtils.l(taskInfo, null, y, taskInfo.k, new a(context, z));
        Card.Builder newBuilder = card.newBuilder();
        newBuilder.annotation.remove(ri0.c(card, 20077));
        newBuilder.annotation.add(ei0.o(20077, 1));
        RxBus.d().i(new RxBus.d(1087, z ? 1 : 0, card, newBuilder.build()));
    }

    public static uq8 b(ImageView imageView) {
        int i;
        int i2;
        int[] iArr = new int[2];
        if (imageView != null) {
            imageView.getLocationOnScreen(iArr);
            i = imageView.getWidth();
            i2 = imageView.getHeight();
        } else {
            i = 0;
            i2 = 0;
        }
        return new uq8("", i, i2, iArr[0], iArr[1], 1, m(imageView));
    }

    public static int c(Card card) {
        CardAnnotation c = ri0.c(card, Sdk.SDKError.Reason.AD_NO_FILL_VALUE);
        if (c == null) {
            return 0;
        }
        return c.intValue.intValue();
    }

    public static String d(Card card) {
        CardAnnotation c = ri0.c(card, 20002);
        if (c == null) {
            return "";
        }
        return c.stringValue;
    }

    public static long e(Card card) {
        CardAnnotation c = ri0.c(card, 20004);
        if (c != null) {
            try {
            } catch (Exception unused) {
                return 0L;
            }
        }
        return Long.valueOf(c.stringValue).longValue();
    }

    public static String f(Card card) {
        return e08.q(e(card));
    }

    public static int g(Card card) {
        CardAnnotation c = ri0.c(card, 20034);
        if (c == null) {
            return -1;
        }
        return c.intValue.intValue();
    }

    public static boolean h(Card card) {
        CardAnnotation c = ri0.c(card, 20077);
        if (c != null && c.intValue.intValue() > 0) {
            return true;
        }
        return false;
    }

    public static long i(Card card) {
        CardAnnotation c = ri0.c(card, 11);
        if (c == null) {
            return 0L;
        }
        return c.longValue.longValue();
    }

    public static String j(Card card) {
        CardAnnotation c = ri0.c(card, Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE);
        if (c == null) {
            return "";
        }
        return c.stringValue;
    }

    public static int k(Card card) {
        CardAnnotation c = ri0.c(card, 20076);
        if (c == null) {
            return 0;
        }
        return c.intValue.intValue();
    }

    public static String l(Card card) {
        CardAnnotation c = ri0.c(card, 20018);
        if (c == null) {
            return "";
        }
        return c.stringValue;
    }

    public static Bitmap m(ImageView imageView) {
        Drawable drawable;
        if (imageView != null) {
            drawable = imageView.getDrawable();
        } else {
            drawable = null;
        }
        try {
            if (drawable instanceof BitmapDrawable) {
                return ((BitmapDrawable) drawable).getBitmap();
            }
            if (imageView == null) {
                return null;
            }
            Bitmap createBitmap = Bitmap.createBitmap(imageView.getWidth(), imageView.getHeight(), Bitmap.Config.RGB_565);
            imageView.draw(new Canvas(createBitmap));
            return createBitmap;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String n(Context context) {
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        if (!b) {
            return null;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(Config.w2(), 0);
            if (packageInfo != null) {
                String str = packageInfo.versionName;
                a = str;
                return str;
            }
        } catch (Exception unused) {
            b = false;
        }
        return null;
    }

    public static boolean o(String str) {
        if (TextUtils.isEmpty(str) || !new File(str).exists()) {
            return true;
        }
        try {
            str = q99.M(str);
        } catch (NoSuchAlgorithmException e) {
            ProductionEnv.throwExceptForDebugging(e);
        }
        return TaskInfoDBUtils.S0(str);
    }

    public static void p(Context context, Card card) {
        if (context != null && card != null) {
            try {
                Intent intent = new Intent();
                int k = k(card);
                if (k == 1) {
                    intent.setType("image/*");
                } else if (k == 2) {
                    intent.setType("video/*");
                } else {
                    return;
                }
                File file = new File(l(card));
                if (!file.exists()) {
                    q48.l(context, R.string.error_msg_file_not_exists);
                    return;
                }
                Uri c = GenericFileProvider.c(context, file);
                intent.setAction("android.intent.action.SEND");
                intent.setPackage(Config.w2());
                intent.putExtra("android.intent.extra.STREAM", c);
                intent.addFlags(1);
                context.startActivity(intent);
            } catch (Exception unused) {
            }
        }
    }
}
