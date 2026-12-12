package pe.cinecam.pro;
final class ZoomMath {
    static float clamp(float v,float min,float max){return Math.max(min,Math.min(max,v));}
    static float ratio(int progress,float min,float max){return (float)(min*Math.pow(max/min,clamp(progress,0,1000)/1000f));}
    static int progress(float ratio,float min,float max){return max<=min?0:Math.round(1000*(float)(Math.log(clamp(ratio,min,max)/min)/Math.log(max/min)));}
    static float angleDelta(float from,float to){double d=to-from;return (float)Math.atan2(Math.sin(d),Math.cos(d));}
    static float wheelTarget(float current,float delta,float min,float max){return clamp((float)(current*Math.exp(delta*.55)),min,max);}
    static float[] sensorPoint(float x,float y,int rotation){switch(rotation){case 90:return new float[]{y,1-x};case 180:return new float[]{1-x,1-y};case 270:return new float[]{1-y,x};default:return new float[]{x,y};}}
    // Logarithmic interpolation: equal perceived speed at near and far zoom.
    static float step(float current,float target,float speed,float seconds){
        if(current<=0||target<=0)return target;
        double d=Math.log(target/current), limit=Math.max(0,speed*seconds);
        if(Math.abs(d)<=limit)return target;
        return (float)(current*Math.exp(Math.copySign(limit,d)));
    }
}
