svalidator-play [![Tests & Docs](https://github.com/magaransoft/svalidator-play/actions/workflows/ci.yml/badge.svg)](https://github.com/magaransoft/svalidator-play/actions/workflows/ci.yml)
==============

An integration library for the [SValidator](https://github.com/magaransoft/svalidator) validation library with the
[Play! framework](https://www.playframework.com/).

## Installation

svalidator-play is published to Maven Central for Scala 3. Add the following to your `build.sbt`:

```scala
libraryDependencies += "com.magaran" %% "svalidator-play" % "0.1.0"
```

svalidator-play transitively depends on svalidator, so it's not necessary to add both to your project.

Check the [wiki](wiki/Table-of-Contents.md) for full documentation, including [installation details](wiki/Getting-started.md), [body parser setup](wiki/SourceContentBodyParser.md), [binding validators](wiki/PlayBindingValidator.md), [localization](wiki/Localization.md), and more.

## License

MIT
