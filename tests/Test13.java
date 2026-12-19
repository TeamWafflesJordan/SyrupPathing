package syrup;
import java.util.*;
public class Test13 {
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 static Plan path(Route.Pose p){return new Plan(p.x,p.y,0,10,12,12,"",0).curve(6,0,12,0,0,"",0);}
 public static void main(String[] args){
  Route.Pose zero=new Route.Pose(0,0,0);
  double[] wheels=new double[5];
  Route.Localizer local=Localization.mecanum(()->wheels,zero,1);
  Arrays.fill(wheels,0,4,12);check(local.update().x==12);
  wheels[0]-=3;wheels[1]+=3;wheels[2]+=3;wheels[3]-=3;check(local.update().y==3);
  Localization.Tags tags=new Localization.Tags(()->zero);tags.update();
  check(!tags.correct(new Route.Pose(10,0,0),1,2));
  check(tags.correct(new Route.Pose(2,0,0),2,3));check(tags.update().x==.4);
  check(!tags.correct(zero,2,4)&&!tags.correct(zero,3,200000000));
  check(Localization.check(12,-12,1).contains("reversed"));
  double[] cmd={0};List<String> log=new ArrayList<>();
  Follower f=new Follower(path(zero),()->zero,(x,y,w)->cmd[0]=x,log::add,.25,40);
  f.marker("clock",.1,true).near("position",0,0,1).marker("distance",1,false);
  for(int i=0;i<300&&f.state()==Follower.State.RUNNING;i++)f.tick(.01);
  check(f.state()==Follower.State.FAULT&&f.fault.contains("Stall")&&cmd[0]==0);
  check(log.equals(Arrays.asList("position","clock","distance")));
  Route.Pose[] loc={zero};int[] built={0};
  Assist assist=new Assist(()->loc[0],(x,y,w)->cmd[0]=x,40);
  Assist.Planner planner=p->{built[0]++;return path(p);};
  for(int i=0;i<40;i++)assist.tick(true,.01,planner,g->{},true);
  loc[0]=new Route.Pose(-5,0,0);
  for(int i=0;i<10;i++)assist.tick(true,.01,planner,g->{},true);
  check(built[0]==2);assist.tick(false,.01,planner,g->{},true);check(cmd[0]==0);
  System.out.println("Stall, triggers, replan, cancel, tag gating and encoder checks passed");
 }
}
