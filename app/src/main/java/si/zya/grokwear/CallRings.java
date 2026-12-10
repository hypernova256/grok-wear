package si.zya.grokwear;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
import android.view.View;

/**
 * Rings that spread out from the Bot's face while a call connects, as the Apple Watch app shows "Calling…".
 * Draws only while connecting and on screen; with animations off it shows one still ring instead.
 */
public final class CallRings extends View {
    private static final long PERIOD=1800;private static final int RINGS=3;
    private final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG);
    private float inner;private boolean on;private final long epoch=SystemClock.uptimeMillis();
    public CallRings(Context context){super(context);paint.setStyle(Paint.Style.STROKE);setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_NO);}
    /** Where the rings start: the face's radius, in pixels. */
    public void setInner(float radius){inner=radius;invalidate();}
    public void setColor(int color){paint.setColor(color);invalidate();}
    public void setOn(boolean value){if(on==value)return;on=value;setVisibility(value?VISIBLE:GONE);invalidate();}
    @Override protected void onDraw(Canvas canvas){
        if(!on)return;float d=getResources().getDisplayMetrics().density,cx=getWidth()/2f,cy=getHeight()/2f,outer=Math.min(cx,cy)-d;paint.setStrokeWidth(2*d);
        int base=paint.getAlpha();
        if(!ValueAnimator.areAnimatorsEnabled()){paint.setAlpha(base*2/5);canvas.drawCircle(cx,cy,inner+(outer-inner)*.45f,paint);paint.setAlpha(base);return;}
        float t=((SystemClock.uptimeMillis()-epoch)%PERIOD)/(float)PERIOD;
        for(int i=0;i<RINGS;i++){float p=(t+i/(float)RINGS)%1f;paint.setAlpha(Math.round(base*(1-p)*.7f));canvas.drawCircle(cx,cy,inner+(outer-inner)*p,paint);}
        paint.setAlpha(base);
        if(isShown())postInvalidateOnAnimation();
    }
}
