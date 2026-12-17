package syrup;
public class Test9{
 public static void main(String[] args){
 for(boolean adaptive:new boolean[]{false,true}){
 double[] a={0,0,0,0}; Plan plan=new Plan(0,0,0,8,10,10,"",0).curve(8,0,12,8,0,"",0);
 Follower f=new Follower(plan,()->new Route.Pose(a[0],a[1],0),(x,y,w)->{
 if(!(Math.abs(x)+Math.abs(y)+Math.abs(w)<=.25001))throw new AssertionError();
 a[2]=x;a[3]=y;},e->{},.25,45);
 f.adaptive(adaptive);RunLog.begin(f.predictedSeconds());
 for(int i=0;i<1000&&f.state()==Follower.State.RUNNING;i++){
 f.tick(.01);RunLog.record(f);a[0]+=a[2]*.45;a[1]+=a[3]*.45;}
 if(f.state()!=Follower.State.DONE||a[2]!=0||a[3]!=0||!RunLog.json().contains("DONE"))throw new AssertionError(f.state()+" "+f.fault);
 System.out.println(adaptive+" "+a[0]+" "+a[1]);
 }
 Commands c=new Commands();int[] m={0};c.run("test",1,()->m[0]++,()->m[0]--);c.cancel();if(m[0]!=0)throw new AssertionError();
 }
}
