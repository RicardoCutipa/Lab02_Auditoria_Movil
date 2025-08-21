package g0;
/* compiled from: WorkNameDao_Impl.java */
/* loaded from: classes.dex */
public final class l implements k {

    /* renamed from: a  reason: collision with root package name */
    public final p.h f1445a;

    /* renamed from: b  reason: collision with root package name */
    public final a f1446b;

    /* compiled from: WorkNameDao_Impl.java */
    /* loaded from: classes.dex */
    public class a extends p.b<j> {
        public a(p.h hVar) {
            super(hVar);
        }

        @Override // p.m
        public final String b() {
            return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // p.b
        public final void d(t.e eVar, j jVar) {
            j jVar2 = jVar;
            String str = jVar2.f1443a;
            if (str == null) {
                eVar.F(1);
            } else {
                eVar.G(1, str);
            }
            String str2 = jVar2.f1444b;
            if (str2 == null) {
                eVar.F(2);
            } else {
                eVar.G(2, str2);
            }
        }
    }

    public l(p.h hVar) {
        this.f1445a = hVar;
        this.f1446b = new a(hVar);
    }
}
