import ReleaseTransformations.*

name := "svalidator-play"

description := "A small plugin for integration of the SValidator validation library with the Play! web framework"

organization := "com.magaran"
pgpSigningKey := Some("E20C31E38E557DEEC82006986DC61FDE08C36DE2")

scalaVersion := "3.8.0"

val playVersion = "3.0.6"

scalacOptions ++= Seq("--deprecation", "--encoding", "UTF-8", "--feature", "--unchecked", "-Wunused:all", "-Werror")

scalafixOnCompile := false //disabled until scalafix catches up to scala 3.6.2

inThisBuild(
  List(
    semanticdbEnabled := true, // enable SemanticDB
  )
)

licenses := Seq("MIT" -> url("https://github.com/magaransoft/svalidator-play/blob/main/LICENSE"))

homepage := Some(url("https://github.com/magaransoft/svalidator-play"))

scmInfo := Some(
  ScmInfo(
    browseUrl = url("https://github.com/magaransoft/svalidator-play"),
    connection = "scm:git@github.com:magaransoft/svalidator-play.git"
  )
)

developers := List(
  Developer(
    id = "NovaMage",
    name = "Ángel Felipe Blanco Guzmán",
    email = "novamage@magaran.com",
    url = url("https://github.com/NovaMage")
  )
)

releaseUseGlobalVersion := false

ThisBuild / versionScheme := Some("semver-spec")

publishMavenStyle := true

publishLocalConfiguration := publishLocalConfiguration.value.withOverwrite(true)

publishConfiguration := publishConfiguration.value.withOverwrite(false)

Test / publishArtifact := false

exportJars := true

Test / parallelExecution := false

libraryDependencies ++= Seq(
  "org.playframework" %% "play"       % playVersion % Provided,
  "com.magaran"       %% "svalidator" % version.value
)

pomIncludeRepository := { _ => false }

releaseProcess := Seq[ReleaseStep](
  checkSnapshotDependencies,
  inquireVersions,
  runClean,
  runTest,
  setReleaseVersion,
  commitReleaseVersion,
  tagRelease,
  releaseStepCommand("publishSigned"),
      releaseStepCommand("sonaUpload"),
  setNextVersion,
  commitNextVersion,
  pushChanges
)

ThisBuild / publishTo := {
  val centralSnapshots = "https://central.sonatype.com/repository/maven-snapshots/"
  if (isSnapshot.value) Some("central-snapshots" at centralSnapshots)
  else localStaging.value
}
