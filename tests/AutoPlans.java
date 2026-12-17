package syrup;
public final class AutoPlans {
  public static Plan auto1(){
    return new Plan(54, -41, 180, 24, 48, 48, "", 0).lateral(36)
      .curve(32.3, -49.9, 10, -49, 180, "", 0, true, Route.Heading.CUSTOM, 45)
      .curve(-12.3, -48.1, -42, -37, 135, "", 0, false, Route.Heading.TANGENT, 0)
      .curve(-54, -21, -49, 4, 90, "", 0, false, Route.Heading.CONSTANT, 0);
  }
  public static Plan auto2(){
    return new Plan(0, 0, 0, 12, 12, 12, "", 0).lateral(12)
      .curve(6, 0, 12, 0, 0, "", 0, false);
  }
  public static Plan auto3(){
    return new Plan(0, 0, 0, 12, 12, 12, "", 0).lateral(12)
      .curve(0, 6, 0, 12, 0, "", 0, false);
  }
  public static Plan auto4(){
    return new Plan(-20, -30, 0, 12, 12, 12, "", 0).lateral(12)
      .curve(10, -30, 10, 0, 90, "", 0, false)
      .curve(10, 12, 10, 24, 90, "", 0, false);
  }
  public static Plan auto5(){
    return new Plan(-44, -44, 0, 12, 12, 12, "", 0).lateral(12)
      .curve(-32, -44, -20, -44, 0, "IntakeOn", 0.2, false)
      .curve(2, -44, 18, -35, 30, "IntakeOff", 0, false)
      .curve(32, -36, 34, -46, 0, "", 0, false);
  }
}
