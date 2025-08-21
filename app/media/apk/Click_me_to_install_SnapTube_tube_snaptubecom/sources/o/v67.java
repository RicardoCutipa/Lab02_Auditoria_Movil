package o;

import android.view.View;
import android.widget.ImageView;
import com.snaptube.mixed_list.R$id;
import com.snaptube.premium.base.ui.R$drawable;
/* loaded from: classes3.dex */
public class v67 implements b83 {
    public boolean a;
    public c83 b;

    /* loaded from: classes3.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v67.this.b.F();
        }
    }

    public v67(boolean z, c83 c83Var) {
        this.a = z;
        this.b = c83Var;
    }

    @Override // o.b83
    public void a(View view) {
        ImageView imageView = (ImageView) view.findViewById(R$id.action_btn);
        if (imageView == null) {
            return;
        }
        if (!this.a) {
            imageView.setVisibility(8);
            return;
        }
        imageView.setImageResource(R$drawable.ic_share_small);
        imageView.setOnClickListener(new a());
    }
}
