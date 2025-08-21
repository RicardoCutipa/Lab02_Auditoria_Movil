package o;

import com.snaptube.premium.R;
import com.snaptube.taskManager.FfmpegTaskScheduler;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import o.oc3;
/* loaded from: classes4.dex */
public class pc2 extends n50 {
    public gx7 d;
    public String e;
    public String f;
    public int g;
    public long h;

    /* loaded from: classes4.dex */
    public class a implements FfmpegTaskScheduler.f {
        public final /* synthetic */ oc3.a a;

        /* renamed from: o.pc2$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class RunnableC0550a implements Runnable {
            public final /* synthetic */ FfmpegTaskScheduler.Status a;

            public RunnableC0550a(FfmpegTaskScheduler.Status status) {
                this.a = status;
            }

            @Override // java.lang.Runnable
            public void run() {
                switch (b.a[this.a.ordinal()]) {
                    case 1:
                        pc2.this.d.m0(0, pc2.this.b.getResources().getString(R.string.converting), true);
                        return;
                    case 2:
                        pc2.this.d.l0(pc2.this.b.getResources().getString(R.string.downloading_codec_plugin), true);
                        return;
                    case 3:
                        pc2.this.d.l0(pc2.this.b.getResources().getString(R.string.converting), true);
                        return;
                    case 4:
                        TaskInfoDBUtils.h1(pc2.this.d.I().a, TaskInfo.TaskStatus.PAUSED);
                        return;
                    case 5:
                        pc2.this.d.B();
                        q48.m(pc2.this.b, pc2.this.b.getResources().getString(R.string.convert_media_file_warning));
                        return;
                    case 6:
                        oc3.a aVar = a.this.a;
                        if (aVar != null) {
                            aVar.a(true, "ffmpeg process m4a to mp3 succ");
                            return;
                        }
                        return;
                    case 7:
                        oc3.a aVar2 = a.this.a;
                        if (aVar2 != null) {
                            aVar2.a(false, "ffmpeg process m4a to mp3 fail");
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
            public final /* synthetic */ int a;
            public final /* synthetic */ String b;

            public b(int i, String str) {
                this.a = i;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                pc2.this.d.m0(this.a, this.b, true);
            }
        }

        public a(oc3.a aVar) {
            this.a = aVar;
        }

        @Override // com.snaptube.taskManager.FfmpegTaskScheduler.f
        public void a(int i) {
            pc2.this.a.post(new b(i, pc2.this.b.getString(R.string.converting)));
        }

        @Override // com.snaptube.taskManager.FfmpegTaskScheduler.f
        public TaskInfo b() {
            return pc2.this.d.I();
        }

        @Override // com.snaptube.taskManager.FfmpegTaskScheduler.f
        public void c(FfmpegTaskScheduler.Status status, String str) {
            pc2.this.a.post(new RunnableC0550a(status));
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

    public pc2(gx7 gx7Var, String str, String str2, int i) {
        this.d = gx7Var;
        this.e = str;
        this.f = str2;
        this.g = i;
    }

    @Override // o.oc3
    public void a(oc3.a aVar) {
        this.h = FfmpegTaskScheduler.y().w(this.e, this.f, this.g, new a(aVar));
    }

    @Override // o.oc3
    public void b() {
        if (this.h > 0) {
            FfmpegTaskScheduler.y().n(this.h);
            this.h = -1L;
        }
    }
}
