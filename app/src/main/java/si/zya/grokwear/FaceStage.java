package si.zya.grokwear;

/**
 * Where the full-screen call face and its controls sit on a round screen, in dp from the screen's top left.
 * The face takes the middle; mute and hang up ride the lower curve, leaving the bottom edge for the status.
 */
final class FaceStage {
    /** Body width as a share of the screen's diameter, and the face's centre as a share of its height. */
    static final float BODY=.58f,CENTER_Y=.43f;
    /** Round controls, how far round from the bottom they sit, and their gap to the bezel. */
    static final float BUTTON=46,ANGLE=58,EDGE=5;
    /** The outlines fill 92 of the 100-unit artwork, so the view's fill is a little larger than the body. */
    static final float ART=.92f;
    private FaceStage(){}
    static float faceCenterY(float radius){return 2*radius*CENTER_Y;}
    static float faceRadius(float radius){return radius*BODY;}
    /** The face view spans the screen; this is the share of it the artwork fills. */
    static float fill(){return BODY/ART;}
    /** Centre of the left (mute) or right (hang up) control. */
    static float[] button(float radius,boolean right){
        double a=Math.toRadians(ANGLE);float d=radius-BUTTON/2-EDGE;
        return new float[]{radius+(right?1:-1)*(float)(d*Math.sin(a)),radius+(float)(d*Math.cos(a))};
    }
    /** Arc length free for the curved status between the two controls, at the text's radius. */
    static float labelRoom(float radius,float textRadius){
        float d=radius-BUTTON/2-EDGE,r=BUTTON/2;
        double reach=Math.acos(Math.max(-1,Math.min(1,(textRadius*textRadius+d*d-r*r)/(2*textRadius*d))));
        return (float)(2*(Math.toRadians(ANGLE)-reach)*textRadius);
    }
}
