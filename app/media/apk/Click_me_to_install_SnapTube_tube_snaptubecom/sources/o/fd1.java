package o;

import com.youtube.proto.Image;
import com.youtube.proto.ImageList;
import com.youtube.proto.SearchResponse;
import com.youtube.proto.SectionContainer;
import com.youtube.proto.Text1;
import com.youtube.proto.TextContainer;
import com.youtube.proto.TextsContainer;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public class fd1 {
    public static List a(ImageList imageList) {
        if (imageList != null && imageList.images != null) {
            ArrayList arrayList = new ArrayList(imageList.images.size());
            for (Image image : imageList.images) {
                String str = image.icon;
                if (str.startsWith("//")) {
                    str = "https:" + str;
                }
                arrayList.add(str);
            }
            return arrayList;
        }
        return new ArrayList(0);
    }

    public static String b(SearchResponse searchResponse) {
        try {
            SectionContainer sectionContainer = searchResponse.section;
            if (sectionContainer == null && (sectionContainer = searchResponse.nextSection) == null) {
                sectionContainer = null;
            }
            return sectionContainer.selectionContent.page.get(0).nextText.text;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String c(Text1 text1) {
        if (text1 != null) {
            return text1.text;
        }
        return null;
    }

    public static String d(TextContainer textContainer) {
        if (textContainer != null) {
            return c(textContainer.textContainer);
        }
        return null;
    }

    public static String e(TextsContainer textsContainer, int i) {
        List<Text1> list;
        if (textsContainer != null && (list = textsContainer.textContainer) != null && list.size() > i) {
            return c(textsContainer.textContainer.get(i));
        }
        return null;
    }
}
