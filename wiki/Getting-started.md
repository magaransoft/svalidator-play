<p align="center"><a href="Table-of-Contents.md">Table of Contents</a></p>
<p align="center">Getting Started &gt; <a href="SourceContentBodyParser.md">SourceContentBodyParser</a></p>

An integration library for the [SValidator](https://github.com/magaransoft/svalidator) validation library with the
[Play! framework](https://www.playframework.com/)

It is necessary to read the documentation of [SValidator](https://github.com/magaransoft/svalidator/tree/main/wiki) before
reading this documentation. Also, it is assumed that you are familiarized with how the Play! framework operates.

Installation
============

svalidator-play is published to Maven Central for Scala 3. Add the following to your `build.sbt`:

```scala
libraryDependencies += "com.magaran" %% "svalidator-play" % "0.1.0"
```

svalidator-play transitively depends on svalidator, so it's not necessary to add both to your project.

Up next: [SourceContentBodyParser](SourceContentBodyParser.md)
