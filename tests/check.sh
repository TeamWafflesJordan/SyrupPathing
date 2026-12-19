set -eu
: "${JAVA_HOME:?Set JAVA_HOME}" "${ROBOTCORE_JAR:?Set ROBOTCORE_JAR}"
out=$(mktemp -d)
trap 'rm -rf "$out"' EXIT
src=TeamCode/src/main/java
"$JAVA_HOME/bin/javac" --release 8 -cp "$ROBOTCORE_JAR" -d "$out" "$src"/syrup/{Follower,Route,Plan,Motion,Commands,RunLog,OffsetFit,DeadWheels,Localization,Assist}.java "$src"/org/firstinspires/ftc/teamcode/syrup/{TuneModel,Trials,Trace}.java tests/*.java
for test in syrup.Test9 syrup.Test10 syrup.Test11 syrup.Test13 org.firstinspires.ftc.teamcode.syrup.TuneTest; do
  "$JAVA_HOME/bin/java" -cp "$out:$ROBOTCORE_JAR" "$test"
done
