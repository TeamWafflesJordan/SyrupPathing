package syrup;
public class Test11 {
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 public static void main(String[] args){
  Route.Pose a=new Route.Pose(0,0,0);
  double[] m=OffsetFit.estimate(a,new Route.Pose(2,-4,180),0,0);
  check(Math.abs(m[0]-50.8)<1e-6&&Math.abs(m[1]+25.4)<1e-6);
  try{OffsetFit.combine(m,new double[]{0,0});throw new AssertionError();}catch(IllegalArgumentException expected){}
  Route r=new Route(0,0,0).segment(0,10,10,10,10,0,0,Route.Heading.TANGENT,0,true);
  Route.Pose p=r.at(r.length()/2);
  check(Math.abs(p.x-5)<.001&&Math.abs(p.y-7.5)<.001&&Math.abs(p.heading)<.001);
  Follower f=new Follower(AutoPlans.auto2(),()->a,(x,y,z)->{},e->{},.25,50);
  f.translationPIDF(.05,0,.002,1);f.headingPIDF(.01,0,.001,.001);
  try{f.headingPIDF(.01,0,.001,Double.NaN);throw new AssertionError();}catch(IllegalArgumentException expected){}
  System.out.println("Pivot, cubic and gain checks passed");
 }
}
