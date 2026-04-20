ThisBuild / useSuperShell := false
ThisBuild / autoStartServer := false
ThisBuild / turbo := true
ThisBuild / watchBeforeCommand := Watch.clearScreen
ThisBuild / watchTriggeredMessage := Watch.clearScreenOnTrigger

ThisBuild / maxErrors := 10
ThisBuild / shellPrompt := { s => "[" + Project.extract(s).currentProject.id + "] "}
Global / parallelExecution in Test := false

ThisBuild / testOptions += Tests.Argument(TestFrameworks.ScalaTest, "-oSD",  "-h", "target/test-reports")
