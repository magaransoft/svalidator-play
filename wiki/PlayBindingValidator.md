<p align="center"><a href="Table-of-Contents.md">Table of Contents</a></p>
<p align="center"><a href="SourceContentBodyParser.md">SourceContentBodyParser</a> &lt; Play Binding Validators &gt; <a href="Localization.md">Localization</a></p>

PlayBindingValidator
====================

`PlayBindingValidator` adapts SValidator's `BindingValidator` for Play requests. It binds and validates in one step.

```scala
import com.magaran.svalidator.play.binding.PlayBindingValidator
import com.magaran.svalidator.validation.ResultWithoutData

class PersonValidator extends PlayBindingValidator[Person] {
  override def validate(using instance: Person): ResultWithoutData = WithRules(
    For(_.firstName) ForField "firstName"
      must (_.nonEmpty) withMessage "required.field"
  )
}
```

Use `bindFromRequest` to bind and validate from a request:

```scala
import com.magaran.svalidator.binding.config.BindingConfig
import com.magaran.svalidator.play.binding.PlayRequestExtractor
import com.magaran.svalidator.play.binding.SourceContent
import com.magaran.svalidator.validation.binding.{Success, Failure}

def create = Action(sourceContentParser) { given Request[SourceContent] =>
  given PlayRequestExtractor = PlayRequestExtractor.Default
  given BindingConfig = BindingConfig.default

  val result = personValidator.bindFromRequest
  result match {
    case Success(person) => Ok(s"Created ${person.firstName}")
    case Failure(errors) => BadRequest(errors.toString)
  }
}
```

PlayBindingValidatorWithData
============================

Use `PlayBindingValidatorWithData[A, B]` when you want to attach success data of type `B` to the validation result:

```scala
import com.magaran.svalidator.play.binding.PlayBindingValidatorWithData
import com.magaran.svalidator.validation.ResultWithSuccessData

class PersonValidatorWithId extends PlayBindingValidatorWithData[Person, Long] {
  override def validate(using instance: Person): ResultWithSuccessData[Long] = WithRules(
    // validation rules...
  ).withData(generateId())
}
```

PlayMappingBindingValidator
===========================

`PlayMappingBindingValidator` lets you bind to an intermediate type `C`, map it to `A`, and then validate `A`:

```scala
import com.magaran.svalidator.play.binding.PlayMappingBindingValidator

class PersonMappingValidator extends PlayMappingBindingValidator[Person] {
  override def validate(using instance: Person) = WithRules(/* rules */)
}
```

Usage (with the same givens as `PlayBindingValidator`):

```scala
val result = personMappingValidator.bindFromRequest[PersonForm](_.toPerson)
```

`PlayMappingBindingValidatorWithData` works the same way but with success data attached.

Up next: [Localization](Localization.md)
