package syrup;
public class Test10{
 static void test(boolean b){if(!b)throw new AssertionError();}
 public static void main(String[] arguments){
  Route r=new Route(0,0,0).curve(5,0,10,0,90,Route.Heading.CUSTOM,45);
  test(Math.abs(r.at(5).heading-45)<.001);
  r.curve(15,0,15,5,0,Route.Heading.TANGENT,0);
  test(r.at(r.length()).heading==90);
  r.curve(15,8,15,10,0,Route.Heading.CONSTANT,0);test(r.at(r.length()).heading==90);
  double[] x={0};Follower f=new Follower(AutoPlans.auto2(),()->new Route.Pose(x[0],0,0),(a,b,c)->{},e->{},.25,50);
  f.pause();x[0]=10;test(!f.resume());x[0]=0;test(f.resume());test(!f.paused());f.stop();test(!f.resume());
  test(AutoPlans.auto1().legs.size()>0&&AutoPlans.auto5().legs.size()>0);
  System.out.println("Heading, recovery, exports passed");
 }
}
