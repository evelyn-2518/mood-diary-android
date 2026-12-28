package cgu.ai;
import android.graphics.drawable.Drawable;
import com.prolificinteractive.materialcalendarview.*;
import java.util.*;
import android.content.Context;

public class EmojiDecorator implements DayViewDecorator {
    private final HashSet<CalendarDay> dates;
    private final Drawable drawable;

    public EmojiDecorator(Context context, Collection<CalendarDay> dates, int drawableResId) {
        this.dates = new HashSet<>(dates);
        this.drawable = context.getResources().getDrawable(drawableResId);
    }

    @Override
    public boolean shouldDecorate(CalendarDay day) {
        return dates.contains(day);
    }

    @Override
    public void decorate(DayViewFacade view) {
        view.setBackgroundDrawable(drawable);
    }
}
