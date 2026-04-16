package com.magaran.svalidator.play.binding

import com.magaran.svalidator.binding.Source
import play.api.mvc.AnyContent

/** Container for a [[com.magaran.svalidator.binding.Source]] and a body of [[play.api.mvc.AnyContent]] that is provided when using
  * [[com.magaran.svalidator.play.bodyparsers.SourceContentBodyParser SourceContentBodyParser]] to parse the body
  * of a Play request
  *
  * Play requests with bodies of this type can be bound to instances using [[RequestToObjectBinder]] or the bind methods of
  * [[com.magaran.svalidator.play.binding.PlayBindingValidator]] and
  * [[com.magaran.svalidator.play.binding.PlayBindingValidatorWithData]]
  *
  * @param source The [[com.magaran.svalidator.binding.Source]] parsed from the request
  * @param content The [[play.api.mvc.AnyContent]] as it was originally in the request
  */
final class SourceContent(val source: Source, val content: AnyContent)
