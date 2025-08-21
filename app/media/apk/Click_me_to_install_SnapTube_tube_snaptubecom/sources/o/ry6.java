package o;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.taskManager.datasets.TaskInfo;
/* loaded from: classes4.dex */
public abstract class ry6 implements MultiItemEntity {
    public static final a b = new a(null);
    public int a;

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: o.ry6$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public /* synthetic */ class C0561a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[TaskInfo.ContentType.values().length];
                try {
                    iArr[TaskInfo.ContentType.AUDIO.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[TaskInfo.ContentType.VIDEO.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[TaskInfo.ContentType.IMAGE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                a = iArr;
            }
        }

        public a() {
        }

        public final int a(TaskInfo.ContentType contentType) {
            cr3.f(contentType, "type");
            int i = C0561a.a[contentType.ordinal()];
            if (i == 1) {
                return 2;
            }
            if (i != 2) {
                if (i != 3) {
                    return 5;
                }
                return 4;
            }
            return 3;
        }

        public final int b(int i) {
            if (i == 2) {
                return 2;
            }
            return 3;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends ry6 {
        public final String c;
        public final int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, int i) {
            super(null);
            cr3.f(str, "queryString");
            this.c = str;
            this.d = i;
        }

        public final String c() {
            return this.c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (cr3.a(this.c, bVar.c) && this.d == bVar.d) {
                return true;
            }
            return false;
        }

        @Override // com.chad.library.adapter.base.entity.MultiItemEntity
        public int getItemType() {
            return this.d;
        }

        public int hashCode() {
            return (this.c.hashCode() * 31) + this.d;
        }

        public String toString() {
            String str = this.c;
            int i = this.d;
            return "Empty(queryString=" + str + ", itemType=" + i + ")";
        }

        public /* synthetic */ b(String str, int i, int i2, nf1 nf1Var) {
            this(str, (i2 & 2) != 0 ? 6 : i);
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends ry6 {
        public final String c;
        public final int d;

        public /* synthetic */ c(String str, int i, int i2, nf1 nf1Var) {
            this(str, (i2 & 2) != 0 ? 7 : i);
        }

        public final String c() {
            return this.c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (cr3.a(this.c, cVar.c) && this.d == cVar.d) {
                return true;
            }
            return false;
        }

        @Override // com.chad.library.adapter.base.entity.MultiItemEntity
        public int getItemType() {
            return this.d;
        }

        public int hashCode() {
            return (this.c.hashCode() * 31) + this.d;
        }

        public String toString() {
            String str = this.c;
            int i = this.d;
            return "Footer(queryString=" + str + ", itemType=" + i + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, int i) {
            super(null);
            cr3.f(str, "queryString");
            this.c = str;
            this.d = i;
        }
    }

    /* loaded from: classes4.dex */
    public static final class d extends ry6 {
        public final int c;
        public final IMediaFile d;
        public final TaskInfo e;
        public final Long f;
        public final String g;
        public final long h;
        public final String i;
        public final String j;
        public final long k;
        public final String l;

        public /* synthetic */ d(int i, IMediaFile iMediaFile, TaskInfo taskInfo, int i2, nf1 nf1Var) {
            this(i, (i2 & 2) != 0 ? null : iMediaFile, (i2 & 4) != 0 ? null : taskInfo);
        }

        public final String c() {
            return this.j;
        }

        public final long d() {
            return this.k;
        }

        public final long e() {
            return this.h;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (this.c == dVar.c && cr3.a(this.d, dVar.d) && cr3.a(this.e, dVar.e)) {
                return true;
            }
            return false;
        }

        public final Long f() {
            return this.f;
        }

        public final IMediaFile g() {
            return this.d;
        }

        @Override // com.chad.library.adapter.base.entity.MultiItemEntity
        public int getItemType() {
            return this.c;
        }

        public final String h() {
            return this.l;
        }

        public int hashCode() {
            int hashCode;
            int i = this.c * 31;
            IMediaFile iMediaFile = this.d;
            int i2 = 0;
            if (iMediaFile == null) {
                hashCode = 0;
            } else {
                hashCode = iMediaFile.hashCode();
            }
            int i3 = (i + hashCode) * 31;
            TaskInfo taskInfo = this.e;
            if (taskInfo != null) {
                i2 = taskInfo.hashCode();
            }
            return i3 + i2;
        }

        public final TaskInfo i() {
            return this.e;
        }

        public final String j() {
            return this.g;
        }

        public String toString() {
            int i = this.c;
            IMediaFile iMediaFile = this.d;
            TaskInfo taskInfo = this.e;
            return "Item(itemType=" + i + ", mf=" + iMediaFile + ", taskInfo=" + taskInfo + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0042  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0047  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0058  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x0078  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public d(int r6, com.snaptube.media.model.IMediaFile r7, com.snaptube.taskManager.datasets.TaskInfo r8) {
            /*
                r5 = this;
                r0 = 0
                r5.<init>(r0)
                r5.c = r6
                r5.d = r7
                r5.e = r8
                if (r7 == 0) goto L15
                long r1 = r7.getId()
            L10:
                java.lang.Long r6 = java.lang.Long.valueOf(r1)
                goto L1b
            L15:
                if (r8 == 0) goto L1a
                long r1 = r8.a
                goto L10
            L1a:
                r6 = r0
            L1b:
                r5.f = r6
                if (r7 == 0) goto L25
                java.lang.String r6 = r7.getTitle()
                if (r6 != 0) goto L2d
            L25:
                if (r8 == 0) goto L2c
                java.lang.String r6 = r8.t()
                goto L2d
            L2c:
                r6 = r0
            L2d:
                r5.g = r6
                r1 = 0
                if (r7 == 0) goto L38
                long r3 = r7.v0()
                goto L3e
            L38:
                if (r8 == 0) goto L3d
                long r3 = r8.d
                goto L3e
            L3d:
                r3 = r1
            L3e:
                r5.h = r3
                if (r7 == 0) goto L47
                java.lang.String r6 = r7.e0()
                goto L48
            L47:
                r6 = r0
            L48:
                if (r6 != 0) goto L4c
                java.lang.String r6 = ""
            L4c:
                r5.i = r6
                if (r7 == 0) goto L56
                java.lang.String r6 = r7.L()
                if (r6 != 0) goto L5c
            L56:
                if (r8 == 0) goto L5b
                java.lang.String r6 = r8.l
                goto L5c
            L5b:
                r6 = r0
            L5c:
                r5.j = r6
                if (r7 == 0) goto L65
                long r1 = r7.getDuration()
                goto L69
            L65:
                if (r8 == 0) goto L69
                long r1 = r8.s
            L69:
                r5.k = r1
                if (r7 == 0) goto L76
                java.lang.String r6 = r7.z()
                if (r6 != 0) goto L74
                goto L76
            L74:
                r0 = r6
                goto L8f
            L76:
                if (r8 == 0) goto L8f
                boolean r6 = r8.G
                if (r6 == 0) goto L8a
                java.lang.String r6 = r8.M
                if (r6 == 0) goto L8a
                int r6 = r6.length()
                if (r6 != 0) goto L87
                goto L8a
            L87:
                java.lang.String r6 = r8.M
                goto L74
            L8a:
                java.lang.String r6 = r8.i()
                goto L74
            L8f:
                r5.l = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: o.ry6.d.<init>(int, com.snaptube.media.model.IMediaFile, com.snaptube.taskManager.datasets.TaskInfo):void");
        }
    }

    /* loaded from: classes4.dex */
    public static final class e extends ry6 {
        public final int c;
        public final int d;

        public e(int i, int i2) {
            super(null);
            this.c = i;
            this.d = i2;
        }

        public final int c() {
            return this.c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            if (this.c == eVar.c && this.d == eVar.d) {
                return true;
            }
            return false;
        }

        @Override // com.chad.library.adapter.base.entity.MultiItemEntity
        public int getItemType() {
            return this.d;
        }

        public int hashCode() {
            return (this.c * 31) + this.d;
        }

        public String toString() {
            int i = this.c;
            int i2 = this.d;
            return "Title(textId=" + i + ", itemType=" + i2 + ")";
        }

        public /* synthetic */ e(int i, int i2, int i3, nf1 nf1Var) {
            this(i, (i3 & 2) != 0 ? 1 : i2);
        }
    }

    public ry6() {
    }

    public final int a() {
        return this.a;
    }

    public final void b(int i) {
        this.a = i;
    }

    public /* synthetic */ ry6(nf1 nf1Var) {
        this();
    }
}
