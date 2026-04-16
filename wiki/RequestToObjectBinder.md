<p align="center"><a href="Table-of-Contents.md">Table of Contents</a></p>
<p align="center"><a href="Localization.md">Localization</a> &lt; RequestToObjectBinder &gt; <a href="Custom-PlayRequestExtractor.md">Custom PlayRequestExtractor</a></p>

If you only need to bind a request to an object without validation, use `RequestToObjectBinder`:

```scala
import com.magaran.svalidator.play.binding.RequestToObjectBinder

def create = Action(sourceContentParser) { given Request[SourceContent] =>
  given PlayRequestExtractor = PlayRequestExtractor.Default
  given BindingConfig = BindingConfig.default

  val bindingResult = RequestToObjectBinder.bindFromRequest[Person]
  // Returns BindingResult[Person] — BindingPass or BindingFailure
}
```

It also supports `bindLocalized` for localized binding errors (requires a `MessagesRequest`).

Up next: [Custom PlayRequestExtractor](Custom-PlayRequestExtractor.md)
