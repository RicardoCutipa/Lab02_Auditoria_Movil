package o;

import com.phoenix.card.models.CardViewModel;
import com.phoenix.download.card.model.TaskCardModel;
import com.snaptube.taskManager.datasets.TaskInfo;
/* loaded from: classes3.dex */
public abstract class mx7 {

    /* loaded from: classes3.dex */
    public class a implements TaskCardModel {
        public final /* synthetic */ TaskInfo a;

        public a(TaskInfo taskInfo) {
            this.a = taskInfo;
        }

        @Override // com.phoenix.download.card.model.TaskCardModel
        public CardViewModel e() {
            return new xi0(this.a);
        }

        @Override // com.phoenix.download.card.model.TaskCardModel
        public ay7 p() {
            return by7.a(this.a);
        }
    }

    public static TaskCardModel a(TaskInfo taskInfo) {
        return new a(taskInfo);
    }
}
