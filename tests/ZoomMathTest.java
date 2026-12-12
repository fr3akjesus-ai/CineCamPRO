package pe.cinecam.pro;
public class ZoomMathTest {
    public static void main(String[] args){
        for(float min:new float[]{0.5f,1f})for(float max:new float[]{2f,10f,100f}){
            if(Math.abs(ZoomMath.ratio(0,min,max)-min)>0.001||Math.abs(ZoomMath.ratio(1000,min,max)-max)>0.001)throw new AssertionError();
            for(int i=0;i<=1000;i++)if(Math.abs(ZoomMath.progress(ZoomMath.ratio(i,min,max),min,max)-i)>1)throw new AssertionError();
        }
        float z=1;for(int i=0;i<200;i++){float next=ZoomMath.step(z,8,1,0.033f);if(next<z||next>8)throw new AssertionError();z=next;}
        if(z!=8)throw new AssertionError();
        for(int i=0;i<200;i++){float next=ZoomMath.step(z,0.5f,1,0.033f);if(next>z||next<0.5f)throw new AssertionError();z=next;}
        if(z!=0.5f)throw new AssertionError();
        float pi=(float)Math.PI;
        if(Math.abs(ZoomMath.angleDelta(pi-.01f,-pi+.01f)-.02f)>.001f)throw new AssertionError("wrap clockwise");
        if(Math.abs(ZoomMath.angleDelta(-pi+.01f,pi-.01f)+.02f)>.001f)throw new AssertionError("wrap counterclockwise");
        if(ZoomMath.wheelTarget(1,-10,1,8)!=1||ZoomMath.wheelTarget(8,10,1,8)!=8)throw new AssertionError("wheel bounds");
        float a=ZoomMath.wheelTarget(2,.5f,1,8);if(a<=2||Math.abs(ZoomMath.wheelTarget(a,-.5f,1,8)-2)>.001f)throw new AssertionError("wheel reversible");
        float[] pt=ZoomMath.sensorPoint(.2f,.3f,90);if(Math.abs(pt[0]-.3f)>.001f||Math.abs(pt[1]-.8f)>.001f)throw new AssertionError("rotation");
        pt=ZoomMath.sensorPoint(.2f,.3f,270);if(Math.abs(pt[0]-.7f)>.001f||Math.abs(pt[1]-.2f)>.001f)throw new AssertionError("rotation 270");
        System.out.println("PASS: zoom endpoints, smooth zoom, wheel wrap/bounds/reverse, AF coordinate rotations");
    }
}
