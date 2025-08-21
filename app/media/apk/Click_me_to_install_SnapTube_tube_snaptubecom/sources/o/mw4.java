package o;

import android.view.View;
/* loaded from: classes3.dex */
public class mw4 {
    public View a;
    public b b;
    public int c = 5;
    public int d = 0;

    /* loaded from: classes3.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            mw4.this.d++;
            if (mw4.this.d >= mw4.this.c) {
                mw4.this.d = 0;
                if (mw4.this.b != null) {
                    mw4.this.b.a();
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface b {
        void a();
    }

    public mw4(View view, b bVar) {
        this.a = view;
        this.b = bVar;
        view.setOnClickListener(new a());
    }
}
