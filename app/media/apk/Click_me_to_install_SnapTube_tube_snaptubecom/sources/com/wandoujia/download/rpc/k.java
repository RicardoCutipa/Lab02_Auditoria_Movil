package com.wandoujia.download.rpc;

import com.snaptube.taskManager.FfmpegTaskScheduler;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.util.ProductionEnv;
import java.io.File;
import o.di2;
import o.kd2;
import o.nf1;
/* loaded from: classes4.dex */
public final class k {
    public static final b d = new b(null);
    public final a a;
    public final TaskInfo b = new TaskInfo(TaskInfo.TaskType.UNKNOWN);
    public long c = -1;

    /* loaded from: classes4.dex */
    public interface a {
        void a(String str);

        void b(float f);

        void e();
    }

    /* loaded from: classes4.dex */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class c implements FfmpegTaskScheduler.f {
        public int a;
        public final /* synthetic */ File c;
        public final /* synthetic */ File d;
        public final /* synthetic */ String e;

        /* loaded from: classes4.dex */
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[FfmpegTaskScheduler.Status.values().length];
                try {
                    iArr[FfmpegTaskScheduler.Status.RUNNING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[FfmpegTaskScheduler.Status.SUCCESS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[FfmpegTaskScheduler.Status.FAILED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[FfmpegTaskScheduler.Status.CANCELED.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                a = iArr;
            }
        }

        public c(File file, File file2, String str) {
            this.c = file;
            this.d = file2;
            this.e = str;
        }

        @Override // com.snaptube.taskManager.FfmpegTaskScheduler.f
        public void a(int i) {
            int b = kd2.b(0, this.a);
            this.a = b;
            float f = b / 100.0f;
            ProductionEnv.d("TsCombineDelegate", "onProgress progress " + f);
            a aVar = k.this.a;
            if (aVar != null) {
                aVar.b(f);
            }
        }

        @Override // com.snaptube.taskManager.FfmpegTaskScheduler.f
        public TaskInfo b() {
            return k.this.b;
        }

        @Override // com.snaptube.taskManager.FfmpegTaskScheduler.f
        public void c(FfmpegTaskScheduler.Status status, String str) {
            String str2;
            int i;
            a aVar;
            if (status != null) {
                str2 = status.name();
            } else {
                str2 = null;
            }
            ProductionEnv.d("TsCombineDelegate", "onStatusChanged " + str2 + " details = " + str);
            if (status == null) {
                i = -1;
            } else {
                i = a.a[status.ordinal()];
            }
            if (i == 1) {
                a aVar2 = k.this.a;
                if (aVar2 != null) {
                    aVar2.b(0.0f);
                }
            } else if (i != 2) {
                if ((i == 3 || i == 4) && (aVar = k.this.a) != null) {
                    aVar.a(str);
                }
            } else {
                if (this.c.exists()) {
                    this.c.delete();
                }
                di2.W(this.d.getAbsolutePath(), this.e);
                a aVar3 = k.this.a;
                if (aVar3 != null) {
                    aVar3.e();
                }
            }
        }
    }

    public k(a aVar) {
        this.a = aVar;
    }

    public final void c() {
        if (this.c > 0) {
            FfmpegTaskScheduler.y().n(this.c);
            this.c = -1L;
        }
    }

    public final void d(String str, String str2) {
        if (!di2.v(str)) {
            a aVar = this.a;
            if (aVar != null) {
                aVar.a("tsFileList not exist");
            }
        } else if (str2 != null && str2.length() != 0) {
            c();
            File file = new File(str2);
            File file2 = new File(file.getParentFile(), "output_temp.ts");
            this.c = FfmpegTaskScheduler.y().v(str, file2.getAbsolutePath(), new c(file, file2, str2));
        } else {
            a aVar2 = this.a;
            if (aVar2 != null) {
                aVar2.a("outputFilePath isNullOrEmpty");
            }
        }
    }
}
