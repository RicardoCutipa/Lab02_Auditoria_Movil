package o;

import android.view.View;
import android.widget.ImageView;
import com.snaptube.mixed_list.R$id;
import com.snaptube.ui.library.R$color;
import com.snaptube.ui.library.R$drawable;
/* loaded from: classes3.dex */
public class op1 implements b83 {
    public final c83 a;
    public final boolean b;

    /* loaded from: classes3.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            op1.this.a.x();
        }
    }

    public op1(boolean z, c83 c83Var) {
        this.a = c83Var;
        this.b = z;
    }

    @Override // o.b83
    public void a(View view) {
        ImageView imageView = (ImageView) view.findViewById(R$id.action_btn);
        if (imageView == null) {
            return;
        }
        if (!this.b) {
            imageView.setVisibility(8);
        }
        ik3.b(imageView, R$drawable.ic_download, R$color.content_main);
        imageView.setOnClickListener(new a());
    }
}
