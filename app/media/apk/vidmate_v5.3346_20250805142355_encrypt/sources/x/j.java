package x;

import androidx.work.OverwritingInputMerger;
import androidx.work.impl.workers.DiagnosticsWorker;
import x.o;
/* compiled from: OneTimeWorkRequest.java */
/* loaded from: classes.dex */
public final class j extends o {

    /* compiled from: OneTimeWorkRequest.java */
    /* loaded from: classes.dex */
    public static final class a extends o.a<a, j> {
        public a() {
            super(DiagnosticsWorker.class);
            this.f4630b.f1454d = OverwritingInputMerger.class.getName();
        }

        @Override // x.o.a
        public final j b() {
            return new j(this);
        }

        @Override // x.o.a
        public final a c() {
            return this;
        }
    }

    public j(a aVar) {
        super(aVar.f4629a, aVar.f4630b, aVar.f4631c);
    }
}
