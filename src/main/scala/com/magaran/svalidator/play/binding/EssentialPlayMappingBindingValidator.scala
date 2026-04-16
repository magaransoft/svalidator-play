package com.magaran.svalidator.play.binding

import scala.reflect.ClassTag

import com.magaran.svalidator.binding.binders.TypedBinder
import com.magaran.svalidator.binding.config.BindingConfig
import com.magaran.svalidator.binding.BindingContext
import com.magaran.svalidator.evidences.CanConvert
import com.magaran.svalidator.validation.binding.BindingAndValidationResult
import com.magaran.svalidator.validation.binding.EssentialMappingBindingValidator
import com.magaran.svalidator.validation.binding.Failure
import com.magaran.svalidator.validation.Localizer
import com.magaran.svalidator.validation.ValidationResult
import play.api.mvc.MessagesRequest
import play.api.mvc.Request

/** Base class for validators that bind the instance from a Play
  * [[play.api.mvc.Request]] with body [[SourceContent]], and then validate the result.
  *
  * @tparam A The type of instance being bound and validated
  * @tparam ValidationType The type of validation result that will be returned
  * @tparam BindingType The type of binding and validation result that will be returned
  * @see [[com.magaran.svalidator.play.bodyparsers.SourceContentBodyParser SourceContentBodyParser]]
  */
protected[binding] abstract class EssentialPlayMappingBindingValidator[
  A,
  ValidationType <: ValidationResult,
  BindingType >: Failure[A] <: BindingAndValidationResult[A]
](using CanConvert[A, ValidationType, BindingType])
    extends EssentialMappingBindingValidator[A, ValidationType, BindingType] {

  /** Binds an instance of the specified type using the given request and request extractor, then maps it to the type
    * handled by this validator, and then validates the result.
    *
    * @param mapOp     The mapping operation to apply to the result of the binding
    * @param request   The request that provides the source of values
    * @param extractor The extractor that will be used to generate the [[com.magaran.svalidator.binding.BindingContext]] to pass during binding
    * @see [[SourceContent]]
    */
  // noinspection ScalaWeakerAccess
  def bindFromRequest[C: TypedBinder](mapOp: C => A)(
    using request: Request[SourceContent],
    extractor: PlayRequestExtractor,
    bindingConfig: BindingConfig,
    tag: ClassTag[C]
  ): BindingType = {
    given Localizer      = Localizer.NoLocalization
    given BindingContext = extractor.extractBindingContextFromRequest(request)
    bindAndValidate(request.body.source, mapOp)
  }

  /** Binds an instance of the specified type using the given request and request extractor, then maps it to the type
    * handled by this validator, validates the result, and the applies localization  using the <code>MessagesApi</code> of the request.
    *
    * @param mapOp     The mapping operation to apply to the result of the binding
    * @param request   The request that provides the source of values
    * @param extractor The extractor that will be used to generate the [[com.magaran.svalidator.binding.BindingContext]] to pass during binding
    * @see [[SourceContent]]
    */
  // noinspection ScalaWeakerAccess
  def bindLocalized[C: TypedBinder](mapOp: C => A)(
    using request: MessagesRequest[SourceContent],
    extractor: PlayRequestExtractor,
    bindingConfig: BindingConfig,
    tag: ClassTag[C]
  ): BindingType = {
    given BindingContext = extractor.extractBindingContextFromRequest(request)
    given Localizer      = MessagesRequestLocalizer(request)
    bindAndValidate(request.body.source, mapOp)
  }

}
