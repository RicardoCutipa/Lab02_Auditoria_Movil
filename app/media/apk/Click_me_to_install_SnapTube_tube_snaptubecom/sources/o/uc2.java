package o;

import com.snaptube.premium.R;
import com.snaptube.taskManager.FfmpegTaskScheduler;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import o.oc3;
/* loaded from: classes4.dex */
public class uc2 extends n50 {
    public String d;
    public String e;
    public String f;
    public gx7 g;
    public int h;

    /* loaded from: classes4.dex */
    public class a implements FfmpegTaskScheduler.f {
        public final /* synthetic */ oc3.a a;

        /* renamed from: o.uc2$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class RunnableC0567a implements Runnable {
            public final /* synthetic */ FfmpegTaskScheduler.Status a;

            public RunnableC0567a(FfmpegTaskScheduler.Status status) {
                this.a = status;
            }

            @Override // java.lang.Runnable
            public void run() {
                switch (b.a[this.a.ordinal()]) {
                    case 1:
                        uc2.this.g.m0(0, uc2.this.b.getResources().getString(R.string.converting), true);
                        return;
                    case 2:
                        uc2.this.g.l0(uc2.this.b.getResources().getString(R.string.downloading_codec_plugin), true);
                        return;
                    case 3:
                        uc2.this.g.l0(uc2.this.b.getResources().getString(R.string.converting), true);
                        return;
                    case 4:
                        TaskInfoDBUtils.t(uc2.this.g.I().a, TaskInfo.TaskStatus.PAUSED);
                        return;
                    case 5:
                        uc2.this.g.B();
                        q48.m(uc2.this.b, uc2.this.b.getResources().getString(R.string.convert_media_file_warning));
                        return;
                    case 6:
                        uc2.this.h = 0;
                        oc3.a aVar = a.this.a;
                        if (aVar != null) {
                            aVar.a(true, "success");
                            return;
                        }
                        return;
                    case 7:
                        oc3.a aVar2 = a.this.a;
                        if (aVar2 != null) {
                            aVar2.a(false, "ffmpeg process fail");
                            return;
                        }
                        return;
                    default:
                        return;
                }
            }
        }

        /* loaded from: classes4.dex */
        public class b implements Runnable {
            public final /* synthetic */ String a;

            public b(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                uc2.this.g.m0(uc2.this.h, this.a, true);
            }
        }

        public a(oc3.a aVar) {
            this.a = aVar;
        }

        @Override // com.snaptube.taskManager.FfmpegTaskScheduler.f
        public void a(int i) {
            uc2 uc2Var = uc2.this;
            uc2Var.h = kd2.b(i, uc2Var.h);
            uc2.this.a.post(new b(uc2.this.b.getString(R.string.converting)));
        }

        @Override // com.snaptube.taskManager.FfmpegTaskScheduler.f
        public TaskInfo b() {
            return uc2.this.g.I();
        }

        @Override // com.snaptube.taskManager.FfmpegTaskScheduler.f
        public void c(FfmpegTaskScheduler.Status status, String str) {
            uc2.this.a.post(new RunnableC0567a(status));
        }
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[FfmpegTaskScheduler.Status.values().length];
            a = iArr;
            try {
                iArr[FfmpegTaskScheduler.Status.PENDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[FfmpegTaskScheduler.Status.WAITING_FOR_CODEC_PLUGIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[FfmpegTaskScheduler.Status.RUNNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[FfmpegTaskScheduler.Status.PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[FfmpegTaskScheduler.Status.WARNING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[FfmpegTaskScheduler.Status.SUCCESS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[FfmpegTaskScheduler.Status.FAILED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[FfmpegTaskScheduler.Status.CANCELED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public uc2(gx7 gx7Var, String str, String str2, String str3) {
        this.g = gx7Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
    }

    @Override // o.oc3
    public void a(oc3.a aVar) {
        this.c = FfmpegTaskScheduler.y().t(this.e, this.d, this.f, new a(aVar));
    }

    @Override // o.oc3
    public void b() {
        if (this.c > 0) {
            FfmpegTaskScheduler.y().n(this.c);
            this.c = -1L;
        }
    }
}
