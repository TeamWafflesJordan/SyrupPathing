package org.firstinspires.ftc.teamcode.syrup;
public class TuneTest {
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 public static void main(String[] a){
  TuneModel m=new TuneModel();
  check(!m.add(0,1,1,1,.45,.70,.95,1).equals("Accepted"));
  check(m.result()==null);
  for(int axis=0;axis<2;axis++)for(int i=0;i<3;i++){
    double speed=axis==0?16:12;
    check(m.add(axis,.35*speed,.60*speed,.85*speed,.45,.70,.95,.85*speed+2).equals("Accepted"));
    m.battery(axis,12.3);
  }
  for(int i=0;i<3;i++){m.yaw(65,4);m.friction(.08);}
  String report=m.report("Test");
  check(report.contains("75.0%")&&report.contains("REF_VOLTS 12.300")&&report.contains("65.0 deg/s")&&report.contains("8.0% power")&&report.contains("KD 0."));
  m.battery(1,10);check(!m.report("").contains("REF_VOLTS"));m.battery(1,12.3);
  double[] r=m.result();check(Math.abs(r[0]-9.6)<.001&&Math.abs(r[3]-48)<.001);
  System.out.println(m.report("Accepted"));
  m=new TuneModel();
  for(int j=0;j<2;j++)for(int i=0;i<3;i++)m.add(j,4.2,7.2,10.2,.45,.7,.95,i==2?15:11.2);
  check(m.count[0]+m.count[1]==6&&m.result()==null);
  System.out.println("Rejected outlier set");
  check(m.report("test").contains("FAIL (limit 40%)"));
  TuneModel retry=new TuneModel();
  for(int i=0;i<3;i++){check(retry.add(0,3,5.5,8,.45,.70,.95,8.3).equals("Accepted"));retry.battery(0,12.2);}
  for(double brake:new double[]{.10,.30,.50}){check(retry.add(1,3,5.5,8,.45,.70,.95,8+brake).equals("Accepted"));retry.battery(1,12.2);}
  check(retry.result()==null&&retry.report("test").contains("FAIL (limit 40%)"));
  retry.retryAxis(1);check(retry.count[0]==3&&retry.count[1]==0);
  for(int i=0;i<3;i++){check(retry.add(1,3,5.5,8,.45,.70,.95,8.3).equals("Accepted"));retry.battery(1,12.2);}
  check(retry.result()!=null&&retry.report("test").contains("REF_VOLTS"));
  System.out.println("Selective axis retry: PASSED");
  Trials t=new Trials();for(double score:new double[]{2,1,.1,1,1.1,2.1})t.accept(score);check(t.best()==1);System.out.println(t.report());
  Trials bad=new Trials();for(double score:new double[]{1,1,1,3,3,3})bad.accept(score);check(bad.best()==-1);
 }
}
