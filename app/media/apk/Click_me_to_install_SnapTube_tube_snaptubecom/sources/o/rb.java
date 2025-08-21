package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.snaptube.ads.R$id;
import com.snaptube.ads.R$layout;
import com.snaptube.ads.feedback.data.FeedbackData;
import java.util.List;
/* loaded from: classes3.dex */
public class rb extends m8 {

    /* loaded from: classes3.dex */
    public static class a extends vf2 {
        public TextView b;
        public ImageView c;

        public a(View view, rb rbVar) {
            super(view, rbVar);
            this.b = (TextView) view.findViewById(R$id.ad_report_text_title);
            this.c = (ImageView) view.findViewById(R$id.ad_report_select_image);
            P(view);
        }

        public void Q(FeedbackData feedbackData) {
            this.b.setText(feedbackData.getTitle());
            this.c.setSelected(feedbackData.isSelected());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: j */
    public void onBindViewHolder(a aVar, int i) {
        List list = this.a;
        if (list != null && list.size() > i) {
            aVar.Q((FeedbackData) this.a.get(i));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: k */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ad_feedback_report_item_layout, viewGroup, false), this);
    }
}
