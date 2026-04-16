package com.magaran.svalidator.play.binding

import scala.reflect.ClassTag

import com.magaran.svalidator.binding.binders.special.ObjectBinder
import com.magaran.svalidator.binding.binders.TypedBinder
import com.magaran.svalidator.binding.config.BindingConfig
import com.magaran.svalidator.binding.BindingContext
import com.magaran.svalidator.binding.BindingResult
import com.magaran.svalidator.validation.Localizer
import com.magaran.svalidator.FieldKey
import play.api.mvc.MessagesRequest
import play.api.mvc.Request

/** Binds instances of passed types from Play [[play.api.mvc.Request]] with a body of [[SourceContent]]
  *
  * @see [[SourceContent]]
  */
//noinspection ScalaWeakerAccess
sealed class RequestToObjectBinder {

  /** Binds an instance of the passed type from the body of the request, using the [[com.magaran.svalidator.binding.BindingContext]] extracted from the
    * request by the given [[com.magaran.svalidator.play.binding.PlayRequestExtractor]]
    *
    * @param request The request to bind from
    * @tparam A The type of instance to bind
    * @return The result of binding
    */
  def bindFromRequest[A: TypedBinder](
    using request: Request[SourceContent],
    playRequestExtractor: PlayRequestExtractor,
    bindingConfig: BindingConfig,
    tag: ClassTag[A]
  ): BindingResult[A] = {
    given context: BindingContext = playRequestExtractor.extractBindingContextFromRequest(request)
    given Localizer               = Localizer.NoLocalization
    ObjectBinder.bind(request.body.source, FieldKey.Root)
  }

  /** Binds an instance of the passed type from the body of the request, using the [[com.magaran.svalidator.binding.BindingContext]] extracted from the
    * request by the given [[com.magaran.svalidator.play.binding.PlayRequestExtractor]], and then applies localization using the <code>MessagesApi</code> of the request
    *
    * @param request The request to bind from
    * @tparam A The type of instance to bind
    * @return The result of binding
    */
  def bindLocalized[A: TypedBinder](
    using request: MessagesRequest[SourceContent],
    playRequestExtractor: PlayRequestExtractor,
    bindingConfig: BindingConfig,
    tag: ClassTag[A]
  ): BindingResult[A] = {
    given context: BindingContext = playRequestExtractor.extractBindingContextFromRequest(request)
    given Localizer               = MessagesRequestLocalizer(request)

    ObjectBinder.bind(request.body.source, FieldKey.Root)

  }
}

/** Binds instances of passed types from Play [[play.api.mvc.Request]] with a body of [[SourceContent]]
  *
  * @see [[SourceContent]]
  */
object RequestToObjectBinder extends RequestToObjectBinder
