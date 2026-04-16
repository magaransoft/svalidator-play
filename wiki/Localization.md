<p align="center"><a href="Table-of-Contents.md">Table of Contents</a></p>
<p align="center"><a href="PlayBindingValidator.md">Play Binding Validators</a> &lt; Localization &gt; <a href="RequestToObjectBinder.md">RequestToObjectBinder</a></p>

All validator classes provide a `bindLocalized` method that automatically localizes error messages using Play's
`MessagesApi`. This requires a `MessagesRequest` instead of a regular `Request`.

To get a `MessagesRequest`, your controller should extend `MessagesAbstractController`:

```scala
import javax.inject.Inject
import play.api.i18n.MessagesAbstractController
import play.api.i18n.MessagesControllerComponents
import com.magaran.svalidator.play.binding.SourceContent

class PersonController @Inject() (mcc: MessagesControllerComponents) extends MessagesAbstractController(mcc) {

  given PlayRequestExtractor = PlayRequestExtractor.Default
  private val sourceContentParser = SourceContentBodyParser(mcc.parsers)

  def create = Action(sourceContentParser) { given MessagesRequest[SourceContent] =>
    given BindingConfig = BindingConfig.default

    val result = personValidator.bindLocalized
    // Error messages are automatically localized via Play's messages files
  }
}
```

Under the hood, `bindLocalized` uses `MessagesRequestLocalizer`, which bridges Play's i18n system with SValidator's
`Localizer` trait.

Up next: [RequestToObjectBinder](RequestToObjectBinder.md)
