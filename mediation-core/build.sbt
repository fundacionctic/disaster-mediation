name := "mediation-core"

version := "0.1-SNAPSHOT"

organization := "es.ctic.disaster"

scalaVersion := "2.10.0"

// logging
libraryDependencies += "org.clapper" %% "grizzled-slf4j" % "1.0.1"

libraryDependencies += "ch.qos.logback" % "logback-classic" % "1.0.7"

// rifle assembler
libraryDependencies += "net.sourceforge.rifle" % "rifle-assembler" % "1.0"

// TODO add apache commons-cli parser

// Test: junit
libraryDependencies += "junit" % "junit" % "4.8.1" % "test"

// Test: ScalaTest
libraryDependencies += "org.scalatest" %% "scalatest" % "1.9.1" % "test"

// Test: ScalaMock
// libraryDependencies += "org.scalamock" %% "scalamock-scalatest-support" % "2.4" % "test"

// resolvers ++= Seq(
//   "Akka Repository" at "http://repo.akka.io/releases/",
//   "Spray Repository" at "http://repo.spray.cc/")

// For ScalaMock
resolvers += "Sonatype OSS Releases" at "http://oss.sonatype.org/content/repositories/releases/"

resolvers += "3rd party repo" at "http://devit.fundacionctic.org:8081/nexus/content/repositories/thirdparty/"

resolvers += "CTIC releases" at "http://devit.fundacionctic.org:8081/nexus/content/repositories/releases/"

resolvers += "CTIC releases" at "http://devit.fundacionctic.org:8081/nexus/content/repositories/private-releases/"

resolvers += "CTIC snapshots"  at "http://devit.fundacionctic.org:8081/nexus/content/repositories/private-snapshots/"

// local mvn repo
// FIXME configure maven repo at ~/.sbt/local.sbt
// resolvers += "Local Maven Repository" at "file:///home/gillagher/.m2/repository"

// Invoke with sbt publish-local
// publishTo := Some(Resolver.file("My local maven repo", file(Path.userHome + "/.m2/repository")))
publishTo := Some(Resolver.file("file",  new File(Path.userHome.absolutePath+"/.m2/repository")))

// Invoke with sbt publish (requires extra configuration)
publishTo <<= (version) { version: String =>
	val nexus = "http://devit.fundacionctic.org:8081/nexus/content/repositories/"
   		if (version.trim.endsWith("SNAPSHOT")) Some("snapshots" at nexus + "private-snapshots/")
  		else                                   Some("releases"  at nexus + "private-releases/")
}

credentials += Credentials(Path.userHome / ".ivy2" / ".credentials")

