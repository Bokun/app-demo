name := """app-demo"""
organization := "io.bokun"

version := "1.0-SNAPSHOT"

lazy val root = (project in file(".")).enablePlugins(PlayJava, PlayEbean)

scalaVersion := "2.13.12"

// Enforce Java version compatibility
javacOptions ++= Seq("-source", "11", "-target", "11")

libraryDependencies += guice
libraryDependencies ++= Seq(
  javaWs,
  javaJdbc,
  // Updated H2 to latest stable version
  "com.h2database" % "h2" % "2.2.224",
  // Updated commons-codec to latest stable
  "commons-codec" % "commons-codec" % "1.16.0"
)

PlayKeys.devSettings += "play.server.http.port" -> "8181"
PlayKeys.fileWatchService := play.dev.filewatch.FileWatchService.default(play.sbt.run.toLoggerProxy(sLog.value), isMac = true)
