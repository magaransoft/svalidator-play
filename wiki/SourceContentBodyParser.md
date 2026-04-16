<p align="center"><a href="Table-of-Contents.md">Table of Contents</a></p>
<p align="center"><a href="Getting-started.md">Getting Started</a> &lt; SourceContentBodyParser &gt; <a href="PlayBindingValidator.md">Play Binding Validators</a></p>

To use svalidator-play, set up the `SourceContentBodyParser` in your controller. This custom body parser converts
Play request bodies into SValidator `Source` objects, handling JSON, form-encoded, and multipart content types
automatically.

```scala
import com.magaran.svalidator.play.bodyparsers.SourceContentBodyParser
import com.magaran.svalidator.play.binding.PlayRequestExtractor

class MyController(cc: ControllerComponents) extends AbstractController(cc) {

  given PlayRequestExtractor = PlayRequestExtractor.Default
  private val sourceContentParser = SourceContentBodyParser(cc.parsers)

  def create = Action(sourceContentParser) { implicit request =>
    // request.body is now SourceContent
    // ...
  }
}
```

Up next: [Play binding validators](PlayBindingValidator.md)
